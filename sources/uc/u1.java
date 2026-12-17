package uc;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class u1 extends e5 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e5 f41327b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public e5 f41328c = q2.f41295e;

    public u1(y1 y1Var) {
        this.f41327b = y1Var.map.values().iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f41328c.hasNext() || this.f41327b.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!this.f41328c.hasNext()) {
            this.f41328c = ((x0) this.f41327b.next()).iterator();
        }
        return this.f41328c.next();
    }
}
