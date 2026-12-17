package h00;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class k0 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f21148b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f21149c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n0 f21150d;

    public /* synthetic */ k0(n0 n0Var, int i11, int i12) {
        this.f21148b = i12;
        this.f21150d = n0Var;
        this.f21149c = i11;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f21148b) {
            case 0:
                this.f21150d.f21208c.g(this.f21149c);
                break;
            case 1:
                this.f21150d.f21208c.h(this.f21149c);
                break;
            default:
                this.f21150d.f21208c.b(this.f21149c);
                break;
        }
    }
}
