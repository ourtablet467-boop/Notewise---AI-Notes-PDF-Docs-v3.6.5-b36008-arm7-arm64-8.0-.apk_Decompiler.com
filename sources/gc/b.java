package gc;

import android.animation.ValueAnimator;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class b implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20419a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h f20420b;

    public /* synthetic */ b(h hVar, int i11) {
        this.f20419a = i11;
        this.f20420b = hVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.f20419a) {
            case 0:
                this.f20420b.f20450i.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                h hVar = this.f20420b;
                hVar.f20450i.setScaleX(fFloatValue);
                hVar.f20450i.setScaleY(fFloatValue);
                break;
            case 2:
                this.f20420b.f20450i.setTranslationY(((Integer) valueAnimator.getAnimatedValue()).intValue());
                break;
            default:
                this.f20420b.f20450i.setTranslationY(((Integer) valueAnimator.getAnimatedValue()).intValue());
                break;
        }
    }
}
