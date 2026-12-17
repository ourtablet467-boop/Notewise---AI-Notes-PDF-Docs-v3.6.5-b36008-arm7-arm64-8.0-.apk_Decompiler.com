package pc;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class i extends e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f35301c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f35302d;

    public /* synthetic */ i(Object obj, int i11) {
        this.f35301c = i11;
        this.f35302d = obj;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 2 */
    @Override // pc.e
    public final void a() {
        switch (this.f35301c) {
            case 0:
                synchronized (((j) this.f35302d).f35309f) {
                    try {
                        if (((j) this.f35302d).k.get() > 0 && ((j) this.f35302d).k.decrementAndGet() > 0) {
                            ((j) this.f35302d).f35305b.b("Leaving the connection open for other ongoing calls.", new Object[0]);
                            return;
                        }
                        j jVar = (j) this.f35302d;
                        if (jVar.f35315m != null) {
                            jVar.f35305b.b("Unbind from service.", new Object[0]);
                            j jVar2 = (j) this.f35302d;
                            jVar2.f35304a.unbindService(jVar2.f35314l);
                            j jVar3 = (j) this.f35302d;
                            jVar3.f35310g = false;
                            jVar3.f35315m = null;
                            jVar3.f35314l = null;
                        }
                        ((j) this.f35302d).c();
                        return;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            default:
                j jVar4 = (j) ((ii.a) this.f35302d).f23369c;
                jVar4.f35305b.b("unlinkToDeath", new Object[0]);
                ((b) jVar4.f35315m).f35290a.unlinkToDeath(jVar4.f35313j, 0);
                jVar4.f35315m = null;
                jVar4.f35310g = false;
                return;
        }
    }
}
