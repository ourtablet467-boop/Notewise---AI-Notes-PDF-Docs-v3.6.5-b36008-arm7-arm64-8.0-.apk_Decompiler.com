package dv;

import na.kd;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float[] f17088a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f17089b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f17090c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f17091d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Float f17092e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Float f17093f;

    public d(float f10, float[] fArr) {
        this.f17088a = fArr;
        if (fArr == null || fArr.length <= 0) {
            this.f17089b = 0.0f;
            this.f17090c = 0.0f;
            this.f17091d = 0;
            return;
        }
        this.f17089b = Math.max(f10, 0.0f) % fArr[fArr.length - 1];
        for (int i11 = 0; i11 < fArr.length; i11++) {
            float f11 = this.f17089b;
            if (f11 < fArr[i11]) {
                this.f17091d = i11;
                if (i11 != 0) {
                    f11 -= fArr[i11 - 1];
                }
                this.f17090c = f11;
                return;
            }
        }
    }

    public final float a(float f10, float f11) {
        Float f12 = this.f17092e;
        if (f12 != null && this.f17093f != null) {
            float fE = (float) kd.e(f12.floatValue(), this.f17093f.floatValue(), f10, f11);
            this.f17089b += fE;
            this.f17090c += fE;
        }
        this.f17092e = Float.valueOf(f10);
        this.f17093f = Float.valueOf(f11);
        float[] fArr = this.f17088a;
        if (fArr == null || fArr.length == 0) {
            this.f17089b = 0.0f;
            this.f17090c = 0.0f;
            this.f17091d = 0;
            return 0.0f;
        }
        int i11 = this.f17091d;
        if (this.f17090c >= (i11 == 0 ? fArr[0] : fArr[i11] - fArr[i11 - 1])) {
            this.f17089b = fArr[i11] % fArr[fArr.length - 1];
            this.f17090c = 0.0f;
            this.f17091d = (i11 + 1) % fArr.length;
        }
        return this.f17089b;
    }
}
