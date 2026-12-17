package w70;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import kb.f;
import w6.c;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RectF f44088a = new RectF();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Paint f44089b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Canvas f44090c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public b f44091d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public f f44092e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public c f44093f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public y70.a f44094g;

    public a() {
        Paint paint = new Paint(1);
        this.f44089b = paint;
        paint.setStrokeCap(Paint.Cap.BUTT);
        paint.setStrokeJoin(Paint.Join.MITER);
    }

    public final void a(int i11, int i12) {
        Paint.Style style = Paint.Style.STROKE;
        Paint paint = this.f44089b;
        paint.setStyle(style);
        float f10 = 0;
        RectF rectF = this.f44088a;
        rectF.set(f10, f10, i11, i12);
        this.f44090c.drawArc(rectF, f10, 360, false, paint);
    }

    public final b b() {
        if (this.f44091d == null) {
            this.f44091d = new b(this.f44089b.getColor());
        }
        return this.f44091d;
    }

    public final f c() {
        if (this.f44092e == null) {
            Paint paint = this.f44089b;
            this.f44092e = new f(paint.getStrokeWidth(), paint.getStrokeMiter(), 3);
        }
        return this.f44092e;
    }

    public final y70.a d() {
        y70.a aVar = this.f44094g;
        Canvas canvas = aVar.f46003c;
        y70.a aVar2 = new y70.a(aVar, canvas);
        double d11 = aVar.f46005e;
        double d12 = aVar.f46006f;
        aVar2.f46005e = d11;
        aVar2.f46006f = d12;
        aVar2.f46004d = canvas.save();
        this.f44094g = aVar2;
        return aVar2;
    }

    public final void e(double d11, double d12) {
        y70.a aVar = this.f44094g;
        aVar.f46005e = d11;
        aVar.f46006f = d12;
        aVar.f46003c.scale((float) d11, (float) d12);
    }

    public final void f(b bVar) {
        this.f44091d = bVar;
        this.f44089b.setColor(bVar.f44104a);
    }

    public final void g(f fVar) {
        this.f44092e = fVar;
        this.f44089b.setStrokeWidth(fVar.f26239b);
    }

    public final void h(y70.a aVar) {
        Canvas canvas = this.f44090c;
        Canvas canvas2 = aVar.f46003c;
        if (canvas != canvas2) {
            throw new IllegalStateException("Supplied transform has different Canvas attached");
        }
        int i11 = aVar.f46004d;
        if (i11 != -1) {
            canvas2.restoreToCount(i11);
            aVar.f46004d = -1;
        }
        y70.a aVar2 = aVar.f46002b;
        if (aVar2 == null) {
            throw new IllegalStateException("Cannot restore root transform instance");
        }
        this.f44094g = aVar2;
    }

    public final void i(double d11, double d12) {
        float f10 = (float) d12;
        this.f44094g.f46003c.translate((float) d11, f10);
    }
}
