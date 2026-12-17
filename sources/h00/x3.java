package h00;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class x3 implements c4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21479a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f21480b;

    public /* synthetic */ x3(Object obj, int i11) {
        this.f21479a = i11;
        this.f21480b = obj;
    }

    @Override // h00.c4
    public final void a(j4 j4Var) {
        switch (this.f21479a) {
            case 0:
                j4Var.f21142a.c((f00.j) this.f21480b);
                break;
            case 1:
                j4Var.f21142a.e((f00.q) this.f21480b);
                break;
            default:
                j4Var.f21142a.l((f00.s) this.f21480b);
                break;
        }
    }
}
