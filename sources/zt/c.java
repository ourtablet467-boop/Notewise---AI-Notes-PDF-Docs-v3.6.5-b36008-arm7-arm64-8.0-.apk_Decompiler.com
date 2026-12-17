package zt;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import fu.m;
import java.util.Arrays;
import na.kd;
import na.xd;
import uc.c1;
import uc.f1;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RectF f48066a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Matrix f48067b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final RectF f48068c;

    public c() {
        this.f48066a = new RectF();
        this.f48067b = new Matrix();
        this.f48068c = new RectF();
    }

    public final void a(Matrix matrix) {
        RectF rectF = this.f48066a;
        float f10 = rectF.left;
        float f11 = rectF.top;
        float f12 = rectF.bottom;
        float f13 = rectF.right;
        float[] fArr = {f10, f11, f10, f12, f13, f12, f13, f11};
        Matrix matrix2 = this.f48067b;
        matrix2.postConcat(matrix);
        matrix2.mapPoints(fArr);
        float f14 = fArr[2] - fArr[0];
        float f15 = fArr[3] - fArr[1];
        float[] fArr2 = {f14, f15};
        if (xd.f(f14, f15) < 1.0d) {
            xd.h(fArr2, 1.0d);
        }
        float f16 = fArr[0];
        fArr[2] = fArr2[0] + f16;
        float f17 = fArr[1];
        fArr[3] = f17 + fArr2[1];
        float f18 = fArr[6] - f16;
        fArr2[0] = f18;
        float f19 = fArr[7] - f17;
        fArr2[1] = f19;
        if (xd.f(f18, f19) < 1.0d) {
            xd.h(fArr2, 1.0d);
        }
        float f21 = fArr[0];
        float f22 = fArr2[0];
        fArr[6] = f21 + f22;
        float f23 = fArr[1];
        float f24 = fArr2[1];
        fArr[7] = f23 + f24;
        fArr[4] = fArr[2] + f22;
        fArr[5] = fArr[3] + f24;
        float f25 = rectF.left;
        float f26 = rectF.top;
        float f27 = rectF.bottom;
        float f28 = rectF.right;
        matrix2.setPolyToPoly(new float[]{f25, f26, f25, f27, f28, f27, f28, f26}, 0, fArr, 0, 4);
        matrix2.mapRect(this.f48068c, rectF);
    }

    public final Path b() {
        Path path = new Path();
        path.addRect(this.f48066a, Path.Direction.CW);
        path.transform(this.f48067b);
        return path;
    }

    public final float c() {
        RectF rectF = this.f48066a;
        float f10 = rectF.left;
        float[] fArr = {f10, rectF.top, f10, rectF.bottom};
        this.f48067b.mapPoints(fArr);
        return (float) kd.e(fArr[0], fArr[1], fArr[2], fArr[3]);
    }

    public final float d() {
        float[] fArrG = g();
        return Math.max(fArrG[0], fArrG[1]);
    }

    public final f1 e() {
        c1 c1VarK = f1.k();
        RectF rectF = this.f48066a;
        Matrix matrix = this.f48067b;
        c1VarK.f(m.h(rectF, matrix));
        c1VarK.f(m.w(rectF, matrix));
        c1VarK.f(m.y(this.f48068c));
        return c1VarK.g();
    }

    public final boolean equals(Object obj) {
        if (obj instanceof c) {
            c cVar = (c) obj;
            if (this.f48066a.equals(cVar.f48066a) && this.f48067b.equals(cVar.f48067b)) {
                return true;
            }
        }
        return false;
    }

    public final float f() {
        RectF rectF = this.f48066a;
        float f10 = rectF.left;
        float f11 = rectF.top;
        float[] fArr = {f10, f11, rectF.right, f11};
        this.f48067b.mapPoints(fArr);
        return (float) kd.e(fArr[0], fArr[1], fArr[2], fArr[3]);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final float[] g() {
        RectF rectF = this.f48066a;
        if (rectF.isEmpty()) {
            return new float[]{1.0f, 1.0f};
        }
        float f10 = rectF.left;
        float f11 = rectF.top;
        float[] fArr = {f10, f11, rectF.right, f11, f10, rectF.bottom};
        this.f48067b.mapPoints(fArr);
        return new float[]{((float) kd.e(fArr[0], fArr[1], fArr[2], fArr[3])) / rectF.width(), ((float) kd.e(fArr[0], fArr[1], fArr[4], fArr[5])) / rectF.height()};
    }

    public final void h(c cVar) {
        this.f48066a.set(cVar.f48066a);
        this.f48067b.set(cVar.f48067b);
        this.f48068c.set(cVar.f48068c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f48066a, this.f48067b});
    }

    public final void i(Matrix matrix) {
        Matrix matrix2 = this.f48067b;
        matrix2.set(matrix);
        matrix2.mapRect(this.f48068c, this.f48066a);
    }

    public final void j(float f10, float f11, float f12, float f13) {
        RectF rectF = this.f48066a;
        rectF.set(f10, f11, f12, f13);
        this.f48067b.mapRect(this.f48068c, rectF);
    }

    public final void k(RectF rectF) {
        j(rectF.left, rectF.top, rectF.right, rectF.bottom);
    }

    public c(RectF rectF) {
        RectF rectF2 = new RectF();
        this.f48066a = rectF2;
        this.f48067b = new Matrix();
        RectF rectF3 = new RectF();
        this.f48068c = rectF3;
        rectF2.set(rectF);
        rectF3.set(rectF);
    }

    public c(RectF rectF, Matrix matrix) {
        RectF rectF2 = new RectF();
        this.f48066a = rectF2;
        Matrix matrix2 = new Matrix();
        this.f48067b = matrix2;
        RectF rectF3 = new RectF();
        this.f48068c = rectF3;
        rectF2.set(rectF);
        matrix2.set(matrix);
        matrix2.mapRect(rectF3, rectF2);
    }

    public c(c cVar) {
        RectF rectF = new RectF();
        this.f48066a = rectF;
        Matrix matrix = new Matrix();
        this.f48067b = matrix;
        RectF rectF2 = new RectF();
        this.f48068c = rectF2;
        rectF.set(cVar.f48066a);
        matrix.set(cVar.f48067b);
        rectF2.set(cVar.f48068c);
    }
}
