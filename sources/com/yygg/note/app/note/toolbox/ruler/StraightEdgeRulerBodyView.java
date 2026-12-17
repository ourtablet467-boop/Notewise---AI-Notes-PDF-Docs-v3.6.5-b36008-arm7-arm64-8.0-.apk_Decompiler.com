package com.yygg.note.app.note.toolbox.ruler;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import b00.f;
import bw.i;
import bw.k;
import com.yygg.note.app.R;
import cy.c6;
import d00.b;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public class StraightEdgeRulerBodyView extends View implements b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public f f15285b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f15286c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Paint f15287d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Paint f15288e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Paint f15289f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Paint f15290g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public c6 f15291h;

    public StraightEdgeRulerBodyView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        if (!isInEditMode() && !this.f15286c) {
            this.f15286c = true;
            ((k) b()).getClass();
        }
        Paint paintF = i.f();
        this.f15287d = paintF;
        Paint paintG = i.g(1);
        this.f15288e = paintG;
        Paint paintG2 = i.g(2);
        this.f15289f = paintG2;
        this.f15291h = i.f3733b;
        paintF.setColor(context.getColor(R.color.sketch_tool_ruler_background_color));
        int color = context.getColor(R.color.md_theme_onSurface);
        paintG.setColor(color);
        paintG2.setColor(color);
        Paint paintH = i.h(context.getResources().getDimensionPixelSize(R.dimen.ruler_graduation_text_size_large));
        this.f15290g = paintH;
        paintH.setColor(color);
    }

    public final void a(Canvas canvas) {
        float width = getWidth();
        float height = getHeight();
        float fU = this.f15291h.u() * 5.0f;
        i.a(canvas, this.f15290g, this.f15288e, this.f15289f, width, fU, fU, true, false, this.f15291h.r(), height / 4.0f, height / 6.0f, height / 8.0f, this.f15291h.s(), this.f15291h.u(), getHeight() * 0.1f, this.f15291h.t() / 2.0f);
    }

    @Override // d00.b
    public final Object b() {
        if (this.f15285b == null) {
            this.f15285b = new f(this);
        }
        return this.f15285b.b();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        float width = getWidth();
        float height = getHeight();
        if (width == 0.0f || height == 0.0f) {
            canvas2 = canvas;
        } else {
            canvas2 = canvas;
            canvas2.drawRect(0.0f, 0.0f, width, height, this.f15287d);
        }
        a(canvas2);
        int iSave = canvas2.save();
        canvas2.rotate(180.0f, width / 2.0f, height / 2.0f);
        a(canvas2);
        canvas2.restoreToCount(iSave);
    }

    public void setRulerGraduationInfo(c6 c6Var) {
        this.f15291h = c6Var;
    }
}
