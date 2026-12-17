package oa;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class ub {
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static final int a(int i11, int i12, int i13) {
        if (i13 > 0) {
            if (i11 < i12) {
                int i14 = i12 % i13;
                if (i14 < 0) {
                    i14 += i13;
                }
                int i15 = i11 % i13;
                if (i15 < 0) {
                    i15 += i13;
                }
                int i16 = (i14 - i15) % i13;
                if (i16 < 0) {
                    i16 += i13;
                }
                return i12 - i16;
            }
        } else {
            if (i13 >= 0) {
                throw new IllegalArgumentException("Step is zero.");
            }
            if (i11 > i12) {
                int i17 = -i13;
                int i18 = i11 % i17;
                if (i18 < 0) {
                    i18 += i17;
                }
                int i19 = i12 % i17;
                if (i19 < 0) {
                    i19 += i17;
                }
                int i21 = (i18 - i19) % i17;
                if (i21 < 0) {
                    i21 += i17;
                }
                return i21 + i12;
            }
        }
        return i12;
    }
}
