package x5;

import na.wa;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class k extends j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public m0.d[] f45050a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f45051b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f45052c;

    public k() {
        this.f45050a = null;
        this.f45052c = 0;
    }

    public m0.d[] getPathData() {
        return this.f45050a;
    }

    public String getPathName() {
        return this.f45051b;
    }

    public void setPathData(m0.d[] dVarArr) {
        m0.d[] dVarArr2 = this.f45050a;
        boolean z5 = false;
        if (dVarArr2 != null && dVarArr != null && dVarArr2.length == dVarArr.length) {
            int i11 = 0;
            while (true) {
                if (i11 < dVarArr2.length) {
                    m0.d dVar = dVarArr2[i11];
                    char c8 = dVar.f28195a;
                    m0.d dVar2 = dVarArr[i11];
                    if (c8 == dVar2.f28195a) {
                        if (dVar.f28196b.length != dVar2.f28196b.length) {
                            break;
                        } else {
                            i11++;
                        }
                    }
                } else {
                    z5 = true;
                }
                break;
            }
        }
        if (!z5) {
            this.f45050a = wa.d(dVarArr);
            return;
        }
        m0.d[] dVarArr3 = this.f45050a;
        for (int i12 = 0; i12 < dVarArr.length; i12++) {
            dVarArr3[i12].f28195a = dVarArr[i12].f28195a;
            int i13 = 0;
            while (true) {
                float[] fArr = dVarArr[i12].f28196b;
                if (i13 < fArr.length) {
                    dVarArr3[i12].f28196b[i13] = fArr[i13];
                    i13++;
                }
            }
        }
    }

    public k(k kVar) {
        this.f45050a = null;
        this.f45052c = 0;
        this.f45051b = kVar.f45051b;
        this.f45050a = wa.d(kVar.f45050a);
    }
}
