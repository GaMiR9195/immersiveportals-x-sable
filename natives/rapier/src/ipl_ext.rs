//! IPSable extensions to the sable_rapier natives, rebased onto sable 2.0.x (scene
//! handles are raw `Arc<PhysicsScene>` pointers; sable data lives behind `RwLock`, so
//! hook-time reads are properly synchronized).
//!
//! Exposed under the `ipl.sable.natives.IplRapierNatives` Java class — sable's own JNI
//! surface is untouched.
//!
//! Piece clipping (ABI 3): a body straddling portals is ONE rigid body with one collider
//! per piece (the native collider plus an image collider per session). Which piece a
//! point of the body belongs to is decided by [`IplPieces::classify`]: a per-voxel label
//! (history: the piece a block went to when it crossed an aperture) and, close to an
//! aperture, the side of its plane. A solver contact survives only on the collider of the
//! piece its point belongs to.

use jni::JNIEnv;
use jni::objects::{JByteArray, JClass, JDoubleArray, JIntArray};
use jni::sys::{jdouble, jint, jlong};
use marten::Real;
use rapier3d::glamx::DVec3;
use rapier3d::math::Vec3;
use rapier3d::prelude::ColliderHandle;
use std::collections::HashMap;

use crate::scene::{LevelColliderID, PhysicsScene};

/// Native ABI level probed by Java (`IplRapierNatives.nativeAbiLevel()`):
/// 3 = piece labels + aperture edges (`setPieceSection`, `setPieceEdges`, `setImageNode`).
/// 5 = label-time plot plane. 6 = complete reference aperture + observed material sweep.
/// 7 = internal joint warm-start reset after a group changes its native frame.
/// 8 = rope point routing (`ropeIds`, `ropePointPositions`, `routeRopePoint`) and
///     piece-aware voxel pair culling in the dispatcher.
/// 9 = images of kinematic contraptions: a contraption mounted on a body gets an image with
///     every image of the body.
/// 10 = contacts of those images are clipped by per-block contraption labels
///     (`setContraptionLabels`, [`IplPieces::classify_mounted`]).
pub const IPL_NATIVE_ABI_LEVEL: jint = 10;

/// Half diagonal of a block: a contraption block whose centre is this close to an aperture plane
/// may lie across it.
pub const MOUNTED_BLOCK_RADIUS: f64 = 0.866_025_403_784_438_6;

/// Doubles per edge in `setPieceEdges`:
/// `[parent child  ox oy oz  nx ny nz  wx wy wz halfW  hx hy hz halfH  zone slack
///   pox poy poz pnx pny pnz pwx pwy pwz phalfW phx phy phz phalfH]` (`po`/`pn`: the plane in plot coordinates when the labels
/// were made).
pub const IPL_EDGE_STRIDE: usize = 32;

#[unsafe(no_mangle)]
pub extern "system" fn Java_ipl_sable_natives_IplRapierNatives_nativeAbiLevel<'local>(
    _env: JNIEnv<'local>,
    _class: JClass<'local>,
) -> jint {
    IPL_NATIVE_ABI_LEVEL
}

/// One live portal crossing of a body: material of piece `parent` that passes the aperture
/// becomes piece `child`. Geometry is in the PARENT piece's scene frame (where the portal
/// itself lives); `normal` points to the parent side.
#[derive(Debug, Clone, PartialEq)]
pub struct IplPieceEdge {
    pub parent: u8,
    pub child: u8,
    pub origin: DVec3,
    pub normal: DVec3,
    pub axis_w: DVec3,
    pub half_w: f64,
    pub axis_h: DVec3,
    pub half_h: f64,
    /// Geometric split depth in the ABI-3 prefix. ABI 6 derives the current voxel
    /// support radius from transformed plot axes, not a predicted-motion slab.
    pub zone: f64,
    /// How far a voxel centre may lie on the wrong side of [`Self::plot_normal`] for its
    /// label and still be this edge's material (0 from the server: exact).
    pub slack: f64,
    /// The aperture plane in PLOT coordinates at the time the labels were made. A voxel of
    /// `parent` whose centre lay behind it, or of `child` whose centre lay in front of it,
    /// reached that side without passing this rectangle (around the frame, through the
    /// opposite face of a doorway): this edge must not cut it, whatever the plane says now.
    pub plot_origin: DVec3,
    pub plot_normal: DVec3,
    pub plot_axis_w: DVec3,
    pub plot_half_w: f64,
    pub plot_axis_h: DVec3,
    pub plot_half_h: f64,
}

impl IplPieceEdge {
    /// Whether the voxel of `label` centred at `centre` (plot coordinates) is this edge's material.
    #[inline]
    pub fn owns_voxel(&self, label: u8, centre: DVec3) -> bool {
        let s = (centre - self.plot_origin).dot(self.plot_normal);
        if label == self.parent {
            s >= -self.slack
        } else if label == self.child {
            s <= self.slack
        } else {
            false
        }
    }

    /// Signed distance of `p` (this edge's parent frame) to the plane, positive on the entry side.
    #[inline]
    pub fn side(&self, p: DVec3) -> f64 {
        (p - self.origin).dot(self.normal)
    }

    /// Piece of a point `p` (parent frame) of `piece` material this edge splits. The entry side
    /// is the parent's. Past the plane is the child's inside the rectangle; beside it only for
    /// the child's own material, whose unpassed part belongs to the parent wherever it sticks out.
    #[inline]
    pub fn cut(&self, piece: u8, p: DVec3) -> u8 {
        let rel = p - self.origin;
        if rel.dot(self.normal) >= 0.0 {
            self.parent
        } else if piece == self.child
            || (rel.dot(self.axis_w).abs() <= self.half_w && rel.dot(self.axis_h).abs() <= self.half_h)
        {
            self.child
        } else {
            piece
        }
    }

    /// Whether a block of `piece` centred at `c` (parent frame), reaching `reach` along the
    /// normal, lies across the plane over the rectangle on its own piece's side.
    #[inline]
    fn straddles(&self, piece: u8, c: DVec3, reach: f64) -> bool {
        let rel = c - self.origin;
        let cs = rel.dot(self.normal);
        let consistent = if piece == self.parent { cs >= 0.0 } else { piece == self.child && cs < 0.0 };
        consistent
            && cs.abs() <= reach
            && rel.dot(self.axis_w).abs() <= self.half_w
            && rel.dot(self.axis_h).abs() <= self.half_h
    }
}

