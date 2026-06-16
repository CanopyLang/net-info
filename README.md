# canopy/net-info

The **native implementation** of `canopy/native`'s `Native.NetInfo` capability, packaged for
`canopy-native` **autolinking** (AUTO-D-JNI). This package is the native analogue of a web
capability that ships its own `external/*.js`: it carries its own native impl under
`native/android/NetInfoModule.java` and DECLARES it in `native.json`.

Adding `canopy/net-info` to an app's dependencies is all it takes — `canopy-native` discovers it in the
dependency graph, folds its `native/android` sources into the app build, and generates the
`registerModule("NetInfo")` call, with **zero edits to `canopy/native` or the host shell**.

The pure-Canopy side (`Native.NetInfo`) is exposed by `canopy/native` core (so existing apps that
`import Native.NetInfo` keep working unchanged); this package supplies only the native impl + manifest.
There is no iOS impl yet (Android-only capability); when one lands it goes in `native/ios/`.
