package la;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class b8 {
    public static float a(float f10) {
        return f10 <= 0.04045f ? f10 / 12.92f : (float) Math.pow((f10 + 0.055f) / 1.055f, 2.4000000953674316d);
    }

    public static float b(float f10) {
        return f10 <= 0.0031308f ? f10 * 12.92f : (float) ((Math.pow(f10, 0.4166666567325592d) * 1.0549999475479126d) - 0.054999999701976776d);
    }

    public static int c(int i11, float f10, int i12) {
        if (i11 == i12 || f10 <= 0.0f) {
            return i11;
        }
        if (f10 >= 1.0f) {
            return i12;
        }
        float f11 = ((i11 >> 24) & 255) / 255.0f;
        float fA = a(((i11 >> 16) & 255) / 255.0f);
        float fA2 = a(((i11 >> 8) & 255) / 255.0f);
        float fA3 = a((i11 & 255) / 255.0f);
        float fA4 = a(((i12 >> 16) & 255) / 255.0f);
        float fA5 = a(((i12 >> 8) & 255) / 255.0f);
        float fA6 = a((i12 & 255) / 255.0f);
        float fS = k2.a.S(((i12 >> 24) & 255) / 255.0f, f11, f10, f11);
        float fS2 = k2.a.S(fA4, fA, f10, fA);
        float fS3 = k2.a.S(fA5, fA2, f10, fA2);
        float fS4 = k2.a.S(fA6, fA3, f10, fA3);
        float fB = b(fS2) * 255.0f;
        float fB2 = b(fS3) * 255.0f;
        return Math.round(b(fS4) * 255.0f) | (Math.round(fB) << 16) | (Math.round(fS * 255.0f) << 24) | (Math.round(fB2) << 8);
    }
}
