package w1;

import android.opengl.EGL14;
import android.opengl.EGLContext;
import android.opengl.EGLSurface;
import java.util.HashSet;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public EGLSurface f43740a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public EGLContext f43741b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d f43742c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public HashSet f43743d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int[] f43744e;

    public b(d eglSpec) {
        Intrinsics.checkNotNullParameter(eglSpec, "eglSpec");
        EGLSurface EGL_NO_SURFACE = EGL14.EGL_NO_SURFACE;
        Intrinsics.checkNotNullExpressionValue(EGL_NO_SURFACE, "EGL_NO_SURFACE");
        this.f43740a = EGL_NO_SURFACE;
        EGLContext EGL_NO_CONTEXT = EGL14.EGL_NO_CONTEXT;
        Intrinsics.checkNotNullExpressionValue(EGL_NO_CONTEXT, "EGL_NO_CONTEXT");
        this.f43741b = EGL_NO_CONTEXT;
        this.f43742c = eglSpec;
    }

    public final boolean a(String extensionName) {
        Intrinsics.checkNotNullParameter(extensionName, "extensionName");
        HashSet hashSet = this.f43743d;
        if (hashSet != null) {
            return hashSet.contains(extensionName);
        }
        return false;
    }
}
