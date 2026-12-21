# Goat Browser Chromium foundation migration

Status: integration spike / architecture baseline. This branch does not yet replace the shipping engine or produce an APK.

## Decision

Use the public [Aerium Browser Core](https://github.com/aerium-browser/aerium-browser-core) as the Chromium source/patch foundation, and implement a separate Goat-owned Android UI. Do not copy Aerium's private UI source, branding, screenshots, icons, or product assets.

The current Goat Browser application is still based on the Candy Browser / GeckoView codebase. It must remain intact until the Chromium build and Goat UI can be built and smoke-tested independently.

## What the public core actually exposes

Aerium Core currently contains:

- `api/java/src/com/aeriumbrowser/android/api/AeriumCore.java`: browser-facing facade for settings, tabs, navigation, browsing data, extensions, sites, preferences, actions and web apps.
- `UiProvider.java`: UI-provider SPI with `attach(AeriumCore)`, `surface(Slot)`, `branding()`, `toolbar()` and `theme()`.
- `SurfaceFactory.java` / `SurfaceHost.java`: host-created Android views for browser surfaces.
- `bridge/java`: Chromium-side implementation of the facade and UI service loading.
- `apply.sh`: copies the API, bridge and defaults into the Chromium source tree and applies the core patch set.
- `build.sh`: checks out the pinned Chromium source and builds `chrome_public_apk` (or an app bundle).

The `UiProvider` service is discovered through Chromium's `ServiceLoaderUtil`; a Goat provider must be compiled into the Chromium Android target and registered using Chromium's service implementation mechanism. Merely adding these Java files to the existing Android Gradle app will not make them work.

## Important build boundary

Aerium's public workflow defaults to `AERIUM_FLAVOR=full` and checks out the private `aerium-browser-ui` repository. That private repository is not available to Goat Browser. The public core's shell build script can apply core patches without that private checkout, but the stock full workflow is not a turnkey public UI build.

Goat must therefore own an equivalent, minimal integration layer under `goat-ui/engine` (GN source wiring, service registration, and any required Chromium integration patches). The exact patch points must be validated against the pinned Chromium revision before enabling a full build.

## Proposed repository layout

```
goat-ui/
  README.md
  engine/
    apply.sh
    patches/
    BUILD.gn fragments / source lists
  android/
    src/main/java/com/goat/browser/ui/
    src/main/res/
```

The Android UI should implement Aerium's public API only. Initial surfaces: new tab, tab switcher, menu, settings, onboarding and clear-data. Browser navigation, tab state and extension operations should call the public `AeriumCore` APIs rather than reaching into Chromium internals from the UI.

## Migration stages

1. **API and build spike** — pin an Aerium Core commit and Chromium version; prove a clean arm64 `chrome_public_apk` build using only public core sources and a Goat-owned UI provider.
2. **Goat UI provider** — implement and register `UiProvider`; create original Goat branding, liquid-glass visual system, toolbar, new-tab surface, tab switcher, menu and settings.
3. **Feature wiring** — connect tabs, navigation, bookmarks/history where exposed, privacy/data controls, extensions and downloads through the API.
4. **Packaging** — set package ID `com.goat.browser`, Goat app label/resources and signing; produce an arm64 APK in GitHub Actions.
5. **Validation** — install/test on Android 16, verify navigation, tabs, downloads, media playback, permissions, private browsing and upgrade/signature behavior.
6. **Cutover** — only after successful validation, retire the GeckoView/Candy app path. Keep the old path available until then.

## Licensing and attribution

Aerium Core is GPL-3.0-only. If Goat distributes a binary containing modified or combined Aerium Core code, Goat must comply with GPL-3.0, including providing the corresponding source and preserving required copyright/license notices. Keep the Aerium Core license and notices with the engine integration. Aerium name/logo and other trademarks are not granted by the code license; Goat must use its own identity.

This document is an engineering plan, not a claim that the integration already builds. No Aerium UI implementation or private source is copied here.
