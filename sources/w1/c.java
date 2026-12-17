package w1;

import android.opengl.EGL14;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import androidx.opengl.EGLBindings;
import com.bumptech.glide.k;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class c implements d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f43745b = {12440, 2, 12344};

    public c() {
        new k(3).a();
    }

    public final int a(z4.b sync) {
        Intrinsics.checkNotNullParameter(sync, "sync");
        EGLDisplay eglDisplay = EGL14.eglGetDisplay(0);
        Intrinsics.checkNotNullExpressionValue(eglDisplay, "getDefaultDisplay()");
        Intrinsics.checkNotNullParameter(eglDisplay, "eglDisplay");
        Intrinsics.checkNotNullParameter(sync, "sync");
        return EGLBindings.f1197a.nClientWaitSyncKHR(eglDisplay.getNativeHandle(), sync.f47407a, 1, -1L);
    }

    public final z4.b b() {
        EGLDisplay eglDisplay = EGL14.eglGetDisplay(0);
        Intrinsics.checkNotNullExpressionValue(eglDisplay, "getDefaultDisplay()");
        Intrinsics.checkNotNullParameter(eglDisplay, "eglDisplay");
        long jNCreateSyncKHR = EGLBindings.f1197a.nCreateSyncKHR(eglDisplay.getNativeHandle(), 12537, null);
        if (jNCreateSyncKHR == 0) {
            return null;
        }
        return new z4.b(jNCreateSyncKHR);
    }

    public final boolean c(EGLContext context, EGLSurface drawSurface, EGLSurface readSurface) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(drawSurface, "drawSurface");
        Intrinsics.checkNotNullParameter(readSurface, "readSurface");
        return EGL14.eglMakeCurrent(EGL14.eglGetDisplay(0), drawSurface, readSurface, context);
    }
}
