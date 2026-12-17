package l;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import com.yygg.note.app.R;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a extends Drawable {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final float f26839l = (float) Math.toRadians(45.0d);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f26840a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f26841b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f26842c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f26843d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f26844e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f26845f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Path f26846g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f26847h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f26848i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f26849j;
    public final int k;

    public a(Context context) {
        Paint paint = new Paint();
        this.f26840a = paint;
        this.f26846g = new Path();
        this.k = 2;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeJoin(Paint.Join.MITER);
        paint.setStrokeCap(Paint.Cap.BUTT);
        paint.setAntiAlias(true);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, i.a.f22653n, R.attr.drawerArrowStyle, R.style.Base_Widget_AppCompat_DrawerArrowToggle);
        int color = typedArrayObtainStyledAttributes.getColor(3, 0);
        if (color != paint.getColor()) {
            paint.setColor(color);
            invalidateSelf();
        }
        float dimension = typedArrayObtainStyledAttributes.getDimension(7, 0.0f);
        if (paint.getStrokeWidth() != dimension) {
            paint.setStrokeWidth(dimension);
            this.f26849j = (float) (Math.cos(f26839l) * ((double) (dimension / 2.0f)));
            invalidateSelf();
        }
        boolean z5 = typedArrayObtainStyledAttributes.getBoolean(6, true);
        if (this.f26845f != z5) {
            this.f26845f = z5;
            invalidateSelf();
        }
        float fRound = Math.round(typedArrayObtainStyledAttributes.getDimension(5, 0.0f));
        if (fRound != this.f26844e) {
            this.f26844e = fRound;
            invalidateSelf();
        }
        this.f26847h = typedArrayObtainStyledAttributes.getDimensionPixelSize(4, 0);
        this.f26842c = Math.round(typedArrayObtainStyledAttributes.getDimension(2, 0.0f));
        this.f26841b = Math.round(typedArrayObtainStyledAttributes.getDimension(0, 0.0f));
        this.f26843d = typedArrayObtainStyledAttributes.getDimension(1, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
    }

    public static float a(float f10, float f11, float f12) {
        return k2.a.S(f11, f10, f12, f10);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect bounds = getBounds();
        boolean z5 = false;
        int i11 = this.k;
        if (i11 != 0 && (i11 == 1 || (i11 == 3 ? getLayoutDirection() == 0 : getLayoutDirection() == 1))) {
            z5 = true;
        }
        float f10 = this.f26841b;
        float fSqrt = (float) Math.sqrt(f10 * f10 * 2.0f);
        float f11 = this.f26848i;
        float f12 = this.f26842c;
        float fA = a(f12, fSqrt, f11);
        float fA2 = a(f12, this.f26843d, this.f26848i);
        float fRound = Math.round(a(0.0f, this.f26849j, this.f26848i));
        float fA3 = a(0.0f, f26839l, this.f26848i);
        float fA4 = a(z5 ? 0.0f : -180.0f, z5 ? 180.0f : 0.0f, this.f26848i);
        double d11 = fA;
        double d12 = fA3;
        float fRound2 = Math.round(Math.cos(d12) * d11);
        float fRound3 = Math.round(Math.sin(d12) * d11);
        Path path = this.f26846g;
        path.rewind();
        float f13 = this.f26844e;
        Paint paint = this.f26840a;
        float fA5 = a(f13 + paint.getStrokeWidth(), -this.f26849j, this.f26848i);
        float f14 = (-fA2) / 2.0f;
        path.moveTo(f14 + fRound, 0.0f);
        path.rLineTo(fA2 - (fRound * 2.0f), 0.0f);
        path.moveTo(f14, fA5);
        path.rLineTo(fRound2, fRound3);
        path.moveTo(f14, -fA5);
        path.rLineTo(fRound2, -fRound3);
        path.close();
        canvas.save();
        float strokeWidth = paint.getStrokeWidth();
        float fHeight = bounds.height() - (3.0f * strokeWidth);
        float f15 = this.f26844e;
        canvas.translate(bounds.centerX(), (strokeWidth * 1.5f) + f15 + ((((int) (fHeight - (f15 * 2.0f))) / 4) * 2));
        if (this.f26845f) {
            canvas.rotate(fA4 * (z5 ? -1 : 1));
        } else if (z5) {
            canvas.rotate(180.0f);
        }
        canvas.drawPath(path, paint);
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.f26847h;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.f26847h;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i11) {
        Paint paint = this.f26840a;
        if (i11 != paint.getAlpha()) {
            paint.setAlpha(i11);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f26840a.setColorFilter(colorFilter);
        invalidateSelf();
    }

    public void setProgress(float f10) {
        if (this.f26848i != f10) {
            this.f26848i = f10;
            invalidateSelf();
        }
    }
}
