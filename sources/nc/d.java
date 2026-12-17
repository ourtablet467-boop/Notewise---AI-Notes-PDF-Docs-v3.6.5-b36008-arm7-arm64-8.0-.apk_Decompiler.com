package nc;

import android.animation.ValueAnimator;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class d implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f30665a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ float f30666b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f30667c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f30668d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f30669e;

    public d(View view, float f10, float f11, float f12, float f13) {
        this.f30665a = view;
        this.f30666b = f10;
        this.f30667c = f11;
        this.f30668d = f12;
        this.f30669e = f13;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        this.f30665a.setAlpha(p.d(this.f30666b, this.f30667c, this.f30668d, this.f30669e, fFloatValue, false));
    }
}
