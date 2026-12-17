package p;

import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class q0 {
    public static int a(TextView textView) {
        return textView.getAutoSizeStepGranularity();
    }

    public static void b(TextView textView, int i11, int i12, int i13, int i14) {
        textView.setAutoSizeTextTypeUniformWithConfiguration(i11, i12, i13, i14);
    }

    public static void c(TextView textView, int[] iArr, int i11) {
        textView.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i11);
    }

    public static boolean d(TextView textView, String str) {
        return textView.setFontVariationSettings(str);
    }
}
