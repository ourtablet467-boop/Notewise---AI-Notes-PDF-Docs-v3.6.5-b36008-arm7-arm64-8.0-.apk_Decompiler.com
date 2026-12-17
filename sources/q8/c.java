package q8;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f36680a;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public c(String str) {
        if (str == null) {
            throw new NullPointerException("name is null");
        }
        this.f36680a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        return this.f36680a.equals(((c) obj).f36680a);
    }

    public final int hashCode() {
        return this.f36680a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return a2.b.k(new StringBuilder("Encoding{name=\""), this.f36680a, "\"}");
    }
}