/// Piece data of one body (see the module docs).
#[derive(Debug, Default)]
pub struct IplPieces {
    /// 16³ label arrays by section coordinate, index `x | y << 4 | z << 8`; absent = 0.
    pub sections: HashMap<(i32, i32, i32), Box<[u8]>>,
    pub edges: Vec<IplPieceEdge>,
    /// Piece of each image collider; the native collider is piece 0.
    pub image_nodes: HashMap<ColliderHandle, u8>,
    /// Labels changed since the last atomic edge publication.
    pub dirty_contacts: bool,
}

impl IplPieces {
    #[inline]
    pub fn label(&self, x: i32, y: i32, z: i32) -> u8 {
        match self.sections.get(&(x >> 4, y >> 4, z >> 4)) {
            Some(s) => s[((x & 15) | ((y & 15) << 4) | ((z & 15) << 8)) as usize],
            None => 0,
        }
    }

    /// Cheap conservative pre-test for the dispatcher: can `voxel` (plot coordinates) be
    /// classified as piece `node` by [`Self::classify_voxel`] this step? True when its
    /// label already is `node`, or when it lies near the label-time aperture of an edge
    /// that may relabel it. Everything else (the bulk of a body buried in the far-side
    /// terrain behind a portal) cannot produce a surviving contact for that collider, so
    /// no manifold is generated for it at all.
    #[inline]
    pub fn voxel_may_be(&self, node: u8, voxel: rapier3d::glamx::IVec3) -> bool {
        const BAND: f64 = 8.0;
        let label = self.label(voxel.x, voxel.y, voxel.z);
        if label == node {
            return true;
        }
        let centre = voxel.as_dvec3() + DVec3::splat(0.5);
        self.edges.iter().any(|e| {
            if label != e.parent && label != e.child {
                return false;
            }
            let d = centre - e.plot_origin;
            d.dot(e.plot_normal).abs() <= BAND
                && d.dot(e.plot_axis_w).abs() <= e.plot_half_w.max(e.half_w) + BAND
                && d.dot(e.plot_axis_h).abs() <= e.plot_half_h.max(e.half_h) + BAND
        })
    }

    /// Conservative dispatcher pre-test for a mounted kinematic contraption block.
    /// Tests the full plot-space segment between the label-time block pose and current pose so
    /// high-RPM long contraption arms entering an aperture are never skipped by broad-phase culling,
    /// and remains invariant when `MergedMassTracker` shifts the parent body's center of mass.
    #[inline]
    pub fn mounted_may_be(
        &self,
        info: &crate::ActiveLevelColliderInfo,
        _body_com: Option<DVec3>,
        node: u8,
        block: rapier3d::glamx::IVec3,
    ) -> bool {
        const BAND: f64 = 8.0;
        let label = info
            .contraption_labels
            .get(&(block.x, block.y, block.z))
            .copied()
            .unwrap_or(0);
        if label == node {
            return true;
        }
        if self.edges.is_empty() {
            return false;
        }
        let Some(own_com) = info.center_of_mass else {
            return self.edges.iter().any(|e| label == e.parent || label == e.child);
        };
        let pose0 = info.label_plot_pose.or(info.current_plot_pose);
        let pose1 = info.current_plot_pose.or(info.label_plot_pose);
        let (Some(p0), Some(p1)) = (pose0, pose1) else {
            return self.edges.iter().any(|e| label == e.parent || label == e.child);
        };
        let c0 = crate::ActiveLevelColliderInfo::plot_block_centre(p0, own_com, block);
        let c1 = crate::ActiveLevelColliderInfo::plot_block_centre(p1, own_com, block);
        self.edges.iter().any(|e| {
            if label != e.parent && label != e.child {
                return false;
            }
            let d0 = c0 - e.plot_origin;
            let d1 = c1 - e.plot_origin;
            let s0 = d0.dot(e.plot_normal);
            let s1 = d1.dot(e.plot_normal);
            if s0.min(s1) > BAND || s0.max(s1) < -BAND {
                return false;
            }
            let u0 = d0.dot(e.plot_axis_w);
            let u1 = d1.dot(e.plot_axis_w);
            let max_w = e.plot_half_w.max(e.half_w) + BAND;
            if u0.min(u1) > max_w || u0.max(u1) < -max_w {
                return false;
            }
            let v0 = d0.dot(e.plot_axis_h);
            let v1 = d1.dot(e.plot_axis_h);
            let max_h = e.plot_half_h.max(e.half_h) + BAND;
            v0.min(v1) <= max_h && v0.max(v1) >= -max_h
        })
    }

    /// Piece of a contact point (`plot`) on a block of a kinematic contraption mounted on the
    /// body, by the voxels' rule ([`Self::classify_voxel`]) for a block that moves: the block's
    /// label, moved through every aperture rectangle its centre passed since the labels were made
    /// (from `old`, its centre then, to `centre`, both plot coordinates). Only a block whose
    /// centre lies on its piece's side of a plane, within [`MOUNTED_BLOCK_RADIUS`] of it and inside
    /// the rectangle, is split there, by the side of the plane the point is on; a block that went
    /// around the frame stays whole in its piece. Same rule as `IplContraptionShape.split`.
    pub fn classify_mounted(
        &self,
        label: u8,
        old: Option<DVec3>,
        centre: DVec3,
        plot: DVec3,
        in_parent: impl Fn(u8, DVec3) -> Option<DVec3>,
    ) -> u8 {
        let piece = self.mounted_piece(label, old, centre, &in_parent);
        for e in &self.edges {
            if !self.splits_mounted(e, label, old, piece, centre, &in_parent) {
                continue;
            }
            let Some(p) = in_parent(e.parent, plot) else {
                continue;
            };
            let target = e.cut(piece, p);
            if target != piece {
                return target;
            }
        }
        piece
    }

    /// Piece of the whole mounted block before any split ([`Self::classify_mounted`]).
    pub fn mounted_piece(
        &self,
        label: u8,
        old: Option<DVec3>,
        centre: DVec3,
        in_parent: &impl Fn(u8, DVec3) -> Option<DVec3>,
    ) -> u8 {
        old.map_or(label, |old| self.crossed(label, old, centre, in_parent))
    }

    /// Whether edge `e` splits the mounted block of `piece` centred at `centre`.
    pub fn splits_mounted(
        &self,
        e: &IplPieceEdge,
        label: u8,
        old: Option<DVec3>,
        piece: u8,
        centre: DVec3,
        in_parent: &impl Fn(u8, DVec3) -> Option<DVec3>,
    ) -> bool {
        if piece != e.parent && piece != e.child {
            return false;
        }
        if piece == label && old.is_some_and(|old| !e.owns_voxel(label, old)) {
            return false;
        }
        in_parent(e.parent, centre).is_some_and(|c| e.straddles(piece, c, MOUNTED_BLOCK_RADIUS + 0.12))
    }

