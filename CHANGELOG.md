# Changelog

## 1.1.0 (unreleased)

- **The Canopy API now lives in this package** (CONSOLIDATION W2-4, rules R1 and R2). The module
  is `NetInfo` (was `Native.NetInfo` in canopy/native 0.1.0, which no longer exposes it as of 0.2.0).
  Same functions, types and wire contract.
- `NetInfoModule.java` completes every call through the host runtime's `com.canopyhost.ModuleReply`
  (CONSOLIDATION W2-3); its private resolve/reject copies are gone. No wire change.
- Added `tests/Test/NetInfo.can` (device-free contract tests on `Native.Testing.Host`) and the
  `canopy/test` test dependency. Depends on canopy/native 0.2.0 or later.
- Migration: depend on `canopy/net-info` and replace `import Native.NetInfo` with `import NetInfo`
  (`Native.NetInfo.status` becomes `NetInfo.status`).
