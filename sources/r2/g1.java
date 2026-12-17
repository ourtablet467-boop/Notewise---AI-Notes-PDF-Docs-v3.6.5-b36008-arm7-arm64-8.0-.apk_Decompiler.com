package r2;

import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class g1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final g1 f37368c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final g1 f37369d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final g1 f37370e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f37371a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f37372b;

    static {
        g1 g1Var = new g1(0L, 0L);
        f37368c = g1Var;
        new g1(LongCompanionObject.MAX_VALUE, LongCompanionObject.MAX_VALUE);
        f37369d = new g1(LongCompanionObject.MAX_VALUE, 0L);
        new g1(0L, LongCompanionObject.MAX_VALUE);
        f37370e = g1Var;
    }

    public g1(long j11, long j12) {
        boolean z5 = false;
        tc.b.e(j11 >= 0);
        tc.b.e(j12 >= 0 ? true : z5);
        this.f37371a = j11;
        this.f37372b = j12;
    }

    /* JADX WARN: Code duplicated, block: B:48:0x0086 A[RETURN] */
    public final long a(long j11, long j12, long j13) {
        long j14 = this.f37371a;
        long j15 = this.f37372b;
        if (j14 == 0 && j15 == 0) {
            return j11;
        }
        String str = n2.d0.f29648a;
        long j16 = j11 - j14;
        long j17 = (((j14 ^ j11) > 0L ? 1 : ((j14 ^ j11) == 0L ? 0 : -1)) >= 0) | (((j11 ^ j16) > 0L ? 1 : ((j11 ^ j16) == 0L ? 0 : -1)) >= 0) ? j16 : ((j16 >>> 63) ^ 1) + LongCompanionObject.MAX_VALUE;
        if ((j17 == Long.MIN_VALUE && j16 != Long.MIN_VALUE) || (j17 == LongCompanionObject.MAX_VALUE && j16 != LongCompanionObject.MAX_VALUE)) {
            j17 = Long.MIN_VALUE;
        }
        long jA = n2.d0.a(j11, j15);
        boolean z5 = j17 <= j12 && j12 <= jA;
        boolean z11 = j17 <= j13 && j13 <= jA;
        if (z5 && z11) {
            if (Math.abs(j12 - j11) <= Math.abs(j13 - j11)) {
                return j12;
            }
            return j13;
        }
        if (!z5) {
            if (z11) {
                return j13;
            }
            return j17;
        }
        return j12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && g1.class == obj.getClass()) {
            g1 g1Var = (g1) obj;
            if (this.f37371a == g1Var.f37371a && this.f37372b == g1Var.f37372b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((int) this.f37371a) * 31) + ((int) this.f37372b);
    }
}
