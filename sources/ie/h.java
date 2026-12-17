package ie;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class h extends i {
    @Override // ie.g
    public final boolean d() {
        return true;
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
        return new h(obj, obj2, gVar, gVar2);
    }

    @Override // ie.i
    public final int m() {
        return 1;
    }

    @Override // ie.g
    public final int size() {
        return this.f23353d.size() + this.f23352c.size() + 1;
    }
}
