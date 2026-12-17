package cp;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f15599a;

    public b(String str) {
        this.f15599a = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof b) {
            return this.f15599a.equals(((b) obj).f15599a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f15599a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return a2.b.k(new StringBuilder("LibraryItemThumbnailGlideRequestInfo{id="), this.f15599a, "}");
    }
}
