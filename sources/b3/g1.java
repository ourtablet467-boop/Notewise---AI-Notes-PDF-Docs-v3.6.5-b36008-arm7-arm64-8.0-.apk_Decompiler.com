package b3;

import java.util.Arrays;
import java.util.Random;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Random f2176a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f2177b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int[] f2178c;

    public g1() {
        this(new Random());
    }

    public final g1 a(int i11, int i12) {
        int[] iArr;
        Random random;
        int[] iArr2 = new int[i12];
        int[] iArr3 = new int[i12];
        int i13 = 0;
        while (true) {
            iArr = this.f2177b;
            random = this.f2176a;
            if (i13 >= i12) {
                break;
            }
            iArr2[i13] = random.nextInt(iArr.length + 1);
            int i14 = i13 + 1;
            int iNextInt = random.nextInt(i14);
            iArr3[i13] = iArr3[iNextInt];
            iArr3[iNextInt] = i13 + i11;
            i13 = i14;
        }
        Arrays.sort(iArr2);
        int[] iArr4 = new int[iArr.length + i12];
        int i15 = 0;
        int i16 = 0;
        for (int i17 = 0; i17 < iArr.length + i12; i17++) {
            if (i15 >= i12 || i16 != iArr2[i15]) {
                int i18 = i16 + 1;
                int i19 = iArr[i16];
                iArr4[i17] = i19;
                if (i19 >= i11) {
                    iArr4[i17] = i19 + i12;
                }
                i16 = i18;
            } else {
                iArr4[i17] = iArr3[i15];
                i15++;
            }
        }
        return new g1(iArr4, new Random(random.nextLong()));
    }

    public g1(int[] iArr, Random random) {
        this.f2177b = iArr;
        this.f2176a = random;
        this.f2178c = new int[iArr.length];
        for (int i11 = 0; i11 < iArr.length; i11++) {
            this.f2178c[iArr[i11]] = i11;
        }
    }

    public g1(Random random) {
        this(new int[0], random);
    }
}
