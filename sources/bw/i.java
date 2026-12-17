package bw;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.Size;
import cy.a8;
import cy.b6;
import cy.c6;
import cy.d6;
import cy.d8;
import cy.e6;
import cy.v5;
import cy.w5;
import cy.x7;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public abstract class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e6 f3732a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c6 f3733b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final w5 f3734c;

    static {
        d6 d6VarU = e6.U();
        d6VarU.A(a8.RULER_TOOL_TRIANGLE_TYPE_45);
        d6VarU.s(10);
        d6VarU.u(10.0f);
        d6VarU.t(10.0f);
        d6VarU.n(true);
        d6VarU.z(true);
        d6VarU.l(200.0f);
        d6VarU.j(0.0f);
        d6VarU.m(0.0f);
        d6VarU.q(200.0f);
        d6VarU.p(0.0f);
        d6VarU.r(0.0f);
        d6VarU.o(45);
        d6VarU.x(200.0f);
        d6VarU.w(0.0f);
        d6VarU.y(0.0f);
        d6VarU.v(45);
        f3732a = (e6) d6VarU.m19build();
        b6 b6VarW = c6.w();
        b6VarW.l(10);
        b6VarW.n(10.0f);
        b6VarW.m(10.0f);
        b6VarW.j(true);
        b6VarW.o(true);
        f3733b = (c6) b6VarW.m19build();
        v5 v5VarO = w5.o();
        v5VarO.j(x7.RULER_TOOL_PROTRACTOR_TYPE_180);
        f3734c = (w5) v5VarO.m19build();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [int] */
    /* JADX WARN: Type inference failed for: r8v6 */
    public static void a(Canvas canvas, Paint paint, Paint paint2, Paint paint3, float f10, float f11, float f12, boolean z5, boolean z11, boolean z12, float f13, float f14, float f15, int i11, float f16, float f17, float f18) {
        Paint paint4 = paint;
        paint4.setTextSize(f17);
        boolean z13 = !i(f17, f16, z12);
        float fMin = 1.0f;
        if (!z12) {
            float f19 = 4.0f * f16;
            if (f17 > f19) {
                fMin = 1.0f - Math.min(1.0f, (f17 - f19) / f16);
            }
        }
        float f21 = fMin;
        int i12 = i11 * 5;
        int i13 = i11 / 2;
        boolean z14 = z5 || z11;
        boolean z15 = z5 || !z11;
        float f22 = z5 ? f10 / 2.0f : f11;
        float f23 = z5 ? (f10 / 2.0f) - f16 : f10 - f12;
        if (z14) {
            int i14 = 0;
            float f24 = f22;
            while (f24 + f12 <= f10) {
                b(canvas, paint4, paint2, paint3, z13, (int) (f21 * 255.0f), i14, f24, i12, i11, i13, f13, f14, f15, f18);
                i14++;
                f24 += f16;
                paint4 = paint;
            }
        }
        if (z15) {
            ?? r11 = z5;
            float f25 = f23;
            while (f25 - f11 >= 0.0f) {
                b(canvas, paint, paint2, paint3, z13, (int) (f21 * 255.0f), r11, f25, i12, i11, i13, f13, f14, f15, f18);
                f25 -= f16;
                r11++;
            }
        }
    }

    public static void b(Canvas canvas, Paint paint, Paint paint2, Paint paint3, boolean z5, int i11, int i12, float f10, int i13, int i14, int i15, float f11, float f12, float f13, float f14) {
        float f15;
        boolean z11;
        Paint paint4;
        float f16;
        float f17;
        if (i13 == 0 || i14 == 0 || i15 == 0) {
            return;
        }
        int i16 = 255;
        boolean z12 = true;
        if (z5) {
            int i17 = i12 % i13;
            if (i17 == 0) {
                f17 = f11;
            } else {
                f17 = i12 % i14 == 0 ? f12 : f13;
            }
            if (i17 == 0) {
                paint2 = paint3;
            }
            boolean z13 = i12 % i15 == 0;
            z11 = i17 == 0;
            paint4 = paint2;
            z12 = z13;
            f16 = f17;
            i11 = 255;
        } else {
            int i18 = i12 % i14;
            if (i18 == 0) {
                f15 = f11;
            } else {
                f15 = i12 % i15 == 0 ? f12 : f13;
            }
            if (i18 == 0) {
                paint2 = paint3;
            }
            z11 = i18 == 0;
            int i19 = i12 % i13 == 0 ? 255 : i11;
            paint4 = paint2;
            if (i12 % i15 == 0) {
                i11 = 255;
                f16 = f15;
                i16 = i19;
            } else {
                i16 = i19;
                f16 = f15;
            }
        }
        if (z12) {
            paint4.setAlpha(i11);
            canvas.drawLine(f10, 0.0f, f10, f16, paint4);
        }
        if (z11) {
            paint.setAlpha(i16);
            canvas.drawText(Integer.toString(i12 / i14), f10 + f14, f16, paint);
        }
    }

    public static Size c(d8 d8Var, float f10, float f11) {
        return new Size((int) Math.ceil(f10 * 2.0f), (int) Math.ceil(d8Var.q().p().equals(x7.RULER_TOOL_PROTRACTOR_TYPE_360) ? f10 * 2.0f : f11 + f10));
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static int d(d8 d8Var, int i11) {
        int iOrdinal = d8Var.s().r().ordinal();
        if (iOrdinal != 0 && iOrdinal != 1) {
            if (iOrdinal == 2 || iOrdinal == 3) {
                return (int) Math.ceil(((Math.sqrt(3.0d) * 4.0d) / 3.0d) * ((double) i11));
            }
            if (iOrdinal != 4) {
                throw new IncompatibleClassChangeError();
            }
        }
        return i11 * 2;
    }

    public static float e(float f10) {
        float f11 = ((f10 % 360.0f) + 360.0f) % 360.0f;
        if (f11 == 0.0f) {
            return 360.0f;
        }
        return f11;
    }

    public static Paint f() {
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setDither(true);
        paint.setColor(-1996488705);
        paint.setStyle(Paint.Style.FILL);
        return paint;
    }

    public static Paint g(int i11) {
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setDither(true);
        paint.setColor(-16777216);
        paint.setStrokeWidth(i11);
        paint.setStyle(Paint.Style.STROKE);
        return paint;
    }

    public static Paint h(float f10) {
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setDither(true);
        paint.setDither(true);
        paint.setAntiAlias(true);
        paint.setTextSize(f10);
        paint.setColor(-16777216);
        return paint;
    }

    public static boolean i(float f10, float f11, boolean z5) {
        if (z5) {
            return ((double) f10) <= ((double) f11) * 4.5d;
        }
        return f10 <= f11 * 5.0f;
    }
}
