# Project Goals

## North star

Make Minecraft scenes look more polished while keeping CPU and GPU costs low enough to remain practical on low-end hardware.

## Non-goals

- Replacing Minecraft's entire renderer.
- Requiring a high-end GPU.
- Shipping a large collection of expensive shader effects.
- Promising compatibility with every renderer or mod before it is tested.
- Chasing visual effects that cause unstable frame pacing.

## Functional goals

### G1 — Safe hybrid integration
- Detect the active rendering environment.
- Keep a vanilla-compatible path.
- Detect Sodium and use supported integration points.
- Avoid hard crashes when an optional integration is absent or changes.

**Acceptance:** The game launches with the mod on the supported vanilla setup; Sodium setup is tested separately; unsupported setups produce a useful diagnostic and safe fallback.

### G2 — Performance-first architecture
- No avoidable allocations in hot render loops.
- Cache expensive or invariant calculations.
- Avoid blocking the render thread.
- Make effects independently toggleable.

**Acceptance:** Profiling shows no recurring allocation spikes attributable to the mod in normal scenes; each feature has an isolated benchmark.

### G3 — Atmosphere
- Add configurable distance fog / atmospheric haze.
- Preserve readable terrain and avoid abrupt transitions.

**Acceptance:** Effect can be toggled and tuned; no visible severe banding or abrupt fog boundary; performance cost is measured.

### G4 — Contact shading
- Prototype a low-cost approximation for block/object contact depth.
- Prefer a bounded, low-resolution or otherwise inexpensive approach if a screen-space method is used.

**Acceptance:** Visible improvement in representative scenes with a measured, documented GPU cost and a disable switch.

### G5 — Material polish
- Explore inexpensive block-surface enhancements that do not require replacing all vanilla assets.

**Acceptance:** Limited prototype demonstrates the effect and documents compatibility/performance impact.

### G6 — Diagnostics
- Provide a concise report of game version, renderer path, GPU, enabled effects, and detected capabilities where APIs permit.

**Acceptance:** Diagnostics help distinguish unsupported hardware/API features from mod bugs.

## Performance goals

Performance targets are provisional until a repeatable baseline exists.

- No material CPU frame-time regression when all effects are disabled.
- Disabled effects should have near-zero per-frame overhead.
- Every effect must include before/after measurements.
- Test average FPS, 1% lows, frame-time consistency, CPU utilization, GPU utilization, and memory use.
- Low-end testing must include the AMD A6-7480 / Radeon R5 class of hardware when available.

Do not claim a target FPS until it has been measured on a documented test scene and configuration.

## Compatibility goals

- Fabric Loader and API versions must be pinned per release.
- Vanilla rendering is the baseline.
- Sodium support is required as a project goal, not assumed until tested.
- Iris / shaderpack coexistence is a later investigation, not an initial promise.
- Conflicts should fail gracefully and provide actionable logs.

## Release readiness

A release candidate requires:
- Reproducible build.
- Clean launch on each declared supported renderer.
- World join, dimension change, and resource reload tests.
- Feature toggles tested individually and together.
- Performance comparison against the same baseline scene.
- Known limitations documented.
