package eg;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f18080a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f18081b;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public a(String str, String str2) {
        this.f18080a = str;
        if (str2 == null) {
            throw new NullPointerException("Null version");
        }
        this.f18081b = str2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (this.f18080a.equals(aVar.f18080a) && this.f18081b.equals(aVar.f18081b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f18080a.hashCode() ^ 1000003) * 1000003) ^ this.f18081b.hashCode();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("LibraryVersion{libraryName=");
        sb2.append(this.f18080a);
        sb2.append(", version=");
        return a2.b.k(sb2, this.f18081b, "}");
    }
}