    /// Piece of material labelled `label` whose centre was at `old` when the labels were made
    /// and is at `centre` now (plot coordinates), after the aperture rectangles it passed since,
    /// in the order it passed them.
    fn crossed(
        &self,
        label: u8,
        old: DVec3,
        centre: DVec3,
        in_parent: &impl Fn(u8, DVec3) -> Option<DVec3>,
    ) -> u8 {
        let mut piece = label;
        let mut after = -1.0;
        // Order by observed crossing time, not session/node allocation order. This also
        // supports already-armed nested edges within a single native substep.
        for _ in 0..self.edges.len() {
            let mut next: Option<(f64, u8)> = None;
            for e in &self.edges {
                if piece != e.parent && piece != e.child {
                    continue;
                }
                let Some(p) = in_parent(e.parent, centre) else {
                    continue;
                };
                let old = old - e.plot_origin;
                let now = p - e.origin;
                let s0 = old.dot(e.plot_normal);
                let s1 = now.dot(e.normal);
                let forward = piece == e.parent && s0 >= 0.0 && s1 < 0.0;
                let backward = piece == e.child && s0 < 0.0 && s1 >= 0.0;
                if !forward && !backward {
                    continue;
                }
                let t = s0 / (s0 - s1);
                if t <= after {
                    continue;
                }
                let u = old.dot(e.plot_axis_w) * (1.0 - t) + now.dot(e.axis_w) * t;
                let v = old.dot(e.plot_axis_h) * (1.0 - t) + now.dot(e.axis_h) * t;
                let margin = if backward { 0.5 } else { 0.0 };
                if u.abs() > e.plot_half_w * (1.0 - t) + e.half_w * t + margin
                    || v.abs() > e.plot_half_h * (1.0 - t) + e.half_h * t + margin
                {
                    continue;
                }
                if next.is_none_or(|(best, _)| t < best) {
                    next = Some((t, if forward { e.child } else { e.parent }));
                }
            }
            let Some((t, target)) = next else {
                break;
            };
            after = t;
            piece = target;
        }
        piece
    }

    /// Classifies the body's OWN surface witness, not the midpoint between colliders.
    /// `in_parent` maps any plot point to an edge's current parent frame. The observed
    /// centre segment supplies membership between label updates; no prediction distance
    /// or portal slab limits a piece that already crossed the finite aperture.
    pub fn classify(&self, plot: DVec3, in_parent: impl Fn(u8, DVec3) -> Option<DVec3>) -> u8 {
        let voxel = plot.floor();
        self.classify_voxel(plot, voxel.as_ivec3(), in_parent)
    }

    /// The dispatcher knows the material voxel even when its surface witness lies exactly
    /// on an integer edge, or a collision shape extends outside the nominal block cube.
    pub fn classify_voxel(
        &self,
        plot: DVec3,
        voxel: rapier3d::glamx::IVec3,
        in_parent: impl Fn(u8, DVec3) -> Option<DVec3>,
    ) -> u8 {
        let (label, piece) = self.voxel_piece(voxel, &in_parent);
        for e in &self.edges {
            if !self.splits_voxel(e, label, piece, voxel, &in_parent) {
                continue;
            }
            let Some(p) = in_parent(e.parent, plot) else {
                continue;
            };
            let target = e.cut(piece, p);
            if target != piece {
                return target;
            }
        }
        piece
    }

    /// Label of `voxel` and its piece before any split ([`Self::classify_voxel`]).
    pub fn voxel_piece(
        &self,
        voxel: rapier3d::glamx::IVec3,
        in_parent: &impl Fn(u8, DVec3) -> Option<DVec3>,
    ) -> (u8, u8) {
        let label = self.label(voxel.x, voxel.y, voxel.z);
        let centre = voxel.as_dvec3() + DVec3::splat(0.5);
        (label, self.crossed(label, centre, centre, in_parent))
    }

    /// Whether edge `e` splits `voxel` of `piece`. Only material on its label's side can be
    /// split: a U arm that went around the frame cannot be stolen by the opposite face.
    pub fn splits_voxel(
        &self,
        e: &IplPieceEdge,
        label: u8,
        piece: u8,
        voxel: rapier3d::glamx::IVec3,
        in_parent: &impl Fn(u8, DVec3) -> Option<DVec3>,
    ) -> bool {
        let centre = voxel.as_dvec3() + DVec3::splat(0.5);
        if (piece != e.parent && piece != e.child) || (piece == label && !e.owns_voxel(label, centre)) {
            return false;
        }
        let Some(c) = in_parent(e.parent, centre) else {
            return false;
        };
        let mut reach = 0.12;
        for axis in [DVec3::X, DVec3::Y, DVec3::Z] {
            if let Some(p) = in_parent(e.parent, centre + axis) {
                reach += (p - c).dot(e.normal).abs() * 0.5;
            }
        }
        e.straddles(piece, c, reach)
    }
}

/// Marker test for contacts neutralized by `SablePhysicsHooks::ipl_clip_contacts`
/// (large finite separation with zero friction -- never produced by the narrow phase itself,
/// whose prediction distance is a few centimetres).
pub const IPL_NEUTRAL_CONTACT_GAP: Real = 1.0e12;

#[inline]
pub fn ipl_contact_neutralized(c: &rapier3d::geometry::SolverContact) -> bool {
    c.dist >= IPL_NEUTRAL_CONTACT_GAP * 0.99 && c.friction == 0.0
}

fn ipl_read_doubles(env: &JNIEnv, data: &JDoubleArray) -> Option<Vec<f64>> {
    if data.is_null() {
        return Some(Vec::new());
    }
    let len = env.get_array_length(data).ok()? as usize;
    let mut values = vec![0.0f64; len];
    if len > 0 && env.get_double_array_region(data, 0, &mut values).is_err() {
        return None;
    }
    Some(values)
}

fn ipl_unpack_handle(packed: jlong) -> ColliderHandle {
    ColliderHandle::from_raw_parts((packed >> 32) as u32, (packed & 0xFFFF_FFFF) as u32)
}

