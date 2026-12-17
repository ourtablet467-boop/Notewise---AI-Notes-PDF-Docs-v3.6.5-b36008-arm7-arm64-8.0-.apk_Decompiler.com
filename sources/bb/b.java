package bb;

import android.animation.TypeEvaluator;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class b implements TypeEvaluator {
    public static Integer a(float f10, Integer num, Integer num2) {
        int iIntValue = num.intValue();
        float f11 = ((iIntValue >> 24) & 255) / 255.0f;
        float f12 = ((iIntValue >> 16) & 255) / 255.0f;
        float f13 = ((iIntValue >> 8) & 255) / 255.0f;
        float f14 = (iIntValue & 255) / 255.0f;
        int iIntValue2 = num2.intValue();
        float fPow = (float) Math.pow(f12, 2.2d);
        float fPow2 = (float) Math.pow(f13, 2.2d);
        float fPow3 = (float) Math.pow(f14, 2.2d);
        float fPow4 = (float) Math.pow(((iIntValue2 >> 16) & 255) / 255.0f, 2.2d);
        float fPow5 = (float) Math.pow(((iIntValue2 >> 8) & 255) / 255.0f, 2.2d);
        float fPow6 = (float) Math.pow((iIntValue2 & 255) / 255.0f, 2.2d);
        float fS = k2.a.S(((iIntValue2 >> 24) & 255) / 255.0f, f11, f10, f11);
        float fS2 = k2.a.S(fPow4, fPow, f10, fPow);
        float fS3 = k2.a.S(fPow5, fPow2, f10, fPow2);
        float fS4 = k2.a.S(fPow6, fPow3, f10, fPow3);
        float fPow7 = ((float) Math.pow(fS2, 0.45454545454545453d)) * 255.0f;
        float fPow8 = ((float) Math.pow(fS3, 0.45454545454545453d)) * 255.0f;
        return Integer.valueOf(Math.round(((float) Math.pow(fS4, 0.45454545454545453d)) * 255.0f) | (Math.round(fPow7) << 16) | (Math.round(fS * 255.0f) << 24) | (Math.round(fPow8) << 8));
    }
}
