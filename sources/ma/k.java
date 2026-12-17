package ma;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object[] f28772a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f28773b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f28774c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object[] f28775d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f28776e;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static int b(int i11, int i12) {
        if (i12 < 0) {
            throw new IllegalArgumentException("cannot store more than Integer.MAX_VALUE elements");
        }
        if (i12 <= i11) {
            return i11;
        }
        int i13 = i11 + (i11 >> 1) + 1;
        if (i13 < i12) {
            int iHighestOneBit = Integer.highestOneBit(i12 - 1);
            i13 = iHighestOneBit + iHighestOneBit;
        }
        if (i13 < 0) {
            i13 = Integer.MAX_VALUE;
        }
        return i13;
    }

    public final void a(Object obj) {
        int length = this.f28772a.length;
        int iB = b(length, this.f28773b + 1);
        if (iB > length || this.f28774c) {
            this.f28772a = Arrays.copyOf(this.f28772a, iB);
            this.f28774c = false;
        }
        Object[] objArr = this.f28772a;
        int i11 = this.f28773b;
        this.f28773b = i11 + 1;
        objArr[i11] = obj;
    }
}
