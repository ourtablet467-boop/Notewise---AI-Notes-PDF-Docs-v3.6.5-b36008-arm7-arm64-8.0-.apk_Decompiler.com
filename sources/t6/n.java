package t6;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class n implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40020a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ t f40021b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f40022c;

    public /* synthetic */ n(t tVar, int i11, int i12) {
        this.f40020a = i12;
        this.f40021b = tVar;
        this.f40022c = i11;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // t6.s
    public final void run() {
        switch (this.f40020a) {
            case 0:
                this.f40021b.p(this.f40022c);
                break;
            case 1:
                this.f40021b.s(this.f40022c);
                break;
            default:
                this.f40021b.o(this.f40022c);
                break;
        }
    }
}
