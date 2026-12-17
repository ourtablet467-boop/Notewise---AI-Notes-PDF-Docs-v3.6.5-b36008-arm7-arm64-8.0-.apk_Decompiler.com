package h00;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class l0 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f21161b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ n0 f21162c;

    public /* synthetic */ l0(n0 n0Var, int i11) {
        this.f21161b = i11;
        this.f21162c = n0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f21161b) {
            case 0:
                this.f21162c.f21208c.m();
                break;
            case 1:
                this.f21162c.o();
                break;
            case 2:
                this.f21162c.f21208c.flush();
                break;
            default:
                this.f21162c.f21208c.f();
                break;
        }
    }
}