fn ipl_parse_edges(values: &[f64]) -> Vec<IplPieceEdge> {
    let mut out = Vec::with_capacity(values.len() / IPL_EDGE_STRIDE);
    for c in values.chunks_exact(IPL_EDGE_STRIDE) {
        // A NaN frame would make every comparison false and silently keep the label.
        if c.iter().any(|v| !v.is_finite())
            || !(0.0..=255.0).contains(&c[0])
            || !(0.0..=255.0).contains(&c[1])
        {
            continue;
        }
        let normal = DVec3::new(c[5], c[6], c[7]);
        if normal.length_squared() < 1.0e-12 {
            continue;
        }
        out.push(IplPieceEdge {
            parent: c[0] as u8,
            child: c[1] as u8,
            origin: DVec3::new(c[2], c[3], c[4]),
            normal,
            axis_w: DVec3::new(c[8], c[9], c[10]),
            half_w: c[11],
            axis_h: DVec3::new(c[12], c[13], c[14]),
            half_h: c[15],
            zone: c[16],
            slack: c[17].max(0.0),
            plot_origin: DVec3::new(c[18], c[19], c[20]),
            plot_normal: DVec3::new(c[21], c[22], c[23]),
            plot_axis_w: DVec3::new(c[24], c[25], c[26]),
            plot_half_w: c[27],
            plot_axis_h: DVec3::new(c[28], c[29], c[30]),
            plot_half_h: c[31],
        });
    }
    out
}

/// Piece data is not part of Rapier's shape revision. Without this explicit
/// invalidation a sleeping manifold can retain its old source-ground contacts until
/// the session disappears. Never hold the scene-data lock while acquiring sim_data:
/// solver hooks acquire those locks in the opposite direction.
fn invalidate_piece_contacts(scene: &PhysicsScene, body_id: LevelColliderID) {
    let (handles, body) = {
        let data = scene
            .sable_data
            .read()
            .unwrap_or_else(std::sync::PoisonError::into_inner);
        let Some(info) = data.level_colliders.get(&body_id) else {
            return;
        };
        let mut handles = Vec::with_capacity(1 + info.image_colliders.len());
        handles.push(info.collider);
        handles.extend_from_slice(&info.image_colliders);
        // Contraptions on the body are classified by its pieces too.
        for mounted in info.mounted.iter().filter_map(|id| data.level_colliders.get(id)) {
            handles.push(mounted.collider);
            handles.extend_from_slice(&mounted.image_colliders);
        }
        (
            handles,
            data.rigid_bodies
                .get(&body_id)
                .copied()
                .or(info.static_mount),
        )
    };
    let mut sim = scene
        .sim_data
        .write()
        .unwrap_or_else(std::sync::PoisonError::into_inner);
    if let Some(body) = body.and_then(|h| sim.rigid_body_set.get_mut(h)) {
        body.wake_up(true);
    }
    for handle in handles {
        if let Some(collider) = sim.collider_set.get_mut(handle) {
            // set_position marks POSITION even for an unchanged transform: re-run the
            // narrow phase and the piece hook, without changing shape/mass properties.
            collider.set_position(*collider.position());
        }
    }
}

/// Replace the aperture edges of a body (N x [`IPL_EDGE_STRIDE`] doubles, see
/// [`IplPieceEdge`]). An empty array keeps the labels but disables the geometric split.
#[unsafe(no_mangle)]
pub extern "system" fn Java_ipl_sable_natives_IplRapierNatives_setPieceEdges<'local>(
    env: JNIEnv<'local>,
    _class: JClass<'local>,
    scene_handle: jlong,
    body_id: jint,
    data: JDoubleArray<'local>,
) {
    if scene_handle == 0 {
        return;
    }
    let Some(values) = ipl_read_doubles(&env, &data) else {
        return;
    };
    let edges = ipl_parse_edges(&values);
    let scene = unsafe { &*(scene_handle as *const PhysicsScene) };
    // Simulation before scene data, the order solver hooks take them in.
    let sim_data = scene
        .sim_data
        .read()
        .unwrap_or_else(std::sync::PoisonError::into_inner);
    let mut sable_data = scene
        .sable_data
        .write()
        .unwrap_or_else(std::sync::PoisonError::into_inner);
    let Some(info) = sable_data
        .level_colliders
        .get_mut(&(body_id as LevelColliderID))
    else {
        return;
    };
    let pieces = info.pieces.get_or_insert_with(Default::default);
    let changed = pieces.dirty_contacts || pieces.edges != edges;
    pieces.edges = edges;
    pieces.dirty_contacts = false;
    // Capture each mounted contraption's plot-space pose at sample publication time.
    let body_com = info.center_of_mass;
    let body_wrt = sim_data
        .collider_set
        .get(info.collider)
        .and_then(|c| c.position_wrt_parent())
        .copied()
        .unwrap_or(rapier3d::math::Pose::IDENTITY);
    let mounted = info.mounted.clone();
    for id in mounted {
        if let Some(contraption) = sable_data.level_colliders.get_mut(&id) {
            let live_plot_pose = contraption.current_plot_pose.or_else(|| {
                let bc = body_com?;
                let wrt = sim_data
                    .collider_set
                    .get(contraption.collider)
                    .and_then(|c| c.position_wrt_parent())?;
                let pos = body_wrt.inverse_transform_point(wrt.translation).as_dvec3() + bc;
                let rot = (body_wrt.rotation.conjugate() * wrt.rotation).normalize();
                Some((pos, rot))
            });
            if live_plot_pose.is_some() {
                contraption.current_plot_pose = live_plot_pose;
                contraption.label_plot_pose = live_plot_pose;
            }
        }
    }
    drop(sable_data);
    drop(sim_data);
    if changed {
        invalidate_piece_contacts(scene, body_id as LevelColliderID);
    }
}

/// Replace the labels of one 16³ plot section (4096 bytes, index `x | y << 4 | z << 8`);
/// `null` or an all-zero array drops the section (everything native).
#[unsafe(no_mangle)]
pub extern "system" fn Java_ipl_sable_natives_IplRapierNatives_setPieceSection<'local>(
    env: JNIEnv<'local>,
    _class: JClass<'local>,
    scene_handle: jlong,
    body_id: jint,
    sx: jint,
    sy: jint,
    sz: jint,
    labels: JByteArray<'local>,
) {
    if scene_handle == 0 {
        return;
    }
    let mut data: Option<Box<[u8]>> = None;
    if !labels.is_null() {
        let Ok(bytes) = env.convert_byte_array(&labels) else {
            return;
        };
        if bytes.len() != 4096 {
            return;
        }
        if bytes.iter().any(|b| *b != 0) {
            data = Some(bytes.into_boxed_slice());
        }
    }
    let scene = unsafe { &*(scene_handle as *const PhysicsScene) };
    let mut sable_data = scene
        .sable_data
        .write()
        .unwrap_or_else(std::sync::PoisonError::into_inner);
    let Some(info) = sable_data
        .level_colliders
        .get_mut(&(body_id as LevelColliderID))
    else {
        return;
    };
    let pieces = info.pieces.get_or_insert_with(Default::default);
    pieces.dirty_contacts = true;
    match data {
        Some(d) => {
            pieces.sections.insert((sx, sy, sz), d);
        }
        None => {
            pieces.sections.remove(&(sx, sy, sz));
        }
    }
}

