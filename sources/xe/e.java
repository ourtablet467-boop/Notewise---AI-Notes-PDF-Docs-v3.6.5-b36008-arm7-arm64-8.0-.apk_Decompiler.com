package xe;

import la.y;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class e extends h {
    @Override // xe.h
    public final f a(we.k kVar, f fVar, dd.m mVar) {
        j(kVar);
        if (!this.f45227b.a(kVar)) {
            return fVar;
        }
        kVar.b(kVar.f44216c);
        kVar.f44219f = 1;
        kVar.f44216c = we.n.f44225c;
        return null;
    }

    @Override // xe.h
    public final void b(we.k kVar, j jVar) {
        j(kVar);
        y.b(jVar.f45234b.isEmpty(), "Transform results received by DeleteMutation.", new Object[0]);
        kVar.b(jVar.f45233a);
        kVar.f44219f = 2;
    }

    @Override // xe.h
    public final f d() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || e.class != obj.getClass()) {
            return false;
        }
        return e((e) obj);
    }

    public final int hashCode() {
        return f();
    }

    public final String toString() {
        return "DeleteMutation{" + g() + "}";
    }
}
