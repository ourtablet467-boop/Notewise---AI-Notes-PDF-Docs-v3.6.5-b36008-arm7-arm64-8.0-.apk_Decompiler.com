package yb;

import android.graphics.Matrix;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float[] f46140a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float[] f46141b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Matrix f46142c;

    public p() {
        this.f46140a = new float[2];
        this.f46141b = new float[]{1.0f, 0.0f};
        this.f46142c = new Matrix();
    }

    public final void a(float f10) {
        float[] fArr = this.f46141b;
        float fAtan2 = (float) (Math.atan2(fArr[1], fArr[0]) + 1.5707963267948966d);
        float[] fArr2 = this.f46140a;
        double d11 = f10;
        double d12 = fAtan2;
        fArr2[0] = (float) ((Math.cos(d12) * d11) + ((double) fArr2[0]));
        fArr2[1] = (float) ((Math.sin(d12) * d11) + ((double) fArr2[1]));
    }

    public final void b() {
        Arrays.fill(this.f46140a, 0.0f);
        float[] fArr = this.f46141b;
        Arrays.fill(fArr, 0.0f);
        fArr[0] = 1.0f;
        this.f46142c.reset();
    }

    public final void c(float f10) {
        Matrix matrix = this.f46142c;
        matrix.reset();
        matrix.setRotate(f10);
        matrix.mapPoints(this.f46140a);
        matrix.mapPoints(this.f46141b);
    }

    public final void d(float f10) {
        float[] fArr = this.f46140a;
        fArr[0] = fArr[0] * 1.0f;
        fArr[1] = fArr[1] * f10;
        float[] fArr2 = this.f46141b;
        fArr2[0] = fArr2[0] * 1.0f;
        fArr2[1] = fArr2[1] * f10;
    }

    public final void e(float f10) {
        float[] fArr = this.f46140a;
        fArr[0] = fArr[0] + f10;
        fArr[1] = fArr[1] + 0.0f;
    }

    public p(float[] fArr, float[] fArr2) {
        float[] fArr3 = new float[2];
        this.f46140a = fArr3;
        float[] fArr4 = new float[2];
        this.f46141b = fArr4;
        System.arraycopy(fArr, 0, fArr3, 0, 2);
        System.arraycopy(fArr2, 0, fArr4, 0, 2);
        this.f46142c = new Matrix();
    }
}
