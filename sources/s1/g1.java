package s1;

import android.view.View;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k1 f38677a = new k1();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final l1 f38678b;

    static {
        l1 l1Var = null;
        try {
            Intrinsics.checkNotNull(w5.k.class, "null cannot be cast to non-null type java.lang.Class<androidx.fragment.app.FragmentTransitionImpl>");
            l1Var = (l1) w5.k.class.getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        f38678b = l1Var;
    }

    public static final void a(int i11, ArrayList views) {
        Intrinsics.checkNotNullParameter(views, "views");
        int size = views.size();
        int i12 = 0;
        while (i12 < size) {
            Object obj = views.get(i12);
            i12++;
            ((View) obj).setVisibility(i11);
        }
    }
}
