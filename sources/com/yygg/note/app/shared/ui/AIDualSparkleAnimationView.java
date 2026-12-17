package com.yygg.note.app.shared.ui;

import android.animation.AnimatorSet;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import na.wd;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public class AIDualSparkleAnimationView extends FrameLayout {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AISingleSparkleAnimationView f15443b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AISingleSparkleAnimationView f15444c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f15445d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f15446e;

    public AIDualSparkleAnimationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f15445d = 0;
        this.f15446e = 0;
        this.f15443b = new AISingleSparkleAnimationView(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        this.f15443b.setLayoutParams(layoutParams);
        this.f15444c = new AISingleSparkleAnimationView(context);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 17;
        this.f15444c.setLayoutParams(layoutParams2);
        addView(this.f15443b);
        addView(this.f15444c);
        AISingleSparkleAnimationView aISingleSparkleAnimationView = this.f15443b;
        aISingleSparkleAnimationView.f15449f = true;
        aISingleSparkleAnimationView.f15450g = 0L;
        AISingleSparkleAnimationView aISingleSparkleAnimationView2 = this.f15444c;
        aISingleSparkleAnimationView2.f15449f = false;
        aISingleSparkleAnimationView2.f15450g = 150L;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        AISingleSparkleAnimationView aISingleSparkleAnimationView = this.f15443b;
        AnimatorSet animatorSet = aISingleSparkleAnimationView.f15448e;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        aISingleSparkleAnimationView.a(aISingleSparkleAnimationView.f15450g, 0.0f);
        AISingleSparkleAnimationView aISingleSparkleAnimationView2 = this.f15444c;
        AnimatorSet animatorSet2 = aISingleSparkleAnimationView2.f15448e;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        aISingleSparkleAnimationView2.a(aISingleSparkleAnimationView2.f15450g, 0.0f);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i11, int i12) {
        int iE = (int) wd.e(getContext(), 56.0f);
        int iResolveSize = View.resolveSize(iE, i11);
        int iResolveSize2 = View.resolveSize(iE, i12);
        int iMax = Math.max(1, Math.max(1, Math.min((iResolveSize - getPaddingLeft()) - getPaddingRight(), (iResolveSize2 - getPaddingTop()) - getPaddingBottom())) / 2);
        int iMax2 = Math.max(1, iMax / 2);
        if (iMax != this.f15445d || iMax2 != this.f15446e) {
            this.f15445d = iMax;
            this.f15446e = iMax2;
            float f10 = iMax;
            float f11 = f10 * (-0.5f);
            float f12 = f10 * 0.5f;
            float f13 = iMax2 * 0.5f;
            float f14 = 0.0f - f13;
            float f15 = f13 + 0.0f;
            float fMin = (Math.min(f11 - f12, f14) + Math.max(f11 + f12, f15)) * (-0.5f);
            float fMin2 = (Math.min(f12 - f12, f14) + Math.max(f12 + f12, f15)) * (-0.5f);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f15443b.getLayoutParams();
            layoutParams.width = iMax;
            layoutParams.height = iMax;
            layoutParams.gravity = 17;
            this.f15443b.setLayoutParams(layoutParams);
            this.f15443b.setTranslationX(f11 + fMin);
            this.f15443b.setTranslationY(f12 + fMin2);
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.f15444c.getLayoutParams();
            layoutParams2.width = iMax2;
            layoutParams2.height = iMax2;
            layoutParams2.gravity = 17;
            this.f15444c.setLayoutParams(layoutParams2);
            this.f15444c.setTranslationX(fMin + 0.0f);
            this.f15444c.setTranslationY(fMin2 + 0.0f);
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMax, 1073741824);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMax2, 1073741824);
        this.f15443b.measure(iMakeMeasureSpec, iMakeMeasureSpec);
        this.f15444c.measure(iMakeMeasureSpec2, iMakeMeasureSpec2);
        setMeasuredDimension(iResolveSize, iResolveSize2);
    }
}
