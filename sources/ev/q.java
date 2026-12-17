package ev;

import android.graphics.Canvas;
import at.x0;
import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public interface q {
    ListenableFuture d(long j11);

    ut.h f(x0 x0Var);

    String getPageId();

    String getSessionId();

    void h(Canvas canvas, String str);

    ut.h l(x0 x0Var, boolean z5);
}
