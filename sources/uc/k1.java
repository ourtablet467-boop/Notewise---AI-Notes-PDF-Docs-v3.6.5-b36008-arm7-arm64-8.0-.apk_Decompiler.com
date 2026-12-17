package uc;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class k1 extends p1 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ z0 f41233f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k1(z0 z0Var) {
        super(0);
        this.f41233f = z0Var;
    }

    @Override // uc.p1, uc.x0
    /* JADX INFO: renamed from: g */
    public final e5 iterator() {
        return new o2(this.f41233f.f41359f.entrySet().iterator(), 1);
    }

    @Override // uc.p1
    public final l1 y() {
        return this.f41233f;
    }
}
