package y1;

import android.view.SurfaceControl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final o f45829a = new o();

    public final void a(SurfaceControl.Transaction transaction, SurfaceControl surfaceControl, float f10, int i11, int i12) {
        Intrinsics.checkNotNullParameter(transaction, "transaction");
        Intrinsics.checkNotNullParameter(surfaceControl, "surfaceControl");
        transaction.setFrameRate(surfaceControl, f10, i11, i12);
    }
}
