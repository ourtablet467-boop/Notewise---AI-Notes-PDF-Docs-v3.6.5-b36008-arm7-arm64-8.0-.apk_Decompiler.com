package l20;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class b extends j20.h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f27023b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j20.e[] f27024c;

    public b(l[] lVarArr) {
        super(j20.g.e(q20.e.f36139a, lVarArr));
        this.f27024c = lVarArr;
    }

    @Override // j20.e
    public final void c(j20.k kVar) {
        switch (this.f27023b) {
            case 0:
                kVar.s(q20.b.f36133a, this.f27024c);
                break;
            default:
                kVar.s(q20.e.f36139a, this.f27024c);
                break;
        }
    }

    public b(j20.e[] eVarArr) {
        super(j20.g.e(q20.b.f36133a, eVarArr));
        this.f27024c = eVarArr;
    }
}
