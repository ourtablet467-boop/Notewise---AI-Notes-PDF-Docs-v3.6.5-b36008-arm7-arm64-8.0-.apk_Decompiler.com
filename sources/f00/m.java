package f00;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f18839a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k1 f18840b;

    public m(l lVar, k1 k1Var) {
        this.f18839a = lVar;
        tc.b.k(k1Var, "status is null");
        this.f18840b = k1Var;
    }

    public static m a(l lVar) {
        tc.b.f(lVar != l.f18830d, "state is TRANSIENT_ERROR. Use forError() instead");
        return new m(lVar, k1.f18814e);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return this.f18839a.equals(mVar.f18839a) && this.f18840b.equals(mVar.f18840b);
    }

    public final int hashCode() {
        return this.f18839a.hashCode() ^ this.f18840b.hashCode();
    }

    public final String toString() {
        k1 k1Var = this.f18840b;
        boolean zE = k1Var.e();
        l lVar = this.f18839a;
        if (zE) {
            return lVar.toString();
        }
        return lVar + "(" + k1Var + ")";
    }
}
