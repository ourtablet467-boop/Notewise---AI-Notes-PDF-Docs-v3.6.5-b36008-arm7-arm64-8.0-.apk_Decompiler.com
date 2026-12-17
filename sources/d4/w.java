package d4;

import n2.d0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t f16543a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f16544b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long[] f16545c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int[] f16546d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f16547e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long[] f16548f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int[] f16549g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int[] f16550h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f16551i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f16552j;

    public w(t tVar, long[] jArr, int[] iArr, int i11, long[] jArr2, int[] iArr2, int[] iArr3, boolean z5, long j11, int i12) {
        tc.b.e(iArr.length == jArr2.length);
        tc.b.e(jArr.length == jArr2.length);
        tc.b.e(iArr2.length == jArr2.length);
        this.f16543a = tVar;
        this.f16545c = jArr;
        this.f16546d = iArr;
        this.f16547e = i11;
        this.f16548f = jArr2;
        this.f16549g = iArr2;
        this.f16550h = iArr3;
        this.f16552j = z5;
        this.f16551i = j11;
        this.f16544b = i12;
        if (iArr2.length > 0) {
            int length = iArr2.length - 1;
            iArr2[length] = iArr2[length] | 536870912;
        }
    }

    public final int a(long j11) {
        long[] jArr = this.f16548f;
        if (jArr.length <= 0) {
            return -1;
        }
        int i11 = 0;
        if (this.f16552j) {
            return d0.e(jArr, j11, false);
        }
        int[] iArr = this.f16550h;
        int length = iArr.length - 1;
        int i12 = -1;
        while (i11 <= length) {
            int iC = n2.q.c(length, i11, 2, i11);
            if (jArr[iArr[iC]] <= j11) {
                i11 = iC + 1;
                i12 = iC;
            } else {
                length = iC - 1;
            }
        }
        if (i12 == -1) {
            return -1;
        }
        long j12 = jArr[iArr[i12]];
        if (j12 == j11) {
            while (i12 > 0 && jArr[iArr[i12 - 1]] == j12) {
                i12--;
            }
        }
        return iArr[i12];
    }

    public final int b(long j11) {
        long[] jArr = this.f16548f;
        if (jArr.length <= 0) {
            return -1;
        }
        if (this.f16552j) {
            return d0.b(jArr, j11, true);
        }
        int[] iArr = this.f16550h;
        int length = iArr.length - 1;
        int i11 = 0;
        int i12 = -1;
        while (i11 <= length) {
            int iC = n2.q.c(length, i11, 2, i11);
            if (jArr[iArr[iC]] >= j11) {
                length = iC - 1;
                i12 = iC;
            } else {
                i11 = iC + 1;
            }
        }
        if (i12 == -1) {
            return -1;
        }
        long j12 = jArr[iArr[i12]];
        if (j12 == j11) {
            while (i12 < iArr.length - 1) {
                int i13 = i12 + 1;
                if (jArr[iArr[i13]] != j12) {
                    break;
                }
                i12 = i13;
            }
        }
        return iArr[i12];
    }
}
