package t6;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class q implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t f40030a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f40031b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f40032c;

    public /* synthetic */ q(t tVar, int i11, int i12) {
        this.f40030a = tVar;
        this.f40031b = i11;
        this.f40032c = i12;
    }

    @Override // t6.s
    public final void run() {
        t tVar = this.f40030a;
        h hVar = tVar.f40036b;
        int i11 = this.f40031b;
        int i12 = this.f40032c;
        if (hVar == null) {
            tVar.f40041g.add(new q(tVar, i11, i12));
        } else {
            tVar.f40037c.j(i11, i12 + 0.99f);
        }
    }
}
