package p;

import android.R;
import android.graphics.Insets;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import java.lang.reflect.InvocationTargetException;
import na.vb;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class i1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f33813a = {R.attr.state_checked};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f33814b = new int[0];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Rect f33815c = new Rect();

    public static void a(Drawable drawable) {
        String name = drawable.getClass().getName();
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 29 && i11 < 31 && "android.graphics.drawable.ColorStateListDrawable".equals(name)) {
            int[] state = drawable.getState();
            if (state == null || state.length == 0) {
                drawable.setState(f33813a);
            } else {
                drawable.setState(f33814b);
            }
            drawable.setState(state);
        }
    }

    public static Rect b(Drawable drawable) {
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 29) {
            Insets insetsA = h1.a(drawable);
            return new Rect(insetsA.left, insetsA.top, insetsA.right, insetsA.bottom);
        }
        Drawable drawableB = vb.b(drawable);
        if (i11 >= 29) {
            boolean z5 = g1.f33792a;
        } else if (g1.f33792a) {
            try {
                Object objInvoke = g1.f33793b.invoke(drawableB, null);
                if (objInvoke != null) {
                    return new Rect(g1.f33794c.getInt(objInvoke), g1.f33795d.getInt(objInvoke), g1.f33796e.getInt(objInvoke), g1.f33797f.getInt(objInvoke));
                }
            } catch (IllegalAccessException | InvocationTargetException unused) {
            }
        }
        return f33815c;
    }

    public static PorterDuff.Mode c(int i11, PorterDuff.Mode mode) {
        if (i11 == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i11 == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i11 == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i11) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case 15:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }
}