/// Assign the piece of an image collider (`node` 1..255).
#[unsafe(no_mangle)]
pub extern "system" fn Java_ipl_sable_natives_IplRapierNatives_setImageNode<'local>(
    _env: JNIEnv<'local>,
    _class: JClass<'local>,
    scene_handle: jlong,
    body_id: jint,
    packed_handle: jlong,
    node: jint,
) {
    if scene_handle == 0 || packed_handle < 0 || !(1..=255).contains(&node) {
        return;
    }
    let scene = unsafe { &*(scene_handle as *const PhysicsScene) };
    let mut sable_data = scene
        .sable_data
        .write()
        .unwrap_or_else(std::sync::PoisonError::into_inner);
    let Some(info) = sable_data
        .level_colliders
        .get_mut(&(body_id as LevelColliderID))
    else {
        return;
    };
    let handle = ipl_unpack_handle(packed_handle);
    info.pieces
        .get_or_insert_with(Default::default)
        .image_nodes
        .insert(handle, node as u8);
    let mounted = info.mounted.clone();
    let mut targets = vec![handle];
    for cid in mounted {
        if let Some(contraption) = sable_data.level_colliders.get(&cid) {
            for (ch, bh) in &contraption.image_links {
                if *bh == handle {
                    targets.push(*ch);
                }
            }
        }
    }
    drop(sable_data);
    // Mirror the node on the shape so the dispatcher can cull foreign material early.
    let mut sim_data = scene
        .sim_data
        .write()
        .unwrap_or_else(std::sync::PoisonError::into_inner);
    for target in targets {
        if let Some(collider) = sim_data.collider_set.get_mut(target)
            && let Some(existing) = collider.shape().as_shape::<crate::collider::LevelCollider>().copied()
            && existing.piece != node as u8
        {
            collider.set_shape(rapier3d::prelude::SharedShape::new(crate::collider::LevelCollider {
                piece: node as u8,
                ..existing
            }));
        }
    }
}

/// Drop all piece data of a body (no straddle left): contacts are no longer clipped.
#[unsafe(no_mangle)]
pub extern "system" fn Java_ipl_sable_natives_IplRapierNatives_clearPieces<'local>(
    _env: JNIEnv<'local>,
    _class: JClass<'local>,
    scene_handle: jlong,
    body_id: jint,
) {
    if scene_handle == 0 {
        return;
    }
    let scene = unsafe { &*(scene_handle as *const PhysicsScene) };
    let mut sable_data = scene
        .sable_data
        .write()
        .unwrap_or_else(std::sync::PoisonError::into_inner);
    let (changed, mounted) = if let Some(info) = sable_data
        .level_colliders
        .get_mut(&(body_id as LevelColliderID))
    {
        (info.pieces.take().is_some(), info.mounted.clone())
    } else {
        (false, Vec::new())
    };
    let mut mounted_changed = false;
    for cid in mounted {
        if let Some(contraption) = sable_data.level_colliders.get_mut(&cid) {
            mounted_changed |=
                !contraption.contraption_labels.is_empty() || contraption.label_plot_pose.is_some();
            contraption.contraption_labels.clear();
            contraption.label_plot_pose = None;
        }
    }
    drop(sable_data);
    if changed || mounted_changed {
        invalidate_piece_contacts(scene, body_id as LevelColliderID);
    }
}

// ---------------------------------------------------------------------------
// Atlas M2 (spec v3 §2.2): image colliders — the body's geometry projected into
// a far chart through a translation-only portal isometry (Tier 1). Contacts on
// an image act on the parent body EXACTLY via the engine's mapped-COM lever
// arms; there is no clone body, no servo, no feedback.
// ---------------------------------------------------------------------------

/// Create an image collider for `body_id` in the CALLING view's chart, with the
/// portal isometry `P = (R, t)`: translation `(dx, dy, dz)` and rotation quat
/// `(qx, qy, qz, qw)` (identity for translation-only portals — Tier 1). The
/// prefix maps the body's pose into the far chart. Returns the packed collider
/// handle (index << 32 | generation), or -1 if the body is unknown.
#[unsafe(no_mangle)]
pub extern "system" fn Java_ipl_sable_natives_IplRapierNatives_createImageCollider<'local>(
    _env: JNIEnv<'local>,
    _class: JClass<'local>,
    scene_handle: jlong,
    body_id: jint,
    dx: jdouble,
    dy: jdouble,
    dz: jdouble,
    qx: jdouble,
    qy: jdouble,
    qz: jdouble,
    qw: jdouble,
) -> jlong {
    use rapier3d::prelude::*;

    if scene_handle == 0 || body_id < 0 {
        return -1;
    }
    let scene = unsafe { &*(scene_handle as *const PhysicsScene) };
    let mut sable_data = scene
        .sable_data
        .write()
        .unwrap_or_else(std::sync::PoisonError::into_inner);
    let mut sim_data = scene
        .sim_data
        .write()
        .unwrap_or_else(std::sync::PoisonError::into_inner);
    let sim_data = &mut *sim_data;

    let Some(body_handle) = sable_data
        .rigid_bodies
        .get(&(body_id as LevelColliderID))
        .copied()
    else {
        eprintln!("[ipl-natives] createImageCollider MISS: body {body_id} unknown");
        return -1;
    };
    let Some(info) = sable_data
        .level_colliders
        .get_mut(&(body_id as LevelColliderID))
    else {
        eprintln!("[ipl-natives] createImageCollider MISS: body {body_id} unknown");
        return -1;
    };

    // Mirror the native collider's shape (same id → same info lookups in the
    // hooks/dispatcher), but tagged with the CALLING chart so it pairs with the
    // far chart's terrain and bodies.
    let native = sim_data
        .collider_set
        .get(info.collider)
        .and_then(|c| c.shape().as_shape::<crate::collider::LevelCollider>())
        .copied();
    let Some(native_shape) = native else {
        eprintln!("[ipl-natives] createImageCollider: body {body_id} has no LevelCollider shape");
        return -1;
    };
    let image_shape = crate::collider::LevelCollider {
        chart: scene.chart,
        ..native_shape
    };

    let prefix = rapier3d::math::Pose {
        translation: Vec3::new(dx as Real, dy as Real, dz as Real),
        rotation: rapier3d::math::Rotation::from_xyzw(
            qx as Real, qy as Real, qz as Real, qw as Real,
        )
        .normalize(),
    };
    let collider = ColliderBuilder::new(SharedShape::new(image_shape))
        .friction(0.525)
        .active_events(ActiveEvents::CONTACT_FORCE_EVENTS)
        .active_hooks(ActiveHooks::MODIFY_SOLVER_CONTACTS)
        .density(0.0)
        .collision_groups(crate::groups::image_group(scene.chart))
        .position(rapier3d::math::Pose::IDENTITY)
        .build();

    let handle = sim_data.collider_set.insert_with_parent(
        collider,
        body_handle,
        &mut sim_data.rigid_body_set,
    );
    sim_data
        .collider_set
        .get_mut(handle)
        .unwrap()
        .set_portal_prefix(Some(prefix));
    let parent_pose = sim_data.rigid_body_set[body_handle].position().clone();
    sim_data
        .collider_set
        .get_mut(handle)
        .unwrap()
        .refresh_portal_prefixed_pose(&parent_pose);
    // `insert_with_parent` composes before the Atlas prefix is attached. Recompose now so
    // this image never enters broad phase at identity and leaves a one-step real/image twin.

    info.image_colliders.push(handle);
    let mounted = info.mounted.clone();
    for contraption in mounted {
        sync_contraption_images(sim_data, &mut sable_data, contraption);
    }

    let (idx, generation) = handle.into_raw_parts();
    ((idx as jlong) << 32) | (generation as jlong)
}

