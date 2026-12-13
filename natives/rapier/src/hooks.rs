use jni::JavaVM;
use jni::objects::{JDoubleArray, JObject, JValue};
use jni::signature::ReturnType;
use jni::sys::{jboolean, jdouble, jint, jvalue};
use marten::Real;
use marten::level::VoxelColliderData;
use rapier3d::geometry::{Collider, SolverContact};
use rapier3d::glamx::DVec3;
use rapier3d::math::{Pose, Vec3};
use rapier3d::pipeline::{ContactModificationContext, PhysicsHooks};
use std::sync::{Arc, RwLock};

use crate::collider::LevelCollider;
use crate::scene::{LevelColliderID, SableManifoldInfoMap, SableSceneData};

#[derive(Clone)]
pub struct SablePhysicsHooks {
    pub sable_data: Arc<RwLock<SableSceneData>>,
    pub manifold_info_map: Arc<SableManifoldInfoMap>,
    pub current_step_vm: Option<Arc<JavaVM>>,
}

impl PhysicsHooks for SablePhysicsHooks {
    fn modify_solver_contacts(&self, context: &mut ContactModificationContext) {
        // IPSable piece clipping: runs for EVERY manifold that reaches the hook,
        // independent of the NEEDS_HOOKS block-property gate below. Reads go through
        // this hook's own RwLock'd scene data (2.0's threading model). A/B kill switch:
        // IPL_DISABLE_CLIP=1.
        if !ipl_clip_disabled() {
            self.ipl_clip_contacts(context);
            if context.solver_contacts.is_empty() {
                return;
            }
        }

        if !VoxelColliderData::needs_hooks(*context.user_data) {
            return;
        }

        let mut remove = false;
        for contact in context.solver_contacts.iter_mut() {
            // IPSable: a contact neutralized by the aperture clip above belongs to geometry
            // that is on the OTHER side of a portal. It must not reach the block-property
            // path: that path fires Java contact events (block collision callbacks, sounds,
            // damage), can clear the whole manifold via `remove`, and re-applies block
            // restitution / conveyor tangent velocity to a contact that does not exist.
            if crate::ipl_ext::ipl_contact_neutralized(contact) {
                continue;
            }
            let Some(collider_a) = context.colliders.get(context.collider1) else {
                panic!("No collider A!");
            };

            let Some(collider_b) = context.colliders.get(context.collider2) else {
                panic!("No collider B!");
            };

            let level_collider_a = collider_a.shape().as_shape::<LevelCollider>();
            let level_collider_b = collider_b.shape().as_shape::<LevelCollider>();

            if level_collider_a.is_none() && level_collider_b.is_none() {
                continue;
            }

            let mut tangent_velo = Vec3::ZERO;

            let mut velocity = 0.0;
            let mut friction_multiplier = 1.0;

            if let Some(handle) = context.rigid_body1 {
                let mut velo_1 = context
                    .bodies
                    .get(handle)
                    .unwrap()
                    .velocity_at_point(contact.point);
                velo_1 += self.get_fake_velocity(contact, collider_a, level_collider_a);
                velocity += velo_1.dot(*context.normal);
            }
            if let Some(handle) = context.rigid_body2 {
                let mut velo_2 = context
                    .bodies
                    .get(handle)
                    .unwrap()
                    .velocity_at_point(contact.point);
                velo_2 += self.get_fake_velocity(contact, collider_b, level_collider_b);
                velocity -= velo_2.dot(*context.normal);
            }

            velocity = velocity.abs();

            let mut restitution: Real = 0.0;

            let manifold_index = (*context.user_data >> 1) as usize;

            if let Some(level_collider_a) = level_collider_a {
                let (add_velo, remove_a, friction_mult, block_restitution) = self
                    .handle_block_params(
                        collider_a.position(),
                        collider_a,
                        Some(level_collider_a),
                        &contact.point,
                        velocity,
                        manifold_index,
                        true,
                    );
                tangent_velo += add_velo;
                remove |= remove_a;
                friction_multiplier *= friction_mult;
                restitution = restitution.max(block_restitution);
            }

            if let Some(level_collider_b) = level_collider_b {
                let (add_velo, remove_b, friction_mult, block_restitution) = self
                    .handle_block_params(
                        collider_b.position(),
                        collider_b,
                        Some(level_collider_b),
                        &contact.point,
                        velocity,
                        manifold_index,
                        false,
                    );
                tangent_velo -= add_velo;
                remove |= remove_b;
                friction_multiplier *= friction_mult;
                restitution = restitution.max(block_restitution);
            }

            tangent_velo -= *context.normal * tangent_velo.dot(*context.normal);

            contact.tangent_velocity = tangent_velo;
            contact.friction *= friction_multiplier;
            contact.restitution = contact.restitution.max(restitution);
        }

        if remove {
            context.solver_contacts.clear()
        }
    }
}

