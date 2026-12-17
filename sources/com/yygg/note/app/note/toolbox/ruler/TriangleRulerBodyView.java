package com.yygg.note.app.note.toolbox.ruler;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import b00.f;
import bw.i;
import bw.n;
import com.yygg.note.app.R;
import cy.a8;
import cy.e6;
import d00.b;
import na.df;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public class TriangleRulerBodyView extends View implements b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public f f15292b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f15293c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Paint f15294d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Paint f15295e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Paint f15296f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float[] f15297g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Matrix f15298h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Paint f15299i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f15300j;
    public final int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public e6 f15301l;

    public TriangleRulerBodyView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        if (!isInEditMode() && !this.f15293c) {
            this.f15293c = true;
            ((n) b()).getClass();
        }
        Paint paintF = i.f();
        this.f15294d = paintF;
        Paint paintG = i.g(1);
        this.f15295e = paintG;
        Paint paintG2 = i.g(2);
        this.f15296f = paintG2;
        this.f15297g = new float[6];
        this.f15298h = new Matrix();
        this.f15301l = i.f3732a;
        this.f15299i = i.h(context.getResources().getDimensionPixelSize(R.dimen.ruler_graduation_text_size_large));
        int color = context.getColor(R.color.md_theme_onSurface);
        paintG.setColor(color);
        paintG2.setColor(color);
        this.f15299i.setColor(color);
        this.f15300j = context.getResources().getDimensionPixelSize(R.dimen.ruler_graduation_height_large);
        this.k = context.getResources().getDimensionPixelSize(R.dimen.ruler_graduation_height_small);
        paintF.setColor(context.getColor(R.color.sketch_tool_ruler_background_color));
    }

    public final void a(Canvas canvas, float f10, float f11, float f12) {
        boolean zG = this.f15301l.G();
        int i11 = this.f15300j;
        int i12 = this.k;
        i.a(canvas, this.f15299i, this.f15295e, this.f15296f, f10, f11, f12, false, true, zG, i11, (i11 + i12) / 2.0f, i12, this.f15301l.L(), this.f15301l.N(), this.f15300j * 0.4f, this.f15301l.M() / 2.0f);
    }

    @Override // d00.b
    public final Object b() {
        if (this.f15292b == null) {
            this.f15292b = new f(this);
        }
        return this.f15292b.b();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        a8 a8VarT = this.f15301l.T();
        int height = getHeight();
        float[] fArr = this.f15297g;
        df.b(fArr, a8VarT, height);
        canvas.drawVertices(Canvas.VertexMode.TRIANGLES, 6, this.f15297g, 0, null, 0, null, 0, null, 0, 0, this.f15294d);
        int iSave = canvas.save();
        canvas.rotate(180.0f, getWidth() / 2.0f, getHeight() / 2.0f);
        a(canvas, this.f15301l.D(), this.f15301l.C(), this.f15301l.E());
        canvas.restoreToCount(iSave);
        float f10 = -this.f15301l.H();
        Matrix matrix = this.f15298h;
        matrix.setRotate(f10);
        matrix.postTranslate(0.0f, getHeight());
        int iSave2 = canvas.save();
        canvas.concat(matrix);
        a(canvas, this.f15301l.J(), this.f15301l.I(), this.f15301l.K());
        canvas.restoreToCount(iSave2);
        matrix.setRotate(this.f15301l.O());
        matrix.postTranslate(fArr[2], 0.0f);
        int iSave3 = canvas.save();
        canvas.concat(matrix);
        a(canvas, this.f15301l.Q(), this.f15301l.P(), this.f15301l.R());
        canvas.restoreToCount(iSave3);
    }

    public void setRulerGraduationInfo(e6 e6Var) {
        this.f15301l = e6Var;
    }
}
