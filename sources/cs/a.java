package cs;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import java.time.Duration;
import na.kd;
import na.wd;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements d {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final long f15650r = Duration.ofMillis(600).toMillis();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Paint f15651b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Paint f15652c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Paint f15653d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Paint f15654e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Paint f15655f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Path f15656g = new Path();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Path f15657h = new Path();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Path f15658i = new Path();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Path f15659j = new Path();
    public final Path k = new Path();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final PathMeasure f15660l = new PathMeasure();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final b f15661m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f15662n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f15663o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f15664p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public ValueAnimator f15665q;

    public a(b bVar) {
        this.f15661m = bVar;
        Paint paint = pu.d.f35687a;
        Paint paint2 = pu.d.f35703r;
        Paint paint3 = new Paint(paint2);
        paint3.setPathEffect(null);
        paint3.setColor(wd.m("#0B99FF"));
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setStrokeWidth(6.0f);
        this.f15651b = paint3;
        this.f15652c = paint2;
        Paint paint4 = pu.d.f35705t;
        this.f15653d = paint4;
        this.f15654e = new Paint(paint2);
        this.f15655f = new Paint(paint4);
    }

    public static void c(Path path, PathMeasure pathMeasure, float f10, Path path2, Path path3, float f11, float f12) {
        if (f10 > 0.0f) {
            if (f12 <= 0.0f) {
                return;
            }
            float fMin = Math.min(f12, f10);
            if (fMin >= f10) {
                path3.set(path);
                return;
            }
            float fQ = kd.q(f10, f11);
            float f13 = fMin + fQ;
            if (f13 <= f10) {
                path2.reset();
                pathMeasure.getSegment(fQ, f13, path2, true);
                path3.addPath(path2);
            } else {
                path2.reset();
                pathMeasure.getSegment(fQ, f10, path2, true);
                path3.addPath(path2);
                path2.reset();
                pathMeasure.getSegment(0.0f, f13 - f10, path2, true);
                path3.addPath(path2);
            }
        }
    }

    @Override // cs.d
    public final void a(Canvas canvas) {
        if (this.f15656g.isEmpty()) {
            return;
        }
        Path path = this.f15657h;
        if (!path.isEmpty()) {
            canvas.drawPath(path, this.f15651b);
        }
        Path path2 = this.f15658i;
        if (!path2.isEmpty()) {
            canvas.drawPath(path2, this.f15652c);
            canvas.drawPath(path2, this.f15653d);
        }
        Path path3 = this.f15659j;
        if (!path3.isEmpty()) {
            canvas.drawPath(path3, this.f15654e);
            canvas.drawPath(path3, this.f15655f);
        }
    }

    public final void b() {
        this.f15662n = 0.0f;
        this.f15663o = 0.0f;
        this.f15664p = 0.0f;
        this.f15656g.reset();
        this.f15657h.reset();
        this.f15658i.reset();
        this.f15659j.reset();
        d();
    }

    @Override // cs.d
    public final void cancel() {
        ValueAnimator valueAnimator = this.f15665q;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f15665q = null;
        }
        b();
        this.f15661m.accept(e.f15670c);
    }

    public final void d() {
        float f10 = this.f15664p;
        float f11 = 0.0f - f10;
        float f12 = pu.d.f35702q;
        if (f12 > 0.0f) {
            f11 %= f12;
            if (f11 < 0.0f) {
                f11 += f12;
            }
        }
        float f13 = 12.0f - f10;
        if (f12 > 0.0f) {
            f13 %= f12;
            if (f13 < 0.0f) {
                f13 += f12;
            }
        }
        float[] fArr = pu.d.f35701p;
        this.f15654e.setPathEffect(new DashPathEffect(fArr, f11));
        this.f15655f.setPathEffect(new DashPathEffect(fArr, f13));
    }

    public final void e(float f10) {
        Path path = this.f15657h;
        path.reset();
        Path path2 = this.f15658i;
        path2.reset();
        Path path3 = this.f15659j;
        path3.reset();
        if (this.f15662n <= 0.0f) {
            return;
        }
        float fMax = Math.max(0.0f, Math.min(1.0f, f10));
        Path path4 = this.f15656g;
        if (fMax <= 0.0f) {
            path.set(path4);
            this.f15664p = 0.0f;
            d();
            return;
        }
        if (fMax >= 1.0f) {
            path2.set(path4);
            this.f15664p = this.f15662n / 2.0f;
            d();
            return;
        }
        float f11 = this.f15662n;
        float f12 = fMax * f11;
        float f13 = f12 / 2.0f;
        this.f15664p = f13;
        d();
        float f14 = this.f15662n;
        float f15 = this.f15663o;
        PathMeasure pathMeasure = this.f15660l;
        Path path5 = this.k;
        c(path4, pathMeasure, f14, path5, path2, f15, f13);
        c(path4, pathMeasure, this.f15662n, path5, path3, this.f15663o - f13, f13);
        c(path4, pathMeasure, this.f15662n, path5, path, this.f15663o + f13, f11 - f12);
    }

    @Override // cs.d
    public final boolean isActive() {
        return (this.f15656g.isEmpty() && this.f15665q == null) ? false : true;
    }
}
