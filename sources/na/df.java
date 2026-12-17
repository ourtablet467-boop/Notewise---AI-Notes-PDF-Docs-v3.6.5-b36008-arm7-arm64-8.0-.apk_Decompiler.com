package na;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class df {
    public static float a(float f10, float f11, float f12, boolean z5) {
        float f13 = f10 * f11;
        float f14 = f13 / 8.0f;
        boolean z11 = false;
        boolean z12 = z5 && f12 < f11 / 4.0f;
        if (f12 < f14) {
            z11 = true;
        }
        if (z12) {
            return f11;
        }
        if (z11) {
            f13 /= 2.0f;
        }
        return f13;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0085  */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public static void b(float[] fArr, cy.a8 a8Var, int i11) {
        float fSqrt;
        int iOrdinal;
        float fSqrt2;
        if (fArr.length != 6) {
            return;
        }
        int iOrdinal2 = a8Var.ordinal();
        if (iOrdinal2 != 0 && iOrdinal2 != 1) {
            if (iOrdinal2 == 2 || iOrdinal2 == 3) {
                fSqrt = (float) (((Math.sqrt(3.0d) * 4.0d) / 3.0d) * ((double) i11));
            } else if (iOrdinal2 != 4) {
                throw new IncompatibleClassChangeError();
            }
            iOrdinal = a8Var.ordinal();
            if (iOrdinal == 0 && iOrdinal != 1) {
                if (iOrdinal == 2) {
                    fSqrt2 = (float) (Math.sqrt(3.0d) * ((double) i11));
                } else if (iOrdinal == 3) {
                    fSqrt2 = (float) ((Math.sqrt(3.0d) / 3.0d) * ((double) i11));
                } else if (iOrdinal != 4) {
                    throw new IncompatibleClassChangeError();
                }
                fArr[0] = 0.0f;
                float f10 = i11;
                fArr[1] = f10;
                fArr[2] = fSqrt2;
                fArr[3] = 0.0f;
                fArr[4] = fSqrt;
                fArr[5] = f10;
            }
            fArr[0] = 0.0f;
            float f11 = i11;
            fArr[1] = f11;
            fArr[2] = fSqrt2;
            fArr[3] = 0.0f;
            fArr[4] = fSqrt;
            fArr[5] = f11;
        }
        fSqrt = i11 * 2;
        iOrdinal = a8Var.ordinal();
        fSqrt2 = iOrdinal == 0 ? i11 : i11;
        fArr[0] = 0.0f;
        float f12 = i11;
        fArr[1] = f12;
        fArr[2] = fSqrt2;
        fArr[3] = 0.0f;
        fArr[4] = fSqrt;
        fArr[5] = f12;
    }
}
