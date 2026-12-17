package ub;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class e extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Drawable f41069a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Drawable f41070b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float[] f41071c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f41072d;

    public e(Drawable drawable, Drawable drawable2) {
        Drawable drawableMutate = drawable != null ? drawable.getConstantState().newDrawable().mutate() : new d();
        this.f41069a = drawableMutate;
        Drawable drawableMutate2 = drawable2.getConstantState().newDrawable().mutate();
        this.f41070b = drawableMutate2;
        int layoutDirection = drawable != null ? drawable.getLayoutDirection() : 3;
        int layoutDirection2 = drawable2.getLayoutDirection();
        drawableMutate.setLayoutDirection(layoutDirection);
        drawableMutate2.setLayoutDirection(layoutDirection2);
        drawableMutate2.setAlpha(0);
        this.f41071c = new float[2];
    }

    public final void a(float f10) {
        if (this.f41072d != f10) {
            this.f41072d = f10;
            float[] fArr = this.f41071c;
            r.a(f10, fArr);
            this.f41069a.setAlpha((int) (fArr[0] * 255.0f));
            this.f41070b.setAlpha((int) (fArr[1] * 255.0f));
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        this.f41069a.draw(canvas);
        this.f41070b.draw(canvas);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return Math.max(this.f41069a.getIntrinsicHeight(), this.f41070b.getIntrinsicHeight());
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return Math.max(this.f41069a.getIntrinsicWidth(), this.f41070b.getIntrinsicWidth());
    }

    @Override // android.graphics.drawable.Drawable
    public final int getMinimumHeight() {
        return Math.max(this.f41069a.getMinimumHeight(), this.f41070b.getMinimumHeight());
    }

    @Override // android.graphics.drawable.Drawable
    public final int getMinimumWidth() {
        return Math.max(this.f41069a.getMinimumWidth(), this.f41070b.getMinimumWidth());
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        return this.f41069a.isStateful() || this.f41070b.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i11) {
        float f10 = this.f41072d;
        Drawable drawable = this.f41070b;
        Drawable drawable2 = this.f41069a;
        if (f10 <= 0.5f) {
            drawable2.setAlpha(i11);
            drawable.setAlpha(0);
        } else {
            drawable2.setAlpha(0);
            drawable.setAlpha(i11);
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setBounds(int i11, int i12, int i13, int i14) {
        super.setBounds(i11, i12, i13, i14);
        this.f41069a.setBounds(i11, i12, i13, i14);
        this.f41070b.setBounds(i11, i12, i13, i14);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f41069a.setColorFilter(colorFilter);
        this.f41070b.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setState(int[] iArr) {
        return this.f41069a.setState(iArr) || this.f41070b.setState(iArr);
    }
}
