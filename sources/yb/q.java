package yb;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.Rect;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f46143a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Path f46144b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Path f46145c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final PathMeasure f46146d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Matrix f46147e;

    public q(e eVar) {
        Path path = new Path();
        this.f46144b = path;
        this.f46145c = new Path();
        this.f46146d = new PathMeasure(path, false);
        this.f46143a = eVar;
        this.f46147e = new Matrix();
    }

    public static float h(float[] fArr) {
        return (float) Math.toDegrees(Math.atan2(fArr[1], fArr[0]));
    }

    public abstract void a(Canvas canvas, Rect rect, float f10, boolean z5, boolean z11);

    public abstract void b(int i11, int i12, Canvas canvas, Paint paint);

    public abstract void c(Canvas canvas, Paint paint, o oVar, int i11);

    public abstract void d(Canvas canvas, Paint paint, float f10, float f11, int i11, int i12, int i13);

    public abstract int e();

    public abstract int f();

    public abstract void g();
}
