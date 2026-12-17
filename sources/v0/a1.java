package v0;

import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.PathInterpolator;
import com.yygg.note.app.R;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a1 extends e1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final PathInterpolator f41791e = new PathInterpolator(0.0f, 1.1f, 0.0f, 1.0f);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final c2.a f41792f = new c2.a(0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final DecelerateInterpolator f41793g = new DecelerateInterpolator();

    public static void e(View view) {
        hb.h hVarJ = j(view);
        if (hVarJ != null) {
            ((View) hVarJ.f22194d).setTranslationY(0.0f);
            return;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i11 = 0; i11 < viewGroup.getChildCount(); i11++) {
                e(viewGroup.getChildAt(i11));
            }
        }
    }

    public static void f(View view, WindowInsets windowInsets, boolean z5) {
        hb.h hVarJ = j(view);
        if (hVarJ != null) {
            hVarJ.f22193c = windowInsets;
            if (!z5) {
                View view2 = (View) hVarJ.f22194d;
                int[] iArr = (int[]) hVarJ.f22195e;
                view2.getLocationOnScreen(iArr);
                z5 = true;
                hVarJ.f22191a = iArr[1];
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i11 = 0; i11 < viewGroup.getChildCount(); i11++) {
                f(viewGroup.getChildAt(i11), windowInsets, z5);
            }
        }
    }

    public static void g(View view, s1 s1Var, List list) {
        hb.h hVarJ = j(view);
        if (hVarJ != null) {
            hVarJ.d(s1Var, list);
            return;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i11 = 0; i11 < viewGroup.getChildCount(); i11++) {
                g(viewGroup.getChildAt(i11), s1Var, list);
            }
        }
    }

    public static void h(View view, o00.k kVar) {
        hb.h hVarJ = j(view);
        if (hVarJ == null) {
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i11 = 0; i11 < viewGroup.getChildCount(); i11++) {
                    h(viewGroup.getChildAt(i11), kVar);
                }
            }
            return;
        }
        View view2 = (View) hVarJ.f22194d;
        int[] iArr = (int[]) hVarJ.f22195e;
        view2.getLocationOnScreen(iArr);
        int i12 = hVarJ.f22191a - iArr[1];
        hVarJ.f22192b = i12;
        view2.setTranslationY(i12);
    }

    public static WindowInsets i(View view, WindowInsets windowInsets) {
        return view.getTag(R.id.tag_on_apply_window_listener) != null ? windowInsets : view.onApplyWindowInsets(windowInsets);
    }

    public static hb.h j(View view) {
        Object tag = view.getTag(R.id.tag_window_insets_animation_callback);
        if (tag instanceof z0) {
            return ((z0) tag).f41930a;
        }
        return null;
    }
}
