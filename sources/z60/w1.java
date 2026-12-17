package z60;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class w1 extends d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public d f47731e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f47732f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f47733g;

    public w1(d dVar, String str) {
        this.f47732f = true;
        this.f47733g = true;
        this.f47731e = dVar;
        if ("t".equals(str)) {
            this.f47733g = false;
        } else if (com.huawei.hms.feature.dynamic.e.b.f10563a.equals(str)) {
            this.f47732f = false;
        }
    }

    @Override // z60.d
    public final h d(a2 a2Var) {
        h hVarD = this.f47731e.d(a2Var);
        if (this.f47732f) {
            hVarD.f47547e = 0.0f;
        }
        if (this.f47733g) {
            hVarD.f47548f = 0.0f;
        }
        return hVarD;
    }
}
