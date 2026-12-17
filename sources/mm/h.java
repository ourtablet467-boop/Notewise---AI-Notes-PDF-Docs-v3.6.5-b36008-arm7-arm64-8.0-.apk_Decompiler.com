package mm;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class h implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f29283b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ im.e f29284c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ jm.e f29285d;

    public /* synthetic */ h(im.e eVar, jm.e eVar2, int i11) {
        this.f29283b = i11;
        this.f29284c = eVar;
        this.f29285d = eVar2;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f29283b) {
            case 0:
                this.f29284c.c(this.f29285d);
                break;
            case 1:
                this.f29284c.f(this.f29285d);
                break;
            default:
                this.f29284c.a(this.f29285d);
                break;
        }
    }
}
