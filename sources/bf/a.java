package bf;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f3033b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e f3034c;

    public /* synthetic */ a(e eVar, int i11) {
        this.f3033b = i11;
        this.f3034c = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f3033b) {
            case 0:
                e eVar = this.f3034c;
                b0 b0Var = eVar.f3078h;
                la.y.b(b0Var == b0.f3053g, "State should still be backoff but was %s", b0Var);
                eVar.f3078h = b0.f3048b;
                eVar.g();
                la.y.b(eVar.d(), "Stream should have started", new Object[0]);
                break;
            default:
                e eVar2 = this.f3034c;
                if (eVar2.c()) {
                    eVar2.f3078h = b0.f3051e;
                }
                break;
        }
    }
}
