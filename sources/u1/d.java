package u1;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class d implements v1.k {
    @Override // v1.k
    public final void a(w1.b eglManager) {
        Intrinsics.checkNotNullParameter(eglManager, "eglManager");
    }

    @Override // v1.k
    public final void b(w1.b eglManager) {
        Intrinsics.checkNotNullParameter(eglManager, "eglManager");
        eglManager.a("EGL_KHR_fence_sync");
        eglManager.a("EGL_ANDROID_native_fence_sync");
    }
}
