package q50;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public class d extends r50.d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final v40.i f36520e;

    /* JADX WARN: Multi-variable type inference failed */
    public d(d50.b bVar, t40.i iVar, int i11, p50.a aVar) {
        super(iVar, i11, aVar);
        this.f36520e = (v40.i) bVar;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [d50.b, v40.i] */
    @Override // r50.d
    public Object c(p50.q qVar, t40.c cVar) {
        Object objInvoke = this.f36520e.invoke(qVar, cVar);
        return objInvoke == u40.a.f40975b ? objInvoke : o40.w.f31517a;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [d50.b, v40.i] */
    @Override // r50.d
    public r50.d d(t40.i iVar, int i11, p50.a aVar) {
        return new d(this.f36520e, iVar, i11, aVar);
    }

    @Override // r50.d
    public final String toString() {
        return "block[" + this.f36520e + "] -> " + super.toString();
    }
}
