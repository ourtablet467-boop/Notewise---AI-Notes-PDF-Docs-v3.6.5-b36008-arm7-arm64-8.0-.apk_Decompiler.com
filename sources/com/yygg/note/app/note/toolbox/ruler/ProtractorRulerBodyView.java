package com.yygg.note.app.note.toolbox.ruler;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import b00.f;
import bw.a;
import bw.i;
import com.yygg.note.app.R;
import cy.w5;
import cy.x7;
import d00.b;
import java.util.HashMap;
import na.xd;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public class ProtractorRulerBodyView extends View implements b {
    public w5 A;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public f f15237b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f15238c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Paint f15239d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Paint f15240e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Paint f15241f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Paint f15242g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Paint f15243h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final HashMap f15244i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final HashMap f15245j;
    public final float[] k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final float[] f15246l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final float[] f15247m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final float[] f15248n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final float[] f15249o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final float[] f15250p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final float[] f15251q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Context f15252r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f15253s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f15254t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int f15255u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final int f15256v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final int f15257w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final int f15258x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final int f15259y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final float f15260z;

    public ProtractorRulerBodyView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        if (!isInEditMode() && !this.f15238c) {
            this.f15238c = true;
            ((a) b()).getClass();
        }
        this.f15239d = i.f();
        this.f15240e = i.g(1);
        this.f15241f = i.g(2);
        this.k = new float[2];
        this.f15246l = new float[2];
        this.f15247m = new float[2];
        this.f15248n = new float[2];
        this.f15249o = new float[2];
        this.f15250p = new float[2];
        this.f15251q = new float[2];
        this.A = i.f3734c;
        this.f15252r = context;
        this.f15254t = context.getResources().getDimensionPixelSize(R.dimen.ruler_graduation_text_size_large);
        this.f15255u = context.getResources().getDimensionPixelSize(R.dimen.ruler_graduation_text_size_small);
        this.f15242g = i.h(this.f15254t);
        this.f15243h = i.h(this.f15255u);
        this.f15244i = a(this.f15242g);
        this.f15245j = a(this.f15243h);
        this.f15253s = context.getResources().getDimensionPixelSize(R.dimen.protractor_180_bottom_padding);
        this.f15256v = context.getResources().getDimensionPixelSize(R.dimen.ruler_graduation_height_large);
        this.f15257w = context.getResources().getDimensionPixelSize(R.dimen.ruler_graduation_height_small);
        this.f15258x = context.getResources().getDimensionPixelSize(R.dimen.protractor_graduation_text_reserved_height);
        this.f15259y = context.getResources().getDimensionPixelSize(R.dimen.protractor_center_radius);
        Float f10 = (Float) this.f15244i.getOrDefault(30, Float.valueOf(this.f15242g.getTextSize()));
        f10.getClass();
        this.f15260z = f10.floatValue() * 36.0f;
    }

    public static HashMap a(Paint paint) {
        float[] fArr = new float[3];
        HashMap map = new HashMap();
        for (int i11 = 0; i11 <= 36; i11++) {
            int textWidths = paint.getTextWidths(Integer.toString(i11 * 10), fArr);
            float f10 = 0.0f;
            for (int i12 = 0; i12 < textWidths; i12++) {
                f10 += fArr[i12];
            }
            map.put(Integer.valueOf(i11), Float.valueOf(f10));
        }
        return map;
    }

    @Override // d00.b
    public final Object b() {
        if (this.f15237b == null) {
            this.f15237b = new f(this);
        }
        return this.f15237b.b();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f10;
        x7 x7Var;
        Paint paint;
        float f11;
        Paint paint2;
        float[] fArr;
        int i11;
        float f12;
        x7 x7Var2;
        Paint paint3;
        Paint paint4;
        int color = this.f15252r.getColor(R.color.sketch_tool_ruler_background_color);
        int color2 = this.f15252r.getColor(R.color.md_theme_onSurface);
        Paint paint5 = this.f15239d;
        paint5.setColor(color);
        Paint paint6 = this.f15240e;
        paint6.setColor(color2);
        Paint paint7 = this.f15241f;
        paint7.setColor(color2);
        this.f15242g.setColor(color2);
        this.f15243h.setColor(color2);
        float width = getWidth();
        float f13 = width / 2.0f;
        float fMin = (float) Math.min(1.0d, Math.max(((((double) width) * 3.141592653589793d) * 0.7d) / ((double) this.f15260z), 0.800000011920929d));
        this.f15242g.setTextSize(this.f15254t * fMin);
        this.f15243h.setTextSize(this.f15255u * fMin);
        float f14 = (f13 - this.f15256v) - this.f15258x;
        x7 x7VarN = this.A.n();
        x7 x7Var3 = x7.RULER_TOOL_PROTRACTOR_TYPE_360;
        if (x7VarN.equals(x7Var3)) {
            canvas.drawCircle(f13, f13, f13, paint5);
            canvas.drawCircle(f13, f13, f14, paint6);
            f10 = fMin;
            paint = paint6;
            f11 = f13;
            x7Var = x7Var3;
        } else {
            f10 = fMin;
            x7Var = x7Var3;
            canvas.drawArc(0.0f, 0.0f, width, width, 180.0f, 180.0f, true, paint5);
            float f15 = f13 - f14;
            float f16 = f13 + f14;
            paint = paint6;
            canvas.drawArc(f15, f15, f16, f16, 180.0f, 180.0f, true, paint);
            f11 = f13;
            canvas.drawRect(0.0f, f11, width, f13 + this.f15253s, paint5);
        }
        float f17 = this.f15259y;
        Paint paint8 = paint;
        canvas.drawLine(f11 - f17, f11, f11 + f17, f11, paint8);
        float f18 = f11;
        canvas.drawLine(f18, f11 - this.f15259y, f11, this.A.n().equals(x7Var) ? this.f15259y + f11 : f11, paint8);
        float f19 = f18;
        float[] fArr2 = this.k;
        fArr2[0] = -1.0f;
        fArr2[1] = 0.0f;
        float[] fArr3 = this.f15246l;
        fArr3[0] = -1.0f;
        fArr3[1] = 0.0f;
        float[] fArr4 = this.f15247m;
        fArr4[0] = -1.0f;
        fArr4[1] = 0.0f;
        float[] fArr5 = this.f15248n;
        fArr5[0] = -1.0f;
        fArr5[1] = 0.0f;
        float[] fArr6 = this.f15249o;
        fArr6[0] = -1.0f;
        fArr6[1] = 0.0f;
        float[] fArr7 = this.f15250p;
        fArr7[0] = -1.0f;
        fArr7[1] = 0.0f;
        float[] fArr8 = this.f15251q;
        fArr8[0] = -1.0f;
        fArr8[1] = 0.0f;
        xd.h(fArr2, f19);
        xd.h(fArr3, f19 - this.f15257w);
        xd.h(fArr4, f19 - ((this.f15257w + this.f15256v) / 2.0f));
        xd.h(fArr5, f19 - this.f15256v);
        xd.h(fArr6, (f19 - this.f15256v) - this.f15258x);
        xd.h(fArr7, (f19 - (this.f15256v * 2)) - this.f15258x);
        xd.h(fArr8, this.f15259y);
        int i12 = this.A.n().equals(x7Var) ? 360 : 181;
        float radians = (float) Math.toRadians(1.0d);
        float[] fArr9 = fArr3;
        double d11 = 5.0f * radians;
        xd.n(fArr4, d11);
        xd.n(fArr7, d11);
        Paint paint9 = paint8;
        int i13 = 0;
        while (i13 < i12) {
            boolean z5 = i13 % 5 == 0;
            boolean z11 = i13 % 10 == 0;
            float f21 = f19 + fArr2[0];
            float f22 = f19 + fArr2[1];
            float f23 = f19 + (z11 ? fArr5[0] : z5 ? fArr4[0] : fArr9[0]);
            float f24 = f19 + (z11 ? fArr5[1] : z5 ? fArr4[1] : fArr9[1]);
            if (z11) {
                i11 = i12;
                f12 = f19;
                x7Var2 = x7Var;
                paint3 = paint7;
                fArr = fArr9;
                paint2 = paint3;
            } else {
                paint2 = paint7;
                fArr = fArr9;
                i11 = i12;
                f12 = f19;
                x7Var2 = x7Var;
                paint3 = paint9;
            }
            float f25 = radians;
            canvas.drawLine(f21, f22, f23, f24, paint3);
            double d12 = f25;
            xd.n(fArr2, d12);
            xd.n(fArr, d12);
            if (z11) {
                paint4 = paint9;
                canvas.drawLine(f12 + fArr6[0], f12 + fArr6[1], f12 + fArr8[0], f12 + fArr8[1], paint4);
                double d13 = f25 * 10.0f;
                xd.n(fArr5, d13);
                xd.n(fArr6, d13);
                xd.n(fArr8, d11);
            } else {
                paint4 = paint9;
                if (z5) {
                    canvas.drawLine(f12 + fArr7[0], f12 + fArr7[1], f12 + fArr8[0], f12 + fArr8[1], paint4);
                    double d14 = f25 * 10.0f;
                    xd.n(fArr4, d14);
                    xd.n(fArr7, d14);
                    xd.n(fArr8, d11);
                }
                i13++;
                paint9 = paint4;
                fArr5 = fArr5;
                radians = f25;
                fArr9 = fArr;
                fArr6 = fArr6;
                fArr4 = fArr4;
                paint7 = paint2;
                i12 = i11;
                f19 = f12;
                x7Var = x7Var2;
                fArr7 = fArr7;
            }
            i13++;
            paint9 = paint4;
            fArr5 = fArr5;
            radians = f25;
            fArr9 = fArr;
            fArr6 = fArr6;
            fArr4 = fArr4;
            paint7 = paint2;
            i12 = i11;
            f19 = f12;
            x7Var = x7Var2;
            fArr7 = fArr7;
        }
        float f26 = f19;
        Float fValueOf = Float.valueOf(0.0f);
        boolean zEquals = this.A.n().equals(x7Var);
        int i14 = zEquals ? 36 : 19;
        int i15 = zEquals ? 36 : 18;
        int i16 = zEquals ? 0 : -90;
        int iSave = canvas.save();
        canvas.rotate(i16, f26, f26);
        float textSize = this.f15242g.getTextSize() + this.f15256v;
        float textSize2 = (this.f15242g.getTextSize() * 2.0f) + this.f15256v;
        for (int i17 = 0; i17 < i14; i17++) {
            Float f27 = (Float) this.f15244i.getOrDefault(Integer.valueOf(i17), fValueOf);
            f27.getClass();
            canvas.drawText(Integer.toString(i17 * 10), f26 - ((f27.floatValue() / 2.0f) * f10), textSize, this.f15242g);
            int i18 = i15 - i17;
            Float f28 = (Float) this.f15245j.getOrDefault(Integer.valueOf(i18), fValueOf);
            f28.getClass();
            canvas.drawText(Integer.toString(i18 * 10), f26 - ((f28.floatValue() / 2.0f) * f10), textSize2, this.f15243h);
            canvas.rotate(10.0f, f26, f26);
        }
        canvas.restoreToCount(iSave);
    }

    public void setRulerGraduationInfo(w5 w5Var) {
        this.A = w5Var;
    }
}
