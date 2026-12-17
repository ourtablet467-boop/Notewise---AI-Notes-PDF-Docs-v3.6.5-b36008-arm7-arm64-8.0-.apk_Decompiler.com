package pu;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.Range;
import at.x0;
import cy.g9;
import cy.i9;
import cy.s7;
import cy.w6;
import cy.z6;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.EnumMap;
import java.util.List;
import la.x6;
import na.jd;
import na.kd;
import na.xd;
import uc.f1;
import uc.w0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public abstract class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Range f35672a = new Range(1, 30);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Range f35673b = new Range(1, 100);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Range f35674c = new Range(10, 100);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Range f35675d = new Range(10, Integer.valueOf(com.huawei.hms.network.ai.z.f11586t));

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Range f35676e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Range f35677f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Range f35678g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Range f35679h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final EnumMap f35680i;

    static {
        Float fValueOf = Float.valueOf(0.0f);
        f35676e = new Range(fValueOf, Float.valueOf(10.0f));
        f35677f = new Range(0, 10);
        f35678g = new Range(fValueOf, Float.valueOf(100.0f));
        f35679h = new Range(fValueOf, Float.valueOf(1.0f));
        f35680i = new EnumMap(i9.class);
        for (i9 i9Var : i9.values()) {
            int iOrdinal = i9Var.ordinal();
            if (iOrdinal == 2 || iOrdinal == 3 || iOrdinal == 4) {
                EnumMap enumMap = f35680i;
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(64, 64, Bitmap.Config.ARGB_8888);
                bitmapCreateBitmap.setHasMipMap(true);
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                Paint paint = new Paint(1);
                paint.setColor(-1);
                int iOrdinal2 = i9Var.ordinal();
                if (iOrdinal2 == 2) {
                    canvas.drawCircle(32.0f, 32.0f, 12.0f, paint);
                } else if (iOrdinal2 == 3) {
                    canvas.drawRect(0.0f, 27.0f, 64.0f, 37.0f, paint);
                } else if (iOrdinal2 == 4) {
                    canvas.drawRect(27.0f, 0.0f, 37.0f, 64.0f, paint);
                    canvas.drawRect(0.0f, 27.0f, 64.0f, 37.0f, paint);
                }
                enumMap.put(i9Var, bitmapCreateBitmap);
            }
        }
    }

    public static void a(Path path, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17) {
        float fC = (float) xd.c(1.0f, 0.0f, f12 == 0.0f ? 0.0f : (f14 - f10) / f12, f13 == 0.0f ? 0.0f : (f15 - f11) / f13);
        float fQ = kd.q(360.0f, ((float) xd.c(1.0f, 0.0f, f12 == 0.0f ? 0.0f : (f16 - f10) / f12, f13 == 0.0f ? 0.0f : (f17 - f11) / f13)) - fC);
        if (fQ > 180.0f) {
            fQ -= 360.0f;
        }
        path.arcTo(jd.b(f10, f11, f12 * 2.0f, f13 * 2.0f), fC, fQ, false);
    }

    public static void b(Path path, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, float f19) {
        float fC = (float) xd.c(1.0f, 0.0f, f12 == 0.0f ? 0.0f : (f14 - f10) / f12, f13 == 0.0f ? 0.0f : (f15 - f11) / f13);
        float fQ = kd.q(360.0f, ((float) xd.c(1.0f, 0.0f, f12 == 0.0f ? 0.0f : (f16 - f10) / f12, f13 == 0.0f ? 0.0f : (f17 - f11) / f13)) - fC);
        float f21 = fQ - 360.0f;
        double radians = Math.toRadians((fQ / 2.0f) + fC);
        float fSin = (((float) Math.sin(radians)) * f13 * f19) + (((float) Math.cos(radians)) * f12 * f18);
        double radians2 = Math.toRadians((f21 / 2.0f) + fC);
        float fSin2 = (((float) Math.sin(radians2)) * f13 * f19) + (((float) Math.cos(radians2)) * f12 * f18);
        RectF rectFB = jd.b(f10, f11, f12 * 2.0f, f13 * 2.0f);
        if (fSin < fSin2) {
            fQ = f21;
        }
        path.arcTo(rectFB, fC, fQ, false);
    }

    public static void c(Path path, ArrayList arrayList, gu.b bVar) {
        Path path2;
        if (arrayList.isEmpty()) {
            path.moveTo(bVar.e(), bVar.n());
            path2 = path;
        } else {
            path2 = path;
            a(path2, bVar.b(), bVar.j(), bVar.s(), bVar.z(), ((gu.b) n2.q.f(1, arrayList)).d(), ((gu.b) n2.q.f(1, arrayList)).v(), bVar.e(), bVar.n());
        }
        path2.lineTo(bVar.d(), bVar.v());
        arrayList.add(bVar);
    }

    public static void d(Path path, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17) {
        double dAtan2 = Math.atan2((f15 - f11) / f13, (f14 - f10) / f12);
        double dAtan3 = Math.atan2((f17 - f11) / f13, (f16 - f10) / f12) - dAtan2;
        if (dAtan3 > 0.0d) {
            dAtan3 -= 6.283185307179586d;
        }
        path.arcTo(jd.b(f10, f11, f12 * 2.0f, f13 * 2.0f), (float) Math.toDegrees(dAtan2), (float) Math.toDegrees(dAtan3), false);
    }

    public static float e(z6 z6Var, int i11, float f10, float f11, float f12, float f13, float f14, boolean z5) {
        float fSin;
        float f15;
        int iIntValue = ((Integer) f35672a.clamp(Integer.valueOf(i11))).intValue();
        int iOrdinal = z6Var.ordinal();
        if (iOrdinal == 0 || iOrdinal == 1 || iOrdinal == 2) {
            fSin = 1.0f;
        } else {
            if (iOrdinal == 3) {
                float fSqrt = (float) Math.sqrt((f14 * f14) + (f13 * f13));
                if (fSqrt != 0.0f) {
                    double radians = Math.toRadians(90.0d);
                    fSin = ((((((f14 / fSqrt) * ((float) Math.sin(radians))) + ((f13 / fSqrt) * ((float) Math.cos(radians)))) + 1.0f) / 2.0f) * 1.0f) + 0.5f;
                }
            } else if (iOrdinal != 4) {
                throw new IncompatibleClassChangeError();
            }
            fSin = 1.0f;
        }
        float fSqrt2 = (float) Math.sqrt((12.0f - ((Float) f35676e.clamp(Float.valueOf(f12))).floatValue()) / 12.0f);
        Float fValueOf = Float.valueOf(f10);
        Range range = f35678g;
        float fFloatValue = ((Float) range.clamp(fValueOf)).floatValue() / ((Float) range.getUpper()).floatValue();
        float fFloatValue2 = ((Float) f35679h.clamp(Float.valueOf(f11))).floatValue();
        int iOrdinal2 = z6Var.ordinal();
        if (iOrdinal2 == 0) {
            f15 = iIntValue;
        } else if (iOrdinal2 != 1) {
            if (iOrdinal2 != 2 && iOrdinal2 != 3 && iOrdinal2 != 4) {
                throw new IncompatibleClassChangeError();
            }
            f15 = iIntValue;
        } else if (z5) {
            float f16 = iIntValue;
            f15 = ((((fFloatValue * 0.5f) + 1.0f) * f16 * fFloatValue2) + (f16 / ((fFloatValue * 2.0f) + 2.0f))) * fSqrt2;
        } else {
            f15 = iIntValue * fSqrt2;
        }
        float f17 = f15 * fSin;
        return (f17 <= 0.0f || Float.isNaN(f17) || Float.isInfinite(f17)) ? iIntValue : f17;
    }

    public static float f(s7 s7Var, float f10, boolean z5) {
        return e(s7Var.E(), s7Var.H(), s7Var.F(), f10, 0.0f, 0.0f, 0.0f, z5);
    }

    public static void g(Path path, ArrayList arrayList, Path path2) {
        if (arrayList.isEmpty()) {
            return;
        }
        gu.b bVar = (gu.b) arrayList.get(0);
        gu.b bVar2 = (gu.b) n2.q.f(1, arrayList);
        b(path, bVar2.q(), bVar2.G(), bVar2.f(), bVar2.o(), bVar2.d(), bVar2.v(), bVar2.r(), bVar2.g(), bVar2.q() - bVar2.b(), bVar2.G() - bVar2.j());
        path.lineTo(bVar2.B(), bVar2.t());
        int size = arrayList.size() - 2;
        while (size >= 0) {
            gu.b bVar3 = (gu.b) arrayList.get(size);
            a(path, bVar2.b(), bVar2.j(), bVar2.s(), bVar2.z(), bVar2.B(), bVar2.t(), bVar3.r(), bVar3.g());
            path.lineTo(bVar3.B(), bVar3.t());
            size--;
            bVar2 = bVar3;
        }
        b(path, bVar.b(), bVar.j(), bVar.s(), bVar.z(), bVar.B(), bVar.t(), bVar.e(), bVar.n(), bVar.b() - bVar.q(), bVar.j() - bVar.G());
        path.close();
        path2.addPath(path);
        path.reset();
        arrayList.clear();
    }

    public static Paint h(float f10, Paint.Style style) {
        Paint paint = new Paint();
        paint.reset();
        paint.setAntiAlias(true);
        paint.setDither(true);
        paint.setFilterBitmap(true);
        paint.setStyle(style);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeCap(Paint.Cap.SQUARE);
        paint.setStrokeWidth(f10);
        paint.setColor(-16777216);
        return paint;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0044  */
    public static Path i(f1 f1Var, float[] fArr, float f10) {
        boolean z5;
        Path path = new Path();
        if (!f1Var.isEmpty() && f10 > 0.0f) {
            g9 g9VarType = ((gu.k) f1Var.get(0)).f20805b.type();
            int i11 = 0;
            gu.j jVar = null;
            gu.j jVar2 = null;
            double d11 = 0.0d;
            while (i11 < f1Var.size()) {
                gu.k kVar = (gu.k) f1Var.get(i11);
                if (i11 != 0) {
                    z5 = i11 != f1Var.size() - 1;
                }
                if (x6.c(kVar.f20805b.k(), fArr)) {
                    if (jVar == null) {
                        jVar = kVar.f20805b;
                        d11 = 0.0d;
                    }
                    jVar2 = kVar.f20806c;
                }
                double dN0 = (kVar.n0() * ((double) f10)) + d11;
                if (dN0 <= 1.0d || jVar == null || jVar2 == null) {
                    jVar = jVar;
                    jVar2 = jVar2;
                } else {
                    gu.j jVar3 = jVar;
                    gu.j jVar4 = jVar2;
                    k(w(g9VarType, jVar3.x(), jVar3.y(), jVar3.H(), jVar4.x(), jVar4.y(), jVar4.H()), path, z5);
                    jVar = null;
                    jVar2 = null;
                }
                i11++;
                d11 = dN0;
            }
            if (jVar != null && jVar2 != null) {
                gu.j jVar5 = jVar;
                gu.j jVar6 = jVar2;
                k(w(g9VarType, jVar5.x(), jVar5.y(), jVar5.H(), jVar6.x(), jVar6.y(), jVar6.H()), path, false);
            }
        }
        return path;
    }

    public static Path j(f1 f1Var, float[] fArr, float f10) {
        Path path = new Path();
        if (!f1Var.isEmpty() && f10 > 0.0f) {
            boolean z5 = false;
            g9 g9VarType = ((gu.k) f1Var.get(0)).f20805b.type();
            Path path2 = new Path();
            ArrayList arrayList = new ArrayList();
            int i11 = 0;
            boolean z11 = false;
            gu.j jVar = null;
            gu.j jVar2 = null;
            double d11 = 0.0d;
            while (i11 < f1Var.size()) {
                gu.k kVar = (gu.k) f1Var.get(i11);
                boolean z12 = (i11 == 0 || i11 == f1Var.size() + (-1)) ? z5 : true;
                boolean zC = x6.c(kVar.f20805b.k(), fArr);
                if (zC) {
                    if (jVar == null) {
                        jVar = kVar.f20805b;
                        if (!z11) {
                            g(path2, arrayList, path);
                        }
                        d11 = 0.0d;
                    }
                    jVar2 = kVar.f20806c;
                }
                double dN0 = kVar.n0();
                g9 g9Var = g9VarType;
                int i12 = i11;
                double d12 = (dN0 * ((double) f10)) + d11;
                if (d12 <= 1.0d || jVar == null || jVar2 == null) {
                    jVar = jVar;
                    jVar2 = jVar2;
                } else {
                    gu.j jVar3 = jVar;
                    gu.j jVar4 = jVar2;
                    gu.g gVarW = w(g9Var, jVar.x(), jVar3.y(), jVar3.H(), jVar4.x(), jVar4.y(), jVar4.H());
                    if (gVarW instanceof gu.b) {
                        g9Var = g9Var;
                        c(path2, arrayList, (gu.b) gVarW);
                    } else {
                        g9Var = g9Var;
                        g(path2, arrayList, path);
                        k(gVarW, path, z12);
                    }
                    jVar = null;
                    jVar2 = null;
                }
                i11 = i12 + 1;
                g9VarType = g9Var;
                z11 = zC;
                d11 = d12;
                z5 = false;
            }
            g9 g9Var2 = g9VarType;
            if (jVar != null && jVar2 != null) {
                gu.j jVar5 = jVar;
                gu.g gVarW2 = w(g9Var2, jVar.x(), jVar5.y(), jVar5.H(), jVar2.x(), jVar2.y(), jVar2.H());
                if (gVarW2 instanceof gu.b) {
                    c(path2, arrayList, (gu.b) gVarW2);
                } else {
                    g(path2, arrayList, path);
                    k(gVarW2, path, false);
                }
            }
            g(path2, arrayList, path);
        }
        return path;
    }

    public static void k(gu.g gVar, Path path, boolean z5) {
        if (gVar instanceof gu.b) {
            gu.b bVar = (gu.b) gVar;
            path.moveTo(bVar.e(), bVar.n());
            d(path, bVar.q(), bVar.G(), bVar.f(), bVar.o(), bVar.d(), bVar.v(), bVar.r(), bVar.g());
            d(path, bVar.b(), bVar.j(), bVar.s(), bVar.z(), bVar.B(), bVar.t(), bVar.e(), bVar.n());
            path.close();
            return;
        }
        if (gVar instanceof gu.d) {
            gu.d dVar = (gu.d) gVar;
            if (!z5) {
                path.addCircle(dVar.f20775b, dVar.f20776c, dVar.f20777d, Path.Direction.CCW);
            }
        } else if (gVar instanceof gu.f) {
            gu.f fVar = (gu.f) gVar;
            if (!z5) {
                path.addOval(jd.b(fVar.f20793b, fVar.f20794c, fVar.f20795d * 2.0f, fVar.f20796e * 2.0f), Path.Direction.CCW);
            }
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static Paint l(float f10, w6 w6Var, int i11) {
        Paint.Cap cap;
        Paint paint = new Paint();
        paint.reset();
        paint.setAntiAlias(true);
        paint.setDither(true);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeJoin(Paint.Join.ROUND);
        int iOrdinal = w6Var.ordinal();
        if (iOrdinal != 0 && iOrdinal != 1) {
            if (iOrdinal == 2) {
                cap = Paint.Cap.SQUARE;
            } else if (iOrdinal != 3) {
                throw new IncompatibleClassChangeError();
            }
            paint.setStrokeCap(cap);
            paint.setStrokeWidth(f10);
            paint.setColor(i11);
            return paint;
        }
        cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        paint.setStrokeWidth(f10);
        paint.setColor(i11);
        return paint;
    }

    public static Paint m(int i11) {
        Paint paint = new Paint();
        paint.reset();
        paint.setAntiAlias(true);
        paint.setDither(true);
        paint.setColor(i11);
        paint.setStyle(Paint.Style.FILL);
        return paint;
    }

    public static Path n(f1 f1Var, float f10) {
        Path path = new Path();
        if (!f1Var.isEmpty() && f10 > 0.0f) {
            if (f1Var.size() <= 2) {
                path.moveTo(((PointF) f1Var.get(0)).x, ((PointF) f1Var.get(0)).y);
                if (f1Var.size() == 2) {
                    path.lineTo(((PointF) f1Var.get(1)).x, ((PointF) f1Var.get(1)).y);
                    return path;
                }
            } else {
                int size = f1Var.size() - 1;
                float fH = 0.0f;
                for (int size2 = f1Var.size() - 1; size2 > 0; size2--) {
                    fH += (float) kd.h((PointF) f1Var.get(size2), (PointF) f1Var.get(size2 - 1));
                    if (fH >= 5.0f) {
                        size = size2;
                        break;
                    }
                }
                PointF pointF = (PointF) f1Var.get(0);
                path.moveTo(pointF.x, pointF.y);
                float f11 = 0.0f;
                float f12 = 0.0f;
                int i11 = 1;
                while (i11 < f1Var.size()) {
                    PointF pointF2 = (PointF) f1Var.get(i11);
                    float fH2 = (float) kd.h(pointF, pointF2);
                    f11 += fH2;
                    float f13 = (fH2 * f10) + f12;
                    boolean z5 = f11 < 5.0f;
                    boolean z11 = i11 >= size;
                    if (f13 > 1.0f || z5 || z11) {
                        path.lineTo(pointF2.x, pointF2.y);
                        f12 = 0.0f;
                    } else {
                        f12 = f13;
                    }
                    i11++;
                    pointF = pointF2;
                }
            }
        }
        return path;
    }

    public static BitmapShader o(i9 i9Var, float f10, float f11, float f12) {
        Bitmap bitmap;
        EnumMap enumMap = f35680i;
        if (!enumMap.containsKey(i9Var) || (bitmap = (Bitmap) enumMap.get(i9Var)) == null) {
            return null;
        }
        Shader.TileMode tileMode = Shader.TileMode.REPEAT;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        Matrix matrix = new Matrix();
        matrix.setScale(f12, f12);
        matrix.postTranslate(f10, f11);
        if (i9Var == i9.TAPE_PATTERN_TYPE_LINE) {
            matrix.postRotate(45.0f);
        }
        bitmapShader.setLocalMatrix(matrix);
        return bitmapShader;
    }

    public static Path p(f1 f1Var, float f10) {
        if (f10 <= 0.0f || f1Var.size() < 2) {
            return new Path();
        }
        Path pathQ = q((PointF) f1Var.get(1), (PointF) f1Var.get(0), f10);
        Path pathQ2 = q((PointF) s.f.o(2, f1Var), (PointF) s.f.o(1, f1Var), f10);
        Path path = new Path();
        path.addPath(pathQ);
        path.addPath(pathQ2);
        return path;
    }

    public static Path q(PointF pointF, PointF pointF2, float f10) {
        float[] fArr = {pointF2.x - pointF.x, pointF2.y - pointF.y};
        xd.h(fArr, 1.0d);
        float f11 = f10 / 2.0f;
        float[] fArr2 = {(fArr[0] * f11) + pointF2.x, (fArr[1] * f11) + pointF2.y};
        Path path = new Path();
        int iFloor = (int) Math.floor(f10 / (((float) (10.0d / Math.tan(Math.toRadians(60.0d)))) * 2.0f));
        if (iFloor <= 2) {
            return path;
        }
        float[] fArr3 = {-fArr[1], fArr[0]};
        float f12 = fArr2[0];
        float f13 = fArr3[0];
        float f14 = fArr2[1];
        float f15 = fArr3[1];
        float[] fArr4 = {(f13 * f11) + f12, (f15 * f11) + f14};
        float[] fArr5 = {f12 - (f13 * f11), f14 - (f15 * f11)};
        float f16 = fArr5[0];
        float f17 = fArr4[0];
        float f18 = fArr5[1];
        float f19 = fArr4[1];
        float[] fArr6 = {f16 - f17, f18 - f19};
        path.moveTo(f17, f19);
        int i11 = 0;
        while (i11 < iFloor) {
            float f21 = iFloor;
            float f22 = (i11 + 0.5f) / f21;
            path.lineTo((fArr[0] * 10.0f) + (fArr6[0] * f22) + fArr4[0], (fArr[1] * 10.0f) + (fArr6[1] * f22) + fArr4[1]);
            i11++;
            float f23 = i11 / f21;
            path.lineTo((fArr6[0] * f23) + fArr4[0], (fArr6[1] * f23) + fArr4[1]);
        }
        path.lineTo(fArr5[0], fArr5[1]);
        path.close();
        return path;
    }

    public static float[] r(List list, float f10, int i11) {
        if (list.isEmpty()) {
            return new float[0];
        }
        x0 x0Var = (x0) list.get(0);
        int i12 = 1;
        x0 x0Var2 = (x0) a2.b.d(1, list);
        if (list.size() <= 2) {
            return new float[]{x0Var.d(), x0Var.e(), x0Var2.d(), x0Var2.e()};
        }
        double d11 = 0.0d;
        int i13 = 1;
        while (i13 < list.size() - i12) {
            x0 x0Var3 = (x0) list.get(i13);
            double dF = kd.f(x0Var3.f1641i, x0Var3.f1642j, x0Var.f1641i, x0Var.f1642j, x0Var2.f1641i, x0Var2.f1642j);
            d11 += dF * dF;
            i13++;
            i12 = i12;
        }
        int i14 = i12;
        if (Math.sqrt(d11 / ((double) (list.size() - 2))) >= Math.min(i11, kd.e(x0Var.d(), x0Var.e(), x0Var2.d(), x0Var2.e()) * ((double) f10))) {
            return new float[0];
        }
        float fD = x0Var.d();
        float fE = x0Var.e();
        float fD2 = x0Var2.d();
        float fE2 = x0Var2.e();
        float[] fArr = new float[4];
        fArr[0] = fD;
        fArr[i14] = fE;
        fArr[2] = fD2;
        fArr[3] = fE2;
        return fArr;
    }

    public static f1 s(float f10, float f11, float f12, float f13) {
        Object[] objArrCopyOf = new Object[4];
        float[] fArrK = kd.k(f10, f11, f12, f13, 10.0f);
        int length = fArrK.length / 2;
        int i11 = 0;
        int i12 = 0;
        boolean z5 = false;
        while (i11 < length) {
            int i13 = i11 * 2;
            PointF pointF = new PointF(fArrK[i13], fArrK[i13 + 1]);
            int iC = w0.c(objArrCopyOf.length, i12 + 1);
            if (objArrCopyOf.length < iC || z5) {
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, iC);
                z5 = false;
            }
            objArrCopyOf[i12] = pointF;
            i11++;
            i12++;
        }
        return f1.h(objArrCopyOf, i12);
    }

    public static RectF t(f1 f1Var, float f10) {
        PointF pointF = (PointF) f1Var.get(0);
        RectF rectFB = jd.b(pointF.x, pointF.y, f10, f10);
        for (int i11 = 1; i11 < f1Var.size(); i11++) {
            PointF pointF2 = (PointF) f1Var.get(i11);
            rectFB.union(jd.b(pointF2.x, pointF2.y, f10, f10));
        }
        return rectFB;
    }

    public static RectF u(f1 f1Var, float f10, float f11) {
        RectF rectFT = t(f1Var, f10);
        float f12 = f10 / 2.0f;
        float f13 = f11 + f12;
        RectF rectF = new RectF(((PointF) f1Var.get(0)).x, ((PointF) f1Var.get(0)).y - f12, ((PointF) f1Var.get(0)).x + f13, ((PointF) f1Var.get(0)).y + f12);
        Matrix matrix = new Matrix();
        matrix.setRotate((float) Math.toDegrees(Math.atan2(((PointF) f1Var.get(0)).y - ((PointF) f1Var.get(1)).y, ((PointF) f1Var.get(0)).x - ((PointF) f1Var.get(1)).x)), ((PointF) f1Var.get(0)).x, ((PointF) f1Var.get(0)).y);
        matrix.mapRect(rectF);
        int size = f1Var.size();
        int i11 = size - 1;
        RectF rectF2 = new RectF(((PointF) f1Var.get(i11)).x, ((PointF) f1Var.get(i11)).y - f12, ((PointF) f1Var.get(i11)).x + f13, ((PointF) f1Var.get(i11)).y + f12);
        Matrix matrix2 = new Matrix();
        int i12 = size - 2;
        matrix2.setRotate((float) Math.toDegrees(Math.atan2(((PointF) f1Var.get(i11)).y - ((PointF) f1Var.get(i12)).y, ((PointF) f1Var.get(i11)).x - ((PointF) f1Var.get(i12)).x)), ((PointF) f1Var.get(i11)).x, ((PointF) f1Var.get(i11)).y);
        matrix2.mapRect(rectF2);
        rectFT.union(rectF);
        rectFT.union(rectF2);
        return rectFT;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static g9 v(z6 z6Var) {
        int iOrdinal = z6Var.ordinal();
        if (iOrdinal != 0 && iOrdinal != 1 && iOrdinal != 2) {
            if (iOrdinal == 3) {
                return g9.STROKE_POINT_TYPE_ELLIPSE;
            }
            if (iOrdinal != 4) {
                throw new IncompatibleClassChangeError();
            }
        }
        return g9.STROKE_POINT_TYPE_CIRCLE;
    }

    public static gu.g w(g9 g9Var, float f10, float f11, float f12, float f13, float f14, float f15) {
        int iOrdinal = g9Var.ordinal();
        if (iOrdinal != 0 && iOrdinal != 1) {
            if (iOrdinal == 2) {
                float f16 = f12 / 2.0f;
                float f17 = f16 / 3.0f;
                float f18 = f15 / 2.0f;
                float f19 = f18 / 3.0f;
                float[] fArrO = jd.o(f10, f11 * 3.0f, f16, f13, f14 * 3.0f, f18);
                if (fArrO.length == 0) {
                    return f16 > f18 ? new gu.f(f10, f11, f16, f17) : new gu.f(f13, f14, f18, f19);
                }
                return new gu.e(f10, f11, f13, f14, f16, f17, f18, f19, fArrO[0], fArrO[1] / 3.0f, fArrO[2], fArrO[3] / 3.0f, fArrO[6], fArrO[7] / 3.0f, fArrO[4], fArrO[5] / 3.0f);
            }
            if (iOrdinal != 3) {
                throw new IncompatibleClassChangeError();
            }
        }
        float f21 = f12 / 2.0f;
        float f22 = f15 / 2.0f;
        float[] fArrO2 = jd.o(f10, f11, f21, f13, f14, f22);
        if (fArrO2.length == 0) {
            return f12 > f15 ? new gu.d(f10, f11, f21) : new gu.d(f13, f14, f22);
        }
        return new gu.c(f10, f11, f21, f13, f14, f22, fArrO2[0], fArrO2[1], fArrO2[2], fArrO2[3], fArrO2[6], fArrO2[7], fArrO2[4], fArrO2[5]);
    }
}