/// Remove an image collider previously created by `createImageCollider`.
#[unsafe(no_mangle)]
pub extern "system" fn Java_ipl_sable_natives_IplRapierNatives_removeImageCollider<'local>(
    _env: JNIEnv<'local>,
    _class: JClass<'local>,
    scene_handle: jlong,
    body_id: jint,
    packed_handle: jlong,
) {
    if scene_handle == 0 || packed_handle < 0 {
        return;
    }
    let scene = unsafe { &*(scene_handle as *const PhysicsScene) };
    let mut sable_data = scene
        .sable_data
        .write()
        .unwrap_or_else(std::sync::PoisonError::into_inner);
    let mut sim_data = scene
        .sim_data
        .write()
        .unwrap_or_else(std::sync::PoisonError::into_inner);
    let sim_data = &mut *sim_data;

    let handle = ipl_unpack_handle(packed_handle);

    let mut mounted = Vec::new();
    if let Some(info) = sable_data
        .level_colliders
        .get_mut(&(body_id as LevelColliderID))
    {
        info.image_colliders.retain(|h| *h != handle);
        if let Some(pieces) = info.pieces.as_mut() {
            pieces.image_nodes.remove(&handle);
        }
        mounted = info.mounted.clone();
    }
    for contraption in mounted {
        sync_contraption_images(sim_data, &mut sable_data, contraption);
    }

    sim_data.collider_set.remove(
        handle,
        &mut sim_data.island_manager,
        &mut sim_data.rigid_body_set,
        true,
    );
}

/// Atlas M5 (spec v3 §2.8): update an image collider's portal prefix — moving
/// portals re-derive P = (R, t) per tick (animated portals, portals anchored to
/// physics structures). The engine recomposes the collider pose and re-runs
/// broad/narrow phase from the PARENT change flag.
#[unsafe(no_mangle)]
pub extern "system" fn Java_ipl_sable_natives_IplRapierNatives_setImagePrefix<'local>(
    _env: JNIEnv<'local>,
    _class: JClass<'local>,
    scene_handle: jlong,
    packed_handle: jlong,
    dx: jdouble,
    dy: jdouble,
    dz: jdouble,
    qx: jdouble,
    qy: jdouble,
    qz: jdouble,
    qw: jdouble,
) {
    if scene_handle == 0 || packed_handle < 0 {
        return;
    }
    let scene = unsafe { &*(scene_handle as *const PhysicsScene) };
    let handle = ipl_unpack_handle(packed_handle);
    // Images of contraptions mounted on the body follow its image.
    let linked: Vec<ColliderHandle> = {
        let sable_data = scene
            .sable_data
            .read()
            .unwrap_or_else(std::sync::PoisonError::into_inner);
        sable_data
            .level_colliders
            .values()
            .flat_map(|info| info.image_links.iter().filter(|(_, b)| **b == handle).map(|(h, _)| *h))
            .collect()
    };
    let prefix = rapier3d::math::Pose {
        translation: Vec3::new(dx as Real, dy as Real, dz as Real),
        rotation: rapier3d::math::Rotation::from_xyzw(
            qx as Real, qy as Real, qz as Real, qw as Real,
        )
        .normalize(),
    };
    let mut sim_data = scene
        .sim_data
        .write()
        .unwrap_or_else(std::sync::PoisonError::into_inner);
    for target in std::iter::once(handle).chain(linked) {
        // An image already retired (a moving-portal refresh racing session end) is skipped.
        if let Some(collider) = sim_data.collider_set.get_mut(target) {
            collider.set_portal_prefix(Some(prefix));
        }
    }
}

/// Labels of the blocks of kinematic contraption `id` that are not in the native piece:
/// `blocks` holds contraption-local block positions as `x, y, z` triples, `labels` their pieces.
/// Empty arrays make the whole contraption native.
#[unsafe(no_mangle)]
pub extern "system" fn Java_ipl_sable_natives_IplRapierNatives_setContraptionLabels<'local>(
    env: JNIEnv<'local>,
    _class: JClass<'local>,
    scene_handle: jlong,
    id: jint,
    blocks: JIntArray<'local>,
    labels: JByteArray<'local>,
) {
    if scene_handle == 0 || blocks.is_null() || labels.is_null() {
        return;
    }
    let Ok(pieces) = env.convert_byte_array(&labels) else {
        return;
    };
    let mut positions = vec![0 as jint; pieces.len() * 3];
    if env.get_int_array_region(&blocks, 0, &mut positions).is_err() {
        return;
    }
    let mut map = HashMap::with_capacity(pieces.len());
    for (i, piece) in pieces.iter().enumerate() {
        if *piece != 0 {
            map.insert((positions[i * 3], positions[i * 3 + 1], positions[i * 3 + 2]), *piece);
        }
    }
    let scene = unsafe { &*(scene_handle as *const PhysicsScene) };
    let mut sable_data = scene
        .sable_data
        .write()
        .unwrap_or_else(std::sync::PoisonError::into_inner);
    let Some(info) = sable_data.level_colliders.get_mut(&(id as LevelColliderID)) else {
        return;
    };
    if let Some(plot_pose) = info.current_plot_pose {
        info.label_plot_pose = Some(plot_pose);
    }
    if info.contraption_labels == map {
        return;
    }
    info.contraption_labels = map;
    // Labels are not part of Rapier's shape revision: kept manifolds must be rebuilt.
    let Some(mount) = info.mount else {
        return;
    };
    if let Some(pieces) = sable_data.level_colliders.get_mut(&mount).and_then(|b| b.pieces.as_mut()) {
        pieces.dirty_contacts = true;
        return;
    }
    drop(sable_data);
    invalidate_piece_contacts(scene, mount);
}

