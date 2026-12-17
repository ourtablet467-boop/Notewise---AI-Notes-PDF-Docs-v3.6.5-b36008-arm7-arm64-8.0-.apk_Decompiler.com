package h6;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import na.ge;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class k0 {
    public static i6.u b(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        i6.u uVarD = i6.u.d(context);
        Intrinsics.checkNotNullExpressionValue(uVarD, "getInstance(...)");
        return uVarD;
    }

    public final void a(String uniqueWorkName, c0 request) {
        o existingWorkPolicy = o.f22116c;
        Intrinsics.checkNotNullParameter(uniqueWorkName, "uniqueWorkName");
        Intrinsics.checkNotNullParameter(existingWorkPolicy, "existingWorkPolicy");
        Intrinsics.checkNotNullParameter(request, "request");
        new i6.n((i6.u) this, uniqueWorkName, existingWorkPolicy, ge.c(request), 0).a();
    }
}
