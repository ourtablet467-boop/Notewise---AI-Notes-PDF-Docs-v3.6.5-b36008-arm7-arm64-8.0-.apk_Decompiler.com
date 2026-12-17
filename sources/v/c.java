package v;

import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class c extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final double f41788a = Math.cos(Math.toRadians(45.0d));

    public static float a(float f10, float f11, boolean z5) {
        if (z5) {
            f10 = (float) (((1.0d - f41788a) * ((double) f11)) + ((double) f10));
        }
        return f10;
    }

    public static float b(float f10, float f11, boolean z5) {
        if (!z5) {
            return f10 * 1.5f;
        }
        return (float) (((1.0d - f41788a) * ((double) f11)) + ((double) (f10 * 1.5f)));
    }
}
