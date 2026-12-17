package t4;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class t extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39914a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ v f39915b;

    public /* synthetic */ t(v vVar, int i11) {
        this.f39914a = i11;
        this.f39915b = vVar;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        switch (this.f39914a) {
            case 0:
                v vVar = this.f39915b;
                View view = vVar.f39920b;
                if (view != null) {
                    view.setVisibility(4);
                }
                ViewGroup viewGroup = vVar.f39921c;
                if (viewGroup != null) {
                    viewGroup.setVisibility(4);
                }
                ViewGroup viewGroup2 = vVar.f39922d;
                if (viewGroup2 != null) {
                    viewGroup2.setVisibility(4);
                }
                ViewGroup viewGroup3 = vVar.f39924f;
                if (viewGroup3 != null) {
                    viewGroup3.setVisibility(4);
                }
                return;
            case 2:
                this.f39915b.i(0);
                return;
            case 3:
                this.f39915b.i(0);
                return;
            case 4:
                ViewGroup viewGroup4 = this.f39915b.f39925g;
                if (viewGroup4 != null) {
                    viewGroup4.setVisibility(4);
                }
                return;
            case 5:
                ViewGroup viewGroup5 = this.f39915b.f39927i;
                if (viewGroup5 != null) {
                    viewGroup5.setVisibility(4);
                }
                return;
        }
        super.onAnimationEnd(animator);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        int i11 = this.f39914a;
        int i12 = 4;
        v vVar = this.f39915b;
        switch (i11) {
            case 0:
                View view = vVar.k;
                if ((view instanceof e) && !vVar.B) {
                    e eVar = (e) view;
                    ValueAnimator valueAnimator = eVar.F;
                    if (valueAnimator.isStarted()) {
                        valueAnimator.cancel();
                    }
                    valueAnimator.setFloatValues(eVar.G, 0.0f);
                    valueAnimator.setDuration(250L);
                    valueAnimator.start();
                }
                break;
            case 1:
                View view2 = vVar.f39920b;
                if (view2 != null) {
                    view2.setVisibility(0);
                }
                ViewGroup viewGroup = vVar.f39921c;
                if (viewGroup != null) {
                    viewGroup.setVisibility(0);
                }
                ViewGroup viewGroup2 = vVar.f39922d;
                if (viewGroup2 != null) {
                    viewGroup2.setVisibility(0);
                }
                ViewGroup viewGroup3 = vVar.f39924f;
                if (viewGroup3 != null) {
                    if (vVar.B) {
                        i12 = 0;
                    }
                    viewGroup3.setVisibility(i12);
                }
                View view3 = vVar.k;
                if ((view3 instanceof e) && !vVar.B) {
                    e eVar2 = (e) view3;
                    ValueAnimator valueAnimator2 = eVar2.F;
                    if (valueAnimator2.isStarted()) {
                        valueAnimator2.cancel();
                    }
                    eVar2.H = false;
                    valueAnimator2.setFloatValues(eVar2.G, 1.0f);
                    valueAnimator2.setDuration(250L);
                    valueAnimator2.start();
                }
                break;
            case 2:
                vVar.i(4);
                break;
            case 3:
                vVar.i(4);
                break;
            case 4:
                ViewGroup viewGroup4 = vVar.f39927i;
                if (viewGroup4 != null) {
                    viewGroup4.setVisibility(0);
                    ViewGroup viewGroup5 = vVar.f39927i;
                    viewGroup5.setTranslationX(viewGroup5.getWidth());
                    ViewGroup viewGroup6 = vVar.f39927i;
                    viewGroup6.scrollTo(viewGroup6.getWidth(), 0);
                }
                break;
            default:
                ViewGroup viewGroup7 = vVar.f39925g;
                if (viewGroup7 != null) {
                    viewGroup7.setVisibility(0);
                }
                break;
        }
    }
}
