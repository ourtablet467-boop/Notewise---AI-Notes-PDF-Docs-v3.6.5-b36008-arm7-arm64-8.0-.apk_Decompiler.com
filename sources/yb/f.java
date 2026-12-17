package yb;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.util.Pair;
import java.util.ArrayList;
import na.jf;
import na.nc;
import oa.x9;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class f extends q {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f46062f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f46063g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f46064h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f46065i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f46066j;
    public float k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f46067l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f46068m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f46069n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f46070o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final RectF f46071p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final Pair f46072q;

    public f(k kVar) {
        super(kVar);
        this.f46071p = new RectF();
        this.f46072q = new Pair(new p(), new p());
    }

    @Override // yb.q
    public final void a(Canvas canvas, Rect rect, float f10, boolean z5, boolean z11) {
        float fWidth = rect.width() / k();
        float fHeight = rect.height() / k();
        k kVar = (k) this.f46143a;
        float f11 = (kVar.f46102p / 2.0f) + kVar.f46103q;
        canvas.translate((f11 * fWidth) + rect.left, (f11 * fHeight) + rect.top);
        canvas.rotate(-90.0f);
        canvas.scale(fWidth, fHeight);
        if (kVar.f46104r != 0) {
            canvas.scale(1.0f, -1.0f);
            if (Build.VERSION.SDK_INT == 29) {
                canvas.rotate(0.1f);
            }
        }
        float f12 = -f11;
        canvas.clipRect(f12, f12, f11, f11);
        int i11 = kVar.f46049a;
        this.f46062f = i11 * f10;
        this.f46063g = Math.min(i11 / 2, kVar.a()) * f10;
        this.f46064h = kVar.f46059l * f10;
        int i12 = kVar.f46102p;
        int i13 = kVar.f46049a;
        float f13 = (i12 - i13) / 2.0f;
        this.f46065i = f13;
        if (z5 || z11) {
            float f14 = ((1.0f - f10) * i13) / 2.0f;
            if (!z5 || kVar.f46055g != 2) {
                if (!z11 || kVar.f46056h != 1) {
                    if (z5 && kVar.f46055g == 1) {
                        this.f46065i = f13 - f14;
                    } else if (z11 && kVar.f46056h == 2) {
                        this.f46065i = f13 - f14;
                    }
                }
            }
            this.f46065i = f13 + f14;
        }
        if (z11 && kVar.f46056h == 3) {
            this.f46070o = f10;
        } else {
            this.f46070o = 1.0f;
        }
    }

    @Override // yb.q
    public final void b(int i11, int i12, Canvas canvas, Paint paint) {
    }

    @Override // yb.q
    public final void c(Canvas canvas, Paint paint, o oVar, int i11) {
        int iA = nc.a(oVar.f46134c, i11);
        canvas.save();
        canvas.rotate(oVar.f46138g);
        this.f46069n = oVar.f46139h;
        float f10 = oVar.f46132a;
        float f11 = oVar.f46133b;
        int i12 = oVar.f46135d;
        i(canvas, paint, f10, f11, iA, i12, i12, oVar.f46136e, oVar.f46137f, true);
        canvas.restore();
    }

    @Override // yb.q
    public final void d(Canvas canvas, Paint paint, float f10, float f11, int i11, int i12, int i13) {
        int iA = nc.a(i11, i12);
        this.f46069n = false;
        i(canvas, paint, f10, f11, iA, i13, i13, 0.0f, 0.0f, false);
    }

    @Override // yb.q
    public final int e() {
        return k();
    }

    @Override // yb.q
    public final int f() {
        return k();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // yb.q
    public final void g() {
        int i11;
        Path path = this.f46144b;
        path.rewind();
        path.moveTo(1.0f, 0.0f);
        int i12 = 0;
        int i13 = 0;
        while (true) {
            i11 = 2;
            if (i13 >= 2) {
                break;
            }
            path.cubicTo(1.0f, 0.5522848f, 0.5522848f, 1.0f, 0.0f, 1.0f);
            path.cubicTo(-0.5522848f, 1.0f, -1.0f, 0.5522848f, -1.0f, 0.0f);
            path.cubicTo(-1.0f, -0.5522848f, -0.5522848f, -1.0f, 0.0f, -1.0f);
            path.cubicTo(0.5522848f, -1.0f, 1.0f, -0.5522848f, 1.0f, 0.0f);
            i13++;
        }
        Matrix matrix = this.f46147e;
        matrix.reset();
        float f10 = this.f46065i;
        matrix.setScale(f10, f10);
        path.transform(matrix);
        k kVar = (k) this.f46143a;
        boolean zB = kVar.b(this.f46069n);
        PathMeasure pathMeasure = this.f46146d;
        if (zB) {
            pathMeasure.setPath(path, false);
            float f11 = this.k;
            path.rewind();
            float length = pathMeasure.getLength();
            float f12 = 2.0f;
            int iMax = Math.max(3, (int) ((length / (this.f46069n ? kVar.f46058j : kVar.k)) / 2.0f)) * 2;
            this.f46066j = length / iMax;
            ArrayList arrayList = new ArrayList();
            for (int i14 = 0; i14 < iMax; i14++) {
                p pVar = new p();
                float f13 = i14;
                pathMeasure.getPosTan(this.f46066j * f13, pVar.f46140a, pVar.f46141b);
                p pVar2 = new p();
                float f14 = this.f46066j;
                pathMeasure.getPosTan((f14 / 2.0f) + (f13 * f14), pVar2.f46140a, pVar2.f46141b);
                arrayList.add(pVar);
                pVar2.a(f11 * 2.0f);
                arrayList.add(pVar2);
            }
            arrayList.add((p) arrayList.get(0));
            p pVar3 = (p) arrayList.get(0);
            float[] fArr = pVar3.f46140a;
            char c8 = 1;
            path.moveTo(fArr[0], fArr[1]);
            int i15 = 1;
            while (i15 < arrayList.size()) {
                p pVar4 = (p) arrayList.get(i15);
                float f15 = (this.f46066j / f12) * 0.48f;
                float[] fArr2 = pVar3.f46140a;
                float[] fArr3 = pVar3.f46141b;
                float[] fArr4 = new float[i11];
                float[] fArr5 = new float[i11];
                System.arraycopy(fArr2, i12, fArr4, i12, i11);
                System.arraycopy(fArr3, i12, fArr5, i12, i11);
                new Matrix();
                float[] fArr6 = pVar4.f46140a;
                float[] fArr7 = pVar4.f46141b;
                float[] fArr8 = new float[i11];
                float[] fArr9 = new float[i11];
                System.arraycopy(fArr6, i12, fArr8, i12, i11);
                System.arraycopy(fArr7, i12, fArr9, i12, i11);
                new Matrix();
                char c11 = c8;
                float fAtan2 = (float) Math.atan2(fArr5[c8], fArr5[i12]);
                double d11 = fArr4[i12];
                double d12 = f15;
                int i16 = i12;
                double d13 = fAtan2;
                fArr4[i16] = (float) ((Math.cos(d13) * d12) + d11);
                fArr4[c11] = (float) ((Math.sin(d13) * d12) + ((double) fArr4[c11]));
                double d14 = -f15;
                double dAtan2 = (float) Math.atan2(fArr9[c11], fArr9[i16]);
                fArr8[i16] = (float) ((Math.cos(dAtan2) * d14) + ((double) fArr8[i16]));
                float fSin = (float) ((Math.sin(dAtan2) * d14) + ((double) fArr8[c11]));
                fArr8[c11] = fSin;
                float f16 = fArr4[i16];
                float f17 = fArr4[c11];
                float f18 = fArr8[i16];
                float[] fArr10 = pVar4.f46140a;
                path.cubicTo(f16, f17, f18, fSin, fArr10[i16], fArr10[c11]);
                i15++;
                pVar3 = pVar4;
                c8 = c11;
                i12 = i16;
                pathMeasure = pathMeasure;
                i11 = 2;
                f12 = 2.0f;
            }
        }
        pathMeasure.setPath(path, i12);
    }

    public final void i(Canvas canvas, Paint paint, float f10, float f11, int i11, int i12, int i13, float f12, float f13, boolean z5) {
        float f14;
        Canvas canvas2;
        float f15 = f11 >= f10 ? f11 - f10 : (f11 + 1.0f) - f10;
        float f16 = f10 % 1.0f;
        if (f16 < 0.0f) {
            f16 += 1.0f;
        }
        if (this.f46070o < 1.0f) {
            float f17 = f16 + f15;
            if (f17 > 1.0f) {
                i(canvas, paint, f16, 1.0f, i11, i12, 0, f12, f13, z5);
                i(canvas, paint, 1.0f, f17, i11, 0, i13, f12, f13, z5);
                return;
            }
        }
        float degrees = (float) Math.toDegrees(this.f46063g / this.f46065i);
        float f18 = f15 - 0.99f;
        if (f18 >= 0.0f) {
            float f19 = ((f18 * degrees) / 180.0f) / 0.01f;
            f15 += f19;
            if (!z5) {
                f16 -= f19 / 2.0f;
            }
        }
        float fA = x9.a(1.0f - this.f46070o, 1.0f, f16);
        float fA2 = x9.a(0.0f, this.f46070o, f15);
        float degrees2 = (float) Math.toDegrees(i12 / this.f46065i);
        float degrees3 = ((fA2 * 360.0f) - degrees2) - ((float) Math.toDegrees(i13 / this.f46065i));
        float f21 = (fA * 360.0f) + degrees2;
        if (degrees3 <= 0.0f) {
            return;
        }
        k kVar = (k) this.f46143a;
        boolean z11 = kVar.b(this.f46069n) && z5 && f12 > 0.0f;
        paint.setAntiAlias(true);
        paint.setColor(i11);
        paint.setStrokeWidth(this.f46062f);
        float f22 = this.f46063g * 2.0f;
        float f23 = degrees * 2.0f;
        PathMeasure pathMeasure = this.f46146d;
        if (degrees3 < f23) {
            float f24 = degrees3 / f23;
            float f25 = (degrees * f24) + f21;
            p pVar = new p();
            if (z11) {
                float length = (pathMeasure.getLength() * (f25 / 360.0f)) / 2.0f;
                float f26 = this.f46064h * f12;
                float f27 = this.f46065i;
                if (f27 != this.f46068m || f26 != this.k) {
                    this.k = f26;
                    this.f46068m = f27;
                    g();
                }
                pathMeasure.getPosTan(length, pVar.f46140a, pVar.f46141b);
            } else {
                pVar.c(f25 + 90.0f);
                pVar.a(-this.f46065i);
            }
            paint.setStyle(Paint.Style.FILL);
            j(canvas, paint, pVar, f22, this.f46062f, f24);
            return;
        }
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(kVar.c() ? Paint.Cap.ROUND : Paint.Cap.BUTT);
        float f28 = f21 + degrees;
        float f29 = degrees3 - f23;
        Pair pair = this.f46072q;
        ((p) pair.first).b();
        ((p) pair.second).b();
        if (z11) {
            float f31 = f28 / 360.0f;
            float f32 = f29 / 360.0f;
            float f33 = this.f46064h * f12;
            int i14 = this.f46069n ? kVar.f46058j : kVar.k;
            float f34 = this.f46065i;
            if (f34 != this.f46068m || f33 != this.k || i14 != this.f46067l) {
                this.k = f33;
                this.f46067l = i14;
                this.f46068m = f34;
                g();
            }
            Path path = this.f46145c;
            path.rewind();
            float fA3 = jf.a(f32, 0.0f, 1.0f);
            if (kVar.b(this.f46069n)) {
                float f35 = f13 / ((float) ((((double) this.f46065i) * 6.283185307179586d) / ((double) this.f46066j)));
                f31 += f35;
                f14 = 0.0f - (f35 * 360.0f);
            } else {
                f14 = 0.0f;
            }
            float f36 = f31 % 1.0f;
            float length2 = (pathMeasure.getLength() * f36) / 2.0f;
            float length3 = (pathMeasure.getLength() * (f36 + fA3)) / 2.0f;
            pathMeasure.getSegment(length2, length3, path, true);
            p pVar2 = (p) pair.first;
            pVar2.b();
            pathMeasure.getPosTan(length2, pVar2.f46140a, pVar2.f46141b);
            p pVar3 = (p) pair.second;
            pVar3.b();
            pathMeasure.getPosTan(length3, pVar3.f46140a, pVar3.f46141b);
            Matrix matrix = this.f46147e;
            matrix.reset();
            matrix.setRotate(f14);
            pVar2.c(f14);
            pVar3.c(f14);
            path.transform(matrix);
            canvas2 = canvas;
            canvas2.drawPath(path, paint);
        } else {
            ((p) pair.first).c(f28 + 90.0f);
            ((p) pair.first).a(-this.f46065i);
            ((p) pair.second).c(f28 + f29 + 90.0f);
            ((p) pair.second).a(-this.f46065i);
            float f37 = this.f46065i;
            float f38 = -f37;
            RectF rectF = this.f46071p;
            rectF.set(f38, f38, f37, f37);
            canvas.drawArc(rectF, f28, f29, false, paint);
            canvas2 = canvas;
        }
        if (kVar.c() || this.f46063g <= 0.0f) {
            return;
        }
        paint.setStyle(Paint.Style.FILL);
        j(canvas2, paint, (p) pair.first, f22, this.f46062f, 1.0f);
        j(canvas, paint, (p) pair.second, f22, this.f46062f, 1.0f);
    }

    public final void j(Canvas canvas, Paint paint, p pVar, float f10, float f11, float f12) {
        float fMin = Math.min(f11, this.f46062f);
        float f13 = f10 / 2.0f;
        float fMin2 = Math.min(f13, (this.f46063g * fMin) / this.f46062f);
        RectF rectF = new RectF((-f10) / 2.0f, (-fMin) / 2.0f, f13, fMin / 2.0f);
        canvas.save();
        float[] fArr = pVar.f46140a;
        canvas.translate(fArr[0], fArr[1]);
        canvas.rotate(q.h(pVar.f46141b));
        canvas.scale(f12, f12);
        canvas.drawRoundRect(rectF, fMin2, fMin2, paint);
        canvas.restore();
    }

    public final int k() {
        e eVar = this.f46143a;
        return (((k) eVar).f46103q * 2) + ((k) eVar).f46102p;
    }
}
