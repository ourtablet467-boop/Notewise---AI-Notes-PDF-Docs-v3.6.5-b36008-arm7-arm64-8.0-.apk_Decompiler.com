package f6;

import android.app.Activity;
import android.os.Build;
import g6.f;
import g6.g;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class d implements c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f f19001b;

    public d() {
        f densityCompatHelper = Build.VERSION.SDK_INT >= 34 ? g.f20286b : g6.c.f20280f;
        Intrinsics.checkNotNullParameter(densityCompatHelper, "densityCompatHelper");
        this.f19001b = densityCompatHelper;
        Integer[] elements = {1, 2, 4, 8, 16, 32, 64, 128};
        Intrinsics.checkNotNullParameter(elements, "elements");
        Intrinsics.checkNotNullParameter(elements, "<this>");
        new ArrayList(new p40.g(elements, true));
    }

    public final a b(Activity activity) {
        g6.c cVar;
        Intrinsics.checkNotNullParameter(activity, "activity");
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 34) {
            cVar = g6.c.f20282h;
        } else {
            cVar = i11 >= 30 ? g6.c.f20281g : g6.c.f20283i;
        }
        return cVar.b(activity, this.f19001b);
    }
}
