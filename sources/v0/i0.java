package v0;

import android.view.View;
import android.view.WindowInsets;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class i0 {
    public static s1 a(View view) {
        WindowInsets rootWindowInsets = view.getRootWindowInsets();
        if (rootWindowInsets == null) {
            return null;
        }
        s1 s1VarG = s1.g(null, rootWindowInsets);
        q1 q1Var = s1VarG.f41902a;
        q1Var.r(s1VarG);
        q1Var.d(view.getRootView());
        return s1VarG;
    }

    public static void b(View view, int i11, int i12) {
        view.setScrollIndicators(i11, i12);
    }
}
