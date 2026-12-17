package dc;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class u extends w {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final RectF f16826h = new RectF();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f16827b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f16828c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f16829d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f16830e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f16831f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f16832g;

    public u(float f10, float f11, float f12, float f13) {
        this.f16827b = f10;
        this.f16828c = f11;
        this.f16829d = f12;
        this.f16830e = f13;
    }

    @Override // dc.w
    public final void a(Matrix matrix, Path path) {
        Matrix matrix2 = this.f16835a;
        matrix.invert(matrix2);
        path.transform(matrix2);
        float f10 = this.f16829d;
        float f11 = this.f16830e;
        RectF rectF = f16826h;
        rectF.set(this.f16827b, this.f16828c, f10, f11);
        path.arcTo(rectF, this.f16831f, this.f16832g, false);
        path.transform(matrix);
    }
}
