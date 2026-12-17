package h00;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class b2 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f20960b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p2 f20961c;

    public /* synthetic */ b2(p2 p2Var, int i11) {
        this.f20960b = i11;
        this.f20961c = p2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f20960b) {
            case 0:
                this.f20961c.A(true);
                break;
            case 1:
                p2 p2Var = this.f20961c;
                if (!p2Var.J.get() && p2Var.A != null) {
                    p2Var.A(false);
                    p2.x(p2Var);
                    break;
                }
                break;
            case 2:
                this.f20961c.B();
                if (this.f20961c.B != null) {
                    this.f20961c.B.getClass();
                }
                h2 h2Var = this.f20961c.A;
                if (h2Var != null) {
                    ((f00.m0) h2Var.f21091d.f26541c).e();
                }
                break;
            case 3:
                p2 p2Var2 = this.f20961c;
                p2Var2.R.l(2, "Entering SHUTDOWN state");
                p2Var2.f21278u.c(f00.l.f18832f);
                break;
            case 4:
                p2 p2Var3 = this.f20961c;
                if (!p2Var3.K) {
                    p2Var3.K = true;
                    p2.y(p2Var3);
                    break;
                }
                break;
            default:
                p2 p2Var4 = this.f20961c;
                if (p2Var4.A != null) {
                    p2.x(p2Var4);
                    break;
                }
                break;
        }
    }
}
