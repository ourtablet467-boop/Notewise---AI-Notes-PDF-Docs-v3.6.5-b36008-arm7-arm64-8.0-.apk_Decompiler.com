package la;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class x6 {
    public static float[] a(float f10, cy.y6 y6Var) {
        float[] fArrB = b(f10, y6Var);
        if (fArrB == null) {
            return null;
        }
        float[] fArr = new float[fArrB.length];
        for (int i11 = 0; i11 < fArrB.length; i11++) {
            if (i11 == 0) {
                fArr[i11] = fArrB[i11];
            } else {
                fArr[i11] = fArrB[i11] + fArr[i11 - 1];
            }
        }
        return fArr;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public static float[] b(float f10, cy.y6 y6Var) {
        switch (y6Var) {
            case LINE_TYPE_UNKNOWN:
            case LINE_TYPE_SOLID:
            case UNRECOGNIZED:
                return null;
            case LINE_TYPE_DOT:
                return new float[]{0.1f, (f10 * 2.0f) - 0.1f};
            case f16271f:
                return new float[]{4.0f * f10, f10 * 2.0f};
            case LINE_TYPE_SPARSE_DASH:
                return new float[]{2.0f * f10, f10 * 4.0f};
            case LINE_TYPE_DOT_DASH:
                float f11 = 2.0f * f10;
                return new float[]{0.1f, f11, (f10 * 4.0f) - 0.1f, f11};
            case LINE_TYPE_SHORT_LONG_DASH:
                float f12 = 2.0f * f10;
                return new float[]{f12, f12, f10 * 6.0f, f12};
            default:
                throw new IncompatibleClassChangeError();
        }
    }

    public static boolean c(float f10, float[] fArr) {
        if (fArr == null) {
            return true;
        }
        float f11 = f10 % fArr[fArr.length - 1];
        for (int i11 = 0; i11 < fArr.length; i11++) {
            if (f11 < fArr[i11]) {
                return i11 % 2 == 0;
            }
        }
        return true;
    }
}
