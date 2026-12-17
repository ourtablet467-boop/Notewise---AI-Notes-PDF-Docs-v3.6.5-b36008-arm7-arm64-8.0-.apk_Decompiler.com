package cw;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f15691b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d f15692c;

    public /* synthetic */ b(d dVar, int i11) {
        this.f15691b = i11;
        this.f15692c = dVar;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f15691b) {
            case 0:
                d dVar = this.f15692c;
                if (dVar.f15715v) {
                    dVar.K();
                    dVar.L();
                }
                break;
            default:
                this.f15692c.f15704j.l(Boolean.FALSE);
                break;
        }
    }
}
