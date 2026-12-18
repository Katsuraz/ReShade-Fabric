# Agent Instructions

You are contributing to ReShade-Fabric, a performance-first Fabric rendering enhancement mod.

## Read first
Before changing code, read:
1. `README.md`
2. `GOALS.md`
3. `PROJECT_STATE.md`
4. `SESSION_STATE.md`
5. `ROADMAP.md`

## Core decisions
- Hybrid renderer; do not replace Minecraft's renderer wholesale.
- Performance is the primary constraint.
- Vanilla and Sodium are compatibility goals.
- Target the exact game/dependency versions recorded in project state.
- The repository name is a working title and the project is not affiliated with ReShade.

## Engineering rules
- Verify APIs against the exact Minecraft, Fabric, mappings, and Sodium versions. Do not invent class names, method signatures, mixin targets, or rendering hooks.
- Prefer documented Fabric APIs and supported Sodium extension points.
- Keep renderer-specific integrations isolated.
- Use graceful feature detection and fallback behavior.
- Do not require Vulkan unless the project explicitly changes direction after a compatibility review.
- Avoid allocations, blocking I/O, synchronization stalls, and world scans in render hot paths.
- Cache invariant calculations and invalidate caches deliberately.
- Every expensive feature needs a toggle and a measured cost.
- Do not claim performance improvements without reproducible measurements.
- Keep dependencies minimal and explain why each is needed.
- Preserve existing user changes; inspect before overwriting files.

## Testing requirements
- Run the Gradle build after meaningful code changes.
- Test vanilla and Sodium profiles separately when available.
- Test startup, world join, dimension change, resource reload, and effect toggles.
- Record exact versions, hardware, scene, settings, and measurements.
- Report failures honestly; never mark a roadmap item complete merely because code was written.

## Save-state requirements
At every meaningful milestone:
- Update `PROJECT_STATE.md`.
- Update `SESSION_STATE.md` with a dated checkpoint, tests, and next actions.
- Update `ROADMAP.md` only for verified completion.
- Include relevant commit hashes or build artifacts when available.

## Communication
Keep progress reports concise. Distinguish implemented, built, tested, and released. Never describe a planned feature as implemented.