static IPL_CLIP_DISABLED: std::sync::OnceLock<bool> = std::sync::OnceLock::new();
static IPL_CLIP_FIRST_DROP: std::sync::Once = std::sync::Once::new();

fn ipl_clip_disabled() -> bool {
    *IPL_CLIP_DISABLED.get_or_init(|| {
        std::env::var("IPL_DISABLE_CLIP")
            .map(|v| v == "1")
            .unwrap_or(false)
    })
}

/// Keep SIMD lane layout stable, but clear ALL cached impulses as well as material
/// properties. A neutralized point must not warm-start a phantom terrain impulse.
fn neutralize_contact(c: &mut SolverContact) {
    c.dist = crate::ipl_ext::IPL_NEUTRAL_CONTACT_GAP;
    c.friction = 0.0;
    c.restitution = 0.0;
    c.tangent_velocity = Vec3::ZERO;
    c.warmstart_impulse = 0.0;
    c.warmstart_tangent_impulse = Default::default();
    c.warmstart_twist_impulse = 0.0;
}

/// Drops every contact of the manifold when `is_image`: an image collider whose piece data is
/// missing owns no material yet, and must not collide as a whole copy of the body.
fn neutralize_image(context: &mut ContactModificationContext, is_image: bool) {
    if is_image {
        context.solver_contacts.iter_mut().for_each(neutralize_contact);
    }
}

fn other_of(
    context: &ContactModificationContext,
    handle: rapier3d::geometry::ColliderHandle,
) -> rapier3d::geometry::ColliderHandle {
    if handle == context.collider1 {
        context.collider2
    } else {
        context.collider1
    }
}

/// Whether the static block `terrain` cannot touch the part of a block of `piece` (split by
/// `e`) that collider piece `own` holds. The child holds only the far side of the plane, so a
/// block wholly on the entry side (the wall behind an exit) is out of its reach. The parent
/// holds the entry side, and of its own material also what sticks past the plane beside the
/// rectangle, so only a block wholly past the plane inside the rectangle is out of its reach.
/// Deep penetration can push the body's own witness across the plane; the terrain block cannot.
fn static_block_unreachable(
    e: &crate::ipl_ext::IplPieceEdge,
    own: u8,
    piece: u8,
    terrain: (Pose, rapier3d::glamx::IVec3),
    to_plot: &impl Fn(Vec3) -> DVec3,
    in_parent: &impl Fn(u8, DVec3) -> Option<DVec3>,
) -> bool {
    const EPS: f64 = 1.0e-4;
    if own != e.parent && own != e.child {
        return false;
    }
    let (pose, voxel) = terrain;
    let (mut lo, mut hi) = (f64::INFINITY, f64::NEG_INFINITY);
    let mut inside = true;
    for i in 0..8 {
        let corner = voxel.as_vec3() + Vec3::new((i & 1) as Real, ((i >> 1) & 1) as Real, ((i >> 2) & 1) as Real);
        let Some(p) = in_parent(e.parent, to_plot(pose.transform_point(corner))) else {
            return false;
        };
        let rel = p - e.origin;
        let s = rel.dot(e.normal);
        lo = lo.min(s);
        hi = hi.max(s);
        inside &= rel.dot(e.axis_w).abs() <= e.half_w + EPS
            && rel.dot(e.axis_h).abs() <= e.half_h + EPS;
    }
    if own == e.child {
        lo >= -EPS
    } else {
        hi <= EPS && (piece == e.child || inside)
    }
}

