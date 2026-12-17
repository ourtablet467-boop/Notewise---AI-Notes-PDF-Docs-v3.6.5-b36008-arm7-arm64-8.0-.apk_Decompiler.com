package com.yygg.note.app.shared.ui.loading;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.LinearInterpolator;
import bc.p;
import com.yygg.note.app.R;
import na.nc;
import na.wd;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public class ThreeDotLoadingIndicatorView extends View {
    public static final /* synthetic */ int k = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f15562b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f15563c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f15564d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f15565e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f15566f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f15567g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Paint f15568h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f15569i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ValueAnimator f15570j;

    public ThreeDotLoadingIndicatorView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f15569i = 0;
        this.f15562b = wd.e(context, 2.0f);
        float fE = wd.e(context, 3.0f);
        this.f15563c = fE;
        float f10 = this.f15562b;
        this.f15564d = (fE * 2.0f) + (6.0f * f10);
        this.f15565e = f10 * 2.0f;
        Paint paint = new Paint(1);
        this.f15568h = paint;
        paint.setStyle(Paint.Style.FILL);
        this.f15566f = nc.d(this, R.attr.colorPrimary);
        this.f15567g = context.getColor(R.color.systemGray3);
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 3);
        this.f15570j = valueAnimatorOfInt;
        valueAnimatorOfInt.setDuration(900L);
        this.f15570j.setInterpolator(new LinearInterpolator());
        this.f15570j.setRepeatCount(-1);
        this.f15570j.setRepeatMode(1);
        this.f15570j.addUpdateListener(new p(this, 13));
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ValueAnimator valueAnimator = this.f15570j;
        if (valueAnimator != null && !valueAnimator.isRunning()) {
            this.f15570j.start();
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.f15570j;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.f15570j.cancel();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int width = getWidth();
        int height = getHeight();
        float f10 = ((width - this.f15564d) / 2.0f) + this.f15562b;
        float f11 = height / 2;
        int i11 = 0;
        while (i11 < 3) {
            this.f15568h.setColor(i11 == this.f15569i ? this.f15566f : this.f15567g);
            float f12 = this.f15562b;
            canvas.drawCircle((((f12 * 2.0f) + this.f15563c) * i11) + f10, f11, f12, this.f15568h);
            i11++;
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i11, int i12) {
        int mode = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i11);
        int mode2 = View.MeasureSpec.getMode(i12);
        int size2 = View.MeasureSpec.getSize(i12);
        if (mode != 1073741824) {
            int i13 = (int) this.f15564d;
            size = mode == Integer.MIN_VALUE ? Math.min(i13, size) : i13;
        }
        if (mode2 != 1073741824) {
            int i14 = (int) this.f15565e;
            size2 = mode2 == Integer.MIN_VALUE ? Math.min(i14, size2) : i14;
        }
        setMeasuredDimension(size, size2);
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i11) {
        super.onVisibilityChanged(view, i11);
        if (i11 == 0) {
            ValueAnimator valueAnimator = this.f15570j;
            if (valueAnimator != null && !valueAnimator.isRunning()) {
                this.f15570j.start();
            }
        } else {
            ValueAnimator valueAnimator2 = this.f15570j;
            if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                this.f15570j.pause();
            }
        }
    }
}
