# Project State

_Last updated: 2026-12-19_

## Identity
- Repository: `Katsuraz/ReShade-Fabric`
- Working title: ReShade-Fabric
- Project type: Fabric client-side rendering enhancement mod
- Inspiration: performance-oriented rendering techniques used by optimized AAA games
- Not affiliated with the ReShade post-processing project.

## Confirmed decisions
- Hybrid renderer: extend the existing renderer rather than replace it.
- Performance priority: visual effects must justify their CPU/GPU cost.
- Compatibility target: vanilla and Sodium, with separate validation for each.
- Initial game target: user's Minecraft Java Fabric 26.3 environment; exact dependency versions still need verification.

## Hardware test target
- CPU: AMD A6-7480
- GPU: AMD Radeon R5 integrated graphics, device ID 0x9874
- Vulkan: driver reports Vulkan 1.2.170
- RAM: user reports 7.8 GB system memory
- OS: Windows 10

Hardware details are a test target, not a claim that all features will run on it. Vulkan availability does not mean the mod should require Vulkan; Fabric's normal rendering path remains the starting point.

## Current implementation status
- Repository documentation exists.
- No Java source, Gradle build, mixins, rendering hooks, or packaged mod exists yet.
- No compatibility or performance tests have been run.

## Architecture guardrails
- Start with supported Fabric APIs and documented renderer extension points.
- Avoid invasive mixins until necessary and version-verified.
- Keep vanilla and Sodium paths isolated where their APIs differ.
- Feature flags must allow problematic effects to be disabled independently.
- Avoid per-frame world scans, blocking work, and unnecessary allocations.
- Do not add a Vulkan backend as an initial requirement.

## Immediate next steps
1. Inspect the repository and confirm it is initialized correctly.
2. Confirm exact target Minecraft/Fabric/Sodium versions and Java toolchain.
3. Scaffold the smallest buildable Fabric client mod.
4. Add CI to compile the project.
5. Verify launch on vanilla before implementing rendering features.
