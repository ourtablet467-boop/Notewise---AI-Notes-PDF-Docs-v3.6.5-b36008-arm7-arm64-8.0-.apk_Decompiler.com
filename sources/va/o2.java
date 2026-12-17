package va;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class o2 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ n2 f42766b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ n2 f42767c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f42768d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f42769e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ q2 f42770f;

    public o2(q2 q2Var, n2 n2Var, n2 n2Var2, long j11, boolean z5) {
        this.f42766b = n2Var;
        this.f42767c = n2Var2;
        this.f42768d = j11;
        this.f42769e = z5;
        this.f42770f = q2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f42770f.L(this.f42766b, this.f42767c, this.f42768d, this.f42769e, null);
    }
}
