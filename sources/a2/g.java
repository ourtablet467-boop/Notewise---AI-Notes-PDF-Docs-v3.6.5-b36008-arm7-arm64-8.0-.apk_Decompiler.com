package a2;

import android.hardware.SyncFence;
import android.opengl.EGL14;
import android.opengl.EGL15;
import android.opengl.EGLDisplay;
import android.opengl.EGLExt;
import android.opengl.EGLSync;
import android.opengl.GLES20;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class g {
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public final e a() {
        EGLDisplay eGLDisplayEglGetCurrentDisplay = EGL14.eglGetCurrentDisplay();
        if (Intrinsics.areEqual(eGLDisplayEglGetCurrentDisplay, EGL15.EGL_NO_DISPLAY)) {
            throw new RuntimeException("no EGL display");
        }
        if (EGL14.eglGetError() != 12288) {
            throw new RuntimeException("eglGetPlatformDisplay failed");
        }
        EGLSync eGLSyncEglCreateSync = EGL15.eglCreateSync(eGLDisplayEglGetCurrentDisplay, 12612, h.f51b, 0);
        GLES20.glFlush();
        SyncFence syncFenceEglDupNativeFenceFDANDROID = EGLExt.eglDupNativeFenceFDANDROID(eGLDisplayEglGetCurrentDisplay, eGLSyncEglCreateSync);
        Intrinsics.checkNotNullExpressionValue(syncFenceEglDupNativeFenceFDANDROID, "eglDupNativeFenceFDANDRO…eglSync\n                )");
        e eVar = new e(syncFenceEglDupNativeFenceFDANDROID);
        EGL15.eglDestroySync(eGLDisplayEglGetCurrentDisplay, eGLSyncEglCreateSync);
        return eVar;
    }
}
