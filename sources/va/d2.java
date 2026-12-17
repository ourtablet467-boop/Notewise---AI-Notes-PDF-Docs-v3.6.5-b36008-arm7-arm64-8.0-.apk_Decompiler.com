package va;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class d2 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f42487b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ s1 f42488c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f42489d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f42490e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ g2 f42491f;

    public /* synthetic */ d2(g2 g2Var, s1 s1Var, long j11, boolean z5, int i11) {
        this.f42487b = i11;
        this.f42488c = s1Var;
        this.f42489d = j11;
        this.f42490e = z5;
        this.f42491f = g2Var;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f42487b) {
            case 0:
                g2 g2Var = this.f42491f;
                s1 s1Var = this.f42488c;
                g2Var.f0(s1Var);
                g2Var.V(s1Var, this.f42489d, this.f42490e);
                break;
            default:
                g2 g2Var2 = this.f42491f;
                s1 s1Var2 = this.f42488c;
                g2Var2.f0(s1Var2);
                g2Var2.V(s1Var2, this.f42489d, this.f42490e);
                break;
        }
    }
}
