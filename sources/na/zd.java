package na;

import android.app.Activity;
import android.util.Size;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class zd {
    public static Size a(Activity activity) {
        f6.a aVarB = ((f6.d) f6.c.a()).b(activity);
        return new Size(aVarB.a().width(), aVarB.a().height());
    }

    public static Size b(s1.f0 f0Var) {
        f6.a aVarB = ((f6.d) f6.c.a()).b(f0Var);
        float f10 = f0Var.getResources().getDisplayMetrics().density;
        return new Size((int) (aVarB.a().width() / f10), (int) (aVarB.a().height() / f10));
    }

    public static boolean c(s1.f0 f0Var) {
        return d(f0Var) || ((float) ((f6.d) f6.c.a()).b(f0Var).a().height()) / f0Var.getResources().getDisplayMetrics().density < 480.0f;
    }

    public static boolean d(s1.f0 f0Var) {
        return ((float) ((f6.d) f6.c.a()).b(f0Var).a().width()) / f0Var.getResources().getDisplayMetrics().density < 600.0f;
    }

    public static boolean e(s1.f0 f0Var) {
        int iWidth = (int) (((f6.d) f6.c.a()).b(f0Var).a().width() / f0Var.getResources().getDisplayMetrics().density);
        return iWidth >= 840 && iWidth < 1200;
    }

    public static boolean f(s1.f0 f0Var) {
        return ((float) ((f6.d) f6.c.a()).b(f0Var).a().width()) / f0Var.getResources().getDisplayMetrics().density >= 1200.0f;
    }
}
