package oa;

import android.graphics.Matrix;
import android.graphics.RectF;
import android.util.Pair;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class ic {
    public static float a(float f10, RectF rectF, Matrix matrix) {
        float fMax;
        if (rectF.width() == 0.0f || rectF.height() == 0.0f) {
            fMax = 1.0f;
        } else {
            float f11 = rectF.left;
            float f12 = rectF.top;
            float[] fArr = {f11, f12, rectF.right, f12, f11, rectF.bottom};
            matrix.mapPoints(fArr);
            fMax = Math.max(((float) na.kd.e(fArr[0], fArr[1], fArr[2], fArr[3])) / rectF.width(), ((float) na.kd.e(fArr[0], fArr[1], fArr[4], fArr[5])) / rectF.height());
        }
        return Math.min(1.0f, Math.max(0.1f, f10)) * fMax;
    }

    public static Pair b(List list, List list2, float f10) {
        if (list.size() != list2.size() || list.isEmpty()) {
            return new Pair(new float[0], new float[0]);
        }
        if (list.size() == 1) {
            return new Pair(new float[]{((Float) list.get(0)).floatValue(), ((Float) list.get(0)).floatValue()}, new float[]{((Float) list2.get(0)).floatValue(), ((Float) list2.get(0)).floatValue()});
        }
        Float f11 = (Float) list.get(0);
        float fFloatValue = f11.floatValue();
        Float f12 = (Float) list2.get(0);
        float fFloatValue2 = f12.floatValue();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList.add(f11);
        arrayList2.add(f12);
        Float f13 = null;
        double d11 = 0.0d;
        Float f14 = null;
        for (int i11 = 1; i11 < list.size(); i11++) {
            f13 = (Float) list.get(i11);
            f14 = (Float) list2.get(i11);
            double dE = (na.kd.e(fFloatValue, fFloatValue2, f13.floatValue(), f14.floatValue()) * ((double) f10)) + d11;
            fFloatValue = f13.floatValue();
            fFloatValue2 = f14.floatValue();
            if (dE > 1.0d) {
                arrayList.add(f13);
                arrayList2.add(f14);
                f13 = null;
                d11 = 0.0d;
                f14 = null;
            } else {
                d11 = dE;
            }
        }
        if (f13 != null) {
            arrayList.add(f13);
            arrayList2.add(f14);
        }
        float[] fArr = new float[arrayList.size()];
        float[] fArr2 = new float[arrayList2.size()];
        for (int i12 = 0; i12 < arrayList.size(); i12++) {
            fArr[i12] = ((Float) arrayList.get(i12)).floatValue();
            fArr2[i12] = ((Float) arrayList2.get(i12)).floatValue();
        }
        return new Pair(fArr, fArr2);
    }
}
