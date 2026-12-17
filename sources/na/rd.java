package na;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.util.Pair;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class rd {
    public static float a(PathMeasure pathMeasure, float f10, float f11, float f12, float f13, float f14, float f15) {
        float[] fArr = new float[2];
        float f16 = Float.MAX_VALUE;
        float f17 = f13;
        while (f13 <= f14) {
            pathMeasure.getPosTan(kd.q(f10, f13), fArr, null);
            float f18 = fArr[0] - f11;
            float f19 = fArr[1] - f12;
            float f21 = (f19 * f19) + (f18 * f18);
            if (f21 < f16) {
                f17 = f13;
                f16 = f21;
            }
            f13 += f15;
        }
        pathMeasure.getPosTan(kd.q(f10, f14), fArr, null);
        float f22 = fArr[0] - f11;
        float f23 = fArr[1] - f12;
        return (f23 * f23) + (f22 * f22) < f16 ? f14 : f17;
    }

    public static Pair b(Path path, float[] fArr, float f10) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        PathMeasure pathMeasure = new PathMeasure(path, false);
        float length = pathMeasure.getLength();
        float[] fArr2 = new float[2];
        float f11 = 0.0f;
        int length2 = 0;
        float[] fArr3 = null;
        float f12 = 0.0f;
        while (f11 <= length) {
            if (length2 % 2 == 0) {
                pathMeasure.getPosTan(f11, fArr2, null);
                if (fArr3 != null) {
                    arrayList.add(Float.valueOf(fArr3[0]));
                    arrayList2.add(Float.valueOf(fArr3[1]));
                    arrayList.add(Float.valueOf(fArr2[0]));
                    arrayList2.add(Float.valueOf(fArr2[1]));
                }
                fArr3 = (float[]) fArr2.clone();
            } else if (fArr3 != null) {
                pathMeasure.getPosTan(f11, fArr2, null);
                arrayList.add(Float.valueOf(fArr3[0]));
                arrayList2.add(Float.valueOf(fArr3[1]));
                arrayList.add(Float.valueOf(fArr2[0]));
                arrayList2.add(Float.valueOf(fArr2[1]));
                fArr3 = null;
            }
            f11 += f10;
            if (fArr != null) {
                if (fArr[length2] < f11 - f12) {
                    length2 = (length2 + 1) % fArr.length;
                    if (length2 == 0) {
                        f12 += fArr[fArr.length - 1];
                        f11 = f12;
                    } else {
                        f11 = fArr[length2 - 1] + f12;
                    }
                }
            }
        }
        if (length2 % 2 == 0) {
            pathMeasure.getPosTan(length, fArr2, null);
            if (fArr3 != null) {
                arrayList.add(Float.valueOf(fArr3[0]));
                arrayList2.add(Float.valueOf(fArr3[1]));
                arrayList.add(Float.valueOf(fArr2[0]));
                arrayList2.add(Float.valueOf(fArr2[1]));
            }
        }
        return new Pair(oa.tc.a(arrayList), oa.tc.a(arrayList2));
    }

    public static Pair c(Path path) {
        return d(path, Math.max(0.1f, new PathMeasure(path, false).getLength() / 1000));
    }

    public static Pair d(Path path, float f10) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        e(new PathMeasure(path, false), f10, arrayList, arrayList2);
        return new Pair(oa.tc.a(arrayList), oa.tc.a(arrayList2));
    }

    public static void e(PathMeasure pathMeasure, float f10, ArrayList arrayList, ArrayList arrayList2) {
        float length = pathMeasure.getLength();
        float[] fArr = new float[2];
        float f11 = 0.0f;
        while (f11 < length) {
            pathMeasure.getPosTan(f11, fArr, null);
            arrayList.add(Float.valueOf(fArr[0]));
            arrayList2.add(Float.valueOf(fArr[1]));
            f11 += f10;
        }
        pathMeasure.getPosTan(length, fArr, null);
        arrayList.add(Float.valueOf(fArr[0]));
        arrayList2.add(Float.valueOf(fArr[1]));
    }
}
