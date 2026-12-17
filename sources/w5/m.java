package w5;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PathMeasure;
import oa.ta;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class m extends ta {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Path f43886a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Matrix f43887b;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public m(Path path) {
        Path path2 = new Path();
        this.f43886a = path2;
        Matrix matrix = new Matrix();
        this.f43887b = matrix;
        PathMeasure pathMeasure = new PathMeasure(path, false);
        float[] fArr = new float[2];
        pathMeasure.getPosTan(pathMeasure.getLength(), fArr, null);
        float f10 = fArr[0];
        float f11 = fArr[1];
        pathMeasure.getPosTan(0.0f, fArr, null);
        float f12 = fArr[0];
        float f13 = fArr[1];
        if (f12 == f10 && f13 == f11) {
            throw new IllegalArgumentException("pattern must not end at the starting point");
        }
        matrix.setTranslate(-f12, -f13);
        float f14 = f10 - f12;
        float f15 = f11 - f13;
        float fSqrt = 1.0f / ((float) Math.sqrt((f15 * f15) + (f14 * f14)));
        matrix.postScale(fSqrt, fSqrt);
        matrix.postRotate((float) Math.toDegrees(-Math.atan2(f15, f14)));
        path.transform(matrix, path2);
    }

    @Override // oa.ta
    public final Path a(float f10, float f11, float f12, float f13) {
        float f14 = f12 - f10;
        float f15 = f13 - f11;
        float fSqrt = (float) Math.sqrt((f15 * f15) + (f14 * f14));
        double dAtan2 = Math.atan2(f15, f14);
        Matrix matrix = this.f43887b;
        matrix.setScale(fSqrt, fSqrt);
        matrix.postRotate((float) Math.toDegrees(dAtan2));
        matrix.postTranslate(f10, f11);
        Path path = new Path();
        this.f43886a.transform(matrix, path);
        return path;
    }
}
