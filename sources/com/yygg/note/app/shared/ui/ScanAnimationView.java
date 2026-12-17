package com.yygg.note.app.shared.ui;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import bc.p;
import com.yygg.note.app.R;
import java.time.Duration;
import na.nc;
import vm.z0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public class ScanAnimationView extends View {
    public static final Duration k = Duration.ofMillis(800);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final RectF f15501b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Path f15502c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f15503d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Paint f15504e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Paint f15505f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ValueAnimator f15506g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f15507h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f15508i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f15509j;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public ScanAnimationView(Context context, AttributeSet attributeSet) {
        int color;
        super(context, attributeSet);
        this.f15501b = new RectF();
        this.f15502c = new Path();
        Paint paint = new Paint(1);
        this.f15504e = paint;
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        Paint paint2 = new Paint(1);
        this.f15505f = paint2;
        paint2.setStyle(style);
        this.f15505f.setStrokeCap(Paint.Cap.ROUND);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(attributeSet, z0.f43455x, 0, 0);
            try {
                color = typedArrayObtainStyledAttributes.getColor(0, nc.d(this, R.attr.colorOnSurface));
                typedArrayObtainStyledAttributes.recycle();
            } catch (Throwable th2) {
                typedArrayObtainStyledAttributes.recycle();
                throw th2;
            }
        } else {
            color = -1;
        }
        this.f15504e.setColor(color);
        this.f15505f.setColor(color);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f15506g = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(k.toMillis());
        this.f15506g.setInterpolator(new AccelerateDecelerateInterpolator());
        this.f15506g.setRepeatCount(-1);
        this.f15506g.setRepeatMode(2);
        this.f15506g.addUpdateListener(new p(this, 10));
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f15506g.start();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f15506g.cancel();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float f10 = 0.0f;
        if (this.f15507h == 0.0f) {
            return;
        }
        float f11 = this.f15508i / 2.0f;
        float width = getWidth();
        float height = getHeight();
        this.f15502c.rewind();
        this.f15502c.moveTo(f11, this.f15503d + f11);
        this.f15502c.lineTo(f11, this.f15507h + f11);
        float f12 = this.f15507h;
        RectF rectF = this.f15501b;
        rectF.set(f11, f11, (f12 * 2.0f) + f11, (f12 * 2.0f) + f11);
        this.f15502c.arcTo(rectF, 180.0f, 90.0f, false);
        this.f15502c.lineTo(this.f15503d + f11, f11);
        float f13 = width - f11;
        this.f15502c.moveTo(f13 - this.f15503d, f11);
        this.f15502c.lineTo(f13 - this.f15507h, f11);
        float f14 = this.f15507h;
        rectF.set(f13 - (f14 * 2.0f), f11, f13, (f14 * 2.0f) + f11);
        this.f15502c.arcTo(rectF, 270.0f, 90.0f, false);
        this.f15502c.lineTo(f13, this.f15503d + f11);
        float f15 = height - f11;
        this.f15502c.moveTo(this.f15503d + f11, f15);
        this.f15502c.lineTo(this.f15507h + f11, f15);
        float f16 = this.f15507h;
        rectF.set(f11, f15 - (f16 * 2.0f), (f16 * 2.0f) + f11, f15);
        this.f15502c.arcTo(rectF, 90.0f, 90.0f, false);
        this.f15502c.lineTo(f11, f15 - this.f15503d);
        this.f15502c.moveTo(f13, f15 - this.f15503d);
        this.f15502c.lineTo(f13, f15 - this.f15507h);
        float f17 = this.f15507h;
        rectF.set(f13 - (f17 * 2.0f), f15 - (f17 * 2.0f), f13, f15);
        this.f15502c.arcTo(rectF, 0.0f, 90.0f, false);
        this.f15502c.lineTo(f13 - this.f15503d, f15);
        canvas.drawPath(this.f15502c, this.f15504e);
        if (this.f15506g.isRunning()) {
            float f18 = this.f15503d;
            float f19 = (height - (f11 * 2.0f)) - (2.0f * f18);
            if (f19 >= 0.0f) {
                f10 = f19;
            }
            float f21 = (f10 * this.f15509j) + f18 + f11;
            float f22 = width / 4.0f;
            canvas.drawLine(f11 + f22, f21, f13 - f22, f21, this.f15505f);
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i11, int i12, int i13, int i14) {
        super.onSizeChanged(i11, i12, i13, i14);
        float f10 = i11;
        float f11 = f10 / 5.0f;
        this.f15503d = f11;
        float f12 = f10 / 15.0f;
        this.f15507h = f12;
        if (f11 < f12) {
            this.f15503d = f12;
        }
        float fMax = Math.max(f10 / 60.0f, 4.0f);
        this.f15508i = fMax;
        this.f15504e.setStrokeWidth(fMax);
        this.f15505f.setStrokeWidth(this.f15508i);
    }
}
