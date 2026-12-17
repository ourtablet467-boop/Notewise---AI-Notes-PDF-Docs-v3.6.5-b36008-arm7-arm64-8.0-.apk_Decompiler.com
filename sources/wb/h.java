package wb;

import am.m;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.util.DisplayMetrics;
import android.util.Property;
import android.view.RoundedCorner;
import android.view.View;
import android.view.WindowInsets;
import com.yygg.note.app.R;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class h extends a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f44159g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f44160h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f44161i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Rect f44162j;
    public Rect k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float[] f44163l;

    public h(View view) {
        super(view);
        Resources resources = view.getResources();
        this.f44159g = resources.getDimension(R.dimen.m3_back_progress_main_container_min_edge_gap);
        this.f44160h = resources.getDimension(R.dimen.m3_back_progress_main_container_max_translation_y);
    }

    public final AnimatorSet a(View view) {
        AnimatorSet animatorSet = new AnimatorSet();
        View view2 = this.f44149b;
        animatorSet.playTogether(ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.SCALE_Y, 1.0f), ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_X, 0.0f), ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Y, 0.0f));
        animatorSet.addListener(new m(view, 18));
        return animatorSet;
    }

    public final float[] b() {
        float[] fArr;
        View view;
        WindowInsets rootWindowInsets;
        RoundedCorner roundedCorner;
        RoundedCorner roundedCorner2;
        RoundedCorner roundedCorner3;
        RoundedCorner roundedCorner4;
        if (this.f44163l == null) {
            if (Build.VERSION.SDK_INT < 31 || (rootWindowInsets = (view = this.f44149b).getRootWindowInsets()) == null) {
                fArr = new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f};
            } else {
                DisplayMetrics displayMetrics = view.getResources().getDisplayMetrics();
                int i11 = displayMetrics.widthPixels;
                int i12 = displayMetrics.heightPixels;
                int[] iArr = new int[2];
                view.getLocationOnScreen(iArr);
                int i13 = iArr[0];
                int i14 = iArr[1];
                int width = view.getWidth();
                int height = view.getHeight();
                int radius = (i13 == 0 && i14 == 0 && (roundedCorner4 = rootWindowInsets.getRoundedCorner(0)) != null) ? roundedCorner4.getRadius() : 0;
                int i15 = width + i13;
                int radius2 = (i15 < i11 || i14 != 0 || (roundedCorner3 = rootWindowInsets.getRoundedCorner(1)) == null) ? 0 : roundedCorner3.getRadius();
                int radius3 = (i15 < i11 || i14 + height < i12 || (roundedCorner2 = rootWindowInsets.getRoundedCorner(2)) == null) ? 0 : roundedCorner2.getRadius();
                int radius4 = (i13 != 0 || i14 + height < i12 || (roundedCorner = rootWindowInsets.getRoundedCorner(3)) == null) ? 0 : roundedCorner.getRadius();
                float f10 = radius;
                float f11 = radius2;
                float f12 = radius3;
                float f13 = radius4;
                fArr = new float[]{f10, f10, f11, f11, f12, f12, f13, f13};
            }
            this.f44163l = fArr;
        }
        return this.f44163l;
    }
}
