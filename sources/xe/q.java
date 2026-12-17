package xe;

import la.y;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class q extends h {
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // xe.h
    public final f a(we.k kVar, f fVar, dd.m mVar) {
        y.a("VerifyMutation should only be used in Transactions.", new Object[0]);
        throw null;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // xe.h
    public final void b(we.k kVar, j jVar) {
        y.a("VerifyMutation should only be used in Transactions.", new Object[0]);
        throw null;
    }

    @Override // xe.h
    public final f d() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || q.class != obj.getClass()) {
            return false;
        }
        return e((q) obj);
    }

    public final int hashCode() {
        return f();
    }

    public final String toString() {
        return "VerifyMutation{" + g() + "}";
    }
}
