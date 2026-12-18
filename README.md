# ReShade-Fabric

A performance-first Fabric rendering enhancement project inspired by the optimization philosophy of older AAA games: make scenes look richer through carefully chosen, low-cost rendering techniques.

> **Status:** Planning / architecture stage. No rendering features are implemented yet.
>
> This project is not affiliated with the ReShade post-processing project or its maintainers. The repository name is a working title.

## Project direction

- **Renderer strategy:** Hybrid. Extend Minecraft's existing rendering path instead of replacing it wholesale.
- **Priority:** Performance first, with visual improvements earned through profiling.
- **Compatibility:** Aim for vanilla rendering and Sodium support, with graceful feature detection and clear fallbacks.
- **Initial target:** The user's Fabric Minecraft 26.3 environment. Confirm exact game, Fabric Loader, mappings, Java, and Sodium versions before implementation.

## Design principles

1. Never trade major frame-time regressions for subtle visual gains.
2. Keep CPU work low: avoid per-frame allocations, repeated world scans, and expensive synchronization.
3. Keep GPU work bounded: minimize passes, texture samples, overdraw, and render-target bandwidth.
4. Prefer cheap approximations, cached data, and precomputed information where they are visually convincing.
5. Make every effect independently configurable and safe to disable.
6. Preserve vanilla behavior when the mod is absent, disabled, unsupported, or incompatible.
7. Measure before and after. Report frame time as well as average FPS.

## Planned systems

- Rendering integration and capability detection
- Lightweight atmosphere and distance fog
- Low-cost contact shading / ambient occlusion experiments
- Efficient material and surface enhancements
- Optional color grading
- Performance diagnostics and per-feature toggles

## Compatibility policy

Vanilla rendering is the baseline. Sodium is a first-class compatibility target, but internal renderer hooks must be selected only after inspecting the exact target versions and available APIs. Do not assume vanilla mixins will work unchanged under Sodium. Unsupported combinations should disable only the affected feature where possible and explain why.

## Development status

See [GOALS.md](GOALS.md), [ROADMAP.md](ROADMAP.md), [PROJECT_STATE.md](PROJECT_STATE.md), and [SESSION_STATE.md](SESSION_STATE.md).

## Build status

No build system or mod entrypoint has been committed yet. The first implementation milestone is to create a minimal, buildable Fabric project for the verified target versions before adding rendering hooks.
