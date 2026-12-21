# Goat Browser

Independent Android browser project. Planned application ID: `com.goat.browser`.

## Engine foundation

Aerium Browser Core is connected as a Git submodule at `engine/aerium-core/`, pointing to [liilsev/Goat-browser-core](https://github.com/liilsev/Goat-browser-core). The pinned submodule commit is `369d675bbd23f268c7596cdd00807b0d4785439b`.

Initialize or update it with:

```sh
git submodule update --init --recursive
```

It provides Chromium patches, Android engine APIs, bridge code, defaults, build scripts and CI workflows. It is an engine foundation, **not a complete Goat Browser app or UI**. Goat's Android application and UI must be built separately.

The full Chromium source is fetched during the core build from https://chromium.googlesource.com/chromium/src.git, pinned in `engine/aerium-core/chromium.pin`; it is not copied into this repository.

## Licensing

Preserve Aerium Core's GPL-3.0-only `LICENSE` and `NOTICE`. Chromium source retains its applicable BSD license. Aerium names, logos, icons and app identifiers are not used as Goat Browser branding. Goat Browser is an independent fork/integration and is not endorsed by Aerium or Google.
