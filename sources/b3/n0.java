package b3;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class n0 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f2247b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ u0 f2248c;

    public /* synthetic */ n0(u0 u0Var, int i11) {
        this.f2247b = i11;
        this.f2248c = u0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2247b) {
            case 0:
                this.f2248c.Y = true;
                break;
            case 1:
                this.f2248c.z();
                break;
            default:
                u0 u0Var = this.f2248c;
                if (!u0Var.f2319p0) {
                    y yVar = u0Var.f2322s;
                    yVar.getClass();
                    yVar.d(u0Var);
                }
                break;
        }
    }
}
