package sb;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import dc.o;
import dc.p;
import dc.q;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class c extends Drawable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Paint f39176b;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f39182h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f39183i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f39184j;
    public int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f39185l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f39186m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public o f39188o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ColorStateList f39189p;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f39175a = p.f16808a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Path f39177c = new Path();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Rect f39178d = new Rect();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final RectF f39179e = new RectF();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final RectF f39180f = new RectF();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final b f39181g = new b(this);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f39187n = true;

    public c(o oVar) {
        this.f39188o = oVar;
        Paint paint = new Paint(1);
        this.f39176b = paint;
        paint.setStyle(Paint.Style.STROKE);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        boolean z5 = this.f39187n;
        Rect rect = this.f39178d;
        Paint paint = this.f39176b;
        if (z5) {
            copyBounds(rect);
            float fHeight = this.f39182h / rect.height();
            paint.setShader(new LinearGradient(0.0f, rect.top, 0.0f, rect.bottom, new int[]{m0.a.e(this.f39183i, this.f39186m), m0.a.e(this.f39184j, this.f39186m), m0.a.e(m0.a.h(this.f39184j, 0), this.f39186m), m0.a.e(m0.a.h(this.f39185l, 0), this.f39186m), m0.a.e(this.f39185l, this.f39186m), m0.a.e(this.k, this.f39186m)}, new float[]{0.0f, fHeight, 0.5f, 0.5f, 1.0f - fHeight, 1.0f}, Shader.TileMode.CLAMP));
            this.f39187n = false;
        }
        float strokeWidth = paint.getStrokeWidth() / 2.0f;
        copyBounds(rect);
        RectF rectF = this.f39179e;
        rectF.set(rect);
        dc.d dVar = this.f39188o.f16801e;
        Rect bounds = getBounds();
        RectF rectF2 = this.f39180f;
        rectF2.set(bounds);
        float fMin = Math.min(dVar.a(rectF2), rectF.width() / 2.0f);
        o oVar = this.f39188o;
        rectF2.set(getBounds());
        if (oVar.g(rectF2)) {
            rectF.inset(strokeWidth, strokeWidth);
            canvas.drawRoundRect(rectF, fMin, fMin, paint);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        return this.f39181g;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return this.f39182h > 0.0f ? -3 : -2;
    }

    @Override // android.graphics.drawable.Drawable
    public final void getOutline(Outline outline) {
        o oVar = this.f39188o;
        Rect bounds = getBounds();
        RectF rectF = this.f39180f;
        rectF.set(bounds);
        if (oVar.g(rectF)) {
            dc.d dVar = this.f39188o.f16801e;
            rectF.set(getBounds());
            outline.setRoundRect(getBounds(), dVar.a(rectF));
            return;
        }
        Rect rect = this.f39178d;
        copyBounds(rect);
        RectF rectF2 = this.f39179e;
        rectF2.set(rect);
        o oVar2 = this.f39188o;
        q qVar = this.f39175a;
        Path path = this.f39177c;
        qVar.b(oVar2, null, 1.0f, rectF2, null, path);
        k2.e.q(outline, path);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean getPadding(Rect rect) {
        o oVar = this.f39188o;
        Rect bounds = getBounds();
        RectF rectF = this.f39180f;
        rectF.set(bounds);
        if (oVar.g(rectF)) {
            int iRound = Math.round(this.f39182h);
            rect.set(iRound, iRound, iRound, iRound);
        }
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        ColorStateList colorStateList = this.f39189p;
        if (colorStateList == null || !colorStateList.isStateful()) {
            if (!super.isStateful()) {
                return false;
            }
        }
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        this.f39187n = true;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        int colorForState;
        ColorStateList colorStateList = this.f39189p;
        if (colorStateList != null && (colorForState = colorStateList.getColorForState(iArr, this.f39186m)) != this.f39186m) {
            this.f39187n = true;
            this.f39186m = colorForState;
        }
        if (this.f39187n) {
            invalidateSelf();
        }
        return this.f39187n;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i11) {
        this.f39176b.setAlpha(i11);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f39176b.setColorFilter(colorFilter);
        invalidateSelf();
    }
}
