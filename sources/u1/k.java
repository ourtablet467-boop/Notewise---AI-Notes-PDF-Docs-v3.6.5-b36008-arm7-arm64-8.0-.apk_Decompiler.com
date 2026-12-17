package u1;

import android.view.AttachedSurfaceControl;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class k {
    public final int a(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        AttachedSurfaceControl rootSurfaceControl = view.getRootSurfaceControl();
        if (rootSurfaceControl != null) {
            return rootSurfaceControl.getBufferTransformHint();
        }
        return 0;
    }
}
