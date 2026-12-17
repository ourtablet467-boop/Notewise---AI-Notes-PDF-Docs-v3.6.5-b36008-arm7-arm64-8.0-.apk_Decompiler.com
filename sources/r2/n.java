package r2;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class n implements n2.i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f37456b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f37457c;

    public /* synthetic */ n(int i11, int i12) {
        this.f37456b = i12;
        this.f37457c = i11;
    }

    @Override // n2.i
    public final void invoke(Object obj) {
        switch (this.f37456b) {
            case 0:
                ((k2.m0) obj).t(this.f37457c);
                break;
            case 1:
                ((k2.m0) obj).h(this.f37457c);
                break;
            default:
                s2.b bVar = (s2.b) obj;
                bVar.getClass();
                s2.i iVar = (s2.i) bVar;
                int i11 = this.f37457c;
                if (i11 == 1) {
                    iVar.f38904v = true;
                }
                iVar.f38894l = i11;
                break;
        }
    }

    public /* synthetic */ n(s2.a aVar, int i11, k2.n0 n0Var, k2.n0 n0Var2) {
        this.f37456b = 2;
        this.f37457c = i11;
    }
}
