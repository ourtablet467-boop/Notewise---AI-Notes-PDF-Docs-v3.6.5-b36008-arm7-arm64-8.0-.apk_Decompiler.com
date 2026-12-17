package h00;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class z3 implements c4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21519a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f21520b;

    public /* synthetic */ z3(int i11, int i12) {
        this.f21519a = i12;
        this.f21520b = i11;
    }

    @Override // h00.c4
    public final void a(j4 j4Var) {
        switch (this.f21519a) {
            case 0:
                j4Var.f21142a.h(this.f21520b);
                break;
            case 1:
                j4Var.f21142a.b(this.f21520b);
                break;
            default:
                j4Var.f21142a.g(this.f21520b);
                break;
        }
    }
}