/// Whether the other collider's contact witness `other_world` lies behind the portal plane
/// bounding `own`'s half-space of `e`. Covers sub-voxel collision boxes (slabs, stairs, frames
/// straddling the portal block column) and non-static colliders where `static_block_unreachable`
/// cannot reject the whole 1x1x1 voxel.
fn other_witness_unreachable(
    e: &crate::ipl_ext::IplPieceEdge,
    own: u8,
    piece: u8,
    other_world: Vec3,
    to_plot: &impl Fn(Vec3) -> DVec3,
    in_parent: &impl Fn(u8, DVec3) -> Option<DVec3>,
) -> bool {
    const EPS: f64 = 1.0e-3;
    if own != e.parent && own != e.child {
        return false;
    }
    let Some(p) = in_parent(e.parent, to_plot(other_world)) else {
        return false;
    };
    let rel = p - e.origin;
    let s = rel.dot(e.normal);
    if own == e.child {
        s > EPS
    } else {
        s < -EPS
            && (piece == e.child
                || (rel.dot(e.axis_w).abs() <= e.half_w + EPS
                    && rel.dot(e.axis_h).abs() <= e.half_h + EPS))
    }
}

impl SablePhysicsHooks {
    /// Piece clipping (ABI 3, see `ipl_ext`): a contact of a straddling body survives only
    /// on the collider of the piece its point belongs to. The point is taken a hair inside
    /// the body's own material (against the manifold normal), then classified by the voxel
    /// label and, near an aperture, by the side of that aperture's plane.
    fn ipl_clip_contacts(&self, context: &mut ContactModificationContext) {
        let normal = context.normal.as_dvec3();
        for (handle, inward) in [(context.collider1, -1.0f64), (context.collider2, 1.0f64)] {
            let Some(collider) = context.colliders.get(handle) else {
                continue;
            };
            let Some(level_collider) = collider.shape().as_shape::<LevelCollider>() else {
                continue;
            };
            let Some(id) = level_collider.id else {
                continue; // the static world collider is never clipped
            };
            let sable_data = self
                .sable_data
                .read()
                .unwrap_or_else(std::sync::PoisonError::into_inner);
            let Some(info) = sable_data.level_colliders.get(&(id as LevelColliderID)) else {
                continue;
            };
            if let Some(body_id) = info.mount {
                self.ipl_clip_mounted(context, handle, inward, normal, &sable_data, info, body_id);
                continue;
            }
            let is_image = handle != info.collider;
            let (Some(pieces), Some(com)) = (info.pieces.as_deref(), info.center_of_mass) else {
                neutralize_image(context, is_image);
                continue;
            };
            let own = if is_image {
                match pieces.image_nodes.get(&handle) {
                    Some(node) => *node,
                    None => {
                        neutralize_image(context, true);
                        continue;
                    }
                }
            } else {
                0u8
            };
            let pose = *collider.position();
            let colliders = context.colliders;
            let in_parent = |node: u8, point: DVec3| -> Option<DVec3> {
                let local_point = (point - com).as_vec3();
                if node == own {
                    return Some(pose.transform_point(local_point).as_dvec3());
                }
                let h = if node == 0 {
                    info.collider
                } else {
                    *pieces.image_nodes.iter().find(|(_, n)| **n == node)?.0
                };
                colliders.get(h).map(|c| c.position().transform_point(local_point).as_dvec3())
            };
            let to_plot = |world: Vec3| pose.inverse_transform_point(world).as_dvec3() + com;
            let other_handle = other_of(context, handle);
            let other_pose = colliders.get(other_handle).map(|c| *c.position());
            let other = self.static_block(context, other_handle);
            // NEUTRALIZE in place -- do NOT retain()/shrink the list. Partially removing
            // solver contacts is a state stock code never produces, and the fork's SIMD
            // constraint batcher lane-gathers contacts unchecked (every partially shrunk
            // manifold died with 0xc0000005 on solver worker threads). A far-separated
            // zero-friction contact, with cached impulses reset, cannot warm-start a ghost contact.
            let mut clipped = 0u64;
            let manifold_voxel = self.manifold_voxel(context, handle);
            let first = handle == context.collider1;
            let manifold = &*context.manifold;
            for c in context.solver_contacts.iter_mut() {
                if crate::ipl_ext::ipl_contact_neutralized(c) {
                    continue;
                }
                let Some(witness) = manifold.points.get(c.contact_id[0] as usize) else {
                    continue;
                };
                let (local_point, subshape) = if first {
                    (witness.local_p1, manifold.subshape_pos1)
                } else {
                    (witness.local_p2, manifold.subshape_pos2)
                };
                // Manifold witnesses are subshape-local. Lift through the block shape
                // BEFORE the collider pose. Midpoints lie in terrain under penetration,
                // causing an adjacent unlabelled voxel to resurrect the source ground.
                let surface = subshape.map_or(local_point, |p| p * local_point);
                let world =
                    pose.transform_point(surface) + normal.as_vec3() * (inward as f32 * 0.001);
                let plot = to_plot(world);
                let voxel = manifold_voxel.unwrap_or_else(|| plot.floor().as_ivec3());
                let mut keep = pieces.classify_voxel(plot, voxel, in_parent) == own;
                if keep && (other_pose.is_some() || other.is_some()) {
                    let other_world = other_pose.map(|op| {
                        let (ol, os) = if first {
                            (witness.local_p2, manifold.subshape_pos2)
                        } else {
                            (witness.local_p1, manifold.subshape_pos1)
                        };
                        op.transform_point(os.map_or(ol, |p| p * ol))
                            - normal.as_vec3() * (inward as f32 * 0.001)
                    });
                    let (label, piece) = pieces.voxel_piece(voxel, &in_parent);
                    keep = !pieces.edges.iter().any(|e| {
                        pieces.splits_voxel(e, label, piece, voxel, &in_parent)
                            && (other_world.is_some_and(|ow| {
                                other_witness_unreachable(e, own, piece, ow, &to_plot, &in_parent)
                            }) || other.is_some_and(|block| {
                                static_block_unreachable(e, own, piece, block, &to_plot, &in_parent)
                            }))
                    });
                }
                if !keep {
                    neutralize_contact(c);
                    clipped += 1;
                }
            }
            if clipped > 0 {
                IPL_CLIP_FIRST_DROP.call_once(|| {
                    eprintln!(
                        "[ipl-natives] piece clip ACTIVE: first neutralize, {clipped} contact(s) for body {id}"
                    );
                });
            }
        }
    }

