package uc;

import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class l0 extends n0 {
    public static n0 g(int i11) {
        if (i11 < 0) {
            return n0.f41262b;
        }
        return i11 > 0 ? n0.f41263c : n0.f41261a;
    }

    @Override // uc.n0
    public final n0 a(int i11, int i12) {
        return g(Integer.compare(i11, i12));
    }

    @Override // uc.n0
    public final n0 b(Object obj, Object obj2, Comparator comparator) {
        return g(comparator.compare(obj, obj2));
    }

    @Override // uc.n0
    public final n0 c(q0 q0Var, q0 q0Var2) {
        return g(q0Var.compareTo(q0Var2));
    }

    @Override // uc.n0
    public final n0 d(boolean z5, boolean z11) {
        return g(Boolean.compare(z5, z11));
    }

    @Override // uc.n0
    public final n0 e(boolean z5, boolean z11) {
        return g(Boolean.compare(z11, z5));
    }

    @Override // uc.n0
    public final int f() {
        return 0;
    }
}
