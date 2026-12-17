package k70;

import na.f0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public class c implements i70.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float[] f25904a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float[] f25905b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f25906c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f25907d;

    public c(float f10, float f11) {
        if (f10 == 0.0f && (f11 == 0.0f || Float.isInfinite(f11))) {
            f11 = 1.0f;
        }
        f0.a("Stddev cannot be zero.", f11 != 0.0f);
        this.f25907d = f10 == 0.0f && f11 == 1.0f;
        this.f25904a = new float[]{f10};
        this.f25905b = new float[]{f11};
        this.f25906c = 1;
    }

    @Override // i70.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final q70.a apply(q70.a aVar) {
        if (this.f25907d) {
            return aVar;
        }
        int[] iArrK = aVar.k();
        int i11 = this.f25906c;
        f0.a("Number of means (stddevs) is not same with number of channels (size of last axis).", i11 == 1 || (iArrK.length != 0 && iArrK[iArrK.length - 1] == i11));
        float[] fArrI = aVar.i();
        int i12 = 0;
        for (int i13 = 0; i13 < fArrI.length; i13++) {
            fArrI[i13] = (fArrI[i13] - this.f25904a[i12]) / this.f25905b[i12];
            i12 = (i12 + 1) % i11;
        }
        q70.a aVarE = aVar.f36674d ? q70.a.e(1) : q70.a.f(1, iArrK);
        aVarE.m(fArrI, iArrK);
        return aVarE;
    }

    public c(float[] fArr, float[] fArr2) {
        f0.a("Per channel normalization requires same number of means and stddevs", fArr.length == fArr2.length);
        f0.a("Means and stddevs are empty.", fArr.length > 0);
        this.f25904a = (float[]) fArr.clone();
        this.f25905b = (float[]) fArr2.clone();
        this.f25906c = fArr.length;
        boolean z5 = true;
        for (int i11 = 0; i11 < this.f25906c; i11++) {
            f0.a("Stddev cannot be zero.", this.f25905b[i11] != 0.0f);
            if (this.f25905b[i11] != 1.0f || this.f25904a[i11] != 0.0f) {
                z5 = false;
            }
        }
        this.f25907d = z5;
    }
}
