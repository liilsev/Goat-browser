# Goat Browser full rebrand audit

Status: audit baseline only. This document does not claim that the Candy-to-Goat migration is complete.

## Baseline

Audited branch: `goat-search-defaults`
Migration branch: `goat-full-rebrand`
Repository tree: 6,624 tracked files; 277 tracked paths contain `Candy` or `candy` in their path.

The previous branding pass changed selected Gradle properties, release secret names, and English Android strings. It did not rename the underlying source architecture.

## Migration groups

1. **Kotlin / Java symbols and paths**
   - Android application and provider classes (for example `CandyApplication`, `CandyDocumentsProvider`).
   - Browser feature, data, Gecko bridge, UI, and theme classes.
   - Shared Kotlin APIs and tests.
   - Java GeckoView bridge classes.
   - iOS Swift app/project/scheme identifiers.

2. **Package and namespace**
   - Existing source package path is `dev.sk2andy.materialbrowser`.
   - Android application ID is separately configured as `com.goat.browser`.
   - Package/namespace migration must update imports, manifests, generated BuildConfig/R references, test packages, ProGuard rules, instrumentation declarations, and iOS/shared interop together. Do not change only the directory name.

3. **Android assets and resources**
   - Gecko assets currently use directories such as `candy_privacy`, `candy_fxa`, and `candy_site_data`.
   - Main assets include `candy_default_rules.txt`, `candy_privacy`, and `candy_toppings`.
   - Resource filenames include Candy search-widget, animation, and icon-style resources.
   - Rename only with all manifest, asset-loader, resource-ID, test-fixture, and script references updated.

4. **Build / automation / sync**
   - Gradle task and generated-asset names still include Candy.
   - A workflow named `publish-candy-sync-image.yml` remains.
   - Sync server command path still includes `candy-sync`.
   - Preserve external protocol compatibility and upstream URLs unless the endpoint/service is intentionally migrated; changing a display brand must not silently break existing sync servers or clients.

5. **Translations, documentation, and media**
   - Localized Android string files and Candy Trails resource filenames remain.
   - README, docs, audit records, screenshots, promo media, site assets, and iOS metadata still contain upstream product branding.
   - Distinguish product branding from unrelated generic phrases such as “cotton candy,” third-party attribution, license notices, and upstream-origin references.

## Safe migration rules

- Make this migration on `goat-full-rebrand`; do not merge it automatically.
- Rename symbols and paths in dependency-aware groups, updating every reference in the same commit.
- Keep protocol identifiers, third-party notices, copyright/license history, and upstream attribution intact unless there is a verified compatibility-safe reason to change them.
- Do not rewrite binary media blindly. Rebrand or replace artwork only when the image itself is meant to show the old product identity.
- Run Gradle unit tests, lint, Android instrumentation/build checks, and any applicable shared/iOS checks after each group.
- Do not call the migration complete until a repository-wide case-insensitive scan has been reviewed and all relevant builds/tests pass.

## Next implementation sequence

1. Inspect project instructions and build/source conventions.
2. Rename first-party Kotlin/Java symbols and paths with reference updates.
3. Migrate Android namespace/package in a single coordinated refactor.
4. Rename internal asset/resource/task identifiers and their consumers.
5. Update translations, docs, website, and product-owned media.
6. Review remaining occurrences individually; preserve legitimate upstream, licensing, third-party, and generic references.
7. Run CI and publish a reviewable pull request. Never merge or publish a release without explicit approval.
