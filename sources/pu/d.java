package pu;

import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.util.Range;
import java.util.Locale;
import na.kd;
import na.wd;
import na.xd;
import rs.tYZV.rDwfgPvJwavdOj;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public abstract class d {
    public static final Paint A;
    public static final Paint B;
    public static final Range C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Paint f35687a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Paint f35688b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Paint f35689c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Paint f35690d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Paint f35691e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Paint f35692f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Paint f35693g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Paint f35694h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Paint f35695i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Paint f35696j;
    public static final Paint k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final Paint f35697l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final Paint f35698m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final Paint f35699n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final Paint f35700o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final float[] f35701p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final float f35702q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final Paint f35703r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final Paint f35704s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final Paint f35705t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final float[] f35706u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final Paint f35707v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final Paint f35708w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final Paint f35709x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final Paint f35710y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final Paint f35711z;

    public static void a(Canvas canvas, RectF rectF, Matrix matrix) {
        if (!rectF.isEmpty()) {
            if (kd.p(rectF)) {
                return;
            }
            int iSave = canvas.save();
            if (matrix != null) {
                canvas.concat(matrix);
            }
            canvas.drawRect(rectF, f35689c);
            float fMin = Math.min(rectF.width(), rectF.height()) * 0.28f;
            if (fMin > 0.0f) {
                float f10 = 0.78f * fMin;
                float f11 = fMin / 2.0f;
                float f12 = f10 / 2.0f;
                RectF rectF2 = new RectF(rectF.centerX() - f11, rectF.centerY() - f12, rectF.centerX() + f11, rectF.centerY() + f12);
                float fMax = Math.max(2.0f, Math.min(rectF2.width(), rectF2.height()) * 0.1f);
                Paint paintC = a2.b.c(true, true);
                paintC.setStyle(Paint.Style.STROKE);
                paintC.setColor(-1);
                paintC.setStrokeCap(Paint.Cap.ROUND);
                paintC.setStrokeJoin(Paint.Join.ROUND);
                paintC.setStrokeWidth(fMax);
                canvas.drawRect(rectF2, paintC);
                float fMin2 = Math.min(rectF2.width(), rectF2.height()) * 0.16f;
                float f13 = fMin2 / 2.0f;
                float fWidth = (rectF2.width() * 0.16f) + rectF2.left + f13;
                float fHeight = (rectF2.height() * 0.18f) + rectF2.top + f13;
                Paint paintC2 = a2.b.c(true, true);
                paintC2.setStyle(Paint.Style.FILL);
                paintC2.setColor(-1);
                canvas.drawCircle(fWidth, fHeight, f13, paintC2);
                Path path = new Path();
                path.moveTo((rectF2.width() * 0.14f) + rectF2.left, rectF2.bottom - (rectF2.height() * 0.18f));
                path.lineTo((rectF2.width() * 0.38f) + rectF2.left, (rectF2.height() * 0.52f) + rectF2.top);
                path.lineTo((rectF2.width() * 0.56f) + rectF2.left, (rectF2.height() * 0.68f) + rectF2.top);
                path.lineTo((rectF2.width() * 0.74f) + rectF2.left, (rectF2.height() * 0.42f) + rectF2.top);
                path.lineTo(rectF2.right - (rectF2.width() * 0.14f), rectF2.bottom - (rectF2.height() * 0.18f));
                canvas.drawPath(path, paintC);
            }
            canvas.restoreToCount(iSave);
        }
    }

    public static void b(Canvas canvas, float f10, float f11, float f12, float f13, boolean z5, int i11) {
        if (z5) {
            canvas.drawLine(f10, f11, f12, f13, f35708w);
        }
        float f14 = f12 - f10;
        float f15 = f13 - f11;
        String str = String.format(Locale.getDefault(), "%5.1f°", Float.valueOf((360.0f - kd.v(1, ((float) xd.d(f14, f15)) % 360.0f)) % 360.0f));
        int iE = z.d.e(i11);
        Paint paint = f35709x;
        if (iE == 0) {
            canvas.drawText(str, ((f10 + f12) / 2.0f) - 24.0f, ((f11 + f13) / 2.0f) + 10.0f, paint);
            return;
        }
        if (iE != 1) {
            return;
        }
        float fSqrt = (float) Math.sqrt((f15 * f15) + (f14 * f14));
        if (fSqrt != 0.0f) {
            f14 = (f14 / fSqrt) * 80.0f;
            f15 = (f15 / fSqrt) * 80.0f;
        }
        canvas.drawText(str, f10 - f14, f11 - f15, paint);
    }

    public static Paint c(String str) {
        Paint paintC = a2.b.c(true, true);
        paintC.setStyle(Paint.Style.STROKE);
        paintC.setStrokeCap(Paint.Cap.ROUND);
        paintC.setStrokeJoin(Paint.Join.ROUND);
        paintC.setColor(wd.m(str));
        paintC.setStrokeWidth(4.0f);
        return paintC;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static Paint d(String str, boolean z5) {
        Paint paintC = a2.b.c(true, true);
        paintC.setStyle(Paint.Style.STROKE);
        paintC.setColor(wd.m(str));
        paintC.setStrokeWidth(4.0f);
        paintC.setStrokeCap(Paint.Cap.ROUND);
        paintC.setStrokeJoin(Paint.Join.ROUND);
        if (z5) {
            paintC.setPathEffect(new DashPathEffect(new float[]{10.0f, 14.0f}, 12.0f));
        }
        return paintC;
    }

    public static Paint e(String str) {
        Paint paintC = a2.b.c(true, true);
        paintC.setStyle(Paint.Style.FILL_AND_STROKE);
        paintC.setColor(wd.m(str));
        paintC.setStrokeWidth(4.0f);
        return paintC;
    }

    public static Paint f(String str) {
        Paint paintC = a2.b.c(true, true);
        paintC.setStyle(Paint.Style.STROKE);
        paintC.setPathEffect(new DashPathEffect(f35701p, 0.0f));
        paintC.setColor(wd.m(str));
        paintC.setStrokeCap(Paint.Cap.ROUND);
        paintC.setStrokeWidth(6.0f);
        return paintC;
    }

    public static Paint g(String str) {
        Paint paint = new Paint();
        paint.setDither(true);
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(wd.m(str));
        return paint;
    }

    static {
        Paint paint = new Paint();
        paint.setColor(-16711936);
        paint.setStrokeWidth(3);
        Paint.Style style = Paint.Style.FILL_AND_STROKE;
        paint.setStyle(style);
        Paint paint2 = new Paint();
        paint2.setColor(-65536);
        paint2.setStrokeWidth(8);
        paint2.setStyle(style);
        Paint paint3 = new Paint();
        paint3.setAntiAlias(true);
        paint3.setDither(true);
        f35687a = paint3;
        f35688b = a2.b.c(false, true);
        Paint paint4 = new Paint();
        paint4.setAntiAlias(true);
        paint4.setDither(true);
        paint4.setColor(-7829368);
        Paint.Style style2 = Paint.Style.FILL;
        paint4.setStyle(style2);
        f35689c = paint4;
        Paint paintC = a2.b.c(true, true);
        paintC.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        paintC.setStyle(style2);
        Paint paint5 = new Paint();
        paint5.setAntiAlias(true);
        paint5.setDither(true);
        paint5.setStyle(style2);
        paint5.setColor(wd.m("#FFFFFF"));
        f35690d = paint5;
        f35691e = c("#0B99FF");
        f35692f = e("#0B99FF");
        f35693g = c("#FF3183");
        f35694h = e("#FF3183");
        Paint paint6 = new Paint();
        paint6.setAntiAlias(true);
        paint6.setDither(true);
        paint6.setStyle(style2);
        paint6.setColor(wd.m("#FF8EBB"));
        f35695i = paint6;
        Paint paintC2 = a2.b.c(true, true);
        Paint.Style style3 = Paint.Style.STROKE;
        paintC2.setStyle(style3);
        Paint.Cap cap = Paint.Cap.ROUND;
        paintC2.setStrokeCap(cap);
        Paint.Join join = Paint.Join.ROUND;
        paintC2.setStrokeJoin(join);
        paintC2.setColor(-1);
        paintC2.setStrokeWidth(3.0f);
        f35696j = paintC2;
        Paint paint7 = new Paint();
        paint7.setAntiAlias(true);
        paint7.setDither(true);
        paint7.setStyle(style2);
        paint7.setColor(-1);
        k = paint7;
        Paint paint8 = new Paint();
        paint8.setAntiAlias(true);
        paint8.setDither(true);
        paint8.setStyle(style3);
        paint8.setColor(-65536);
        paint8.setStrokeWidth(4.0f);
        f35697l = paint8;
        f35698m = d("#0B99FF", false);
        Paint paint9 = new Paint();
        paint9.setAntiAlias(true);
        paint9.setDither(true);
        paint9.setStyle(style2);
        paint9.setColor(wd.m("#320B99FF"));
        f35699n = paint9;
        d("#FF3183", false);
        f35700o = d("#FF3183", true);
        float[] fArr = {4.0f, 20.0f};
        f35701p = fArr;
        f35702q = fArr[0] + fArr[1];
        f35703r = f("#0B99FF");
        f35704s = f("#FF3183");
        Paint paint10 = new Paint();
        paint10.setAntiAlias(true);
        paint10.setDither(true);
        paint10.setStyle(style3);
        paint10.setPathEffect(new DashPathEffect(fArr, 12.0f));
        paint10.setColor(-1);
        paint10.setAlpha(50);
        paint10.setStrokeCap(cap);
        paint10.setStrokeWidth(6.0f);
        f35705t = paint10;
        f35706u = new float[]{10.0f, 11.0f};
        Paint paint11 = new Paint();
        paint11.setDither(true);
        paint11.setAntiAlias(true);
        paint11.setStyle(style3);
        String str = rDwfgPvJwavdOj.KvLMgNWXnapdDwf;
        paint11.setColor(wd.m(str));
        paint11.setStrokeWidth(1.0f);
        paint11.setPathEffect(new DashPathEffect(new float[]{7.0f, 3.0f}, 0.0f));
        f35707v = paint11;
        Paint paint12 = new Paint();
        paint12.setDither(true);
        paint12.setAntiAlias(true);
        paint12.setStyle(style3);
        paint12.setColor(wd.m(str));
        paint12.setStrokeWidth(1.0f);
        f35708w = paint12;
        Paint paint13 = new Paint();
        paint13.setDither(true);
        paint13.setAntiAlias(true);
        paint13.setTextSize(24.0f);
        paint13.setColor(wd.m(str));
        f35709x = paint13;
        f35710y = g("#0B99FF");
        f35711z = g("#AEAEB2");
        A = g("#636366");
        Paint paint14 = new Paint();
        paint14.setAntiAlias(true);
        paint14.setDither(true);
        paint14.setStyle(style3);
        paint14.setColor(wd.m("#0B99FF"));
        paint14.setStrokeWidth(4.0f);
        paint14.setStrokeCap(cap);
        paint14.setStrokeJoin(join);
        B = paint14;
        C = new Range(Float.valueOf(0.01f), Float.valueOf(1.0f));
    }
}
