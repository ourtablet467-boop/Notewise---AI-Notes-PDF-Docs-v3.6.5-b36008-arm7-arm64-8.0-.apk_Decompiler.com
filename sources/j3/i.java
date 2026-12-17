package j3;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class i implements z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f24611a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f24612b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long[] f24613c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long[] f24614d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long[] f24615e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f24616f;

    public i(int[] iArr, long[] jArr, long[] jArr2, long[] jArr3) {
        this.f24612b = iArr;
        this.f24613c = jArr;
        this.f24614d = jArr2;
        this.f24615e = jArr3;
        int length = iArr.length;
        this.f24611a = length;
        if (length > 0) {
            this.f24616f = jArr2[length - 1] + jArr3[length - 1];
        } else {
            this.f24616f = 0L;
        }
    }

    @Override // j3.z
    public final boolean c() {
        return true;
    }

    @Override // j3.z
    public final y e(long j11) {
        long[] jArr = this.f24615e;
        int iE = n2.d0.e(jArr, j11, true);
        long j12 = jArr[iE];
        long[] jArr2 = this.f24613c;
        a0 a0Var = new a0(j12, jArr2[iE]);
        if (j12 >= j11 || iE == this.f24611a - 1) {
            return new y(a0Var, a0Var);
        }
        int i11 = iE + 1;
        return new y(a0Var, new a0(jArr[i11], jArr2[i11]));
    }

    @Override // j3.z
    public final long g() {
        return this.f24616f;
    }

    public final String toString() {
        return "ChunkIndex(length=" + this.f24611a + ", sizes=" + Arrays.toString(this.f24612b) + ", offsets=" + Arrays.toString(this.f24613c) + ", timeUs=" + Arrays.toString(this.f24615e) + ", durationsUs=" + Arrays.toString(this.f24614d) + ")";
    }
}
