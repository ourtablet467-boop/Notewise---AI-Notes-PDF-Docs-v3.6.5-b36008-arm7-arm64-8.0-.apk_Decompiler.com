package a7;

import java.util.Arrays;
import la.b8;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float[] f117a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f118b;

    public c(float[] fArr, int[] iArr) {
        this.f117a = fArr;
        this.f118b = iArr;
    }

    public final void a(c cVar) {
        int i11 = 0;
        while (true) {
            int[] iArr = cVar.f118b;
            if (i11 >= iArr.length) {
                return;
            }
            this.f117a[i11] = cVar.f117a[i11];
            this.f118b[i11] = iArr[i11];
            i11++;
        }
    }

    public final c b(float[] fArr) {
        int iC;
        int[] iArr = new int[fArr.length];
        for (int i11 = 0; i11 < fArr.length; i11++) {
            float f10 = fArr[i11];
            float[] fArr2 = this.f117a;
            int iBinarySearch = Arrays.binarySearch(fArr2, f10);
            int[] iArr2 = this.f118b;
            if (iBinarySearch >= 0) {
                iC = iArr2[iBinarySearch];
            } else {
                int i12 = -(iBinarySearch + 1);
                if (i12 == 0) {
                    iC = iArr2[0];
                } else if (i12 == iArr2.length - 1) {
                    iC = iArr2[iArr2.length - 1];
                } else {
                    int i13 = i12 - 1;
                    float f11 = fArr2[i13];
                    iC = b8.c(iArr2[i13], (f10 - f11) / (fArr2[i12] - f11), iArr2[i12]);
                }
            }
            iArr[i11] = iC;
        }
        return new c(fArr, iArr);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && c.class == obj.getClass()) {
            c cVar = (c) obj;
            if (Arrays.equals(this.f117a, cVar.f117a) && Arrays.equals(this.f118b, cVar.f118b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f118b) + (Arrays.hashCode(this.f117a) * 31);
    }
}
