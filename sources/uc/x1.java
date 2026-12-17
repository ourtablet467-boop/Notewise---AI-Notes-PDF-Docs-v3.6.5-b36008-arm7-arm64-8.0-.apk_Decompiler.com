package uc;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class x1 extends x0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient y1 f41352c;

    public x1(y1 y1Var) {
        this.f41352c = y1Var;
    }

    @Override // uc.x0
    public final int b(Object[] objArr, int i11) {
        e5 it = this.f41352c.map.values().iterator();
        while (it.hasNext()) {
            i11 = ((x0) it.next()).b(objArr, i11);
        }
        return i11;
    }

    @Override // uc.x0, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f41352c.c(obj);
    }

    @Override // uc.x0
    public final boolean f() {
        return true;
    }

    @Override // uc.x0
    /* JADX INFO: renamed from: g */
    public final e5 iterator() {
        y1 y1Var = this.f41352c;
        y1Var.getClass();
        return new u1(y1Var);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        return this.f41352c.size;
    }
}
