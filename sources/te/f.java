package te;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f40288a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final we.k f40289b;

    public f(e eVar, we.k kVar) {
        this.f40288a = eVar;
        this.f40289b = kVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f40288a.equals(fVar.f40288a) && this.f40289b.equals(fVar.f40289b);
    }

    public final int hashCode() {
        int iHashCode = (this.f40288a.hashCode() + 1891) * 31;
        we.k kVar = this.f40289b;
        return kVar.f44218e.hashCode() + ((kVar.f44214a.f44207b.hashCode() + iHashCode) * 31);
    }

    public final String toString() {
        return "DocumentViewChange(" + this.f40289b + "," + this.f40288a + ")";
    }
}
