package w5;

import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import p.l2;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k0 f43874a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final l2 f43875b;

    static {
        if (Build.VERSION.SDK_INT >= 29) {
            f43874a = new l0();
        } else {
            f43874a = new k0();
        }
        f43875b = new l2(Float.class, "translationAlpha", 10);
        new l2(Rect.class, "clipBounds", 11);
    }

    public static void a(View view, int i11, int i12, int i13, int i14) {
        f43874a.d(view, i11, i12, i13, i14);
    }

    public static void b(View view, int i11) {
        f43874a.c(view, i11);
    }
}
