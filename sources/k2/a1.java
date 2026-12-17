package k2;

import uc.w3;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a1 f25442b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final uc.f1 f25443a;

    static {
        int i11 = uc.f1.f41183c;
        f25442b = new a1(w3.f41348e);
        n2.d0.F(0);
    }

    public a1(uc.f1 f1Var) {
        this.f25443a = uc.f1.n(f1Var);
    }

    public final boolean a(int i11) {
        int i12 = 0;
        while (true) {
            uc.f1 f1Var = this.f25443a;
            if (i12 >= f1Var.size()) {
                return false;
            }
            z0 z0Var = (z0) f1Var.get(i12);
            for (boolean z5 : z0Var.f25721e) {
                if (z5) {
                    if (z0Var.f25718b.f25651c != i11) {
                        break;
                    }
                    return true;
                }
            }
            i12++;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || a1.class != obj.getClass()) {
            return false;
        }
        return this.f25443a.equals(((a1) obj).f25443a);
    }

    public final int hashCode() {
        return this.f25443a.hashCode();
    }
}
