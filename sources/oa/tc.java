package oa;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class tc {
    public static float[] a(ArrayList arrayList) {
        Object[] array = arrayList.toArray();
        int length = array.length;
        float[] fArr = new float[length];
        for (int i11 = 0; i11 < length; i11++) {
            Object obj = array[i11];
            obj.getClass();
            fArr[i11] = ((Number) obj).floatValue();
        }
        return fArr;
    }
}
