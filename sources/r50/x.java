package r50;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class x implements t40.c, v40.d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final t40.c f37770b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final t40.i f37771c;

    public x(t40.c cVar, t40.i iVar) {
        this.f37770b = cVar;
        this.f37771c = iVar;
    }

    @Override // v40.d
    public final v40.d getCallerFrame() {
        t40.c cVar = this.f37770b;
        if (cVar instanceof v40.d) {
            return (v40.d) cVar;
        }
        return null;
    }

    @Override // t40.c
    public final t40.i getContext() {
        return this.f37771c;
    }

    @Override // t40.c
    public final void resumeWith(Object obj) {
        this.f37770b.resumeWith(obj);
    }
}
