package v1;

import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLSurface;
import android.os.Handler;
import android.os.HandlerThread;
import androidx.graphics.opengl.egl.EGLException;
import com.revenuecat.purchases.common.diagnostics.DiagnosticsEntry;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class r extends HandlerThread {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ int f42022i = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Function0 f42023b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d50.a f42024c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicBoolean f42025d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public w1.b f42026e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HashMap f42027f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Handler f42028g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final HashSet f42029h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(d50.a mEglConfigFactory, Function0 mEglSpecFactory) {
        super("GLThread");
        Intrinsics.checkNotNullParameter("GLThread", DiagnosticsEntry.NAME_KEY);
        Intrinsics.checkNotNullParameter(mEglSpecFactory, "mEglSpecFactory");
        Intrinsics.checkNotNullParameter(mEglConfigFactory, "mEglConfigFactory");
        this.f42023b = mEglSpecFactory;
        this.f42024c = mEglConfigFactory;
        this.f42025d = new AtomicBoolean(false);
        this.f42027f = new HashMap();
        this.f42029h = new HashSet();
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public final w1.b a() {
        EGLSurface eGLSurfaceEglCreatePbufferSurface;
        w1.b bVar = this.f42026e;
        if (bVar == null) {
            bVar = new w1.b((w1.d) this.f42023b.invoke());
            EGLContext eGLContext = bVar.f43741b;
            EGLContext eGLContext2 = EGL14.EGL_NO_CONTEXT;
            w1.d dVar = bVar.f43742c;
            if (eGLContext == eGLContext2) {
                ((w1.c) dVar).getClass();
                if (!EGL14.eglInitialize(EGL14.eglGetDisplay(0), new int[]{1}, 0, new int[]{1}, 0)) {
                    throw new EGLException(EGL14.eglGetError(), "Unable to initialize default display");
                }
                String queryString = EGL14.eglQueryString(EGL14.eglGetDisplay(0), 12373);
                Intrinsics.checkNotNullExpressionValue(queryString, "eglQueryString(getDefaultDisplay(), nameId)");
                Intrinsics.checkNotNullParameter(queryString, "queryString");
                HashSet hashSet = new HashSet();
                hashSet.addAll(k50.r.H(queryString, new char[]{' '}));
                bVar.f43743d = hashSet;
            }
            EGLConfig config = (EGLConfig) this.f42024c.invoke(bVar);
            Intrinsics.checkNotNullParameter(config, "config");
            w1.c cVar = (w1.c) dVar;
            cVar.getClass();
            Intrinsics.checkNotNullParameter(config, "config");
            EGLContext eGLContextEglCreateContext = EGL14.eglCreateContext(EGL14.eglGetDisplay(0), config, EGL14.EGL_NO_CONTEXT, cVar.f43745b, 0);
            Intrinsics.checkNotNullExpressionValue(eGLContextEglCreateContext, "eglCreateContext(\n      …      0\n                )");
            if (eGLContextEglCreateContext != EGL14.EGL_NO_CONTEXT) {
                if (bVar.a("EGL_KHR_surfaceless_context")) {
                    eGLSurfaceEglCreatePbufferSurface = EGL14.EGL_NO_SURFACE;
                    Intrinsics.checkNotNullExpressionValue(eGLSurfaceEglCreatePbufferSurface, "{\n                    EG…SURFACE\n                }");
                } else {
                    com.bumptech.glide.k kVar = new com.bumptech.glide.k(3);
                    kVar.c(12375, 1);
                    kVar.c(12374, 1);
                    w1.a aVarA = kVar.a();
                    Intrinsics.checkNotNullParameter(config, "config");
                    eGLSurfaceEglCreatePbufferSurface = EGL14.eglCreatePbufferSurface(EGL14.eglGetDisplay(0), config, aVarA.f43739a, 0);
                    Intrinsics.checkNotNullExpressionValue(eGLSurfaceEglCreatePbufferSurface, "eglCreatePbufferSurface(…      0\n                )");
                }
                if (!cVar.c(eGLContextEglCreateContext, eGLSurfaceEglCreatePbufferSurface, eGLSurfaceEglCreatePbufferSurface)) {
                    throw new EGLException(EGL14.eglGetError(), "Unable to make default surface current");
                }
                bVar.f43740a = eGLSurfaceEglCreatePbufferSurface;
                bVar.f43741b = eGLContextEglCreateContext;
            } else {
                EGLSurface EGL_NO_SURFACE = EGL14.EGL_NO_SURFACE;
                Intrinsics.checkNotNullExpressionValue(EGL_NO_SURFACE, "EGL_NO_SURFACE");
                bVar.f43740a = EGL_NO_SURFACE;
                EGLContext EGL_NO_CONTEXT = EGL14.EGL_NO_CONTEXT;
                Intrinsics.checkNotNullExpressionValue(EGL_NO_CONTEXT, "EGL_NO_CONTEXT");
                bVar.f43741b = EGL_NO_CONTEXT;
            }
            Iterator it = this.f42029h.iterator();
            while (it.hasNext()) {
                ((k) it.next()).b(bVar);
            }
            this.f42026e = bVar;
        }
        return bVar;
    }

    @Override // java.lang.Thread
    public final void start() {
        super.start();
        Handler handler = new Handler(getLooper());
        handler.post(new t2.c(this, 15));
        this.f42028g = handler;
    }
}
