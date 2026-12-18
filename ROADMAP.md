# Roadmap

## Phase 0 — Project foundation
- [x] Create repository.
- [x] Define project direction and goals.
- [x] Add persistent project/session save states.
- [ ] Verify exact Minecraft 26.3, Fabric Loader/API, Java, mappings, and build tool versions.
- [ ] Create minimal buildable Fabric mod.
- [ ] Add CI build workflow and basic launch instructions.

**Exit condition:** A clean, reproducible, minimal mod build launches in the target instance.

## Phase 1 — Renderer discovery and compatibility
- [ ] Inspect Fabric rendering APIs for the exact target version.
- [ ] Identify supported extension points for vanilla.
- [ ] Identify supported Sodium integration points for the exact Sodium version.
- [ ] Add renderer detection and capability reporting.
- [ ] Add safe fallback behavior.

**Exit condition:** The empty mod launches on vanilla and Sodium test profiles without changing rendering.

## Phase 2 — Performance instrumentation
- [ ] Add lightweight per-feature timing/debug counters where practical.
- [ ] Establish repeatable test scenes and settings.
- [ ] Record baseline CPU/GPU frame times and memory.
- [ ] Document test hardware and versions.

**Exit condition:** Baseline and mod overhead can be compared reliably.

## Phase 3 — First visual feature: atmosphere
- [ ] Prototype distance fog / atmospheric haze.
- [ ] Add configuration and a toggle.
- [ ] Test day/night, weather, caves, water, and dimension transitions.
- [ ] Measure GPU and CPU cost.

**Exit condition:** Atmosphere is visually stable, configurable, and has documented performance impact.

## Phase 4 — Contact shading prototype
- [ ] Compare low-cost implementation options.
- [ ] Select an approach compatible with the hybrid architecture.
- [ ] Implement a small prototype behind a toggle.
- [ ] Measure cost and visual artifacts.

**Exit condition:** A measurable visual gain justifies its performance cost.

## Phase 5 — Materials and color
- [ ] Prototype inexpensive material polish.
- [ ] Prototype optional color grading.
- [ ] Ensure effects can be independently disabled.
- [ ] Test resource reload and mod interactions.

## Phase 6 — Optimization and compatibility hardening
- [ ] Profile hot paths and remove avoidable allocations.
- [ ] Test Sodium updates and supported combinations.
- [ ] Test with common optimization mods.
- [ ] Document known conflicts and unsupported configurations.

## Phase 7 — Beta
- [ ] Publish a test build.
- [ ] Collect logs and reproducible reports.
- [ ] Fix crashes, visual artifacts, and performance regressions.
- [ ] Publish supported-version matrix.

## Later / experimental
- Simplified water effects.
- Selective shadow approximations.
- Optional screen-space effects.
- Iris / shaderpack coexistence investigation.

These remain experiments until performance and compatibility are demonstrated.
