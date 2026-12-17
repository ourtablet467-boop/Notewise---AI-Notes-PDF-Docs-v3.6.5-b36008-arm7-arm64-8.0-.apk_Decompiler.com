package kg;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class y0 implements mg.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26470a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final mg.c f26471b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final mg.c f26472c;

    public /* synthetic */ y0(mg.c cVar, mg.c cVar2, int i11) {
        this.f26470a = i11;
        this.f26471b = cVar;
        this.f26472c = cVar2;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // n40.a
    public final Object get() {
        switch (this.f26470a) {
            case 0:
                return new x0((l1) this.f26471b.get(), (m1) this.f26472c.get());
            default:
                return new ng.k((ng.p) this.f26471b.get(), (ng.p) this.f26472c.get());
        }
    }
}
