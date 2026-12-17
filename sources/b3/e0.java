package b3;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e0 implements n2.f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f2155b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h0 f2156c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f2157d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x f2158e;

    public /* synthetic */ e0(h0 h0Var, s sVar, x xVar, int i11) {
        this.f2155b = i11;
        this.f2156c = h0Var;
        this.f2157d = sVar;
        this.f2158e = xVar;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // n2.f
    public final void accept(Object obj) {
        i0 i0Var = (i0) obj;
        switch (this.f2155b) {
            case 0:
                h0 h0Var = this.f2156c;
                i0Var.s(h0Var.f2183a, h0Var.f2184b, this.f2157d, this.f2158e);
                break;
            default:
                h0 h0Var2 = this.f2156c;
                i0Var.i(h0Var2.f2183a, h0Var2.f2184b, this.f2157d, this.f2158e);
                break;
        }
    }
}