/// Makes the images of contraption `id` mirror the images of its body: one per body image, in
/// the same chart and with the same portal prefix, at the contraption's place on the body.
pub fn sync_contraption_images(
    sim: &mut crate::scene::SimulationSceneData,
    sable: &mut crate::scene::SableSceneData,
    id: LevelColliderID,
) {
    use crate::collider::LevelCollider;
    use rapier3d::prelude::*;

    let Some(body_id) = sable.level_colliders.get(&id).and_then(|i| i.mount) else {
        return;
    };
    let body_images: Vec<ColliderHandle> = sable
        .level_colliders
        .get(&body_id)
        .map(|b| b.image_colliders.clone())
        .unwrap_or_default();
    let Some(info) = sable.level_colliders.get_mut(&id) else {
        return;
    };
    let stale: Vec<ColliderHandle> = info
        .image_links
        .iter()
        .filter(|(_, b)| !body_images.contains(b))
        .map(|(h, _)| *h)
        .collect();
    for h in stale {
        info.image_links.remove(&h);
        info.image_colliders.retain(|x| *x != h);
        sim.collider_set
            .remove(h, &mut sim.island_manager, &mut sim.rigid_body_set, true);
    }

    let Some(native) = sim.collider_set.get(info.collider) else {
        return;
    };
    let (Some(shape), Some(parent), Some(rel)) = (
        native.shape().as_shape::<LevelCollider>().copied(),
        native.parent(),
        native.position_wrt_parent().copied(),
    ) else {
        return;
    };
    let friction = native.friction();
    let parent_pose = *sim.rigid_body_set[parent].position();
    for body_image in body_images {
        let Some(mirror) = sim.collider_set.get(body_image) else {
            continue;
        };
        let Some((chart, piece)) = mirror
            .shape()
            .as_shape::<LevelCollider>()
            .map(|s| (s.chart, s.piece))
        else {
            continue;
        };
        let prefix = mirror.portal_prefix().copied();
        let groups = mirror.collision_groups();
        if let Some(existing_handle) = info
            .image_links
            .iter()
            .find_map(|(ch, bh)| (*bh == body_image).then_some(*ch))
        {
            if let Some(image) = sim.collider_set.get_mut(existing_handle) {
                image.set_shape(SharedShape::new(LevelCollider { chart, piece, ..shape }));
                image.set_collision_groups(groups);
                image.set_position_wrt_parent(rel);
                image.set_portal_prefix(prefix);
                image.refresh_portal_prefixed_pose(&parent_pose);
            }
            continue;
        }
        let collider = ColliderBuilder::new(SharedShape::new(LevelCollider { chart, piece, ..shape }))
            .friction(friction)
            .active_events(ActiveEvents::CONTACT_FORCE_EVENTS)
            .active_hooks(ActiveHooks::MODIFY_SOLVER_CONTACTS)
            .density(0.0)
            .collision_groups(groups)
            .position(rel)
            .build();
        let handle = sim
            .collider_set
            .insert_with_parent(collider, parent, &mut sim.rigid_body_set);
        if let Some(image) = sim.collider_set.get_mut(handle) {
            image.set_portal_prefix(prefix);
            image.refresh_portal_prefixed_pose(&parent_pose);
        }
        info.image_colliders.push(handle);
        info.image_links.insert(handle, body_image);
    }
}

#[cfg(test)]
mod piece_routing_tests {
    use super::*;

    fn edge(parent: u8, child: u8, x: f64) -> IplPieceEdge {
        IplPieceEdge {
            parent,
            child,
            origin: DVec3::new(x, 0.0, 0.0),
            normal: DVec3::X,
            axis_w: DVec3::Y,
            half_w: 5.0,
            axis_h: DVec3::Z,
            half_h: 5.0,
            zone: 3.0,
            slack: 0.0,
            plot_origin: DVec3::new(x, 0.0, 0.0),
            plot_normal: DVec3::X,
            plot_axis_w: DVec3::Y,
            plot_half_w: 5.0,
            plot_axis_h: DVec3::Z,
            plot_half_h: 5.0,
        }
    }

    fn exact(parent: u8, child: u8, x: f64) -> IplPieceEdge {
        IplPieceEdge {
            slack: 0.0,
            ..edge(parent, child, x)
        }
    }

    #[test]
    fn dispatcher_cull_keeps_every_voxel_classification_can_reach() {
        use rapier3d::glamx::IVec3;
        let mut pieces = IplPieces::default();
        pieces.edges = vec![edge(0, 1, 0.0)];
        let mut labels = vec![0u8; 4096].into_boxed_slice();
        labels[3] = 1; // voxel (3,0,0) already labelled as the image's piece
        pieces.sections.insert((0, 0, 0), labels);
        // Own label always passes; near the aperture either piece may own it.
        assert!(pieces.voxel_may_be(1, IVec3::new(3, 0, 0)));
        assert!(pieces.voxel_may_be(1, IVec3::new(-2, 0, 0)));
        assert!(pieces.voxel_may_be(0, IVec3::new(3, 0, 0)));
        // Native material buried far from the rectangle can never be the image's: no manifold.
        assert!(!pieces.voxel_may_be(1, IVec3::new(-40, 0, 0)));
        assert!(!pieces.voxel_may_be(1, IVec3::new(0, 30, 0)));
        // ...and whatever could cross the plane this step is a superset of `classify_voxel`.
        for x in -12..12 {
            let voxel = IVec3::new(x, 0, 0);
            let centre = voxel.as_dvec3() + DVec3::splat(0.5);
            for shift in [-3.0, -1.0, 1.0, 3.0] {
                let piece = pieces.classify_voxel(centre, voxel, |_, q| Some(q + DVec3::new(shift, 0.0, 0.0)));
                assert!(pieces.voxel_may_be(piece, voxel), "x={x} shift={shift} piece={piece}");
            }
        }
    }

