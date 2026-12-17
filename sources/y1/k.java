package y1;

import android.view.SurfaceControl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class k implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SurfaceControl f45826a;

    public k(SurfaceControl surfaceControl) {
        Intrinsics.checkNotNullParameter(surfaceControl, "surfaceControl");
        this.f45826a = surfaceControl;
    }

    @Override // y1.d
    public final boolean isValid() {
        return this.f45826a.isValid();
    }

    @Override // y1.d
    public final void release() {
        this.f45826a.release();
    }
}
