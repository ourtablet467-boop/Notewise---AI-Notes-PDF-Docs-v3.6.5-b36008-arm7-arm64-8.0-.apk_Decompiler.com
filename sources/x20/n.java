package x20;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l30.a f44899a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final u20.a f44900b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f44901c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f44902d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final j10.h f44903e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final h10.i f44904f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final b10.i f44905g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Object f44906h = new Object();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final w20.b f44907i;

    public n(l30.a aVar, u20.a aVar2, long j11, long j12, j10.h hVar, h10.i iVar, b10.i iVar2, w20.b bVar) {
        this.f44899a = aVar;
        this.f44900b = aVar2;
        this.f44901c = j11;
        this.f44902d = j12;
        this.f44903e = hVar;
        this.f44904f = iVar;
        this.f44905g = iVar2;
        this.f44907i = bVar;
    }

    public final b10.a a() {
        synchronized (this.f44906h) {
            try {
                w20.b bVar = this.f44907i;
                if (bVar != null && !bVar.isEmpty()) {
                    w20.b bVar2 = this.f44907i;
                    bVar2.getClass();
                    b10.c cVar = new b10.c(0);
                    cVar.f(bVar2);
                    return cVar.b();
                }
                return b10.a.f2064e;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public y20.a b() {
        c cVar;
        synchronized (this.f44906h) {
            l30.a aVar = this.f44899a;
            u20.a aVar2 = this.f44900b;
            long j11 = this.f44901c;
            long j12 = this.f44902d;
            j10.h hVar = this.f44903e;
            h10.i iVar = this.f44904f;
            b10.i iVar2 = this.f44905g;
            b10.a aVarA = a();
            w20.b bVar = this.f44907i;
            cVar = new c(aVar, aVar2, j11, j12, hVar, iVar, aVarA, bVar == null ? 0 : bVar.f43783d, iVar2);
        }
        return cVar;
    }
}
