# Lean Chromium build profile

This directory contains Goat Browser's ARM64 release-oriented GN profile.

## Intentionally excluded

- Debug build and component build overhead.
- Native, Blink and V8 debug symbols in the distributable build.
- VR, ARCore, OpenXR and Cardboard integrations.
- Remote desktop/remoting support.
- Contextual-search build component.
- WebRTC example applications.
- ML Kit AI Core integration and reporting.

## Intentionally retained

- Chromium navigation and rendering.
- Android browser surfaces and core tab/navigation infrastructure.
- Chrome-branded FFmpeg/proprietary codec configuration for media compatibility.
- PGO release configuration.

## Important

This profile is not yet wired into the Chromium build pipeline. The engine integration must explicitly copy this file to `out/Default/args.gn` before `gn gen`, then validate every GN argument against the pinned Chromium revision.

Do not remove core browser components merely to reduce APK size. Measure the final ARM64 APK and installed footprint, then use Chromium's size analysis to identify the largest remaining contributors.