    #[test]
    fn edge_does_not_cut_material_that_went_around_it() {
        // Native voxel [0,1)^3 behind the plane x = 1 of edge 0 -> 1 (came around the frame):
        // it stays native. In front of the plane x = 0 it is that edge's material and is cut.
        let mut pieces = IplPieces::default();
        pieces.edges = vec![exact(0, 1, 1.0)];
        let p = DVec3::new(0.9, 0.5, 0.5);
        assert_eq!(pieces.classify(p, |_, q| Some(q)), 0);
        pieces.edges = vec![exact(0, 1, 0.2)];
        let behind = DVec3::new(0.1, 0.5, 0.5);
        assert_eq!(pieces.classify(behind, |_, q| Some(q)), 1);
        // Two faces of one doorway (opposite normals): a native voxel in front of face A is
        // never handed to face B.
        let mut b = exact(0, 2, 0.2);
        b.normal = -DVec3::X;
        b.plot_normal = -DVec3::X;
        pieces.edges = vec![b, exact(0, 1, 0.2)];
        let front = DVec3::new(0.9, 0.5, 0.5);
        assert_eq!(pieces.classify(front, |_, q| Some(q)), 0);
    }
    #[test]
    fn observed_crossings_have_no_velocity_cutoff_or_prediction_slab() {
        for speed in [1.0, 32.0, 33.0, 64.0, 1_000.0, 1_000_000.0] {
            let mut pieces = IplPieces::default();
            pieces.edges = vec![exact(0, 1, 0.0)];
            let p = DVec3::splat(0.5);
            assert_eq!(pieces.classify(p, |_, q| Some(q - DVec3::X * speed)), 1);
            let miss = DVec3::new(0.5, 7.5, 0.5);
            assert_eq!(pieces.classify(miss, |_, q| Some(q - DVec3::X * speed)), 0);
        }
    }

    #[test]
    fn transferred_material_does_not_regain_source_terrain_outside_aperture() {
        let mut pieces = IplPieces::default();
        pieces
            .sections
            .insert((0, 0, 0), vec![1; 4096].into_boxed_slice());
        pieces.edges = vec![exact(0, 1, 0.0)];
        let p = DVec3::new(0.5, 12.5, 0.5);
        assert_eq!(pieces.classify(p, |_, q| Some(q)), 1);
        pieces.edges.clear();
        assert_eq!(pieces.classify(p, |_, q| Some(q)), 1);
    }

    #[test]
    fn nested_edges_are_applied_in_time_order_not_node_order() {
        let mut pieces = IplPieces::default();
        pieces.edges = vec![exact(1, 2, -2.0), exact(0, 1, 0.0)];
        assert_eq!(
            pieces.classify(DVec3::splat(0.5), |_, q| Some(q - DVec3::X * 4.0)),
            2
        );
    }

    #[test]
    fn reverse_crossing_returns_material_immediately() {
        let mut pieces = IplPieces::default();
        pieces
            .sections
            .insert((0, 0, 0), vec![1; 4096].into_boxed_slice());
        pieces.edges = vec![exact(0, 1, 1.0)];
        assert_eq!(
            pieces.classify(DVec3::splat(0.5), |_, q| Some(q + DVec3::X)),
            0
        );
    }
    #[test]
    fn surface_on_integer_edge_uses_dispatcher_material_voxel() {
        let mut pieces = IplPieces::default();
        let mut labels = vec![0; 4096].into_boxed_slice();
        labels[0] = 1;
        pieces.sections.insert((0, 0, 0), labels);
        let surface = DVec3::new(1.0, 0.0, 0.5);
        assert_eq!(pieces.classify(surface, |_, p| Some(p)), 0);
        assert_eq!(
            pieces.classify_voxel(surface, rapier3d::glamx::IVec3::ZERO, |_, p| Some(p)),
            1
        );
    }

    #[test]
    fn crossed_block_unpassed_back_corner_stays_parent_even_outside_lateral_aperture() {
        let mut pieces = IplPieces::default();
        let mut e = exact(0, 1, 0.0);
        e.half_w = 1.0;
        e.plot_half_w = 1.0;
        pieces.edges = vec![e];
        // Mounted block crossed through aperture (old x=0.2, centre x=-0.2, y=0.85 <= 1.0),
        // while its rotated back corner sits at x=+0.2, y=1.15 (> half_w).
        let old = DVec3::new(0.2, 0.85, 0.0);
        let centre = DVec3::new(-0.2, 0.85, 0.0);
        let back_corner = DVec3::new(0.2, 1.15, 0.0);
        assert_eq!(
            pieces.classify_mounted(0, Some(old), centre, back_corner, |_, p| Some(p)),
            0
        );
        // Conversely, a parent block whose centre has NOT crossed (x=+0.2) hitting the frame
        // beside the aperture (x=-0.1, y=1.15 > half_w) stays in parent (0) so frames remain solid.
        let frame_corner = DVec3::new(-0.1, 1.15, 0.0);
        assert_eq!(
            pieces.classify_mounted(0, Some(old), old, frame_corner, |_, p| Some(p)),
            0
        );
    }

    #[test]
    fn mounted_broad_phase_is_invariant_to_parent_com_shift_and_keeps_high_rpm_sweeps() {
        use rapier3d::glamx::{IVec3, Quat};
        let mut pieces = IplPieces::default();
        pieces.edges = vec![exact(0, 1, 0.0)];

        let dummy = ColliderHandle::from_raw_parts(0, 0);
        let mut info = crate::ActiveLevelColliderInfo::new(dummy, 0);
        info.center_of_mass = Some(DVec3::splat(0.5));

        // Long blade block (20, 0, 0) sweeps from x = +15 to x = -15 across aperture x = 0:
        // neither endpoint is within BAND (8.0) of x = 0, yet the segment crosses the aperture.
        info.label_plot_pose = Some((DVec3::new(-4.5, 0.5, 0.5), Quat::IDENTITY));
        info.current_plot_pose = Some((DVec3::new(-34.5, 0.5, 0.5), Quat::IDENTITY));
        let tip = IVec3::new(20, 0, 0);
        assert!(pieces.mounted_may_be(&info, Some(DVec3::new(100.0, 0.0, 0.0)), 1, tip));
        assert!(pieces.mounted_may_be(&info, Some(DVec3::new(-500.0, 80.0, 20.0)), 1, tip));

        // Far lateral block (20, 30, 0) misses the aperture rectangle (half_w = 5, BAND = 8 -> 13).
        let lateral_miss = IVec3::new(20, 30, 0);
        assert!(!pieces.mounted_may_be(&info, Some(DVec3::ZERO), 1, lateral_miss));

        // Already-transferred block (label = 1) far behind the exit portal always passes for piece 1.
        info.contraption_labels.insert((0, 0, 0), 1);
        info.label_plot_pose = Some((DVec3::new(-50.0, 0.5, 0.5), Quat::IDENTITY));
        info.current_plot_pose = info.label_plot_pose;
        assert!(pieces.mounted_may_be(&info, Some(DVec3::new(999.0, 0.0, 0.0)), 1, IVec3::ZERO));
        assert!(!pieces.mounted_may_be(&info, Some(DVec3::new(999.0, 0.0, 0.0)), 0, IVec3::ZERO));
    }
}
