package s8;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class n extends y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f39134a;

    public n(l lVar) {
        this.f39134a = lVar;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof y) {
                y yVar = (y) obj;
                Object obj2 = x.f39158b;
                if (obj2.equals(obj2)) {
                    if (this.f39134a.equals(((n) yVar).f39134a)) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return ((x.f39158b.hashCode() ^ 1000003) * 1000003) ^ this.f39134a.hashCode();
    }

    public final String toString() {
        return "ClientInfo{clientType=" + x.f39158b + ", androidClientInfo=" + this.f39134a + "}";
    }
}
