package ub;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.HashMap;
import w5.d0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class p extends w5.u {
    @Override // w5.u
    public final void f(d0 d0Var) {
        View view = d0Var.f43870b;
        if (view instanceof TextView) {
            d0Var.f43869a.put("android:textscale:scale", Float.valueOf(((TextView) view).getScaleX()));
        }
    }

    @Override // w5.u
    public final void i(d0 d0Var) {
        View view = d0Var.f43870b;
        if (view instanceof TextView) {
            d0Var.f43869a.put("android:textscale:scale", Float.valueOf(((TextView) view).getScaleX()));
        }
    }

    @Override // w5.u
    public final Animator n(ViewGroup viewGroup, d0 d0Var, d0 d0Var2) {
        if (d0Var != null && d0Var2 != null && (d0Var.f43870b instanceof TextView)) {
            View view = d0Var2.f43870b;
            if (view instanceof TextView) {
                TextView textView = (TextView) view;
                HashMap map = d0Var.f43869a;
                HashMap map2 = d0Var2.f43869a;
                float fFloatValue = 1.0f;
                float fFloatValue2 = map.get("android:textscale:scale") != null ? ((Float) map.get("android:textscale:scale")).floatValue() : 1.0f;
                if (map2.get("android:textscale:scale") != null) {
                    fFloatValue = ((Float) map2.get("android:textscale:scale")).floatValue();
                }
                if (fFloatValue2 != fFloatValue) {
                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fFloatValue2, fFloatValue);
                    valueAnimatorOfFloat.addUpdateListener(new g5.u(textView, 6));
                    return valueAnimatorOfFloat;
                }
            }
        }
        return null;
    }
}
