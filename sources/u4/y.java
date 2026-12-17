package u4;

import android.content.Context;
import android.content.res.Resources;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class y {
    public static String a(b8.n context, int i11) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (i11 <= 16777215) {
            return String.valueOf(i11);
        }
        context.getClass();
        try {
            Context context2 = context.f2547b;
            Intrinsics.checkNotNull(context2);
            String resourceName = context2.getResources().getResourceName(i11);
            Intrinsics.checkNotNull(resourceName);
            return resourceName;
        } catch (Resources.NotFoundException unused) {
            return String.valueOf(i11);
        }
    }
}
