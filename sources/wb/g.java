package wb;

import android.animation.TypeEvaluator;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g implements TypeEvaluator {
    @Override // android.animation.TypeEvaluator
    public final Object evaluate(float f10, Object obj, Object obj2) {
        float[] fArr = (float[]) obj;
        float[] fArr2 = (float[]) obj2;
        return new float[]{bb.a.a(fArr[0], fArr2[0], f10), bb.a.a(fArr[1], fArr2[1], f10), bb.a.a(fArr[2], fArr2[2], f10), bb.a.a(fArr[3], fArr2[3], f10), bb.a.a(fArr[4], fArr2[4], f10), bb.a.a(fArr[5], fArr2[5], f10), bb.a.a(fArr[6], fArr2[6], f10), bb.a.a(fArr[7], fArr2[7], f10)};
    }
}