    /// The block of collider `handle` this manifold was built from, in that collider's own block
    /// coordinates (the dispatcher builds one manifold per pair of collision boxes).
    fn manifold_voxel(
        &self,
        context: &ContactModificationContext,
        handle: rapier3d::geometry::ColliderHandle,
    ) -> Option<rapier3d::glamx::IVec3> {
        self.manifold_info_map
            .get((*context.user_data >> 1) as usize)
            .and_then(|m| {
                if handle == context.collider1 {
                    (m.col_a != 0).then_some(m.pos_a)
                } else {
                    (m.col_b != 0).then_some(m.pos_b)
                }
            })
    }

    /// Pose and block of the static terrain collider `handle` in this manifold, if it is one.
    fn static_block(
        &self,
        context: &ContactModificationContext,
        handle: rapier3d::geometry::ColliderHandle,
    ) -> Option<(Pose, rapier3d::glamx::IVec3)> {
        let collider = context.colliders.get(handle)?;
        let shape = collider.shape().as_shape::<LevelCollider>()?;
        if shape.id.is_some() || !shape.is_static {
            return None;
        }
        Some((*collider.position(), self.manifold_voxel(context, handle)?))
    }

    /// Contacts of a kinematic contraption mounted on a straddling body: its native collider and
    /// each image keep only the contacts whose point lies in their piece, by the label of the
    /// contraption block the manifold was built from (`IplPieces::classify_mounted`), like the
    /// body's own voxels. A witness on an edge of a turned block, pushed along the world normal,
    /// leaves its block: the block is never guessed from the point.
    #[allow(clippy::too_many_arguments)]
    fn ipl_clip_mounted(
        &self,
        context: &mut ContactModificationContext,
        handle: rapier3d::geometry::ColliderHandle,
        inward: f64,
        normal: DVec3,
        sable_data: &SableSceneData,
        info: &crate::ActiveLevelColliderInfo,
        body_id: LevelColliderID,
    ) {
        let is_image = handle != info.collider;
        let Some(body) = sable_data.level_colliders.get(&body_id) else {
            neutralize_image(context, is_image);
            return;
        };
        // A body without pieces straddles nothing: only the native collider touches anything.
        let (Some(pieces), Some(com), Some(own_com)) =
            (body.pieces.as_deref(), body.center_of_mass, info.center_of_mass)
        else {
            neutralize_image(context, is_image);
            return;
        };
        let own = if is_image {
            match info.image_links.get(&handle).and_then(|b| pieces.image_nodes.get(b)) {
                Some(node) => *node,
                None => {
                    neutralize_image(context, true);
                    return;
                }
            }
        } else {
            0u8
        };
        if info.contraption_labels.is_empty() && pieces.edges.is_empty() {
            // Everything native: only the native collider keeps contacts.
            neutralize_image(context, own != 0);
            return;
        }
        let colliders = context.colliders;
        let pose_of = |node: u8| -> Option<Pose> {
            let h = if node == 0 {
                body.collider
            } else {
                *pieces.image_nodes.iter().find(|(_, n)| **n == node)?.0
            };
            colliders.get(h).map(|c| *c.position())
        };
        let in_parent = |node: u8, point: DVec3| -> Option<DVec3> {
            pose_of(node).map(|p| p.transform_point((point - com).as_vec3()).as_dvec3())
        };
        let (Some(frame), Some(pose)) = (pose_of(own), colliders.get(handle).map(|c| *c.position())) else {
            neutralize_image(context, is_image);
            return;
        };
        let body_wrt = colliders
            .get(body.collider)
            .and_then(|c| c.position_wrt_parent())
            .copied()
            .unwrap_or(Pose::IDENTITY);
        let to_plot = |world: Vec3| frame.inverse_transform_point(world).as_dvec3() + com;
        let first = handle == context.collider1;
        let voxel = self.manifold_voxel(context, handle);
        let other_handle = other_of(context, handle);
        let other_pose = colliders.get(other_handle).map(|c| *c.position());
        let other = self.static_block(context, other_handle);
        let manifold = &*context.manifold;
        for c in context.solver_contacts.iter_mut() {
            if crate::ipl_ext::ipl_contact_neutralized(c) {
                continue;
            }
            let Some(witness) = manifold.points.get(c.contact_id[0] as usize) else {
                continue;
            };
            let (local_point, subshape) = if first {
                (witness.local_p1, manifold.subshape_pos1)
            } else {
                (witness.local_p2, manifold.subshape_pos2)
            };
            let surface = subshape.map_or(local_point, |p| p * local_point);
            let world = pose.transform_point(surface) + normal.as_vec3() * (inward as f32 * 0.001);
            let block = voxel.unwrap_or_else(|| {
                (pose.inverse_transform_point(world).as_dvec3() + own_com).floor().as_ivec3()
            });
            let label = info
                .contraption_labels
                .get(&(block.x, block.y, block.z))
                .copied()
                .unwrap_or(0);
            let local_centre = (block.as_dvec3() + DVec3::splat(0.5) - own_com).as_vec3();
            let centre = to_plot(pose.transform_point(local_centre));
            let plot = to_plot(world);
            // The block centre in the body's plot when the labels were made.
            let old = info.label_pose.map(|label_pose| {
                body_wrt.inverse_transform_point(label_pose.transform_point(local_centre)).as_dvec3() + com
            });
            let mut keep = pieces.classify_mounted(label, old, centre, plot, &in_parent) == own;
            if keep && (other_pose.is_some() || other.is_some()) {
                let other_world = other_pose.map(|op| {
                    let (ol, os) = if first {
                        (witness.local_p2, manifold.subshape_pos2)
                    } else {
                        (witness.local_p1, manifold.subshape_pos1)
                    };
                    op.transform_point(os.map_or(ol, |p| p * ol))
                        - normal.as_vec3() * (inward as f32 * 0.001)
                });
                let piece = pieces.mounted_piece(label, old, centre, &in_parent);
                keep = !pieces.edges.iter().any(|e| {
                    pieces.splits_mounted(e, label, old, piece, centre, &in_parent)
                        && (other_world.is_some_and(|ow| {
                            other_witness_unreachable(e, own, piece, ow, &to_plot, &in_parent)
                        }) || other.is_some_and(|terrain| {
                            static_block_unreachable(e, own, piece, terrain, &to_plot, &in_parent)
                        }))
                });
            }
            if !keep {
                neutralize_contact(c);
            }
        }
    }

