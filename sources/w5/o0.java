package w5;

import android.animation.Animator;
import android.view.View;
import android.view.ViewGroup;
import java.util.HashMap;
import r2.e1;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class o0 extends u {
    public static final String[] G = {"android:visibility:visibility", "android:visibility:parent"};
    public int F = 3;

    public static void R(d0 d0Var) {
        int visibility = d0Var.f43870b.getVisibility();
        HashMap map = d0Var.f43869a;
        map.put("android:visibility:visibility", Integer.valueOf(visibility));
        map.put("android:visibility:parent", d0Var.f43870b.getParent());
        int[] iArr = new int[2];
        d0Var.f43870b.getLocationOnScreen(iArr);
        map.put("android:visibility:screenLocation", iArr);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0075  */
    /* JADX WARN: Code duplicated, block: B:7:0x0044  */
    public static e1 S(d0 d0Var, d0 d0Var2) {
        e1 e1Var = new e1();
        e1Var.f37300a = false;
        e1Var.f37301b = false;
        if (d0Var != null) {
            HashMap map = d0Var.f43869a;
            if (map.containsKey("android:visibility:visibility")) {
                e1Var.f37302c = ((Integer) map.get("android:visibility:visibility")).intValue();
                e1Var.f37304e = (ViewGroup) map.get("android:visibility:parent");
            } else {
                e1Var.f37302c = -1;
                e1Var.f37304e = null;
            }
        } else {
            e1Var.f37302c = -1;
            e1Var.f37304e = null;
        }
        if (d0Var2 != null) {
            HashMap map2 = d0Var2.f43869a;
            if (map2.containsKey("android:visibility:visibility")) {
                e1Var.f37303d = ((Integer) map2.get("android:visibility:visibility")).intValue();
                e1Var.f37305f = (ViewGroup) map2.get("android:visibility:parent");
            } else {
                e1Var.f37303d = -1;
                e1Var.f37305f = null;
            }
        } else {
            e1Var.f37303d = -1;
            e1Var.f37305f = null;
        }
        if (d0Var != null && d0Var2 != null) {
            int i11 = e1Var.f37302c;
            int i12 = e1Var.f37303d;
            if (i11 != i12 || ((ViewGroup) e1Var.f37304e) != ((ViewGroup) e1Var.f37305f)) {
                if (i11 != i12) {
                    if (i11 == 0) {
                        e1Var.f37301b = false;
                        e1Var.f37300a = true;
                        return e1Var;
                    }
                    if (i12 == 0) {
                        e1Var.f37301b = true;
                        e1Var.f37300a = true;
                        return e1Var;
                    }
                } else {
                    if (((ViewGroup) e1Var.f37305f) == null) {
                        e1Var.f37301b = false;
                        e1Var.f37300a = true;
                        return e1Var;
                    }
                    if (((ViewGroup) e1Var.f37304e) == null) {
                        e1Var.f37301b = true;
                        e1Var.f37300a = true;
                        return e1Var;
                    }
                }
            }
            return e1Var;
        }
        if (d0Var == null && e1Var.f37303d == 0) {
            e1Var.f37301b = true;
            e1Var.f37300a = true;
            return e1Var;
        }
        if (d0Var2 == null && e1Var.f37302c == 0) {
            e1Var.f37301b = false;
            e1Var.f37300a = true;
        }
        return e1Var;
    }

    public abstract Animator T(ViewGroup viewGroup, View view, d0 d0Var);

    public abstract Animator U(ViewGroup viewGroup, View view, d0 d0Var, d0 d0Var2);

    @Override // w5.u
    public final void f(d0 d0Var) {
        R(d0Var);
    }

    @Override // w5.u
    public void i(d0 d0Var) {
        R(d0Var);
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:50:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:51:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:53:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:55:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:57:0x013e  */
    /* JADX WARN: Code duplicated, block: B:60:0x0147  */
    /* JADX WARN: Code duplicated, block: B:62:0x014b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:63:0x014d  */
    /* JADX WARN: Code duplicated, block: B:64:0x0155  */
    /* JADX WARN: Code duplicated, block: B:65:0x0172  */
    /* JADX WARN: Code duplicated, block: B:68:0x018e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:73:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:75:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:77:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:80:0x020f  */
    /* JADX WARN: Code duplicated, block: B:82:0x0225  */
    /* JADX WARN: Code duplicated, block: B:85:0x022d  */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x004b, code lost:
    
        if (S(r(r4, false), v(r4, false)).f37300a != false) goto L9;
     */
    @Override // w5.u
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.animation.Animator n(android.view.ViewGroup r24, w5.d0 r25, w5.d0 r26) {
        /*
            Method dump skipped, instruction units count: 714
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: w5.o0.n(android.view.ViewGroup, w5.d0, w5.d0):android.animation.Animator");
    }

    @Override // w5.u
    public final String[] u() {
        return G;
    }

    @Override // w5.u
    public final boolean y(d0 d0Var, d0 d0Var2) {
        if ((d0Var != null || d0Var2 != null) && (d0Var == null || d0Var2 == null || d0Var2.f43869a.containsKey("android:visibility:visibility") == d0Var.f43869a.containsKey("android:visibility:visibility"))) {
            e1 e1VarS = S(d0Var, d0Var2);
            if (!e1VarS.f37300a || (e1VarS.f37302c != 0 && e1VarS.f37303d != 0)) {
            }
            return true;
        }
        return false;
    }
}
