package ie;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class e extends i {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f23348e;

    public e(Object obj, Object obj2, g gVar, g gVar2) {
        super(obj, obj2, gVar, gVar2);
        this.f23348e = -1;
    }

    @Override // ie.g
    public final boolean d() {
        return false;
    }

    @Override // ie.i
    public final i k(Object obj, Object obj2, g gVar, g gVar2) {
        if (obj == null) {
            obj = this.f23350a;
        }
        if (obj2 == null) {
            obj2 = this.f23351b;
        }
        if (gVar == null) {
            gVar = this.f23352c;
        }
        if (gVar2 == null) {
            gVar2 = this.f23353d;
        }
        return new e(obj, obj2, gVar, gVar2);
    }

    @Override // ie.i
    public final int m() {
        return 2;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // ie.i
    public final void q(i iVar) {
        if (this.f23348e != -1) {
            throw new IllegalStateException("Can't set left after using size");
        }
        this.f23352c = iVar;
    }

    @Override // ie.g
    public final int size() {
        if (this.f23348e == -1) {
            this.f23348e = this.f23353d.size() + this.f23352c.size() + 1;
        }
        return this.f23348e;
    }
}