    fn get_fake_velocity(
        &self,
        contact: &SolverContact,
        collider_a: &Collider,
        level_collider_a: Option<&LevelCollider>,
    ) -> Vec3 {
        if let Some(level_collider_a) = level_collider_a
            && level_collider_a.id.is_some()
        {
            let sable_data = self
                .sable_data
                .read()
                .unwrap_or_else(std::sync::PoisonError::into_inner);

            let collider_info =
                &sable_data.level_colliders[&(level_collider_a.id.unwrap() as LevelColliderID)];

            if let Some(fake_velo) = collider_info.fake_velocities {
                let transform = collider_a.position();
                return transform.transform_vector(fake_velo.velocity_at_point(
                    transform.inverse_transform_point(contact.point),
                    Vec3::ZERO,
                ));
            };
        }
        Vec3::ZERO
    }

    fn handle_block_params(
        &self,
        isometry: &Pose,
        _collider: &Collider,
        level_collider: Option<&LevelCollider>,
        global_point: &Vec3,
        velocity: Real,
        manifold_index: usize,
        body_a: bool,
    ) -> (Vec3, bool, Real, Real) {
        let state = crate::get_physics_state();

        let (tangent_velo, center_of_mass, skip_contact_events) = {
            let sable_data = self
                .sable_data
                .read()
                .unwrap_or_else(std::sync::PoisonError::into_inner);
            let collider_info =
                level_collider.and_then(|lc| lc.id.map(|id| &sable_data.level_colliders[&(id)]));

            let mut tangent_velo = Vec3::ZERO;
            if let Some(fake_velo) = collider_info.and_then(|info| info.fake_velocities) {
                tangent_velo += isometry.transform_vector(fake_velo.velocity_at_point(
                    isometry.inverse_transform_point(*global_point),
                    Vec3::ZERO,
                ));
            }

            let center_of_mass = collider_info.map_or(DVec3::ZERO, |b| b.center_of_mass.unwrap());
            let skip_contact_events = collider_info.is_some_and(|info| info.has_own_chunks());

            (tangent_velo, center_of_mass, skip_contact_events)
        };

        let Some(manifold_info) = self.manifold_info_map.get(manifold_index) else {
            return (tangent_velo, false, 1.0, 0.0);
        };

        let (block_coord, block_id, other_block_coord, has_other_block) = if body_a {
            (
                manifold_info.pos_a,
                manifold_info.col_a as u32,
                manifold_info.pos_b,
                manifold_info.col_b != 0,
            )
        } else {
            (
                manifold_info.pos_b,
                manifold_info.col_b as u32,
                manifold_info.pos_a,
                manifold_info.col_a != 0,
            )
        };

        let local = isometry.inverse_transform_point(*global_point);
        let block_coord_d: DVec3 = local.as_dvec3() + center_of_mass;

        if block_id == 0 {
            return (tangent_velo, false, 1.0, 0.0);
        }

        let voxel_collider_data = &state
            .voxel_collider_map
            .voxel_colliders
            .get((block_id - 1) as usize);
        let mut friction_multiplier = 1.0;
        let mut restitution = 0.0;

        if voxel_collider_data.is_none() {
            return (tangent_velo, false, friction_multiplier, restitution);
        }

        let voxel_collider_data = voxel_collider_data.unwrap().as_ref().unwrap();
        friction_multiplier *= voxel_collider_data.friction;
        restitution = voxel_collider_data.restitution;

        let Some(contact_events) = voxel_collider_data.contact_events.as_ref() else {
            return (tangent_velo, false, friction_multiplier, restitution);
        };

        if skip_contact_events {
            return (tangent_velo, false, friction_multiplier, restitution);
        }

        let Some(current_step_vm) = &self.current_step_vm else {
            panic!("No current step env!");
        };

        let Some(method) = &voxel_collider_data.contact_method else {
            panic!("No contact method!");
        };

        let args = &[
            JValue::Int(block_coord.x as jint),
            JValue::Int(block_coord.y as jint),
            JValue::Int(block_coord.z as jint),
            JValue::Int(other_block_coord.x as jint),
            JValue::Int(other_block_coord.y as jint),
            JValue::Int(other_block_coord.z as jint),
            JValue::Double(block_coord_d.x),
            JValue::Double(block_coord_d.y),
            JValue::Double(block_coord_d.z),
            JValue::Double(velocity as jdouble),
            JValue::Bool(has_other_block as jboolean),
        ];

        let args: Vec<jvalue> = args.iter().map(|v| v.as_jni()).collect();

        let mut env = current_step_vm.get_env().unwrap();
        let result =
            unsafe { env.call_method_unchecked(contact_events, method, ReturnType::Array, &args) }
                .unwrap();
        let arr = JDoubleArray::from(JObject::try_from(result).unwrap());

        let mut velo_arr: [jdouble; 4] = [0.0, 0.0, 0.0, 0.0];
        env.get_double_array_region(arr, 0, &mut velo_arr).unwrap();

        let velo = Vec3::new(
            velo_arr[0] as Real,
            velo_arr[1] as Real,
            velo_arr[2] as Real,
        );

        (
            tangent_velo + isometry.transform_vector(velo),
            velo_arr[3] > 0.0,
            friction_multiplier,
            restitution,
        )
    }
}

