package h3;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import androidx.media3.common.util.GlUtil$GlException;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class m extends Surface {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static int f21653e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static boolean f21654f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f21655b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final l f21656c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f21657d;

    public m(l lVar, SurfaceTexture surfaceTexture, boolean z5) {
        super(surfaceTexture);
        this.f21656c = lVar;
        this.f21655b = z5;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static synchronized boolean a() {
        boolean z5;
        int i11;
        try {
            z5 = false;
            if (!f21654f) {
                try {
                    if (n2.a.n("EGL_EXT_protected_content")) {
                        i11 = n2.a.n("EGL_KHR_surfaceless_context") ? 1 : 2;
                    } else {
                        i11 = 0;
                    }
                } catch (GlUtil$GlException e10) {
                    n2.a.g("Failed to determine secure mode due to GL error: " + e10.getMessage());
                }
                f21653e = i11;
                f21654f = true;
            }
            if (f21653e != 0) {
                z5 = true;
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return z5;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // android.view.Surface
    public final void release() {
        super.release();
        synchronized (this.f21656c) {
            try {
                if (!this.f21657d) {
                    l lVar = this.f21656c;
                    lVar.f21649c.getClass();
                    lVar.f21649c.sendEmptyMessage(2);
                    this.f21657d = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
