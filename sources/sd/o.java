package sd;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class o implements jf.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final s2.d f39280c = new s2.d(28);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ag.d f39281d = new ag.d(6);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public jf.a f39282a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile jf.b f39283b;

    public o(s2.d dVar, jf.b bVar) {
        this.f39282a = dVar;
        this.f39283b = bVar;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void a(jf.a aVar) {
        jf.b bVar;
        jf.b bVar2;
        jf.b bVar3 = this.f39283b;
        ag.d dVar = f39281d;
        if (bVar3 != dVar) {
            aVar.d(bVar3);
            return;
        }
        synchronized (this) {
            try {
                bVar = this.f39283b;
                if (bVar != dVar) {
                    bVar2 = bVar;
                } else {
                    this.f39282a = new n(0, this.f39282a, aVar);
                    bVar2 = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (bVar2 != null) {
            aVar.d(bVar);
        }
    }

    @Override // jf.b
    public final Object get() {
        return this.f39283b.get();
    }
}
