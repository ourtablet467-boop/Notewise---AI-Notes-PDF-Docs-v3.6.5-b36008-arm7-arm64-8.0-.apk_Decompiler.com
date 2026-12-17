package o7;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class m implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f31722b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e8.h f31723c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f31724d;

    public /* synthetic */ m(p pVar, e8.h hVar, int i11) {
        this.f31722b = i11;
        this.f31724d = pVar;
        this.f31723c = hVar;
    }

    /* JADX WARN: Unreachable blocks removed: 6, instructions: 6 */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f31722b) {
            case 0:
                e8.h hVar = this.f31723c;
                hVar.f17977a.a();
                synchronized (hVar.f17978b) {
                    synchronized (this.f31724d) {
                        try {
                            if (this.f31724d.f31729b.f31727b.contains(new n(this.f31723c, i8.f.f23171b))) {
                                p pVar = this.f31724d;
                                e8.h hVar2 = this.f31723c;
                                pVar.getClass();
                                try {
                                    hVar2.g(pVar.f31744r, 5);
                                } catch (Throwable th2) {
                                    throw new c(th2);
                                }
                                break;
                            }
                            this.f31724d.c();
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    }
                }
                return;
            default:
                e8.h hVar3 = this.f31723c;
                hVar3.f17977a.a();
                synchronized (hVar3.f17978b) {
                    synchronized (this.f31724d) {
                        try {
                            if (this.f31724d.f31729b.f31727b.contains(new n(this.f31723c, i8.f.f23171b))) {
                                this.f31724d.f31746t.a();
                                p pVar2 = this.f31724d;
                                e8.h hVar4 = this.f31723c;
                                pVar2.getClass();
                                try {
                                    hVar4.i(pVar2.f31746t, pVar2.f31742p, pVar2.f31749w);
                                    this.f31724d.h(this.f31723c);
                                } catch (Throwable th4) {
                                    throw new c(th4);
                                }
                            }
                            this.f31724d.c();
                        } catch (Throwable th5) {
                            throw th5;
                        }
                    }
                }
                return;
        }
    }
}
