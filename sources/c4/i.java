package c4;

import j3.a0;
import j3.y;
import n2.d0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class i implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long[] f4062a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long[] f4063b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f4064c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f4065d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f4066e;

    public i(long[] jArr, long[] jArr2, long j11, long j12, long j13, int i11) {
        this.f4062a = jArr;
        this.f4063b = jArr2;
        this.f4064c = j11;
        this.f4065d = j13;
        this.f4066e = i11;
    }

    @Override // c4.h
    public final long a(long j11) {
        return this.f4062a[d0.e(this.f4063b, j11, true)];
    }

    @Override // c4.h
    public final long b() {
        return this.f4065d;
    }

    @Override // j3.z
    public final boolean c() {
        return true;
    }

    @Override // j3.z
    public final y e(long j11) {
        long[] jArr = this.f4062a;
        int iE = d0.e(jArr, j11, true);
        long j12 = jArr[iE];
        long[] jArr2 = this.f4063b;
        a0 a0Var = new a0(j12, jArr2[iE]);
        if (j12 >= j11 || iE == jArr.length - 1) {
            return new y(a0Var, a0Var);
        }
        int i11 = iE + 1;
        return new y(a0Var, new a0(jArr[i11], jArr2[i11]));
    }

    @Override // c4.h
    public final int f() {
        return this.f4066e;
    }

    @Override // j3.z
    public final long g() {
        return this.f4064c;
    }
}
