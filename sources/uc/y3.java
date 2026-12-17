package uc;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class y3 extends f1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final z3 f41358d;

    public y3(z3 z3Var) {
        this.f41358d = z3Var;
    }

    @Override // uc.x0
    public final boolean f() {
        return true;
    }

    @Override // java.util.List
    public final Object get(int i11) {
        return this.f41358d.f41364f[i11].getValue();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f41358d.f41364f.length;
    }
}
