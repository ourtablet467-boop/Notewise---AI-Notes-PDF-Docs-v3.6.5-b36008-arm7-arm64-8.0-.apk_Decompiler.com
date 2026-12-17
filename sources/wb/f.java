package wb;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.res.Resources;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import com.yygg.note.app.R;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class f extends a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f44157g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f44158h;

    public f(View view) {
        super(view);
        Resources resources = view.getResources();
        this.f44157g = resources.getDimension(R.dimen.m3_back_progress_bottom_container_max_scale_x_distance);
        this.f44158h = resources.getDimension(R.dimen.m3_back_progress_bottom_container_max_scale_y_distance);
    }

    public final AnimatorSet a() {
        AnimatorSet animatorSet = new AnimatorSet();
        View view = this.f44149b;
        animatorSet.playTogether(ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_Y, 1.0f));
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i11 = 0; i11 < viewGroup.getChildCount(); i11++) {
                animatorSet.playTogether(ObjectAnimator.ofFloat(viewGroup.getChildAt(i11), (Property<View, Float>) View.SCALE_Y, 1.0f));
            }
        }
        animatorSet.setInterpolator(new c2.a(1));
        return animatorSet;
    }

    public final void b(float f10) {
        float interpolation = this.f44148a.getInterpolation(f10);
        View view = this.f44149b;
        float width = view.getWidth();
        float height = view.getHeight();
        if (width > 0.0f) {
            if (height <= 0.0f) {
                return;
            }
            float f11 = this.f44157g / width;
            float f12 = this.f44158h / height;
            float fA = 1.0f - bb.a.a(0.0f, f11, interpolation);
            float fA2 = 1.0f - bb.a.a(0.0f, f12, interpolation);
            if (!Float.isNaN(fA)) {
                if (Float.isNaN(fA2)) {
                    return;
                }
                view.setScaleX(fA);
                view.setPivotY(height);
                view.setScaleY(fA2);
                if (view instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) view;
                    for (int i11 = 0; i11 < viewGroup.getChildCount(); i11++) {
                        View childAt = viewGroup.getChildAt(i11);
                        childAt.setPivotY(-childAt.getTop());
                        childAt.setScaleY(fA2 != 0.0f ? fA / fA2 : 1.0f);
                    }
                }
            }
        }
    }
}
