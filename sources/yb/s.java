package yb;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Pair;
import na.jf;
import na.nc;
import oa.x9;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class s extends q {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f46151f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f46152g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f46153h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f46154i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f46155j;
    public float k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f46156l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f46157m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f46158n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Pair f46159o;

    @Override // yb.q
    public final void a(Canvas canvas, Rect rect, float f10, boolean z5, boolean z11) {
        if (this.f46151f != rect.width()) {
            this.f46151f = rect.width();
            g();
        }
        float fE = e();
        canvas.translate((rect.width() / 2.0f) + rect.left, Math.max(0.0f, (rect.height() - fE) / 2.0f) + (rect.height() / 2.0f) + rect.top);
        w wVar = (w) this.f46143a;
        if (wVar.f46181q) {
            canvas.scale(-1.0f, 1.0f);
        }
        float f11 = this.f46151f / 2.0f;
        float f12 = fE / 2.0f;
        canvas.clipRect(-f11, -f12, f11, f12);
        int i11 = wVar.f46049a;
        this.f46152g = i11 * f10;
        this.f46153h = Math.min(i11 / 2, wVar.a()) * f10;
        this.f46155j = wVar.f46059l * f10;
        this.f46154i = Math.min(wVar.f46049a / 2.0f, wVar.e()) * f10;
        if (z5 || z11) {
            if (z5 && wVar.f46055g == 2) {
                canvas.scale(1.0f, -1.0f);
            } else if (z11 && wVar.f46056h == 1) {
                canvas.scale(1.0f, -1.0f);
            }
            if (z5 || (z11 && wVar.f46056h != 3)) {
                canvas.translate(0.0f, ((1.0f - f10) * wVar.f46049a) / 2.0f);
            }
        }
        if (z11 && wVar.f46056h == 3) {
            this.f46158n = f10;
        } else {
            this.f46158n = 1.0f;
        }
    }

    @Override // yb.q
    public final void b(int i11, int i12, Canvas canvas, Paint paint) {
        int iA = nc.a(i11, i12);
        this.f46157m = false;
        w wVar = (w) this.f46143a;
        if (wVar.f46182r <= 0 || iA == 0) {
            return;
        }
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(iA);
        Integer num = wVar.f46183s;
        p pVar = new p(new float[]{(this.f46151f / 2.0f) - (num != null ? (wVar.f46182r / 2.0f) + num.floatValue() : this.f46152g / 2.0f), 0.0f}, new float[]{1.0f, 0.0f});
        int i13 = wVar.f46182r;
        j(canvas, paint, pVar, i13, i13, (this.f46153h * i13) / this.f46152g, null, 0.0f, 0.0f, 0.0f, false);
    }

    @Override // yb.q
    public final void c(Canvas canvas, Paint paint, o oVar, int i11) {
        int iA = nc.a(oVar.f46134c, i11);
        this.f46157m = oVar.f46139h;
        float f10 = oVar.f46132a;
        float f11 = oVar.f46133b;
        int i12 = oVar.f46135d;
        i(canvas, paint, f10, f11, iA, i12, i12, oVar.f46136e, oVar.f46137f, true);
    }

    @Override // yb.q
    public final void d(Canvas canvas, Paint paint, float f10, float f11, int i11, int i12, int i13) {
        int iA = nc.a(i11, i12);
        this.f46157m = false;
        i(canvas, paint, f10, f11, iA, i13, i13, 0.0f, 0.0f, false);
    }

    @Override // yb.q
    public final int e() {
        e eVar = this.f46143a;
        return (((w) eVar).f46059l * 2) + ((w) eVar).f46049a;
    }

    @Override // yb.q
    public final int f() {
        return -1;
    }

    @Override // yb.q
    public final void g() {
        Path path = this.f46144b;
        path.rewind();
        w wVar = (w) this.f46143a;
        if (wVar.b(this.f46157m)) {
            int i11 = this.f46157m ? wVar.f46058j : wVar.k;
            float f10 = this.f46151f;
            int i12 = (int) (f10 / i11);
            this.k = f10 / i12;
            for (int i13 = 0; i13 <= i12; i13++) {
                int i14 = i13 * 2;
                float f11 = i14 + 1;
                path.cubicTo(i14 + 0.48f, 0.0f, f11 - 0.48f, 1.0f, f11, 1.0f);
                float f12 = f11 + 0.48f;
                float f13 = i14 + 2;
                path.cubicTo(f12, 1.0f, f13 - 0.48f, 0.0f, f13, 0.0f);
            }
            Matrix matrix = this.f46147e;
            matrix.reset();
            matrix.setScale(this.k / 2.0f, -2.0f);
            matrix.postTranslate(0.0f, 1.0f);
            path.transform(matrix);
        } else {
            path.lineTo(this.f46151f, 0.0f);
        }
        this.f46146d.setPath(path, false);
    }

    public final void i(Canvas canvas, Paint paint, float f10, float f11, int i11, int i12, int i13, float f12, float f13, boolean z5) {
        float fA;
        float fA2;
        w wVar;
        int i14;
        float f14;
        Canvas canvas2;
        Pair pair = this.f46159o;
        float fA3 = jf.a(f10, 0.0f, 1.0f);
        float fA4 = jf.a(f11, 0.0f, 1.0f);
        float fA5 = x9.a(1.0f - this.f46158n, 1.0f, fA3);
        float fA6 = x9.a(1.0f - this.f46158n, 1.0f, fA4);
        int iA = (int) ((jf.a(fA5, 0.0f, 0.01f) * i12) / 0.01f);
        int iA2 = (int) (((1.0f - jf.a(fA6, 0.99f, 1.0f)) * i13) / 0.01f);
        float f15 = this.f46151f;
        int i15 = (int) ((fA5 * f15) + iA);
        int i16 = (int) ((fA6 * f15) - iA2);
        float f16 = this.f46153h;
        float f17 = this.f46154i;
        if (f16 != f17) {
            float fMax = Math.max(f16, f17);
            float f18 = this.f46151f;
            float f19 = fMax / f18;
            fA = x9.a(this.f46153h, this.f46154i, jf.a(i15 / f18, 0.0f, f19) / f19);
            float f21 = this.f46153h;
            float f22 = this.f46154i;
            float f23 = this.f46151f;
            fA2 = x9.a(f21, f22, jf.a((f23 - i16) / f23, 0.0f, f19) / f19);
        } else {
            fA = f16;
            fA2 = fA;
        }
        float f24 = (-this.f46151f) / 2.0f;
        w wVar2 = (w) this.f46143a;
        boolean z11 = wVar2.b(this.f46157m) && z5 && f12 > 0.0f;
        if (i15 <= i16) {
            float f25 = i15 + fA;
            float f26 = i16 - fA2;
            float f27 = fA * 2.0f;
            float f28 = fA2 * 2.0f;
            paint.setColor(i11);
            paint.setAntiAlias(true);
            paint.setStrokeWidth(this.f46152g);
            ((p) pair.first).b();
            ((p) pair.second).b();
            ((p) pair.first).e(f25 + f24);
            ((p) pair.second).e(f26 + f24);
            if (i15 == 0 && f26 + fA2 < f25 + fA) {
                p pVar = (p) pair.first;
                float f29 = this.f46152g;
                j(canvas, paint, pVar, f27, f29, fA, (p) pair.second, f28, f29, fA2, true);
                return;
            }
            if (f25 - fA > f26 - fA2) {
                p pVar2 = (p) pair.second;
                float f31 = this.f46152g;
                j(canvas, paint, pVar2, f28, f31, fA2, (p) pair.first, f27, f31, fA, false);
                return;
            }
            float f32 = fA2;
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeCap(wVar2.c() ? Paint.Cap.ROUND : Paint.Cap.BUTT);
            if (z11) {
                float f33 = this.f46151f;
                float f34 = f25 / f33;
                float f35 = f26 / f33;
                if (this.f46157m) {
                    wVar = wVar2;
                    i14 = wVar.f46058j;
                } else {
                    wVar = wVar2;
                    i14 = wVar.k;
                }
                if (i14 != this.f46156l) {
                    this.f46156l = i14;
                    g();
                }
                Path path = this.f46145c;
                path.rewind();
                float f36 = (-this.f46151f) / 2.0f;
                boolean zB = wVar.b(this.f46157m);
                if (zB) {
                    float f37 = this.f46151f;
                    f14 = 1.0f;
                    float f38 = this.k;
                    float f39 = f37 / f38;
                    float f40 = f13 / f39;
                    float f41 = f39 / (f39 + 1.0f);
                    f34 = (f34 + f40) * f41;
                    f35 = (f35 + f40) * f41;
                    f36 -= f38 * f13;
                } else {
                    f14 = 1.0f;
                }
                PathMeasure pathMeasure = this.f46146d;
                float length = pathMeasure.getLength() * f34;
                float length2 = pathMeasure.getLength() * f35;
                pathMeasure.getSegment(length, length2, path, true);
                p pVar3 = (p) pair.first;
                pVar3.b();
                pathMeasure.getPosTan(length, pVar3.f46140a, pVar3.f46141b);
                p pVar4 = (p) pair.second;
                pVar4.b();
                pathMeasure.getPosTan(length2, pVar4.f46140a, pVar4.f46141b);
                Matrix matrix = this.f46147e;
                matrix.reset();
                matrix.setTranslate(f36, 0.0f);
                pVar3.e(f36);
                pVar4.e(f36);
                if (zB) {
                    float f42 = this.f46155j * f12;
                    matrix.postScale(f14, f42);
                    pVar3.d(f42);
                    pVar4.d(f42);
                }
                path.transform(matrix);
                canvas2 = canvas;
                canvas2.drawPath(path, paint);
            } else {
                float[] fArr = ((p) pair.first).f46140a;
                float f43 = fArr[0];
                float f44 = fArr[1];
                float[] fArr2 = ((p) pair.second).f46140a;
                canvas.drawLine(f43, f44, fArr2[0], fArr2[1], paint);
                canvas2 = canvas;
                wVar = wVar2;
            }
            if (wVar.c()) {
                return;
            }
            if (f25 > 0.0f && fA > 0.0f) {
                j(canvas2, paint, (p) pair.first, f27, this.f46152g, fA, null, 0.0f, 0.0f, 0.0f, false);
            }
            if (f26 >= this.f46151f || f32 <= 0.0f) {
                return;
            }
            j(canvas, paint, (p) pair.second, f28, this.f46152g, f32, null, 0.0f, 0.0f, 0.0f, false);
        }
    }

    public final void j(Canvas canvas, Paint paint, p pVar, float f10, float f11, float f12, p pVar2, float f13, float f14, float f15, boolean z5) {
        float f16;
        float fMin = Math.min(f11, this.f46152g);
        float f17 = (-f10) / 2.0f;
        float f18 = (-fMin) / 2.0f;
        float f19 = f10 / 2.0f;
        float f21 = fMin / 2.0f;
        RectF rectF = new RectF(f17, f18, f19, f21);
        paint.setStyle(Paint.Style.FILL);
        canvas.save();
        if (pVar2 != null) {
            float[] fArr = pVar2.f46141b;
            float[] fArr2 = pVar2.f46140a;
            float fMin2 = Math.min(f14, this.f46152g);
            float fMin3 = Math.min(f13 / 2.0f, (f15 * fMin2) / this.f46152g);
            RectF rectF2 = new RectF();
            if (z5) {
                float f22 = (fArr2[0] - fMin3) - (pVar.f46140a[0] - f12);
                if (f22 > 0.0f) {
                    pVar2.e((-f22) / 2.0f);
                    f16 = f13 + f22;
                } else {
                    f16 = f13;
                }
                rectF2.set(0.0f, f18, f19, f21);
            } else {
                float f23 = (fArr2[0] + fMin3) - (pVar.f46140a[0] + f12);
                if (f23 < 0.0f) {
                    pVar2.e((-f23) / 2.0f);
                    f16 = f13 - f23;
                } else {
                    f16 = f13;
                }
                rectF2.set(f17, f18, 0.0f, f21);
            }
            RectF rectF3 = new RectF((-f16) / 2.0f, (-fMin2) / 2.0f, f16 / 2.0f, fMin2 / 2.0f);
            canvas.translate(fArr2[0], fArr2[1]);
            canvas.rotate(q.h(fArr));
            Path path = new Path();
            path.addRoundRect(rectF3, fMin3, fMin3, Path.Direction.CCW);
            canvas.clipPath(path);
            canvas.rotate(-q.h(fArr));
            canvas.translate(-fArr2[0], -fArr2[1]);
            float[] fArr3 = pVar.f46140a;
            canvas.translate(fArr3[0], fArr3[1]);
            canvas.rotate(q.h(pVar.f46141b));
            canvas.drawRect(rectF2, paint);
            canvas.drawRoundRect(rectF, f12, f12, paint);
        } else {
            float[] fArr4 = pVar.f46140a;
            canvas.translate(fArr4[0], fArr4[1]);
            canvas.rotate(q.h(pVar.f46141b));
            canvas.drawRoundRect(rectF, f12, f12, paint);
        }
        canvas.restore();
    }
}
