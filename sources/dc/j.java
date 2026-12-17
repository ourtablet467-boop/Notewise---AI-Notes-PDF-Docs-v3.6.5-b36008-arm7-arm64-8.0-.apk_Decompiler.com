package dc;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.StateSet;
import com.google.android.gms.internal.mlkit_vision_digital_ink.bw;
import dw.r2;
import java.util.BitSet;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public class j extends Drawable implements z {
    public static final Paint G;
    public static final i[] H;
    public o A;
    public m1.h B;
    public final m1.g[] C;
    public float[] D;
    public float[] E;
    public r2 F;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c7.c f16769b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public h f16770c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final x[] f16771d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final x[] f16772e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final BitSet f16773f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f16774g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f16775h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Matrix f16776i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Path f16777j;
    public final Path k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final RectF f16778l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final RectF f16779m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Region f16780n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Region f16781o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Paint f16782p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final Paint f16783q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final cc.a f16784r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final c7.d f16785s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final q f16786t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public PorterDuffColorFilter f16787u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public PorterDuffColorFilter f16788v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f16789w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final RectF f16790x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f16791y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f16792z;

    static {
        Paint paint = new Paint(1);
        G = paint;
        paint.setColor(-1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        H = new i[4];
        int i11 = 0;
        while (true) {
            i[] iVarArr = H;
            if (i11 >= iVarArr.length) {
                return;
            }
            iVarArr[i11] = new i(i11);
            i11++;
        }
    }

    public j() {
        this(new o());
    }

    public static float c(RectF rectF, o oVar, float[] fArr) {
        if (fArr != null) {
            if (fArr.length > 1) {
                float f10 = fArr[0];
                for (int i11 = 1; i11 < fArr.length; i11++) {
                    if (fArr[i11] != f10) {
                        return -1.0f;
                    }
                }
            }
            if (oVar.f()) {
                return fArr[0];
            }
        } else if (oVar.g(rectF)) {
            return oVar.f16801e.a(rectF);
        }
        return -1.0f;
    }

    public final boolean A() {
        PorterDuffColorFilter porterDuffColorFilter;
        PorterDuffColorFilter porterDuffColorFilter2 = this.f16787u;
        PorterDuffColorFilter porterDuffColorFilter3 = this.f16788v;
        h hVar = this.f16770c;
        ColorStateList colorStateList = hVar.f16756f;
        PorterDuff.Mode mode = hVar.f16757g;
        if (colorStateList == null || mode == null) {
            int color = this.f16782p.getColor();
            int iD = d(color);
            this.f16789w = iD;
            porterDuffColorFilter = iD != color ? new PorterDuffColorFilter(iD, PorterDuff.Mode.SRC_IN) : null;
        } else {
            int iD2 = d(colorStateList.getColorForState(getState(), 0));
            this.f16789w = iD2;
            porterDuffColorFilter = new PorterDuffColorFilter(iD2, mode);
        }
        this.f16787u = porterDuffColorFilter;
        this.f16770c.getClass();
        this.f16788v = null;
        this.f16770c.getClass();
        return (Objects.equals(porterDuffColorFilter2, this.f16787u) && Objects.equals(porterDuffColorFilter3, this.f16788v)) ? false : true;
    }

    public final void B() {
        h hVar = this.f16770c;
        float f10 = hVar.f16763n + 0.0f;
        hVar.f16765p = (int) Math.ceil(0.75f * f10);
        this.f16770c.f16766q = (int) Math.ceil(f10 * 0.25f);
        A();
        super.invalidateSelf();
    }

    public void a() {
        invalidateSelf();
    }

    public final void b(Path path, RectF rectF) {
        h hVar = this.f16770c;
        this.f16786t.b(hVar.f16751a, this.D, hVar.f16760j, rectF, this.f16785s, path);
        if (this.f16770c.f16759i != 1.0f) {
            Matrix matrix = this.f16776i;
            matrix.reset();
            float f10 = this.f16770c.f16759i;
            matrix.setScale(f10, f10, rectF.width() / 2.0f, rectF.height() / 2.0f);
            path.transform(matrix);
        }
        path.computeBounds(this.f16790x, true);
    }

    public final int d(int i11) {
        h hVar = this.f16770c;
        float f10 = hVar.f16763n + 0.0f + hVar.f16762m;
        qb.a aVar = hVar.f16753c;
        if (aVar != null) {
            i11 = aVar.a(i11, f10);
        }
        return i11;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Paint paint;
        PorterDuffColorFilter porterDuffColorFilter = this.f16787u;
        Paint paint2 = this.f16782p;
        paint2.setColorFilter(porterDuffColorFilter);
        int alpha = paint2.getAlpha();
        int i11 = this.f16770c.f16761l;
        paint2.setAlpha(((i11 + (i11 >>> 7)) * alpha) >>> 8);
        PorterDuffColorFilter porterDuffColorFilter2 = this.f16788v;
        Paint paint3 = this.f16783q;
        paint3.setColorFilter(porterDuffColorFilter2);
        paint3.setStrokeWidth(this.f16770c.k);
        int alpha2 = paint3.getAlpha();
        int i12 = this.f16770c.f16761l;
        paint3.setAlpha(((i12 + (i12 >>> 7)) * alpha2) >>> 8);
        Paint.Style style = this.f16770c.f16767r;
        if (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.FILL) {
            boolean z5 = this.f16774g;
            paint = paint2;
            Path path = this.f16777j;
            if (z5) {
                b(path, h());
                this.f16774g = false;
            }
            h hVar = this.f16770c;
            int i13 = hVar.f16764o;
            if (i13 != 1 && hVar.f16765p > 0 && (i13 == 2 || (!n() && !path.isConvex() && Build.VERSION.SDK_INT < 29))) {
                canvas.save();
                double d11 = 0;
                canvas.translate((int) (Math.sin(Math.toRadians(d11)) * ((double) this.f16770c.f16766q)), (int) (Math.cos(Math.toRadians(d11)) * ((double) this.f16770c.f16766q)));
                if (this.f16791y) {
                    RectF rectF = this.f16790x;
                    int iWidth = (int) (rectF.width() - getBounds().width());
                    int iHeight = (int) (rectF.height() - getBounds().height());
                    if (iWidth < 0 || iHeight < 0) {
                        throw new IllegalStateException("Invalid shadow bounds. Check that the treatments result in a valid path.");
                    }
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap((this.f16770c.f16765p * 2) + ((int) rectF.width()) + iWidth, (this.f16770c.f16765p * 2) + ((int) rectF.height()) + iHeight, Bitmap.Config.ARGB_8888);
                    Canvas canvas2 = new Canvas(bitmapCreateBitmap);
                    float f10 = (getBounds().left - this.f16770c.f16765p) - iWidth;
                    float f11 = (getBounds().top - this.f16770c.f16765p) - iHeight;
                    canvas2.translate(-f10, -f11);
                    e(canvas2);
                    canvas.drawBitmap(bitmapCreateBitmap, f10, f11, (Paint) null);
                    bitmapCreateBitmap.recycle();
                    canvas.restore();
                } else {
                    e(canvas);
                    canvas.restore();
                }
            }
            f(canvas, paint, path, this.f16770c.f16751a, this.D, h());
        } else {
            paint = paint2;
        }
        if (l()) {
            if (this.f16775h) {
                this.A = this.f16770c.f16751a.i(this.f16769b);
                float[] fArr = this.D;
                if (fArr != null) {
                    if (this.E == null) {
                        this.E = new float[fArr.length];
                    }
                    float fJ = j();
                    int i14 = 0;
                    while (true) {
                        float[] fArr2 = this.D;
                        if (i14 >= fArr2.length) {
                            break;
                        }
                        this.E[i14] = Math.max(0.0f, fArr2[i14] - fJ);
                        i14++;
                    }
                } else {
                    this.E = null;
                }
                o oVar = this.A;
                float[] fArr3 = this.E;
                float f12 = this.f16770c.f16760j;
                RectF rectFH = h();
                RectF rectF2 = this.f16779m;
                rectF2.set(rectFH);
                float fJ2 = j();
                rectF2.inset(fJ2, fJ2);
                this.f16786t.b(oVar, fArr3, f12, rectF2, null, this.k);
                this.f16775h = false;
            }
            g(canvas);
        }
        paint.setAlpha(alpha);
        paint3.setAlpha(alpha2);
    }

    public final void e(Canvas canvas) {
        this.f16773f.cardinality();
        int i11 = this.f16770c.f16766q;
        Path path = this.f16777j;
        cc.a aVar = this.f16784r;
        if (i11 != 0) {
            canvas.drawPath(path, aVar.f4190a);
        }
        for (int i12 = 0; i12 < 4; i12++) {
            x xVar = this.f16771d[i12];
            int i13 = this.f16770c.f16765p;
            Matrix matrix = x.f16836b;
            xVar.a(matrix, aVar, i13, canvas);
            this.f16772e[i12].a(matrix, aVar, this.f16770c.f16765p, canvas);
        }
        if (this.f16791y) {
            double d11 = 0;
            int iSin = (int) (Math.sin(Math.toRadians(d11)) * ((double) this.f16770c.f16766q));
            int iCos = (int) (Math.cos(Math.toRadians(d11)) * ((double) this.f16770c.f16766q));
            canvas.translate(-iSin, -iCos);
            canvas.drawPath(path, G);
            canvas.translate(iSin, iCos);
        }
    }

    public final void f(Canvas canvas, Paint paint, Path path, o oVar, float[] fArr, RectF rectF) {
        float fC = c(rectF, oVar, fArr);
        if (fC < 0.0f) {
            canvas.drawPath(path, paint);
        } else {
            float f10 = fC * this.f16770c.f16760j;
            canvas.drawRoundRect(rectF, f10, f10, paint);
        }
    }

    public void g(Canvas canvas) {
        o oVar = this.A;
        float[] fArr = this.E;
        RectF rectFH = h();
        RectF rectF = this.f16779m;
        rectF.set(rectFH);
        float fJ = j();
        rectF.inset(fJ, fJ);
        f(canvas, this.f16783q, this.k, oVar, fArr, rectF);
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f16770c.f16761l;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        return this.f16770c;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        if (this.f16770c.f16764o == 2) {
            return;
        }
        RectF rectFH = h();
        if (rectFH.isEmpty()) {
            return;
        }
        float fC = c(rectFH, this.f16770c.f16751a, this.D);
        if (fC >= 0.0f) {
            outline.setRoundRect(getBounds(), fC * this.f16770c.f16760j);
            return;
        }
        boolean z5 = this.f16774g;
        Path path = this.f16777j;
        if (z5) {
            b(path, rectFH);
            this.f16774g = false;
        }
        k2.e.q(outline, path);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean getPadding(Rect rect) {
        Rect rect2 = this.f16770c.f16758h;
        if (rect2 == null) {
            return super.getPadding(rect);
        }
        rect.set(rect2);
        return true;
    }

    @Override // dc.z
    public final o getShapeAppearanceModel() {
        return this.f16770c.f16751a;
    }

    @Override // android.graphics.drawable.Drawable
    public final Region getTransparentRegion() {
        Rect bounds = getBounds();
        Region region = this.f16780n;
        region.set(bounds);
        RectF rectFH = h();
        Path path = this.f16777j;
        b(path, rectFH);
        Region region2 = this.f16781o;
        region2.setPath(path, region);
        region.op(region2, Region.Op.DIFFERENCE);
        return region;
    }

    public final RectF h() {
        Rect bounds = getBounds();
        RectF rectF = this.f16778l;
        rectF.set(bounds);
        return rectF;
    }

    public final float i() {
        float[] fArr = this.D;
        if (fArr != null) {
            return (((fArr[3] + fArr[2]) - fArr[1]) - fArr[0]) / 2.0f;
        }
        RectF rectFH = h();
        o oVar = this.f16770c.f16751a;
        q qVar = this.f16786t;
        qVar.getClass();
        float fA = oVar.f16801e.a(rectFH);
        o oVar2 = this.f16770c.f16751a;
        qVar.getClass();
        float fA2 = oVar2.f16804h.a(rectFH) + fA;
        o oVar3 = this.f16770c.f16751a;
        qVar.getClass();
        float fA3 = fA2 - oVar3.f16803g.a(rectFH);
        o oVar4 = this.f16770c.f16751a;
        qVar.getClass();
        return (fA3 - oVar4.f16802f.a(rectFH)) / 2.0f;
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        this.f16774g = true;
        this.f16775h = true;
        super.invalidateSelf();
    }

    /* JADX WARN: Code duplicated, block: B:26:0x005b  */
    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList;
        if (!super.isStateful() && ((colorStateList = this.f16770c.f16756f) == null || !colorStateList.isStateful())) {
            this.f16770c.getClass();
            ColorStateList colorStateList2 = this.f16770c.f16755e;
            if (colorStateList2 == null || !colorStateList2.isStateful()) {
                ColorStateList colorStateList3 = this.f16770c.f16754d;
                if (colorStateList3 == null || !colorStateList3.isStateful()) {
                    c0 c0Var = this.f16770c.f16752b;
                    if (c0Var == null || !c0Var.d()) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public final float j() {
        if (l()) {
            return this.f16783q.getStrokeWidth() / 2.0f;
        }
        return 0.0f;
    }

    public final float k() {
        float[] fArr = this.D;
        return fArr != null ? fArr[3] : this.f16770c.f16751a.f16801e.a(h());
    }

    public final boolean l() {
        Paint.Style style = this.f16770c.f16767r;
        if (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.STROKE) {
            if (this.f16783q.getStrokeWidth() > 0.0f) {
                return true;
            }
        }
        return false;
    }

    public final void m(Context context) {
        this.f16770c.f16753c = new qb.a(context);
        B();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        this.f16770c = new h(this.f16770c);
        return this;
    }

    public final boolean n() {
        if (!this.f16770c.f16751a.g(h())) {
            float[] fArr = this.D;
            if (fArr != null) {
                if (fArr.length > 1) {
                    float f10 = fArr[0];
                    int i11 = 1;
                    while (true) {
                        if (i11 >= fArr.length) {
                            break;
                        }
                        if (fArr[i11] == f10) {
                            i11++;
                        }
                    }
                }
                if (this.f16770c.f16751a.f()) {
                }
            }
            return false;
        }
        return true;
    }

    public final void o(m1.h hVar) {
        if (this.B != hVar) {
            this.B = hVar;
            int i11 = 0;
            while (true) {
                m1.g[] gVarArr = this.C;
                if (i11 >= gVarArr.length) {
                    break;
                }
                if (gVarArr[i11] == null) {
                    gVarArr[i11] = new m1.g(this, H[i11]);
                }
                m1.g gVar = gVarArr[i11];
                m1.h hVar2 = new m1.h();
                hVar2.a((float) hVar.f28254b);
                double d11 = hVar.f28253a;
                hVar2.b((float) (d11 * d11));
                gVar.f28250m = hVar2;
                i11++;
            }
            z(getState(), true);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        this.f16774g = true;
        this.f16775h = true;
        super.onBoundsChange(rect);
        if (this.f16770c.f16752b != null && !rect.isEmpty()) {
            z(getState(), this.f16792z);
        }
        this.f16792z = rect.isEmpty();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        boolean z5 = false;
        if (this.f16770c.f16752b != null) {
            z(iArr, false);
        }
        boolean zY = y(iArr);
        boolean zA = A();
        if (zY || zA) {
            z5 = true;
        }
        if (z5) {
            invalidateSelf();
        }
        return z5;
    }

    public final void p(float f10) {
        h hVar = this.f16770c;
        if (hVar.f16763n != f10) {
            hVar.f16763n = f10;
            B();
        }
    }

    public final void q(ColorStateList colorStateList) {
        h hVar = this.f16770c;
        if (hVar.f16754d != colorStateList) {
            hVar.f16754d = colorStateList;
            onStateChange(getState());
        }
    }

    public final void r(float f10) {
        h hVar = this.f16770c;
        if (hVar.f16760j != f10) {
            hVar.f16760j = f10;
            this.f16774g = true;
            this.f16775h = true;
            invalidateSelf();
        }
    }

    public final void s(int i11) {
        this.f16784r.a(i11);
        this.f16770c.getClass();
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i11) {
        h hVar = this.f16770c;
        if (hVar.f16761l != i11) {
            hVar.f16761l = i11;
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f16770c.getClass();
        super.invalidateSelf();
    }

    @Override // dc.z
    public final void setShapeAppearanceModel(o oVar) {
        h hVar = this.f16770c;
        hVar.f16751a = oVar;
        hVar.f16752b = null;
        this.D = null;
        this.E = null;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i11) {
        setTintList(ColorStateList.valueOf(i11));
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.f16770c.f16756f = colorStateList;
        A();
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        h hVar = this.f16770c;
        if (hVar.f16757g != mode) {
            hVar.f16757g = mode;
            A();
            super.invalidateSelf();
        }
    }

    public final void t() {
        h hVar = this.f16770c;
        if (hVar.f16764o != 2) {
            hVar.f16764o = 2;
            super.invalidateSelf();
        }
    }

    public final void u(int i11) {
        h hVar = this.f16770c;
        if (hVar.f16766q != i11) {
            hVar.f16766q = i11;
            super.invalidateSelf();
        }
    }

    public final void v(c0 c0Var) {
        h hVar = this.f16770c;
        if (hVar.f16752b != c0Var) {
            hVar.f16752b = c0Var;
            z(getState(), true);
            invalidateSelf();
        }
    }

    public final void w(ColorStateList colorStateList) {
        h hVar = this.f16770c;
        if (hVar.f16755e != colorStateList) {
            hVar.f16755e = colorStateList;
            onStateChange(getState());
        }
    }

    public final void x(float f10) {
        this.f16770c.k = f10;
        invalidateSelf();
    }

    public final boolean y(int[] iArr) {
        boolean z5;
        Paint paint;
        int color;
        int colorForState;
        Paint paint2;
        int color2;
        int colorForState2;
        if (this.f16770c.f16754d == null || color2 == (colorForState2 = this.f16770c.f16754d.getColorForState(iArr, (color2 = (paint2 = this.f16782p).getColor())))) {
            z5 = false;
        } else {
            paint2.setColor(colorForState2);
            z5 = true;
        }
        if (this.f16770c.f16755e == null || color == (colorForState = this.f16770c.f16755e.getColorForState(iArr, (color = (paint = this.f16783q).getColor())))) {
            return z5;
        }
        paint.setColor(colorForState);
        return true;
    }

    public final void z(int[] iArr, boolean z5) {
        o oVarA;
        d dVar;
        int i11;
        RectF rectFH = h();
        if (this.f16770c.f16752b == null || rectFH.isEmpty()) {
            return;
        }
        boolean z11 = z5 | (this.B == null);
        if (this.D == null) {
            this.D = new float[4];
        }
        c0 c0Var = this.f16770c.f16752b;
        o[] oVarArr = c0Var.f16739d;
        int i12 = c0Var.f16736a;
        int[][] iArr2 = c0Var.f16738c;
        a0 a0Var = c0Var.f16743h;
        a0 a0Var2 = c0Var.f16742g;
        a0 a0Var3 = c0Var.f16741f;
        a0 a0Var4 = c0Var.f16740e;
        int i13 = 0;
        while (true) {
            if (i13 >= i12) {
                i13 = -1;
                break;
            } else if (StateSet.stateSetMatches(iArr2[i13], iArr)) {
                break;
            } else {
                i13++;
            }
        }
        if (i13 < 0) {
            int[] iArr3 = StateSet.WILD_CARD;
            int i14 = 0;
            while (true) {
                if (i14 >= i12) {
                    i11 = -1;
                    break;
                } else {
                    if (StateSet.stateSetMatches(iArr2[i14], iArr3)) {
                        i11 = i14;
                        break;
                    }
                    i14++;
                }
            }
            i13 = i11;
        }
        if (a0Var4 == null && a0Var3 == null && a0Var2 == null && a0Var == null) {
            oVarA = oVarArr[i13];
        } else {
            bw bwVarH = oVarArr[i13].h();
            if (a0Var4 != null) {
                bwVarH.f6981e = a0Var4.c(iArr);
            }
            if (a0Var3 != null) {
                bwVarH.f6982f = a0Var3.c(iArr);
            }
            if (a0Var2 != null) {
                bwVarH.f6984h = a0Var2.c(iArr);
            }
            if (a0Var != null) {
                bwVarH.f6983g = a0Var.c(iArr);
            }
            oVarA = bwVarH.a();
        }
        int i15 = 0;
        while (i15 < 4) {
            this.f16786t.getClass();
            if (i15 == 1) {
                dVar = oVarA.f16803g;
            } else if (i15 != 2) {
                dVar = i15 != 3 ? oVarA.f16802f : oVarA.f16801e;
            } else {
                dVar = oVarA.f16804h;
            }
            float fA = dVar.a(rectFH);
            if (z11) {
                this.D[i15] = fA;
            }
            m1.g[] gVarArr = this.C;
            m1.g gVar = gVarArr[i15];
            if (gVar != null) {
                gVar.a(fA);
                if (z11) {
                    gVarArr[i15].d();
                }
            }
            i15++;
        }
        if (z11) {
            invalidateSelf();
        }
    }

    public j(Context context, AttributeSet attributeSet, int i11, int i12) {
        this(o.c(context, attributeSet, i11, i12).a());
    }

    public j(o oVar) {
        this(new h(oVar));
    }

    public j(h hVar) {
        this.f16769b = new c7.c(this, 13);
        this.f16771d = new x[4];
        this.f16772e = new x[4];
        this.f16773f = new BitSet(8);
        this.f16776i = new Matrix();
        this.f16777j = new Path();
        this.k = new Path();
        this.f16778l = new RectF();
        this.f16779m = new RectF();
        this.f16780n = new Region();
        this.f16781o = new Region();
        Paint paint = new Paint(1);
        this.f16782p = paint;
        Paint paint2 = new Paint(1);
        this.f16783q = paint2;
        this.f16784r = new cc.a();
        this.f16786t = Looper.getMainLooper().getThread() == Thread.currentThread() ? p.f16808a : new q();
        this.f16790x = new RectF();
        this.f16791y = true;
        this.f16792z = true;
        this.C = new m1.g[4];
        this.f16770c = hVar;
        paint2.setStyle(Paint.Style.STROKE);
        paint.setStyle(Paint.Style.FILL);
        A();
        y(getState());
        this.f16785s = new c7.d(this, 9);
    }
}
