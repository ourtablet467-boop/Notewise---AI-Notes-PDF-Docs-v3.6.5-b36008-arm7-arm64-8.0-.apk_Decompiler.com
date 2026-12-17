package v1;

import android.hardware.HardwareBuffer;
import android.opengl.EGL14;
import android.opengl.EGLDisplay;
import android.opengl.GLES20;
import androidx.opengl.EGLBindings;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a implements AutoCloseable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w1.d f41948b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HardwareBuffer f41949c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public z4.a f41950d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f41951e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f41952f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f41953g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int[] f41954h;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public a(w1.d egl, HardwareBuffer hardwareBuffer) {
        Intrinsics.checkNotNullParameter(egl, "egl");
        Intrinsics.checkNotNullParameter(hardwareBuffer, "hardwareBuffer");
        this.f41948b = egl;
        this.f41949c = hardwareBuffer;
        this.f41951e = -1;
        this.f41952f = -1;
        int[] iArr = new int[1];
        this.f41954h = iArr;
        ((w1.c) egl).getClass();
        Intrinsics.checkNotNullParameter(hardwareBuffer, "hardwareBuffer");
        EGLDisplay eglDisplay = EGL14.eglGetDisplay(0);
        Intrinsics.checkNotNullExpressionValue(eglDisplay, "getDefaultDisplay()");
        Intrinsics.checkNotNullParameter(eglDisplay, "eglDisplay");
        Intrinsics.checkNotNullParameter(hardwareBuffer, "hardwareBuffer");
        EGLBindings.Companion companion = EGLBindings.f1197a;
        long jNCreateImageFromHardwareBuffer = companion.nCreateImageFromHardwareBuffer(eglDisplay.getNativeHandle(), hardwareBuffer);
        z4.a image = jNCreateImageFromHardwareBuffer == 0 ? null : new z4.a(jNCreateImageFromHardwareBuffer);
        if (image == null) {
            throw new IllegalArgumentException("Unable to create EGLImage from HardwareBuffer");
        }
        this.f41950d = image;
        GLES20.glGenTextures(1, iArr, 0);
        int i11 = iArr[0];
        this.f41951e = i11;
        GLES20.glBindTexture(3553, i11);
        Intrinsics.checkNotNullParameter(image, "image");
        companion.nImageTargetTexture2DOES(3553, image.f47406a);
        GLES20.glGenFramebuffers(1, iArr, 0);
        this.f41952f = iArr[0];
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        if (!this.f41953g) {
            int i11 = this.f41952f;
            int[] iArr = this.f41954h;
            iArr[0] = i11;
            GLES20.glDeleteFramebuffers(1, iArr, 0);
            this.f41952f = -1;
            iArr[0] = this.f41951e;
            GLES20.glDeleteTextures(1, iArr, 0);
            this.f41951e = -1;
            z4.a image = this.f41950d;
            if (image != null) {
                ((w1.c) this.f41948b).getClass();
                Intrinsics.checkNotNullParameter(image, "image");
                EGLDisplay eglDisplay = EGL14.eglGetDisplay(0);
                Intrinsics.checkNotNullExpressionValue(eglDisplay, "getDefaultDisplay()");
                Intrinsics.checkNotNullParameter(eglDisplay, "eglDisplay");
                Intrinsics.checkNotNullParameter(image, "image");
                EGLBindings.f1197a.nDestroyImageKHR(eglDisplay.getNativeHandle(), image.f47406a);
            }
            this.f41950d = null;
            this.f41949c.close();
            this.f41953g = true;
        }
    }
}
