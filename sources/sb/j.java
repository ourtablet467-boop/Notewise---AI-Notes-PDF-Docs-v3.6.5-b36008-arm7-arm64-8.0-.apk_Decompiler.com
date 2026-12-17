package sb;

import android.animation.TypeEvaluator;
import android.graphics.Matrix;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class j implements TypeEvaluator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float[] f39205a = new float[9];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float[] f39206b = new float[9];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Matrix f39207c = new Matrix();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f39208d;

    public j(m mVar) {
        this.f39208d = mVar;
    }

    @Override // android.animation.TypeEvaluator
    public final Object evaluate(float f10, Object obj, Object obj2) {
        this.f39208d.f39227p = f10;
        float[] fArr = this.f39205a;
        ((Matrix) obj).getValues(fArr);
        float[] fArr2 = this.f39206b;
        ((Matrix) obj2).getValues(fArr2);
        for (int i11 = 0; i11 < 9; i11++) {
            float f11 = fArr2[i11];
            float f12 = fArr[i11];
            fArr2[i11] = k2.a.S(f11, f12, f10, f12);
        }
        Matrix matrix = this.f39207c;
        matrix.setValues(fArr2);
        return matrix;
    }
}
