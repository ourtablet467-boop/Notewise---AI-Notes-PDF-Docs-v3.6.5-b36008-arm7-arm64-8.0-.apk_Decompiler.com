package t6;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class p implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40027a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ t f40028b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f40029c;

    public /* synthetic */ p(t tVar, float f10, int i11) {
        this.f40027a = i11;
        this.f40028b = tVar;
        this.f40029c = f10;
    }

    @Override // t6.s
    public final void run() {
        switch (this.f40027a) {
            case 0:
                t tVar = this.f40028b;
                h hVar = tVar.f40036b;
                float f10 = this.f40029c;
                if (hVar != null) {
                    f7.e eVar = tVar.f40037c;
                    eVar.j(eVar.k, f7.g.f(hVar.f39997l, hVar.f39998m, f10));
                } else {
                    tVar.f40041g.add(new p(tVar, f10, 0));
                }
                break;
            case 1:
                t tVar2 = this.f40028b;
                h hVar2 = tVar2.f40036b;
                float f11 = this.f40029c;
                if (hVar2 != null) {
                    tVar2.s((int) f7.g.f(hVar2.f39997l, hVar2.f39998m, f11));
                } else {
                    tVar2.f40041g.add(new p(tVar2, f11, 1));
                }
                break;
            default:
                this.f40028b.u(this.f40029c);
                break;
        }
    }
}
