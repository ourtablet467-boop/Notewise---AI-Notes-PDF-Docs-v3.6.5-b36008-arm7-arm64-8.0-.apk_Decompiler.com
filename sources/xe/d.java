package xe;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f45220a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h f45221b;

    public d(int i11, h hVar) {
        this.f45220a = i11;
        this.f45221b = hVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof d) {
            d dVar = (d) obj;
            if (this.f45220a == dVar.f45220a && this.f45221b.equals(dVar.f45221b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f45220a ^ 1000003) * 1000003) ^ this.f45221b.hashCode();
    }

    public final String toString() {
        return "Overlay{largestBatchId=" + this.f45220a + ", mutation=" + this.f45221b + "}";
    }
}
