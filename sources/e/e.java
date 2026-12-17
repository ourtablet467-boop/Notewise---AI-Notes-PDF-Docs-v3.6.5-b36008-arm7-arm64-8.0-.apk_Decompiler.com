package e;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f17327b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ q f17328c;

    public /* synthetic */ e(q qVar, int i11) {
        this.f17327b = i11;
        this.f17328c = qVar;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f17327b) {
            case 0:
                this.f17328c.invalidateMenu();
                break;
            default:
                q.g(this.f17328c);
                break;
        }
    }
}
