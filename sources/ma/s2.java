package ma;

import java.util.BitSet;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class s2 extends q2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final char[] f29054c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f29055d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f29056e;

    public s2(char[] cArr, long j11, boolean z5, String str) {
        super(str);
        this.f29054c = cArr;
        this.f29056e = j11;
        this.f29055d = z5;
    }

    @Override // ma.t0
    public final void j(BitSet bitSet) {
        int i11 = 0;
        if (this.f29055d) {
            bitSet.set(0);
        }
        while (true) {
            char[] cArr = this.f29054c;
            if (i11 >= cArr.length) {
                return;
            }
            char c8 = cArr[i11];
            if (c8 != 0) {
                bitSet.set(c8);
            }
            i11++;
        }
    }

    @Override // ma.t0
    public final boolean t(char c8) {
        if (c8 == 0) {
            return this.f29055d;
        }
        if (((this.f29056e >> c8) & 1) == 1) {
            int iRotateLeft = Integer.rotateLeft(11601 * c8, 15) * 461845907;
            char[] cArr = this.f29054c;
            int length = cArr.length - 1;
            int i11 = iRotateLeft & length;
            int i12 = i11;
            while (true) {
                char c11 = cArr[i12];
                if (c11 != 0) {
                    if (c11 == c8) {
                        return true;
                    }
                    i12 = (i12 + 1) & length;
                    if (i12 == i11) {
                        break;
                    }
                }
            }
        }
        return false;
    }
}
