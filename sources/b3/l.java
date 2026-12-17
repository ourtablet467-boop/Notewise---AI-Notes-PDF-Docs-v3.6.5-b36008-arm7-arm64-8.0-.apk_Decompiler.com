package b3;

import java.util.List;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class l implements f1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final uc.f1 f2220b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f2221c;

    public l(List list, List list2) {
        uc.c1 c1VarK = uc.f1.k();
        tc.b.e(list.size() == list2.size());
        for (int i11 = 0; i11 < list.size(); i11++) {
            c1VarK.d(new k((f1) list.get(i11), (List) list2.get(i11)));
        }
        this.f2220b = c1VarK.g();
        this.f2221c = -9223372036854775807L;
    }

    @Override // b3.f1
    public final long f() {
        int i11 = 0;
        long jMin = Long.MAX_VALUE;
        while (true) {
            uc.f1 f1Var = this.f2220b;
            if (i11 >= f1Var.size()) {
                break;
            }
            long jF = ((k) f1Var.get(i11)).f2206b.f();
            if (jF != Long.MIN_VALUE) {
                jMin = Math.min(jMin, jF);
            }
            i11++;
        }
        if (jMin == LongCompanionObject.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        return jMin;
    }

    @Override // b3.f1
    public final boolean l() {
        int i11 = 0;
        while (true) {
            uc.f1 f1Var = this.f2220b;
            if (i11 >= f1Var.size()) {
                return false;
            }
            if (((k) f1Var.get(i11)).f2206b.l()) {
                return true;
            }
            i11++;
        }
    }

    @Override // b3.f1
    public final boolean r(r2.j0 j0Var) {
        boolean zR;
        boolean z5 = false;
        do {
            long jF = f();
            if (jF == Long.MIN_VALUE) {
                return z5;
            }
            int i11 = 0;
            zR = false;
            while (true) {
                uc.f1 f1Var = this.f2220b;
                if (i11 >= f1Var.size()) {
                    break;
                }
                long jF2 = ((k) f1Var.get(i11)).f2206b.f();
                boolean z11 = jF2 != Long.MIN_VALUE && jF2 <= j0Var.f37423a;
                if (jF2 == jF || z11) {
                    zR |= ((k) f1Var.get(i11)).f2206b.r(j0Var);
                }
                i11++;
            }
            z5 |= zR;
        } while (zR);
        return z5;
    }

    @Override // b3.f1
    public final long t() {
        int i11 = 0;
        long jMin = Long.MAX_VALUE;
        long jMin2 = Long.MAX_VALUE;
        while (true) {
            uc.f1 f1Var = this.f2220b;
            if (i11 >= f1Var.size()) {
                break;
            }
            k kVar = (k) f1Var.get(i11);
            long jT = kVar.f2206b.t();
            uc.f1 f1Var2 = kVar.f2207c;
            if (f1Var2.contains(1) || f1Var2.contains(2) || f1Var2.contains(4)) {
                if (jT != Long.MIN_VALUE) {
                    jMin = Math.min(jMin, jT);
                }
            }
            if (jT != Long.MIN_VALUE) {
                jMin2 = Math.min(jMin2, jT);
            }
            i11++;
        }
        if (jMin != LongCompanionObject.MAX_VALUE) {
            this.f2221c = jMin;
            return jMin;
        }
        if (jMin2 == LongCompanionObject.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        long j11 = this.f2221c;
        return j11 != -9223372036854775807L ? j11 : jMin2;
    }

    @Override // b3.f1
    public final void x(long j11) {
        int i11 = 0;
        while (true) {
            uc.f1 f1Var = this.f2220b;
            if (i11 >= f1Var.size()) {
                return;
            }
            ((k) f1Var.get(i11)).x(j11);
            i11++;
        }
    }
}
