package v0;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.Objects;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class s1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final s1 f41901b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q1 f41902a;

    static {
        if (Build.VERSION.SDK_INT >= 30) {
            f41901b = p1.f41884q;
        } else {
            f41901b = q1.f41891b;
        }
    }

    public s1(WindowInsets windowInsets) {
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 30) {
            this.f41902a = new p1(this, windowInsets);
            return;
        }
        if (i11 >= 29) {
            this.f41902a = new o1(this, windowInsets);
        } else if (i11 >= 28) {
            this.f41902a = new n1(this, windowInsets);
        } else {
            this.f41902a = new m1(this, windowInsets);
        }
    }

    public static m0.b e(m0.b bVar, int i11, int i12, int i13, int i14) {
        int iMax = Math.max(0, bVar.f28190a - i11);
        int iMax2 = Math.max(0, bVar.f28191b - i12);
        int iMax3 = Math.max(0, bVar.f28192c - i13);
        int iMax4 = Math.max(0, bVar.f28193d - i14);
        return (iMax == i11 && iMax2 == i12 && iMax3 == i13 && iMax4 == i14) ? bVar : m0.b.b(iMax, iMax2, iMax3, iMax4);
    }

    public static s1 g(View view, WindowInsets windowInsets) {
        windowInsets.getClass();
        s1 s1Var = new s1(windowInsets);
        if (view != null && view.isAttachedToWindow()) {
            WeakHashMap weakHashMap = q0.f41885a;
            s1 s1VarA = i0.a(view);
            q1 q1Var = s1Var.f41902a;
            q1Var.r(s1VarA);
            q1Var.d(view.getRootView());
        }
        return s1Var;
    }

    public final int a() {
        return this.f41902a.k().f28193d;
    }

    public final int b() {
        return this.f41902a.k().f28190a;
    }

    public final int c() {
        return this.f41902a.k().f28192c;
    }

    public final int d() {
        return this.f41902a.k().f28191b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof s1) {
            return Objects.equals(this.f41902a, ((s1) obj).f41902a);
        }
        return false;
    }

    public final WindowInsets f() {
        q1 q1Var = this.f41902a;
        if (q1Var instanceof l1) {
            return ((l1) q1Var).f41863c;
        }
        return null;
    }

    public final int hashCode() {
        q1 q1Var = this.f41902a;
        if (q1Var == null) {
            return 0;
        }
        return q1Var.hashCode();
    }

    public s1() {
        this.f41902a = new q1(this);
    }
}
