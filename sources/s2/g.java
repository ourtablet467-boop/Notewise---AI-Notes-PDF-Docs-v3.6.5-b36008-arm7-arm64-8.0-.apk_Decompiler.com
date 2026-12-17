package s2;

import b3.b0;
import k2.s0;
import k2.t0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f38868a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f38869b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f38870c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b0 f38871d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f38872e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f38873f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ h f38874g;

    public g(h hVar, String str, int i11, b0 b0Var) {
        this.f38874g = hVar;
        this.f38868a = str;
        this.f38869b = i11;
        this.f38870c = b0Var == null ? -1L : b0Var.f2106d;
        if (b0Var != null && b0Var.b()) {
            this.f38871d = b0Var;
        }
    }

    public final boolean a(a aVar) {
        b0 b0Var = aVar.f38848d;
        t0 t0Var = aVar.f38846b;
        if (b0Var != null) {
            long j11 = this.f38870c;
            if (j11 != -1) {
                if (b0Var.f2106d <= j11) {
                    b0 b0Var2 = this.f38871d;
                    if (b0Var2 != null) {
                        int i11 = b0Var2.f2104b;
                        int iB = t0Var.b(b0Var.f2103a);
                        int iB2 = t0Var.b(b0Var2.f2103a);
                        if (b0Var.f2106d >= b0Var2.f2106d && iB >= iB2) {
                            if (iB <= iB2) {
                                if (b0Var.b()) {
                                    int i12 = b0Var.f2104b;
                                    int i13 = b0Var.f2105c;
                                    if (i12 <= i11) {
                                        if (i12 == i11 && i13 > b0Var2.f2105c) {
                                        }
                                    }
                                } else {
                                    int i14 = b0Var.f2107e;
                                    if (i14 != -1) {
                                        if (i14 > i11) {
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                return true;
            }
        } else if (this.f38869b != aVar.f38847c) {
            return true;
        }
        return false;
    }

    public final boolean b(t0 t0Var, t0 t0Var2) {
        b0 b0Var;
        int i11 = this.f38869b;
        if (i11 < t0Var.o()) {
            h hVar = this.f38874g;
            s0 s0Var = hVar.f38877a;
            t0Var.n(i11, s0Var);
            int i12 = s0Var.f25618n;
            while (true) {
                if (i12 > s0Var.f25619o) {
                    i11 = -1;
                    break;
                }
                int iB = t0Var2.b(t0Var.l(i12));
                if (iB != -1) {
                    i11 = t0Var2.f(iB, hVar.f38878b, false).f25574c;
                    break;
                }
                i12++;
            }
        } else if (i11 >= t0Var2.o()) {
            i11 = -1;
            break;
        }
        this.f38869b = i11;
        return i11 != -1 && ((b0Var = this.f38871d) == null || t0Var2.b(b0Var.f2103a) != -1);
    }
}
