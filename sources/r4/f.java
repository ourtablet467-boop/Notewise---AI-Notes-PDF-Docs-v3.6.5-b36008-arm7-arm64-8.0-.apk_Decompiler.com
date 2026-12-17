package r4;

import j3.a0;
import j3.y;
import j3.z;
import java.math.RoundingMode;
import n2.d0;
import o2.r;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class f implements z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r f37671a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f37672b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f37673c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f37674d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f37675e;

    public f(r rVar, int i11, long j11, long j12) {
        this.f37671a = rVar;
        this.f37672b = i11;
        this.f37673c = j11;
        long j13 = (j12 - j11) / ((long) rVar.f31422c);
        this.f37674d = j13;
        this.f37675e = h(j13);
    }

    @Override // j3.z
    public final boolean c() {
        return true;
    }

    @Override // j3.z
    public final y e(long j11) {
        r rVar = this.f37671a;
        long j12 = (((long) rVar.f31421b) * j11) / (((long) this.f37672b) * 1000000);
        long j13 = this.f37674d;
        long jI = d0.i(j12, 0L, j13 - 1);
        long j14 = ((long) rVar.f31422c) * jI;
        long j15 = this.f37673c;
        long jH = h(jI);
        a0 a0Var = new a0(jH, j14 + j15);
        if (jH >= j11 || jI == j13 - 1) {
            return new y(a0Var, a0Var);
        }
        long j16 = jI + 1;
        return new y(a0Var, new a0(h(j16), (((long) rVar.f31422c) * j16) + j15));
    }

    @Override // j3.z
    public final long g() {
        return this.f37675e;
    }

    public final long h(long j11) {
        long j12 = j11 * ((long) this.f37672b);
        long j13 = this.f37671a.f31421b;
        String str = d0.f29648a;
        return d0.R(j12, 1000000L, j13, RoundingMode.DOWN);
    }
}
