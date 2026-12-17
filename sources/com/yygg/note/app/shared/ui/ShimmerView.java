package com.yygg.note.app.shared.ui;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.animation.LinearInterpolator;
import bc.p;
import com.yygg.note.app.R;
import na.wd;
import vm.z0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public class ShimmerView extends View {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final /* synthetic */ int f15520r = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Matrix f15521b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final RectF f15522c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Paint f15523d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f15524e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f15525f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f15526g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f15527h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f15528i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f15529j;
    public final ValueAnimator k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f15530l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public LinearGradient f15531m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f15532n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f15533o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f15534p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f15535q;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public ShimmerView(Context context, AttributeSet attributeSet) {
        int color;
        super(context, attributeSet, 0);
        this.f15521b = new Matrix();
        this.f15522c = new RectF();
        this.f15523d = new Paint(1);
        this.f15525f = false;
        this.f15526g = wd.e(context, 4.0f);
        this.f15527h = 0.2f;
        this.f15528i = 0.4f;
        this.f15529j = 1.0f;
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(R.attr.colorOutline, typedValue, true)) {
            int i11 = typedValue.resourceId;
            color = i11 != 0 ? context.getColor(i11) : typedValue.data;
        } else {
            color = -3355444;
        }
        this.f15524e = color;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, z0.A);
            if (typedArrayObtainStyledAttributes.hasValue(2)) {
                this.f15524e = typedArrayObtainStyledAttributes.getColor(2, color);
                this.f15525f = true;
            }
            this.f15526g = typedArrayObtainStyledAttributes.getDimension(3, this.f15526g);
            this.f15527h = typedArrayObtainStyledAttributes.getFloat(1, this.f15527h);
            this.f15528i = typedArrayObtainStyledAttributes.getFloat(4, this.f15528i);
            this.f15529j = typedArrayObtainStyledAttributes.getFloat(0, this.f15529j);
            typedArrayObtainStyledAttributes.recycle();
        }
        b();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.k = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(1500L);
        this.k.setRepeatCount(-1);
        this.k.setInterpolator(new LinearInterpolator());
        this.k.addUpdateListener(new p(this, 11));
    }

    public static int a(int i11, float f10) {
        return Color.argb(Math.round(Color.alpha(i11) * f10), Color.red(i11), Color.green(i11), Color.blue(i11));
    }

    public final void b() {
        this.f15532n = a(this.f15524e, this.f15527h);
        if (this.f15525f) {
            this.f15533o = a(this.f15524e, this.f15528i);
        } else {
            this.f15533o = a(-1, this.f15528i);
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void c(int i11) {
        float f10 = i11;
        float f11 = this.f15529j * f10;
        this.f15534p = f11;
        this.f15535q = f10 + f11;
        float f12 = this.f15534p;
        int i12 = this.f15532n;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, f12, 0.0f, new int[]{i12, this.f15533o, i12}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.CLAMP);
        this.f15531m = linearGradient;
        this.f15523d.setShader(linearGradient);
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ValueAnimator valueAnimator = this.k;
        if (valueAnimator != null && !valueAnimator.isStarted()) {
            this.k.start();
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.k;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f15531m == null) {
            return;
        }
        int width = getWidth();
        int height = getHeight();
        float paddingLeft = getPaddingLeft();
        float paddingTop = getPaddingTop();
        float paddingRight = width - getPaddingRight();
        float paddingBottom = height - getPaddingBottom();
        RectF rectF = this.f15522c;
        rectF.set(paddingLeft, paddingTop, paddingRight, paddingBottom);
        float f10 = (this.f15530l * this.f15535q) - this.f15534p;
        Matrix matrix = this.f15521b;
        matrix.setTranslate(f10, 0.0f);
        this.f15531m.setLocalMatrix(matrix);
        float f11 = this.f15526g;
        canvas.drawRoundRect(rectF, f11, f11, this.f15523d);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i11, int i12, int i13, int i14) {
        super.onSizeChanged(i11, i12, i13, i14);
        if (i11 > 0) {
            c(i11);
        }
    }

    public void setBaseAlpha(float f10) {
        this.f15527h = f10;
        b();
        if (getWidth() > 0) {
            c(getWidth());
        }
        invalidate();
    }

    public void setCornerRadius(float f10) {
        this.f15526g = f10;
        invalidate();
    }

    public void setHighlightAlpha(float f10) {
        this.f15528i = f10;
        b();
        if (getWidth() > 0) {
            c(getWidth());
        }
        invalidate();
    }

    public void setShimmerColor(int i11) {
        this.f15524e = i11;
        this.f15525f = true;
        b();
        if (getWidth() > 0) {
            c(getWidth());
        }
        invalidate();
    }
}
