package c4;

import android.util.Pair;
import j3.a0;
import j3.y;
import n2.d0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class c implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long[] f4034a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long[] f4035b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f4036c;

    public c(long j11, long[] jArr, long[] jArr2) {
        this.f4034a = jArr;
        this.f4035b = jArr2;
        if (j11 == -9223372036854775807L) {
            j11 = d0.K(jArr2[jArr2.length - 1]);
        }
        this.f4036c = j11;
    }

    public static Pair h(long j11, long[] jArr, long[] jArr2) {
        int iE = d0.e(jArr, j11, true);
        long j12 = jArr[iE];
        long j13 = jArr2[iE];
        int i11 = iE + 1;
        if (i11 == jArr.length) {
            return Pair.create(Long.valueOf(j12), Long.valueOf(j13));
        }
        long j14 = jArr[i11];
        return Pair.create(Long.valueOf(j11), Long.valueOf(((long) ((j14 == j12 ? 0.0d : (j11 - j12) / (j14 - j12)) * (jArr2[i11] - j13))) + j13));
    }

    @Override // c4.h
    public final long a(long j11) {
        return d0.K(((Long) h(j11, this.f4034a, this.f4035b).second).longValue());
    }

    @Override // c4.h
    public final long b() {
        return -1L;
    }

    @Override // j3.z
    public final boolean c() {
        return true;
    }

    @Override // j3.z
    public final y e(long j11) {
        Pair pairH = h(d0.W(d0.i(j11, 0L, this.f4036c)), this.f4035b, this.f4034a);
        a0 a0Var = new a0(d0.K(((Long) pairH.first).longValue()), ((Long) pairH.second).longValue());
        return new y(a0Var, a0Var);
    }

    @Override // c4.h
    public final int f() {
        return -2147483647;
    }

    @Override // j3.z
    public final long g() {
        return this.f4036c;
    }
}
