package we;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class n implements Comparable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final n f44225c = new n(new dd.m(0, 0));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final dd.m f44226b;

    public n(dd.m mVar) {
        this.f44226b = mVar;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final int compareTo(n nVar) {
        return this.f44226b.compareTo(nVar.f44226b);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof n) && this.f44226b.compareTo(((n) obj).f44226b) == 0) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f44226b.hashCode();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SnapshotVersion(seconds=");
        dd.m mVar = this.f44226b;
        sb2.append(mVar.f16883b);
        sb2.append(", nanos=");
        return a2.b.g(mVar.f16884c, ")", sb2);
    }
}
