package na;

import android.opengl.GLES20;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class id {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile int f30200a;

    public static void a(int i11) {
        if (f30200a == 1) {
            GLES20.glBindTexture(3553, i11);
        } else {
            GLES20.glBindTexture(3553, i11);
        }
    }

    public static void b(int i11) {
        if (f30200a == 1) {
            GLES20.glBlendFunc(1, i11);
        } else {
            GLES20.glBlendFunc(1, i11);
        }
    }

    public static void c() {
        if (f30200a == 1) {
            GLES20.glClear(16384);
        } else {
            GLES20.glClear(16384);
        }
    }

    public static void d(int i11) {
        if (f30200a == 1) {
            GLES20.glDeleteShader(i11);
        } else {
            GLES20.glDeleteShader(i11);
        }
    }

    public static void e(int i11) {
        if (f30200a == 1) {
            GLES20.glDisableVertexAttribArray(i11);
        } else {
            GLES20.glDisableVertexAttribArray(i11);
        }
    }

    public static void f(int i11) {
        if (f30200a == 1) {
            GLES20.glDrawArrays(4, 0, i11);
        } else {
            GLES20.glDrawArrays(4, 0, i11);
        }
    }

    public static void g(int i11) {
        if (f30200a == 1) {
            GLES20.glEnableVertexAttribArray(i11);
        } else {
            GLES20.glEnableVertexAttribArray(i11);
        }
    }

    public static void h(int i11, int i12) {
        if (f30200a == 1) {
            GLES20.glTexParameteri(3553, i11, i12);
        } else {
            GLES20.glTexParameteri(3553, i11, i12);
        }
    }

    public static void i(int i11, int i12, int i13, int i14) {
        if (f30200a == 1) {
            GLES20.glVertexAttribPointer(i11, i12, 5126, false, i13, i14);
        } else {
            GLES20.glVertexAttribPointer(i11, i12, 5126, false, i13, i14);
        }
    }
}
