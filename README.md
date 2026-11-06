# canopy/net-info

Ask whether there is an internet-capable connection and over which transport (`"wifi"`, `"cellular"`, `"ethernet"` or `"none"`). Android needs `ACCESS_NETWORK_STATE`, which `native.json` declares.

Under CONSOLIDATION rule R1 (`canopy/native/plans/CONSOLIDATION.md`) the package owns every part
of the capability:

| Part | File |
|---|---|
| Canopy API | `src/NetInfo.can` (module `NetInfo`) |
| Android impl | `native/android/NetInfoModule.java` |
| iOS impl | `native/ios/CanopyNetInfoModule.mm` ([MAC-VALIDATE]: not compiled on a Mac yet) |
| Autolink manifest | `native.json` (module `NetInfo`, kind `jni`) |

## Usage

Add `canopy/net-info` to the app's dependencies and import the module:

```elm
import NetInfo
import Task

Task.attempt GotNetInfo NetInfo.status
```

`canopy-native` finds the package in the dependency graph, adds its `native/android` and
`native/ios` sources to the app build and generates the `registerModule("NetInfo")` call. No edits to
`canopy/native` or the host shell are needed. Without the native module linked (a web build) the
call fails with `Native.Module.ModuleNotFound "NetInfo"`.

## Wire contract

| Method | Args | Reply |
|---|---|---|
| `status` | `{}` | `{"connected": Bool, "kind": "wifi" \| "cellular" \| "ethernet" \| "none"}` |

Errors use the shared `{"code", "message"}` shape (`com.canopyhost.ModuleReply`), which
`Native.Module` reports as `Rejected "code:message"`.

## Tests

```sh
canopy test tests/
```

`Native.Testing.Host` (canopy/native) stands in for the host dispatcher: the tests check the
module and method names, the args JSON, the reply decoding, a rejection and the
`ModuleNotFound` failure.
