package kt;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public interface a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Paint f26694a = pu.d.f35704s;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Paint f26695b = pu.d.f35705t;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Paint f26696c = pu.d.f35690d;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Paint f26697d = pu.d.f35693g;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Paint f26698e = pu.d.f35694h;

    static void i(Canvas canvas, float f10, float f11, boolean z5) {
        if (z5) {
            canvas.drawCircle(f10, f11, 10.0f, f26698e);
        } else {
            canvas.drawCircle(f10, f11, 10.0f, f26696c);
            canvas.drawCircle(f10, f11, 10.0f, f26697d);
        }
    }

    void a(float f10, float f11);

    void b(Matrix matrix);

    boolean c(Matrix matrix, float f10, float f11);

    bu.a d();

    void e();

    void f(Canvas canvas);

    float[] g();

    Path h();
}
