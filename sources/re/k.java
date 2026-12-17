package re;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k implements b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38119a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ te.b f38120b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p9.h f38121c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ te.s f38122d;

    public /* synthetic */ k(te.b bVar, p9.h hVar, te.s sVar, int i11) {
        this.f38119a = i11;
        this.f38120b = bVar;
        this.f38121c = hVar;
        this.f38122d = sVar;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // re.b0
    public final void remove() {
        switch (this.f38119a) {
            case 0:
                te.b bVar = this.f38120b;
                p9.h hVar = this.f38121c;
                te.s sVar = this.f38122d;
                bVar.f40267c = true;
                ((cf.g) hVar.f34486b).b(new te.k(hVar, sVar, 0));
                break;
            default:
                te.b bVar2 = this.f38120b;
                p9.h hVar2 = this.f38121c;
                te.s sVar2 = this.f38122d;
                bVar2.f40267c = true;
                ((cf.g) hVar2.f34486b).b(new te.k(hVar2, sVar2, 0));
                break;
        }
    }
}
