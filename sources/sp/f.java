package sp;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class f implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f39366b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l f39367c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f39368d;

    public /* synthetic */ f(l lVar, String str, int i11) {
        this.f39366b = i11;
        this.f39367c = lVar;
        this.f39368d = str;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f39366b) {
            case 0:
                this.f39367c.J(this.f39368d, Double.valueOf(1.0d));
                break;
            default:
                this.f39367c.J(this.f39368d, Double.valueOf(1.0d));
                break;
        }
    }
}
