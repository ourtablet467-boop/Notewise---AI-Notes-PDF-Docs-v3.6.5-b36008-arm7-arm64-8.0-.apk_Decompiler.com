package a2;

import android.opengl.EGL14;
import android.opengl.EGLDisplay;
import android.opengl.GLES20;
import android.os.Build;
import androidx.hardware.SyncFenceV19;
import androidx.opengl.EGLBindings;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f50a = new g();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long[] f51b = {12344};

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public static e a() {
        if (Build.VERSION.SDK_INT >= 33) {
            return f50a.a();
        }
        EGLDisplay eglDisplay = EGL14.eglGetDisplay(0);
        if (eglDisplay == null) {
            throw new IllegalStateException("No EGL Display available");
        }
        Intrinsics.checkNotNullParameter(eglDisplay, "eglDisplay");
        EGLBindings.Companion companion = EGLBindings.f1197a;
        z4.b eglSync = null;
        long jNCreateSyncKHR = companion.nCreateSyncKHR(eglDisplay.getNativeHandle(), 12612, null);
        if (jNCreateSyncKHR != 0) {
            eglSync = new z4.b(jNCreateSyncKHR);
        }
        if (eglSync == null) {
            throw new IllegalStateException("Unable to create sync object");
        }
        long j11 = eglSync.f47407a;
        GLES20.glFlush();
        Intrinsics.checkNotNullParameter(eglDisplay, "display");
        Intrinsics.checkNotNullParameter(eglSync, "sync");
        int iNDupNativeFenceFDANDROID = companion.nDupNativeFenceFDANDROID(eglDisplay.getNativeHandle(), j11);
        e eVar = iNDupNativeFenceFDANDROID >= 0 ? new e(new SyncFenceV19(iNDupNativeFenceFDANDROID)) : new e(new SyncFenceV19(-1));
        Intrinsics.checkNotNullParameter(eglDisplay, "eglDisplay");
        Intrinsics.checkNotNullParameter(eglSync, "eglSync");
        companion.nDestroySyncKHR(eglDisplay.getNativeHandle(), j11);
        return eVar;
    }
}
