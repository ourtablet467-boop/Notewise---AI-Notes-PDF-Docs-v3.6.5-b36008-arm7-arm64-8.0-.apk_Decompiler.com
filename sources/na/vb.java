package na;

import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class vb {
    public static void a(Drawable drawable, int i11) {
        drawable.setTint(i11);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.graphics.drawable.Drawable] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    public static Drawable b(Drawable drawable) {
        Object obj = drawable;
        boolean z5 = obj instanceof n0.a;
        ?? r11 = obj;
        if (z5) {
            ((n0.b) ((n0.a) obj)).getClass();
            r11 = 0;
        }
        return r11;
    }
}
