package s;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class g implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f38450b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ n f38451c;

    public /* synthetic */ g(n nVar, int i11) {
        this.f38450b = i11;
        this.f38451c = nVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f38450b) {
            case 0:
                v vVar = this.f38451c.f38457z0;
                if (vVar.f38464b == null) {
                    vVar.f38464b = new s();
                }
                vVar.f38464b.a();
                break;
            case 1:
                v vVar2 = this.f38451c.f38457z0;
                if (vVar2.f38464b == null) {
                    vVar2.f38464b = new s();
                }
                vVar2.f38464b.getClass();
                break;
            case 2:
                this.f38451c.f38457z0.f38481t = false;
                break;
            default:
                v vVar3 = this.f38451c.f38457z0;
                if (vVar3.f38464b == null) {
                    vVar3.f38464b = new s();
                }
                vVar3.f38464b.b();
                break;
        }
    }

    public g(n nVar, q qVar) {
        this.f38450b = 3;
        this.f38451c = nVar;
    }

    public g(n nVar, int i11, CharSequence charSequence) {
        this.f38450b = 0;
        this.f38451c = nVar;
    }
}