#[cfg(test)]
mod portal_contact_tests {
    use super::*;

    #[test]
    fn neutralized_contact_keeps_lane_but_loses_all_cached_impulses() {
        // SolverContact is a repr(C) struct made entirely of floating-point scalars,
        // vectors and integer contact ids; all-zero is a valid test initialization.
        let mut c: SolverContact = unsafe { std::mem::zeroed() };
        c.dist = -3.0;
        c.friction = 0.8;
        c.restitution = 0.7;
        c.tangent_velocity = Vec3::ONE;
        c.warmstart_impulse = 123.0;
        c.warmstart_tangent_impulse = rapier3d::math::Vec2::ONE.into();
        c.warmstart_twist_impulse = 8.0;
        c.contact_id = [7];
        neutralize_contact(&mut c);
        assert!(crate::ipl_ext::ipl_contact_neutralized(&c));
        assert_eq!(c.contact_id, [7]);
        assert_eq!(c.warmstart_impulse, 0.0);
        assert_eq!(c.warmstart_tangent_impulse.norm_squared(), 0.0);
        assert_eq!(c.warmstart_twist_impulse, 0.0);
        assert_eq!(c.tangent_velocity, Vec3::ZERO);
        assert_eq!(c.restitution, 0.0);
    }
    #[test]
    fn deep_ground_manifold_is_removed_only_from_source_not_image() {
        use crate::ipl_ext::IplPieces;
        use crate::scene::{SableManifoldInfo, SableSceneData};
        use rapier3d::dynamics::RigidBodySet;
        use rapier3d::geometry::{ColliderBuilder, ColliderSet, ContactManifold, SharedShape};
        use rapier3d::glamx::IVec3;
        use rapier3d::parry::query::TrackedContact;
        use rapier3d::parry::shape::PackedFeatureId;
        use std::collections::HashMap;

        let mut colliders = ColliderSet::new();
        let native = colliders.insert(ColliderBuilder::new(SharedShape::new(LevelCollider::new(
            Some(7),
            false,
            0,
        ))));
        let image = colliders.insert(ColliderBuilder::new(SharedShape::new(LevelCollider::new(
            Some(7),
            false,
            1,
        ))));
        let terrain = colliders.insert(ColliderBuilder::new(SharedShape::new(LevelCollider::new(
            None, true, 0,
        ))));
        let bodies = RigidBodySet::new();
        let mut info = crate::ActiveLevelColliderInfo::new(native, 0);
        info.center_of_mass = Some(DVec3::ZERO);
        let mut pieces = IplPieces::default();
        let mut labels = vec![0; 4096].into_boxed_slice();
        labels[0] = 1;
        pieces.sections.insert((0, 0, 0), labels);
        pieces.image_nodes.insert(image, 1);
        info.pieces = Some(Box::new(pieces));
        let data = SableSceneData {
            charts: HashMap::new(),
            joint_set: crate::joints::SableJointSet::new(),
            rope_map: crate::rope::RopeMap::default(),
            level_colliders: HashMap::from([(7, info)]),
            rigid_bodies: HashMap::new(),
            bodies_by_chart: HashMap::new(),
        };
        let map = Arc::new(SableManifoldInfoMap::default());
        map.list.insert(
            0,
            SableManifoldInfo::new(IVec3::ZERO, IVec3::ZERO, 1, 1),
        );
        let hooks = SablePhysicsHooks {
            sable_data: Arc::new(RwLock::new(data)),
            manifold_info_map: map,
            current_step_vm: None,
        };
        for (ship, should_clip) in [(native, true), (image, false)] {
            for swapped in [false, true] {
                let surface = Vec3::new(1.0, 0.0, 0.5);
                let ground = Vec3::new(1.0, -4.0, 0.5);
                let mut manifold = ContactManifold::new();
                manifold.points.push(TrackedContact::new(
                    if swapped { ground } else { surface },
                    if swapped { surface } else { ground },
                    PackedFeatureId::face(0),
                    PackedFeatureId::face(0),
                    -4.0,
                ));
                // Scalar/vector/integer-only repr(C) contact, see the test above.
                let mut contact: SolverContact = unsafe { std::mem::zeroed() };
                contact.point = surface.midpoint(ground); // floor lies in the wrong voxel!
                contact.dist = -4.0;
                contact.friction = 0.8;
                contact.warmstart_impulse = 12.0;
                let mut contacts = vec![contact];
                let mut normal = if swapped { Vec3::Y } else { -Vec3::Y };
                let mut user_data = 0;
                let mut context = ContactModificationContext {
                    bodies: &bodies,
                    colliders: &colliders,
                    collider1: if swapped { terrain } else { ship },
                    collider2: if swapped { ship } else { terrain },
                    rigid_body1: None,
                    rigid_body2: None,
                    manifold: &manifold,
                    solver_contacts: &mut contacts,
                    normal: &mut normal,
                    user_data: &mut user_data,
                };
                hooks.ipl_clip_contacts(&mut context);
                assert_eq!(contacts.len(), 1); // preserve SIMD lane layout
                assert_eq!(
                    crate::ipl_ext::ipl_contact_neutralized(&contacts[0]),
                    should_clip
                );
                assert_eq!(
                    contacts[0].warmstart_impulse,
                    if should_clip { 0.0 } else { 12.0 }
                );
            }
        }
    }

