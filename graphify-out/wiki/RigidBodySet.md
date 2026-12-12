# RigidBodySet

> God node · 180 connections · `natives/engine/rapier/src/dynamics/rigid_body_set.rs`

**Community:** [Ядро геометрии и узкой фазы Rapier (ColliderSet, NarrowPhase)](Ядро_геометрии_и_узкой_фазы_Rapier_ColliderSet,_NarrowPhase.md)

## Connections by Relation

### contains
- rigid_body_set.rs `EXTRACTED`

### implements
- Index `INFERRED`
- IndexMut `EXTRACTED`

### imports_from
- narrow_phase.rs `EXTRACTED`
- multibody.rs `EXTRACTED`
- rapier3d-urdf/src/lib.rs `INFERRED`
- scene.rs `INFERRED`
- geometry/collider.rs `EXTRACTED`
- physics_pipeline.rs `EXTRACTED`
- generic_joint_constraint_builder.rs `EXTRACTED`
- joint_constraint_builder.rs `EXTRACTED`
- parallel_solver_constraints.rs `EXTRACTED`
- query_pipeline.rs `EXTRACTED`
- contact_with_coulomb_friction.rs `EXTRACTED`
- contact_with_twist_friction.rs `EXTRACTED`
- debug_render_pipeline.rs `EXTRACTED`
- ccd_solver.rs `EXTRACTED`
- contact_constraints_set.rs `EXTRACTED`
- contact_pair.rs `EXTRACTED`
- ray_cast_vehicle_controller.rs `EXTRACTED`
- joint_constraints_set.rs `EXTRACTED`
- multibody_ik.rs `EXTRACTED`
- generic_contact_constraint.rs `EXTRACTED`
- *…and 21 more `imports_from` connection(s) not listed (lowest-degree first to go)*

### method
- .remove() `EXTRACTED`
- .get_mut() `EXTRACTED`
- .propagate_modified_body_positions_to_colliders() `EXTRACTED`
- .index() `EXTRACTED`
- .contains() `EXTRACTED`
- .get() `EXTRACTED`
- .get_pair_mut() `EXTRACTED`
- .get_mut_internal() `EXTRACTED`
- .get_mut_internal_with_modification_tracking() `EXTRACTED`
- .iter() `EXTRACTED`
- .iter_mut() `EXTRACTED`
- .insert() `EXTRACTED`
- .get_unknown_gen() `EXTRACTED`
- .get_unknown_gen_mut() `EXTRACTED`
- .index_mut_internal() `EXTRACTED`
- .index_mut() `EXTRACTED`
- .take_modified() `EXTRACTED`
- .with_capacity() `EXTRACTED`
- .len() `EXTRACTED`
- .is_empty() `EXTRACTED`
- *…and 1 more `method` connection(s) not listed (lowest-degree first to go)*

### references
- RigidBodyHandle `EXTRACTED`
- .step() `EXTRACTED`
- QueryPipeline `EXTRACTED`
- SimulationSceneData `INFERRED`
- RigidBody `EXTRACTED`
- ContactModificationContext `EXTRACTED`
- Arena `EXTRACTED`
- QueryPipelineMut `EXTRACTED`
- .update_inertias() `EXTRACTED`
- .init() `EXTRACTED`
- .step() `EXTRACTED`
- .predict_impacts_at_next_positions() `EXTRACTED`
- .init_and_solve() `EXTRACTED`
- .detect_collisions() `EXTRACTED`
- PairFilterContext `EXTRACTED`
- .init() `EXTRACTED`
- .compute_contacts() `EXTRACTED`
- .build_islands_and_solve_velocity_constraints() `EXTRACTED`
- .extract_sleeping_island() `EXTRACTED`
- .solve() `EXTRACTED`
- *…and 95 more `references` connection(s) not listed (lowest-degree first to go)*

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*