package nc;

import android.graphics.RectF;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final RectF f30717a = new RectF();

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static View a(View view, int i11) {
        View view2 = view;
        String resourceName = view2.getResources().getResourceName(i11);
        while (view2 != null) {
            if (view2.getId() != i11) {
                Object parent = view2.getParent();
                if (!(parent instanceof View)) {
                    break;
                }
                view2 = (View) parent;
            } else {
                return view2;
            }
        }
        throw new IllegalArgumentException(xt.c.c(resourceName, " is not a valid ancestor"));
    }

    public static RectF b(View view) {
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        int i11 = iArr[0];
        int i12 = iArr[1];
        return new RectF(i11, i12, view.getWidth() + i11, view.getHeight() + i12);
    }

    public static float c(float f10, float f11, float f12) {
        return k2.a.S(f11, f10, f12, f10);
    }

    public static float d(float f10, float f11, float f12, float f13, float f14, boolean z5) {
        if (!z5 || (f14 >= 0.0f && f14 <= 1.0f)) {
            if (f14 < f12) {
                return f10;
            }
            return f14 > f13 ? f11 : c(f10, f11, (f14 - f12) / (f13 - f12));
        }
        return c(f10, f11, f14);
    }

    public static int e(float f10, float f11, float f12, int i11, int i12) {
        if (f12 < f10) {
            return i11;
        }
        return f12 > f11 ? i12 : (int) c(i11, i12, (f12 - f10) / (f11 - f10));
    }
}