    #[test]
    fn wall_behind_portal_is_unreachable_while_frame_beside_portal_stays_solid() {
        use crate::ipl_ext::IplPieceEdge;
        use rapier3d::glamx::IVec3;

        let edge = IplPieceEdge {
            parent: 0,
            child: 1,
            origin: DVec3::new(0.0, 65.5, 1.0),
            normal: DVec3::X,
            axis_w: DVec3::Z,
            half_w: 1.0,
            axis_h: DVec3::Y,
            half_h: 1.5,
            zone: 1.0,
            slack: 0.0,
            plot_origin: DVec3::new(0.0, 65.5, 1.0),
            plot_normal: DVec3::X,
            plot_axis_w: DVec3::Z,
            plot_half_w: 1.0,
            plot_axis_h: DVec3::Y,
            plot_half_h: 1.5,
        };
        let to_plot = |w: Vec3| w.as_dvec3();
        let in_parent = |_: u8, p: DVec3| Some(p);

        // ###|-> : wall behind exit portal in child chart (x in [0, 1], s >= 0) cannot touch child piece.
        assert!(static_block_unreachable(
            &edge,
            1,
            1,
            (Pose::IDENTITY, IVec3::new(0, 65, 0)),
            &to_plot,
            &in_parent
        ));
        // Floor in front of exit portal in child chart (x in [-1, 0], s <= 0) DOES touch child piece.
        assert!(!static_block_unreachable(
            &edge,
            1,
            1,
            (Pose::IDENTITY, IVec3::new(-1, 64, 0)),
            &to_plot,
            &in_parent
        ));
        // -> |### : wall directly behind entrance window (x in [-1, 0], z in [0, 1], y in [64, 65])
        // is occluded by the opening on parent piece even under speculative contact.
        assert!(static_block_unreachable(
            &edge,
            0,
            0,
            (Pose::IDENTITY, IVec3::new(-1, 64, 0)),
            &to_plot,
            &in_parent
        ));
        // Frame pillar beside entrance window (x in [-1, 0], z in [2, 3] outside half_w=1.0) stays solid!
        assert!(!static_block_unreachable(
            &edge,
            0,
            0,
            (Pose::IDENTITY, IVec3::new(-1, 64, 2)),
            &to_plot,
            &in_parent
        ));
        // Sub-voxel or dynamic obstacle witness on entrance side in destination (s = +0.45 > 0)
        // is unreachable on child piece even if its voxel spans [-0.5, +0.5].
        assert!(other_witness_unreachable(
            &edge,
            1,
            0,
            Vec3::new(0.45, 65.5, 1.0),
            &to_plot,
            &in_parent
        ));
        // Exit-side floor/obstacle witness (s = -0.05 <= 0) remains solid on child piece.
        assert!(!other_witness_unreachable(
            &edge,
            1,
            0,
            Vec3::new(-0.05, 64.999, 1.0),
            &to_plot,
            &in_parent
        ));
    }

    #[test]
    fn persisted_manifold_info_survives_across_steps_without_aliasing() {
        use crate::scene::SableManifoldInfo;
        use rapier3d::glamx::IVec3;

        let map = SableManifoldInfoMap::default();
        let idx1 = map.insert(SableManifoldInfo::new(IVec3::new(3, 4, 5), IVec3::ZERO, 1, 0));
        assert_ne!(idx1, 0);
        for _ in 0..10 {
            map.advance_step();
            let idx2 = map.insert(SableManifoldInfo::new(IVec3::new(9, 9, 9), IVec3::ZERO, 2, 0));
            assert_ne!(idx1, idx2);
            assert_eq!(map.get(idx1).unwrap().pos_a, IVec3::new(3, 4, 5));
        }
    }
}
