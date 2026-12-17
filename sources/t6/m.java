package t6;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class m implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40017a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ t f40018b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f40019c;

    public /* synthetic */ m(t tVar, String str, int i11) {
        this.f40017a = i11;
        this.f40018b = tVar;
        this.f40019c = str;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // t6.s
    public final void run() {
        switch (this.f40017a) {
            case 0:
                this.f40018b.r(this.f40019c);
                break;
            case 1:
                this.f40018b.q(this.f40019c);
                break;
            default:
                this.f40018b.t(this.f40019c);
                break;
        }
    }
}
