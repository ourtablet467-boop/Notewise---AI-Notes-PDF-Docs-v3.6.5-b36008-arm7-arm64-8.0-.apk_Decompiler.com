package kt;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.Region;
import android.util.Pair;
import java.util.concurrent.atomic.AtomicReference;
import na.rd;
import uc.c1;
import uc.e5;
import uc.f1;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements a {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final float[] f26706m = new float[0];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Path f26707f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Path f26708g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final RectF f26709h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Matrix f26710i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Path f26711j;
    public PointF k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public f1 f26712l;

    public c(Path path, RectF rectF, Matrix matrix) {
        this.f26711j = new Path();
        this.k = null;
        this.f26712l = null;
        this.f26707f = new Path(path);
        Path path2 = new Path(path);
        this.f26708g = path2;
        path2.close();
        this.f26709h = new RectF(rectF);
        this.f26710i = new Matrix(matrix);
        j();
    }

    @Override // kt.a
    public final void a(float f10, float f11) {
        PointF pointF = this.k;
        Path path = this.f26708g;
        Path path2 = this.f26707f;
        if (pointF != null) {
            Matrix matrix = new Matrix();
            PointF pointF2 = this.k;
            matrix.setTranslate(f10 - pointF2.x, f11 - pointF2.y);
            path2.transform(matrix);
            path.transform(matrix);
            this.k.set(f10, f11);
        } else {
            path2.lineTo(f10, f11);
            path.set(path2);
            path.close();
        }
        j();
    }

    @Override // kt.a
    public final void b(Matrix matrix) {
        Matrix matrix2 = this.f26710i;
        if (!matrix2.equals(matrix)) {
            matrix2.set(matrix);
            j();
        }
    }

    @Override // kt.a
    public final boolean c(Matrix matrix, float f10, float f11) {
        this.f26712l = null;
        RectF rectF = this.f26709h;
        Region region = new Region((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        Path path = this.f26708g;
        region.setPath(path, region);
        if (region.contains((int) f10, (int) f11)) {
            this.k = new PointF(f10, f11);
        } else {
            if (!rectF.contains(f10, f11)) {
                return false;
            }
            Path path2 = this.f26707f;
            path2.reset();
            path2.moveTo(f10, f11);
            this.k = null;
            path.reset();
        }
        j();
        return true;
    }

    @Override // kt.a
    public final bu.a d() {
        f1 f1Var = this.f26712l;
        RectF rectF = this.f26709h;
        if (f1Var != null) {
            return new bu.c(f1Var, rectF);
        }
        AtomicReference atomicReference = new AtomicReference(null);
        Pair pairD = rd.d(this.f26708g, 2.0f);
        float[] fArr = (float[]) pairD.first;
        float[] fArr2 = (float[]) pairD.second;
        int iMin = Math.min(fArr.length, fArr2.length);
        c1 c1VarK = f1.k();
        for (int i11 = 0; i11 < iMin; i11++) {
            c1VarK.d(new PointF(fArr[i11], fArr2[i11]));
        }
        atomicReference.set(new bu.c(c1VarK.g(), rectF));
        return (bu.a) atomicReference.get();
    }

    @Override // kt.a
    public final void e() {
        this.k = null;
    }

    @Override // kt.a
    public final void f(Canvas canvas) {
        canvas.drawPath(this.f26711j, a.f26694a);
        canvas.drawPath(this.f26711j, a.f26695b);
    }

    @Override // kt.a
    public final float[] g() {
        return f26706m;
    }

    @Override // kt.a
    public final Path h() {
        return new Path(this.f26708g);
    }

    public final void j() {
        Path path = new Path(this.f26708g);
        path.transform(this.f26710i);
        this.f26711j = path;
    }

    public c(f1 f1Var, RectF rectF, Matrix matrix) {
        this.f26711j = new Path();
        this.k = null;
        this.f26712l = null;
        this.f26709h = new RectF(rectF);
        this.f26710i = new Matrix(matrix);
        Path path = new Path();
        this.f26707f = path;
        this.f26708g = new Path();
        this.f26712l = f1Var;
        if (f1Var.isEmpty()) {
            return;
        }
        path.moveTo(((PointF) f1Var.get(0)).x, ((PointF) f1Var.get(0)).y);
        e5 it = f1Var.iterator();
        while (it.hasNext()) {
            PointF pointF = (PointF) it.next();
            this.f26707f.lineTo(pointF.x, pointF.y);
        }
        this.f26708g.set(this.f26707f);
        this.f26708g.close();
        j();
    }
}
