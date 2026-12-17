package k2;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f25717a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final u0 f25718b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f25719c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int[] f25720d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean[] f25721e;

    static {
        n2.d0.F(0);
        n2.d0.F(1);
        n2.d0.F(3);
        n2.d0.F(4);
    }

    public z0(u0 u0Var, boolean z5, int[] iArr, boolean[] zArr) {
        int i11 = u0Var.f25649a;
        this.f25717a = i11;
        boolean z11 = false;
        tc.b.e(i11 == iArr.length && i11 == zArr.length);
        this.f25718b = u0Var;
        if (z5 && i11 > 1) {
            z11 = true;
        }
        this.f25719c = z11;
        this.f25720d = (int[]) iArr.clone();
        this.f25721e = (boolean[]) zArr.clone();
    }

    public final boolean a(int i11) {
        return this.f25720d[i11] == 4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && z0.class == obj.getClass()) {
            z0 z0Var = (z0) obj;
            if (this.f25719c == z0Var.f25719c && this.f25718b.equals(z0Var.f25718b) && Arrays.equals(this.f25720d, z0Var.f25720d) && Arrays.equals(this.f25721e, z0Var.f25721e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f25721e) + ((Arrays.hashCode(this.f25720d) + (((this.f25718b.hashCode() * 31) + (this.f25719c ? 1 : 0)) * 31)) * 31);
    }
}
