package x60;

import org.opencv.core.Mat;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class c extends Mat {
    public final d[] o() {
        int iM = (int) m();
        d[] dVarArr = new d[iM];
        if (iM != 0) {
            int[] iArr = new int[iM * 2];
            f(iArr);
            for (int i11 = 0; i11 < iM; i11++) {
                int i12 = i11 * 2;
                dVarArr[i11] = new d(iArr[i12], iArr[i12 + 1]);
            }
        }
        return dVarArr;
    }
}
