# Session State

## Save State 000 — Project initialization

_Date: 2026-12-19_

### User decisions
- Renderer strategy: hybrid.
- Main priority: performance.
- Compatibility goal: vanilla and Sodium.

### Work completed
- Repository created: `Katsuraz/ReShade-Fabric`.
- Added project overview, goals, roadmap, project state, and agent instructions.
- Established performance-first design principles and phased milestones.

### Current status
- Planning/documentation checkpoint.
- No source code or build system yet.
- No mod jar exists.
- No runtime tests have been performed.

### Important constraints
- Target is the user's Minecraft Java Fabric 26.3 instance, but exact Fabric Loader/API, mappings, Java, and Sodium versions must be checked before scaffolding.
- Radeon R5 reports Vulkan 1.2.170, but the mod should not assume Vulkan is available or required. Start from Fabric's supported rendering APIs.
- Sodium compatibility must use version-appropriate extension points; do not assume vanilla mixins work with Sodium.

### Next session instructions
1. Read `AGENTS.md`, `PROJECT_STATE.md`, and `ROADMAP.md`.
2. Verify repository state and inspect target dependency versions.
3. Scaffold a minimal buildable Fabric client mod.
4. Add a CI workflow.
5. Update this file after each meaningful milestone.

### Save-state rule
After each milestone, update:
- `PROJECT_STATE.md` with current implementation and known limitations.
- `SESSION_STATE.md` with completed work, tests, and exact next steps.
- `ROADMAP.md` by checking only items that are actually completed.
