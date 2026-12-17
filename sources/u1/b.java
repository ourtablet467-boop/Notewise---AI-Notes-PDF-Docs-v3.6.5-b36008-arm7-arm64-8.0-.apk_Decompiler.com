package u1;

import android.opengl.GLES20;
import kotlin.jvm.internal.Intrinsics;
import v1.t;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class b implements t {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f40644b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f40645c;

    public b(long j11) {
        this.f40644b = (j11 & 4294967296L) != 0;
    }

    @Override // v1.t
    public final a2.e a(w1.d eglSpec) {
        Intrinsics.checkNotNullParameter(eglSpec, "eglSpec");
        if (!this.f40645c) {
            return a2.h.a();
        }
        if (this.f40644b) {
            GLES20.glFlush();
            return null;
        }
        a2.h.a().close();
        return null;
    }
}
