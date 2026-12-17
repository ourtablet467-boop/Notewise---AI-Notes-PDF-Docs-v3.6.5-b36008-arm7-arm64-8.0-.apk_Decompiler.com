package j5;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class n implements g0, h5.t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24776a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f24777b;

    public /* synthetic */ n(Object obj, int i11) {
        this.f24776a = i11;
        this.f24777b = obj;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // h5.t
    public final Object a(String str, d50.a aVar, v40.c cVar) {
        switch (this.f24776a) {
            case 0:
                return ((s) this.f24777b).a(str, aVar, cVar);
            default:
                return ((f0) this.f24777b).a(str, aVar, cVar);
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // j5.g0
    public final p5.a d() {
        switch (this.f24776a) {
            case 0:
                return ((s) this.f24777b).f24795b;
            default:
                return ((f0) this.f24777b).f24746b;
        }
    }
}
