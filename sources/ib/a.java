package ib;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.animation.LinearInterpolator;
import bc.p;
import com.google.android.material.button.MaterialButton;
import com.yygg.note.app.R;
import na.za;
import oa.ya;
import yb.l;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a extends za {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23279a;

    public /* synthetic */ a(int i11) {
        this.f23279a = i11;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // na.za
    public final float a(Object obj) {
        switch (this.f23279a) {
            case 0:
                return ((MaterialButton) obj).getDisplayedWidthIncrease();
            default:
                return ((l) obj).f46110r.f46133b * 10000.0f;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // na.za
    public final void b(Object obj, float f10) {
        switch (this.f23279a) {
            case 0:
                ((MaterialButton) obj).setDisplayedWidthIncrease(f10);
                break;
            default:
                l lVar = (l) obj;
                lVar.f46110r.f46133b = f10 / 10000.0f;
                lVar.invalidateSelf();
                int i11 = (int) f10;
                if (lVar.f46122c.b(true)) {
                    Context context = lVar.f46121b;
                    if (lVar.f46114v == null) {
                        LinearInterpolator linearInterpolator = bb.a.f2597a;
                        lVar.f46116x = ya.d(context, R.attr.motionEasingStandardInterpolator, linearInterpolator);
                        lVar.f46117y = ya.d(context, R.attr.motionEasingEmphasizedAccelerateInterpolator, linearInterpolator);
                        ValueAnimator valueAnimator = new ValueAnimator();
                        lVar.f46114v = valueAnimator;
                        valueAnimator.setDuration(500L);
                        lVar.f46114v.setFloatValues(0.0f, 1.0f);
                        lVar.f46114v.setInterpolator(null);
                        lVar.f46114v.addUpdateListener(new p(lVar, 19));
                    }
                    float f11 = i11;
                    float f12 = (f11 < 1000.0f || f11 > 9000.0f) ? 0.0f : 1.0f;
                    if (f12 != lVar.f46111s) {
                        if (lVar.f46114v.isRunning()) {
                            lVar.f46114v.cancel();
                        }
                        lVar.f46111s = f12;
                        if (f12 != 1.0f) {
                            lVar.f46115w = lVar.f46117y;
                            lVar.f46114v.reverse();
                        } else {
                            lVar.f46115w = lVar.f46116x;
                            lVar.f46114v.start();
                        }
                    } else if (!lVar.f46114v.isRunning()) {
                        lVar.f46110r.f46136e = f12;
                        lVar.invalidateSelf();
                    }
                }
                break;
        }
    }
}
