package nc;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import com.yygg.note.app.R;
import s3.NmQI.dkBqHxjtKjAwuU;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes2.dex */
public final class o implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f30716a;

    public o(int i11) {
        this.f30716a = i11;
    }

    public static ObjectAnimator c(View view, float f10, float f11, float f12) {
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(view, PropertyValuesHolder.ofFloat((Property<?, Float>) View.TRANSLATION_X, f10, f11));
        objectAnimatorOfPropertyValuesHolder.addListener(new e(view, f12, 1));
        return objectAnimatorOfPropertyValuesHolder;
    }

    public static ObjectAnimator d(View view, float f10, float f11, float f12) {
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(view, PropertyValuesHolder.ofFloat((Property<?, Float>) View.TRANSLATION_Y, f10, f11));
        objectAnimatorOfPropertyValuesHolder.addListener(new e(view, f12, 2));
        return objectAnimatorOfPropertyValuesHolder;
    }

    @Override // nc.q
    public final Animator a(View view, ViewGroup viewGroup) {
        int dimensionPixelSize = view.getContext().getResources().getDimensionPixelSize(R.dimen.mtrl_transition_shared_axis_slide_distance);
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        int i11 = this.f30716a;
        if (i11 == 3) {
            return c(view, translationX, translationX - dimensionPixelSize, translationX);
        }
        if (i11 == 5) {
            return c(view, translationX, dimensionPixelSize + translationX, translationX);
        }
        if (i11 == 48) {
            return d(view, translationY, dimensionPixelSize + translationY, translationY);
        }
        if (i11 == 80) {
            return d(view, translationY, translationY - dimensionPixelSize, translationY);
        }
        if (i11 == 8388611) {
            return c(view, translationX, viewGroup.getLayoutDirection() == 1 ? translationX - dimensionPixelSize : dimensionPixelSize + translationX, translationX);
        }
        if (i11 == 8388613) {
            return c(view, translationX, viewGroup.getLayoutDirection() == 1 ? dimensionPixelSize + translationX : translationX - dimensionPixelSize, translationX);
        }
        throw new IllegalArgumentException(n2.q.g(i11, "Invalid slide direction: "));
    }

    @Override // nc.q
    public final Animator b(View view, ViewGroup viewGroup) {
        float f10;
        float f11;
        int dimensionPixelSize = view.getContext().getResources().getDimensionPixelSize(R.dimen.mtrl_transition_shared_axis_slide_distance);
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        int i11 = this.f30716a;
        if (i11 != 3) {
            if (i11 != 5) {
                if (i11 != 48) {
                    if (i11 != 80) {
                        if (i11 != 8388611) {
                            if (i11 == 8388613) {
                                if (viewGroup.getLayoutDirection() == 1) {
                                    f11 = translationX - dimensionPixelSize;
                                } else {
                                    f11 = dimensionPixelSize + translationX;
                                }
                                return c(view, f11, translationX, translationX);
                            }
                            throw new IllegalArgumentException(n2.q.g(i11, dkBqHxjtKjAwuU.BlHfqAullS));
                        }
                        if (viewGroup.getLayoutDirection() == 1) {
                            f10 = dimensionPixelSize + translationX;
                        } else {
                            f10 = translationX - dimensionPixelSize;
                        }
                        return c(view, f10, translationX, translationX);
                    }
                    return d(view, dimensionPixelSize + translationY, translationY, translationY);
                }
                return d(view, translationY - dimensionPixelSize, translationY, translationY);
            }
            return c(view, translationX - dimensionPixelSize, translationX, translationX);
        }
        return c(view, dimensionPixelSize + translationX, translationX, translationX);
    }
}
