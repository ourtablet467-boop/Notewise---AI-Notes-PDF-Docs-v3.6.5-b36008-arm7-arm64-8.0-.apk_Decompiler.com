package nc;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class n implements q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f30714b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f30713a = 0.8f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f30715c = true;

    public n(boolean z5) {
        this.f30714b = z5;
    }

    public static ObjectAnimator c(View view, float f10, float f11) {
        float scaleX = view.getScaleX();
        float scaleY = view.getScaleY();
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(view, PropertyValuesHolder.ofFloat((Property<?, Float>) View.SCALE_X, scaleX * f10, scaleX * f11), PropertyValuesHolder.ofFloat((Property<?, Float>) View.SCALE_Y, f10 * scaleY, f11 * scaleY));
        objectAnimatorOfPropertyValuesHolder.addListener(new m(view, scaleX, scaleY));
        return objectAnimatorOfPropertyValuesHolder;
    }

    @Override // nc.q
    public final Animator a(View view, ViewGroup viewGroup) {
        if (this.f30715c) {
            return this.f30714b ? c(view, 1.0f, 1.1f) : c(view, 1.0f, this.f30713a);
        }
        return null;
    }

    @Override // nc.q
    public final Animator b(View view, ViewGroup viewGroup) {
        return this.f30714b ? c(view, this.f30713a, 1.0f) : c(view, 1.1f, 1.0f);
    }
}
