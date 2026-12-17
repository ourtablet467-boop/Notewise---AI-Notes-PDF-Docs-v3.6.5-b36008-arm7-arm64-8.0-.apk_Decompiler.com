package z60;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class w extends d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f47724e;

    public w(int i11) {
        this.f47724e = i11;
    }

    @Override // z60.d
    public final h d(a2 a2Var) {
        float fH = y1.h(5, a2Var) * 12.0f;
        int i11 = this.f47724e;
        int i12 = i11 == 5 ? 4 : i11;
        float f10 = 1.0f * fH;
        float f11 = 0.07f * fH;
        float f12 = fH * 0.125f;
        boolean z5 = i11 == 5;
        x xVar = new x(null, null);
        xVar.f47734j = i12;
        xVar.f47546d = (2.0f * f12) + ((f11 + f12) * i12);
        xVar.f47547e = f10;
        xVar.f47548f = 0.0f;
        xVar.k = z5;
        xVar.f47735l = f12;
        xVar.f47736m = f11;
        return xVar;
    }

    @Override // z60.d
    public final int e() {
        return 0;
    }

    @Override // z60.d
    public final int f() {
        return 0;
    }
}
