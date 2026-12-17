package pt;

import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RectF;
import na.xd;
import uc.l1;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class j {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final RectF f35649g = new RectF(0.0f, 0.0f, 1.0f, 1.0f);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Matrix f35650a = new Matrix();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final PointF f35651b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final PointF f35652c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final PointF f35653d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final PointF f35654e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final l1 f35655f;

    public j(zt.c cVar) {
        PointF pointF = new PointF();
        this.f35651b = pointF;
        PointF pointF2 = new PointF();
        this.f35652c = pointF2;
        PointF pointF3 = new PointF();
        this.f35653d = pointF3;
        PointF pointF4 = new PointF();
        this.f35654e = pointF4;
        this.f35655f = l1.q(i.f35644b, pointF, i.f35645c, pointF2, i.f35646d, pointF3, i.f35647e, pointF4);
        RectF rectF = cVar.f48066a;
        float f10 = rectF.left;
        float f11 = rectF.top;
        float f12 = rectF.bottom;
        float f13 = rectF.right;
        float[] fArr = {f10, f11, f10, f12, f13, f11, f13, f12};
        cVar.f48067b.mapPoints(fArr);
        pointF.set(fArr[0], fArr[1]);
        pointF4.set(fArr[2], fArr[3]);
        pointF2.set(fArr[4], fArr[5]);
        pointF3.set(fArr[6], fArr[7]);
        e();
    }

    public final void a(float[] fArr) {
        PointF pointF = this.f35651b;
        fArr[0] = pointF.x;
        fArr[1] = pointF.y;
        PointF pointF2 = this.f35652c;
        fArr[2] = pointF2.x;
        fArr[3] = pointF2.y;
        PointF pointF3 = this.f35653d;
        fArr[4] = pointF3.x;
        fArr[5] = pointF3.y;
        PointF pointF4 = this.f35654e;
        fArr[6] = pointF4.x;
        fArr[7] = pointF4.y;
    }

    public final float b() {
        PointF pointF = this.f35653d;
        float f10 = pointF.x;
        PointF pointF2 = this.f35654e;
        return (float) xd.d(f10 - pointF2.x, pointF.y - pointF2.y);
    }

    public final PointF c(i iVar) {
        PointF pointF = (PointF) this.f35655f.get(iVar);
        pointF.getClass();
        return pointF;
    }

    public final RectF d() {
        RectF rectF = new RectF();
        this.f35650a.mapRect(rectF, f35649g);
        return rectF;
    }

    public final void e() {
        RectF rectF = f35649g;
        float f10 = rectF.left;
        float f11 = rectF.top;
        float f12 = rectF.bottom;
        float f13 = rectF.right;
        float[] fArr = {f10, f11, f10, f12, f13, f11, f13, f12};
        PointF pointF = this.f35651b;
        float f14 = pointF.x;
        float f15 = pointF.y;
        PointF pointF2 = this.f35654e;
        float f16 = pointF2.x;
        float f17 = pointF2.y;
        PointF pointF3 = this.f35652c;
        float f18 = pointF3.x;
        float f19 = pointF3.y;
        PointF pointF4 = this.f35653d;
        this.f35650a.setPolyToPoly(fArr, 0, new float[]{f14, f15, f16, f17, f18, f19, pointF4.x, pointF4.y}, 0, 4);
    }

    public final void f(j jVar) {
        this.f35651b.set(jVar.f35651b);
        this.f35654e.set(jVar.f35654e);
        this.f35652c.set(jVar.f35652c);
        this.f35653d.set(jVar.f35653d);
        this.f35650a.set(jVar.f35650a);
    }

    public final void g(Matrix matrix) {
        PointF pointF = this.f35651b;
        float f10 = pointF.x;
        float f11 = pointF.y;
        PointF pointF2 = this.f35654e;
        float f12 = pointF2.x;
        float f13 = pointF2.y;
        PointF pointF3 = this.f35652c;
        float f14 = pointF3.x;
        float f15 = pointF3.y;
        PointF pointF4 = this.f35653d;
        float[] fArr = {f10, f11, f12, f13, f14, f15, pointF4.x, pointF4.y};
        matrix.mapPoints(fArr);
        pointF.set(fArr[0], fArr[1]);
        pointF2.set(fArr[2], fArr[3]);
        pointF3.set(fArr[4], fArr[5]);
        pointF4.set(fArr[6], fArr[7]);
        e();
    }

    public j(RectF rectF) {
        PointF pointF = new PointF();
        this.f35651b = pointF;
        PointF pointF2 = new PointF();
        this.f35652c = pointF2;
        PointF pointF3 = new PointF();
        this.f35653d = pointF3;
        PointF pointF4 = new PointF();
        this.f35654e = pointF4;
        this.f35655f = l1.q(i.f35644b, pointF, i.f35645c, pointF2, i.f35646d, pointF3, i.f35647e, pointF4);
        pointF.set(rectF.left, rectF.top);
        pointF4.set(rectF.left, rectF.bottom);
        pointF2.set(rectF.right, rectF.top);
        pointF3.set(rectF.right, rectF.bottom);
        e();
    }

    public j(RectF rectF, Matrix matrix) {
        PointF pointF = new PointF();
        this.f35651b = pointF;
        PointF pointF2 = new PointF();
        this.f35652c = pointF2;
        PointF pointF3 = new PointF();
        this.f35653d = pointF3;
        PointF pointF4 = new PointF();
        this.f35654e = pointF4;
        this.f35655f = l1.q(i.f35644b, pointF, i.f35645c, pointF2, i.f35646d, pointF3, i.f35647e, pointF4);
        float f10 = rectF.left;
        float f11 = rectF.top;
        float f12 = rectF.bottom;
        float f13 = rectF.right;
        float[] fArr = {f10, f11, f10, f12, f13, f11, f13, f12};
        matrix.mapPoints(fArr);
        pointF.set(fArr[0], fArr[1]);
        pointF4.set(fArr[2], fArr[3]);
        pointF2.set(fArr[4], fArr[5]);
        pointF3.set(fArr[6], fArr[7]);
        e();
    }

    public j(j jVar) {
        PointF pointF = new PointF();
        this.f35651b = pointF;
        PointF pointF2 = new PointF();
        this.f35652c = pointF2;
        PointF pointF3 = new PointF();
        this.f35653d = pointF3;
        PointF pointF4 = new PointF();
        this.f35654e = pointF4;
        this.f35655f = l1.q(i.f35644b, pointF, i.f35645c, pointF2, i.f35646d, pointF3, i.f35647e, pointF4);
        f(jVar);
    }
}
