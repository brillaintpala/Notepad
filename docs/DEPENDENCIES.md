# Dependency recovery backlog

The public app subset deliberately does not vendor every library found in the APK.
Do not add all decompiled SDK implementations to make missing imports disappear.
Dependency declarations below are a backlog, not a resolved/verified Gradle graph.

| Family | Evidence | Recovery action |
| --- | --- | --- |
| AndroidX/Material | AppCompat 1.4.1, core 1.8.0, Material 1.5.0 markers | Replace bundled Java with official artifacts after API audit |
| Room | 2.4.3 markers and generated code | Audit schema, choose generated code vs compiler processing |
| Hilt/Dagger | 2.41 markers and generated component sources | Avoid running processors against duplicate generated classes |
| Kotlin/coroutines | Kotlin metadata, coroutines 1.6.1 markers | Recover Kotlin ABI dependencies; do not relabel decompiled Java as Kotlin |
| Glide, Gson, RxJava, OkHttp, Volley, ARouter | Bundled namespaces | Determine exact compatible artifacts/version and notices |
| Lenovo/ZUI UI, pen, identity, sync, speech | Vendor namespace imports and manifest components | Obtain authorized SDK/API artifacts; system-only services may need a separate port |
| MyScript/TED | JNI bindings, model/native evidence | Obtain redistribution/development grants or replace with explicitly documented feature loss |
| Sharing/account SDKs | Tencent/Alibaba/vendor namespaces | Restore only with approved SDKs and fresh integration credentials |

The `com.zui.sync` namespace is not included merely because it shares the `com.zui`
prefix. Ownership of the app does not by itself establish ownership of vendor SDKs.
Native binaries and all assets remain local. The public project cannot currently
compile or preserve all functionality without these dependencies and recovery work.

Build-owned root BuildConfig is regenerated. Subpackage BuildConfig references,
generated Hilt/Room classes, resource IDs and decompiler failures remain unresolved.
No replacement stubs have been invented to hide those failures.
