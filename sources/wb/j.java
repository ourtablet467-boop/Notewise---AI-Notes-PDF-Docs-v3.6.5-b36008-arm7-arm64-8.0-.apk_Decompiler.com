package wb;

import android.content.res.Resources;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import com.yygg.note.app.R;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class j extends a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f44167g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f44168h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f44169i;

    public j(View view) {
        super(view);
        Resources resources = view.getResources();
        this.f44167g = resources.getDimension(R.dimen.m3_back_progress_side_container_max_scale_x_distance_shrink);
        this.f44168h = resources.getDimension(R.dimen.m3_back_progress_side_container_max_scale_x_distance_grow);
        this.f44169i = resources.getDimension(R.dimen.m3_back_progress_side_container_max_scale_y_distance);
    }

    public final void a(float f10, boolean z5, int i11) {
        float interpolation = this.f44148a.getInterpolation(f10);
        View view = this.f44149b;
        boolean z11 = true;
        boolean z12 = (Gravity.getAbsoluteGravity(i11, view.getLayoutDirection()) & 3) == 3;
        if (z5 != z12) {
            z11 = false;
        }
        int width = view.getWidth();
        int height = view.getHeight();
        float f11 = width;
        if (f11 > 0.0f) {
            float f12 = height;
            if (f12 <= 0.0f) {
                return;
            }
            float f13 = this.f44167g / f11;
            float f14 = this.f44168h / f11;
            float f15 = this.f44169i / f12;
            if (z12) {
                f11 = 0.0f;
            }
            view.setPivotX(f11);
            if (!z11) {
                f14 = -f13;
            }
            float fA = bb.a.a(0.0f, f14, interpolation);
            float f16 = fA + 1.0f;
            float fA2 = 1.0f - bb.a.a(0.0f, f15, interpolation);
            if (!Float.isNaN(f16)) {
                if (Float.isNaN(fA2)) {
                    return;
                }
                view.setScaleX(f16);
                view.setScaleY(fA2);
                if (view instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) view;
                    for (int i12 = 0; i12 < viewGroup.getChildCount(); i12++) {
                        View childAt = viewGroup.getChildAt(i12);
                        childAt.setPivotX(z12 ? childAt.getWidth() + (width - childAt.getRight()) : -childAt.getLeft());
                        childAt.setPivotY(-childAt.getTop());
                        float f17 = z11 ? 1.0f - fA : 1.0f;
                        float f18 = fA2 != 0.0f ? (f16 / fA2) * f17 : 1.0f;
                        if (!Float.isNaN(f17)) {
                            if (!Float.isNaN(f18)) {
                                childAt.setScaleX(f17);
                                childAt.setScaleY(f18);
                            }
                        }
                    }
                }
            }
        }
    }
}
