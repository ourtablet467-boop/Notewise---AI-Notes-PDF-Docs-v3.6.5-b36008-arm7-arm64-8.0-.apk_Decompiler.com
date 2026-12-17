package xb;

import android.animation.ValueAnimator;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class c implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ float f45114a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e f45115b;

    public c(e eVar, float f10) {
        this.f45115b = eVar;
        this.f45114a = f10;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f45115b.d(((Float) valueAnimator.getAnimatedValue()).floatValue(), this.f45114a);
    }
}
