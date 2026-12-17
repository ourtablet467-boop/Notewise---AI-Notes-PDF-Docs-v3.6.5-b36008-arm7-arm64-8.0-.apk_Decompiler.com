package com.yygg.note.app.shared.ui;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.OvershootInterpolator;
import android.widget.ImageView;
import com.yygg.note.app.R;
import nc.e;
import p.w;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public class AISingleSparkleAnimationView extends w {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ int f15447h = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public AnimatorSet f15448e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f15449f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f15450g;

    public AISingleSparkleAnimationView(Context context) {
        super(context);
        this.f15449f = true;
        this.f15450g = 0L;
        setImageResource(R.drawable.ic_ai_sparkle);
        setScaleType(ImageView.ScaleType.FIT_CENTER);
    }

    public final void a(long j11, float f10) {
        float f11 = f10 + (this.f15449f ? 180.0f : -180.0f);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "rotation", f10, f11);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, "scaleX", 1.0f, 0.8f);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this, "scaleY", 1.0f, 0.8f);
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(this, "alpha", 1.0f, 0.7f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat4);
        animatorSet.setDuration(1800L);
        animatorSet.setInterpolator(new OvershootInterpolator(1.0f));
        ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(this, "scaleX", 0.8f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(this, "scaleY", 0.8f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat7 = ObjectAnimator.ofFloat(this, "alpha", 0.7f, 1.0f);
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.playTogether(objectAnimatorOfFloat5, objectAnimatorOfFloat6, objectAnimatorOfFloat7);
        animatorSet2.setDuration(350L);
        animatorSet2.setInterpolator(new AccelerateDecelerateInterpolator());
        AnimatorSet animatorSet3 = new AnimatorSet();
        ObjectAnimator objectAnimatorOfFloat8 = ObjectAnimator.ofFloat(this, "alpha", 1.0f, 1.0f);
        objectAnimatorOfFloat8.setDuration(1000L);
        animatorSet3.play(objectAnimatorOfFloat8);
        AnimatorSet animatorSet4 = new AnimatorSet();
        this.f15448e = animatorSet4;
        animatorSet4.play(animatorSet).before(animatorSet2);
        this.f15448e.play(animatorSet2).before(animatorSet3);
        this.f15448e.setStartDelay(j11);
        this.f15448e.addListener(new e(this, f11, 3));
        this.f15448e.start();
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        AnimatorSet animatorSet = this.f15448e;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
            this.f15448e.cancel();
            this.f15448e = null;
        }
    }

    public AISingleSparkleAnimationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f15449f = true;
        this.f15450g = 0L;
        setImageResource(R.drawable.ic_ai_sparkle);
        setScaleType(ImageView.ScaleType.FIT_CENTER);
    }
}
