package x5;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PorterDuff;
import android.graphics.Shader;
import b3.i1;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final Matrix f45053p = new Matrix();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Path f45054a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Path f45055b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Matrix f45056c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Paint f45057d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Paint f45058e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public PathMeasure f45059f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final i f45060g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f45061h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f45062i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f45063j;
    public float k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f45064l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f45065m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Boolean f45066n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final w.e f45067o;

    public l() {
        this.f45056c = new Matrix();
        this.f45061h = 0.0f;
        this.f45062i = 0.0f;
        this.f45063j = 0.0f;
        this.k = 0.0f;
        this.f45064l = 255;
        this.f45065m = null;
        this.f45066n = null;
        this.f45067o = new w.e(0);
        this.f45060g = new i();
        this.f45054a = new Path();
        this.f45055b = new Path();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(i iVar, Matrix matrix, Canvas canvas, int i11, int i12) {
        int i13;
        float f10;
        int i14;
        Matrix matrix2 = iVar.f45040a;
        ArrayList arrayList = iVar.f45041b;
        matrix2.set(matrix);
        Matrix matrix3 = iVar.f45040a;
        matrix3.preConcat(iVar.f45049j);
        canvas.save();
        char c8 = 0;
        int i15 = 0;
        while (i15 < arrayList.size()) {
            j jVar = (j) arrayList.get(i15);
            if (jVar instanceof i) {
                a((i) jVar, matrix3, canvas, i11, i12);
            } else {
                if (jVar instanceof k) {
                    k kVar = (k) jVar;
                    float f11 = i11 / this.f45063j;
                    float f12 = i12 / this.k;
                    float fMin = Math.min(f11, f12);
                    Matrix matrix4 = this.f45056c;
                    matrix4.set(matrix3);
                    matrix4.postScale(f11, f12);
                    float[] fArr = {0.0f, 1.0f, 1.0f, 0.0f};
                    matrix3.mapVectors(fArr);
                    float fHypot = (float) Math.hypot(fArr[c8], fArr[1]);
                    boolean z5 = c8;
                    i13 = i15;
                    float fHypot2 = (float) Math.hypot(fArr[2], fArr[3]);
                    float f13 = (fArr[z5 ? 1 : 0] * fArr[3]) - (fArr[1] * fArr[2]);
                    float fMax = Math.max(fHypot, fHypot2);
                    float fAbs = fMax > 0.0f ? Math.abs(f13) / fMax : 0.0f;
                    if (fAbs != 0.0f) {
                        Path path = this.f45054a;
                        path.reset();
                        m0.d[] dVarArr = kVar.f45050a;
                        if (dVarArr != null) {
                            m0.d.b(dVarArr, path);
                        }
                        Path path2 = this.f45055b;
                        path2.reset();
                        if (kVar instanceof g) {
                            path2.setFillType(kVar.f45052c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                            path2.addPath(path, matrix4);
                            canvas.clipPath(path2);
                        } else {
                            h hVar = (h) kVar;
                            float f14 = hVar.f45035i;
                            if (f14 != 0.0f || hVar.f45036j != 1.0f) {
                                float f15 = hVar.k;
                                float f16 = (f14 + f15) % 1.0f;
                                float f17 = (hVar.f45036j + f15) % 1.0f;
                                if (this.f45059f == null) {
                                    this.f45059f = new PathMeasure();
                                }
                                this.f45059f.setPath(path, z5);
                                float length = this.f45059f.getLength();
                                float f18 = f16 * length;
                                float f19 = f17 * length;
                                path.reset();
                                if (f18 > f19) {
                                    this.f45059f.getSegment(f18, length, path, true);
                                    f10 = 0.0f;
                                    this.f45059f.getSegment(0.0f, f19, path, true);
                                } else {
                                    f10 = 0.0f;
                                    this.f45059f.getSegment(f18, f19, path, true);
                                }
                                path.rLineTo(f10, f10);
                            }
                            path2.addPath(path, matrix4);
                            i1 i1Var = hVar.f45032f;
                            float f21 = 255.0f;
                            if (((Shader) i1Var.f2197d) == null && i1Var.f2196c == 0) {
                                f21 = 255.0f;
                                i14 = 16777215;
                            } else {
                                if (this.f45058e == null) {
                                    i14 = 16777215;
                                    Paint paint = new Paint(1);
                                    this.f45058e = paint;
                                    paint.setStyle(Paint.Style.FILL);
                                } else {
                                    i14 = 16777215;
                                }
                                Paint paint2 = this.f45058e;
                                Shader shader = (Shader) i1Var.f2197d;
                                if (shader != null) {
                                    shader.setLocalMatrix(matrix4);
                                    paint2.setShader(shader);
                                    paint2.setAlpha(Math.round(hVar.f45034h * 255.0f));
                                } else {
                                    paint2.setShader(null);
                                    paint2.setAlpha(255);
                                    int i16 = i1Var.f2196c;
                                    float f22 = hVar.f45034h;
                                    PorterDuff.Mode mode = o.k;
                                    paint2.setColor((i16 & i14) | (((int) (Color.alpha(i16) * f22)) << 24));
                                }
                                paint2.setColorFilter(null);
                                path2.setFillType(hVar.f45052c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                                canvas.drawPath(path2, paint2);
                            }
                            i1 i1Var2 = hVar.f45030d;
                            if (((Shader) i1Var2.f2197d) != null || i1Var2.f2196c != 0) {
                                if (this.f45057d == null) {
                                    Paint paint3 = new Paint(1);
                                    this.f45057d = paint3;
                                    paint3.setStyle(Paint.Style.STROKE);
                                }
                                Paint paint4 = this.f45057d;
                                Paint.Join join = hVar.f45038m;
                                if (join != null) {
                                    paint4.setStrokeJoin(join);
                                }
                                Paint.Cap cap = hVar.f45037l;
                                if (cap != null) {
                                    paint4.setStrokeCap(cap);
                                }
                                paint4.setStrokeMiter(hVar.f45039n);
                                Shader shader2 = (Shader) i1Var2.f2197d;
                                if (shader2 != null) {
                                    shader2.setLocalMatrix(matrix4);
                                    paint4.setShader(shader2);
                                    paint4.setAlpha(Math.round(hVar.f45033g * f21));
                                } else {
                                    paint4.setShader(null);
                                    paint4.setAlpha(255);
                                    int i17 = i1Var2.f2196c;
                                    float f23 = hVar.f45033g;
                                    PorterDuff.Mode mode2 = o.k;
                                    paint4.setColor((i17 & i14) | (((int) (Color.alpha(i17) * f23)) << 24));
                                }
                                paint4.setColorFilter(null);
                                paint4.setStrokeWidth(hVar.f45031e * fMin * fAbs);
                                canvas.drawPath(path2, paint4);
                            }
                        }
                    }
                }
                i15 = i13 + 1;
                c8 = 0;
            }
            i13 = i15;
            i15 = i13 + 1;
            c8 = 0;
        }
        canvas.restore();
    }

    public float getAlpha() {
        return getRootAlpha() / 255.0f;
    }

    public int getRootAlpha() {
        return this.f45064l;
    }

    public void setAlpha(float f10) {
        setRootAlpha((int) (f10 * 255.0f));
    }

    public void setRootAlpha(int i11) {
        this.f45064l = i11;
    }

    public l(l lVar) {
        this.f45056c = new Matrix();
        this.f45061h = 0.0f;
        this.f45062i = 0.0f;
        this.f45063j = 0.0f;
        this.k = 0.0f;
        this.f45064l = 255;
        this.f45065m = null;
        this.f45066n = null;
        w.e eVar = new w.e(0);
        this.f45067o = eVar;
        this.f45060g = new i(lVar.f45060g, eVar);
        this.f45054a = new Path(lVar.f45054a);
        this.f45055b = new Path(lVar.f45055b);
        this.f45061h = lVar.f45061h;
        this.f45062i = lVar.f45062i;
        this.f45063j = lVar.f45063j;
        this.k = lVar.k;
        this.f45064l = lVar.f45064l;
        this.f45065m = lVar.f45065m;
        String str = lVar.f45065m;
        if (str != null) {
            eVar.put(str, this);
        }
        this.f45066n = lVar.f45066n;
    }
}
