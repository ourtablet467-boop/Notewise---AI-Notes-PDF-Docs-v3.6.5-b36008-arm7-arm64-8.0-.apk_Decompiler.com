package h3;

import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import androidx.media3.common.util.GlUtil$GlException;
import java.util.Locale;
import xh.ILq.ctspoNwSI;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes2.dex */
public final class l extends HandlerThread implements Handler.Callback {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public n2.g f21648b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Handler f21649c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Error f21650d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public RuntimeException f21651e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public m f21652f;

    public final void a(int i11) throws GlUtil$GlException {
        EGLSurface eGLSurfaceEglCreatePbufferSurface;
        this.f21648b.getClass();
        n2.g gVar = this.f21648b;
        int[] iArr = gVar.f29670c;
        EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
        n2.a.d("eglGetDisplay failed", eGLDisplayEglGetDisplay != null);
        int[] iArr2 = new int[2];
        n2.a.d("eglInitialize failed", EGL14.eglInitialize(eGLDisplayEglGetDisplay, iArr2, 0, iArr2, 1));
        gVar.f29671d = eGLDisplayEglGetDisplay;
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        int[] iArr3 = new int[1];
        boolean zEglChooseConfig = EGL14.eglChooseConfig(eGLDisplayEglGetDisplay, n2.g.f29668h, 0, eGLConfigArr, 0, 1, iArr3, 0);
        boolean z5 = zEglChooseConfig && iArr3[0] > 0 && eGLConfigArr[0] != null;
        Object[] objArr = {Boolean.valueOf(zEglChooseConfig), Integer.valueOf(iArr3[0]), eGLConfigArr[0]};
        String str = n2.d0.f29648a;
        n2.a.d(String.format(Locale.US, "eglChooseConfig failed: success=%b, numConfigs[0]=%d, configs[0]=%s", objArr), z5);
        EGLConfig eGLConfig = eGLConfigArr[0];
        EGLContext eGLContextEglCreateContext = EGL14.eglCreateContext(gVar.f29671d, eGLConfig, EGL14.EGL_NO_CONTEXT, i11 == 0 ? new int[]{12440, 2, 12344} : new int[]{12440, 2, 12992, 1, 12344}, 0);
        n2.a.d("eglCreateContext failed", eGLContextEglCreateContext != null);
        gVar.f29672e = eGLContextEglCreateContext;
        EGLDisplay eGLDisplay = gVar.f29671d;
        if (i11 == 1) {
            eGLSurfaceEglCreatePbufferSurface = EGL14.EGL_NO_SURFACE;
        } else {
            eGLSurfaceEglCreatePbufferSurface = EGL14.eglCreatePbufferSurface(eGLDisplay, eGLConfig, i11 == 2 ? new int[]{12375, 1, 12374, 1, 12992, 1, 12344} : new int[]{12375, 1, 12374, 1, 12344}, 0);
            n2.a.d("eglCreatePbufferSurface failed", eGLSurfaceEglCreatePbufferSurface != null);
        }
        n2.a.d("eglMakeCurrent failed", EGL14.eglMakeCurrent(eGLDisplay, eGLSurfaceEglCreatePbufferSurface, eGLSurfaceEglCreatePbufferSurface, eGLContextEglCreateContext));
        gVar.f29673f = eGLSurfaceEglCreatePbufferSurface;
        GLES20.glGenTextures(1, iArr, 0);
        n2.a.c();
        SurfaceTexture surfaceTexture = new SurfaceTexture(iArr[0]);
        gVar.f29674g = surfaceTexture;
        surfaceTexture.setOnFrameAvailableListener(gVar);
        SurfaceTexture surfaceTexture2 = this.f21648b.f29674g;
        surfaceTexture2.getClass();
        this.f21652f = new m(this, surfaceTexture2, i11 != 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b() {
        this.f21648b.getClass();
        n2.g gVar = this.f21648b;
        gVar.f29669b.removeCallbacks(gVar);
        try {
            SurfaceTexture surfaceTexture = gVar.f29674g;
            if (surfaceTexture != null) {
                surfaceTexture.release();
                GLES20.glDeleteTextures(1, gVar.f29670c, 0);
            }
        } finally {
            EGLDisplay eGLDisplay = gVar.f29671d;
            if (eGLDisplay != null && !eGLDisplay.equals(EGL14.EGL_NO_DISPLAY)) {
                EGLDisplay eGLDisplay2 = gVar.f29671d;
                EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
                EGL14.eglMakeCurrent(eGLDisplay2, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
            }
            EGLSurface eGLSurface2 = gVar.f29673f;
            if (eGLSurface2 != null && !eGLSurface2.equals(EGL14.EGL_NO_SURFACE)) {
                EGL14.eglDestroySurface(gVar.f29671d, gVar.f29673f);
            }
            EGLContext eGLContext = gVar.f29672e;
            if (eGLContext != null) {
                EGL14.eglDestroyContext(gVar.f29671d, eGLContext);
            }
            EGL14.eglReleaseThread();
            EGLDisplay eGLDisplay3 = gVar.f29671d;
            if (eGLDisplay3 != null && !eGLDisplay3.equals(EGL14.EGL_NO_DISPLAY)) {
                EGL14.eglTerminate(gVar.f29671d);
            }
            gVar.f29671d = null;
            gVar.f29672e = null;
            gVar.f29673f = null;
            gVar.f29674g = null;
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i11 = message.what;
        try {
            if (i11 == 1) {
                try {
                    a(message.arg1);
                    synchronized (this) {
                        notify();
                    }
                    return true;
                } catch (GlUtil$GlException e10) {
                    n2.a.h(ctspoNwSI.BpfduPBk, e10);
                    this.f21651e = new IllegalStateException(e10);
                    synchronized (this) {
                        notify();
                    }
                } catch (Error e11) {
                    n2.a.h("Failed to initialize placeholder surface", e11);
                    this.f21650d = e11;
                    synchronized (this) {
                        notify();
                    }
                } catch (RuntimeException e12) {
                    n2.a.h("Failed to initialize placeholder surface", e12);
                    this.f21651e = e12;
                    synchronized (this) {
                        notify();
                    }
                }
            } else if (i11 == 2) {
                try {
                    b();
                    quit();
                    return true;
                } catch (Throwable th2) {
                    try {
                        n2.a.h("Failed to release placeholder surface", th2);
                        return true;
                    } finally {
                        quit();
                    }
                }
            }
            return true;
        } catch (Throwable th3) {
            synchronized (this) {
                notify();
                throw th3;
            }
        }
    }
}
