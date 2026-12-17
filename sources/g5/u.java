package g5;

import android.animation.ValueAnimator;
import android.widget.TextView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.textfield.TextInputLayout;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class u implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20203a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f20204b;

    public /* synthetic */ u(Object obj, int i11) {
        this.f20203a = i11;
        this.f20204b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.f20203a) {
            case 0:
                int iFloatValue = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f);
                v vVar = (v) this.f20204b;
                vVar.f20212c.setAlpha(iFloatValue);
                vVar.f20213d.setAlpha(iFloatValue);
                vVar.f20227s.invalidate();
                break;
            case 1:
                ((b0) this.f20204b).f19950m = valueAnimator.getAnimatedFraction();
                break;
            case 2:
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dc.j jVar = ((BottomSheetBehavior) this.f20204b).f8790j;
                if (jVar != null) {
                    jVar.r(fFloatValue);
                }
                break;
            case 3:
                ((TabLayout) this.f20204b).scrollTo(((Integer) valueAnimator.getAnimatedValue()).intValue(), 0);
                break;
            case 4:
                ((TextInputLayout) this.f20204b).V0.m(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 5:
                nc.j jVar2 = (nc.j) this.f20204b;
                float animatedFraction = valueAnimator.getAnimatedFraction();
                if (jVar2.I != animatedFraction) {
                    jVar2.d(animatedFraction);
                }
                break;
            default:
                float fFloatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                TextView textView = (TextView) this.f20204b;
                textView.setScaleX(fFloatValue2);
                textView.setScaleY(fFloatValue2);
                break;
        }
    }
}
