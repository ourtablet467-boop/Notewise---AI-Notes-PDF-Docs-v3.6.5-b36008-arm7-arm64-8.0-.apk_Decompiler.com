package v;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class b extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f41778a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Paint f41779b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final RectF f41780c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Rect f41781d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f41782e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ColorStateList f41785h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public PorterDuffColorFilter f41786i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ColorStateList f41787j;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f41783f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f41784g = true;
    public PorterDuff.Mode k = PorterDuff.Mode.SRC_IN;

    public b(ColorStateList colorStateList, float f10) {
        this.f41778a = f10;
        Paint paint = new Paint(5);
        this.f41779b = paint;
        colorStateList = colorStateList == null ? ColorStateList.valueOf(0) : colorStateList;
        this.f41785h = colorStateList;
        paint.setColor(colorStateList.getColorForState(getState(), this.f41785h.getDefaultColor()));
        this.f41780c = new RectF();
        this.f41781d = new Rect();
    }

    public final PorterDuffColorFilter a(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    public final void b(Rect rect) {
        if (rect == null) {
            rect = getBounds();
        }
        float f10 = rect.left;
        float f11 = rect.top;
        float f12 = rect.right;
        float f13 = rect.bottom;
        RectF rectF = this.f41780c;
        rectF.set(f10, f11, f12, f13);
        Rect rect2 = this.f41781d;
        rect2.set(rect);
        if (this.f41783f) {
            rect2.inset((int) Math.ceil(c.a(this.f41782e, this.f41778a, this.f41784g)), (int) Math.ceil(c.b(this.f41782e, this.f41778a, this.f41784g)));
            rectF.set(rect2);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        boolean z5;
        PorterDuffColorFilter porterDuffColorFilter = this.f41786i;
        Paint paint = this.f41779b;
        if (porterDuffColorFilter == null || paint.getColorFilter() != null) {
            z5 = false;
        } else {
            paint.setColorFilter(this.f41786i);
            z5 = true;
        }
        RectF rectF = this.f41780c;
        float f10 = this.f41778a;
        canvas.drawRoundRect(rectF, f10, f10, paint);
        if (z5) {
            paint.setColorFilter(null);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void getOutline(Outline outline) {
        outline.setRoundRect(this.f41781d, this.f41778a);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        ColorStateList colorStateList = this.f41787j;
        if (colorStateList == null || !colorStateList.isStateful()) {
            ColorStateList colorStateList2 = this.f41785h;
            if (colorStateList2 == null || !colorStateList2.isStateful()) {
                if (!super.isStateful()) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        b(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        PorterDuff.Mode mode;
        ColorStateList colorStateList = this.f41785h;
        int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
        Paint paint = this.f41779b;
        boolean z5 = colorForState != paint.getColor();
        if (z5) {
            paint.setColor(colorForState);
        }
        ColorStateList colorStateList2 = this.f41787j;
        if (colorStateList2 == null || (mode = this.k) == null) {
            return z5;
        }
        this.f41786i = a(colorStateList2, mode);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i11) {
        this.f41779b.setAlpha(i11);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f41779b.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        this.f41787j = colorStateList;
        this.f41786i = a(colorStateList, this.k);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        this.k = mode;
        this.f41786i = a(this.f41787j, mode);
        invalidateSelf();
    }
}
