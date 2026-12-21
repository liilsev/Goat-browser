# Goat Browser

Goat Browser is a clean Android browser project built on the open Aerium Chromium core.

## Engine source

The Chromium build foundation is tracked as a Git submodule at `engine/aerium-core`.

- Upstream: https://github.com/aerium-browser/aerium-browser-core
- Pinned upstream commit: `369d675bbd23f268c7596cdd00807b0d4785439b`
- Chromium revision: `160.0.8195.60`

Clone with submodules:

```bash
git clone --recurse-submodules https://github.com/liilsev/Goat-browser.git
```

The build fetches Chromium source separately from `chromium.googlesource.com`; Chromium's full source tree is intentionally not committed into this repository.

Aerium core is GPL-3.0-only. Chromium remains under its own BSD license. Preserve upstream license and notice files. Goat Browser uses its own name, logo, package identity, and UI; Aerium trademarks and proprietary UI are not included.
