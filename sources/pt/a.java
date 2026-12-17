package pt;

import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PointF;
import uc.f1;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Paint f35601g = pu.d.f35690d;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Paint f35602h = pu.d.f35691e;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Paint f35603i = pu.d.f35692f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Paint f35604j = pu.d.f35698m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f1 f35605a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float[] f35606b = new float[8];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float[] f35607c = new float[4];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final PointF f35608d = new PointF();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f35609e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Integer f35610f;

    public a(f1 f1Var, Integer num, boolean z5) {
        tc.b.e(f1Var.size() == 4);
        this.f35605a = f1Var;
        this.f35610f = num;
        this.f35609e = z5;
    }

    public final void a(Matrix matrix) {
        int i11 = 0;
        while (true) {
            f1 f1Var = this.f35605a;
            if (i11 >= f1Var.size()) {
                return;
            }
            float[] fArr = {((PointF) f1Var.get(i11)).x, ((PointF) f1Var.get(i11)).y};
            matrix.mapPoints(fArr);
            ((PointF) f1Var.get(i11)).set(fArr[0], fArr[1]);
            i11++;
        }
    }
}
