package na;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class rg {
    public static float a(float f10, float f11, float f12, float f13, float f14, float f15) {
        float f16 = f14 - f10;
        float f17 = f12 + f16;
        return f17 - Math.min(Math.max(0.0f, Math.max(0.0f, ((f15 - f14) + f17) - f13) - Math.max(0.0f, f15 - f11)), Math.max(0.0f, f16));
    }
}
