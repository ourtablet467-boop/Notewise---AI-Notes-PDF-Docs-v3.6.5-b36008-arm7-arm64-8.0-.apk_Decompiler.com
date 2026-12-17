package ic;

import android.animation.ValueAnimator;
import android.view.View;
import androidx.appcompat.widget.ActionMenuView;
import ub.r;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class d implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23306a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final View f23307b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final View f23308c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f23309d;

    public d(ActionMenuView actionMenuView, ActionMenuView actionMenuView2) {
        this.f23306a = 1;
        this.f23307b = actionMenuView;
        this.f23308c = actionMenuView2;
        this.f23309d = new float[2];
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.f23306a) {
            case 0:
                ((e) this.f23309d).c(this.f23307b, this.f23308c, valueAnimator.getAnimatedFraction());
                break;
            default:
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float[] fArr = (float[]) this.f23309d;
                r.a(fFloatValue, fArr);
                View view = this.f23307b;
                if (view != null) {
                    view.setAlpha(fArr[0]);
                }
                View view2 = this.f23308c;
                if (view2 != null) {
                    view2.setAlpha(fArr[1]);
                }
                break;
        }
    }

    public d(e eVar, View view, View view2) {
        this.f23306a = 0;
        this.f23309d = eVar;
        this.f23307b = view;
        this.f23308c = view2;
    }
}
