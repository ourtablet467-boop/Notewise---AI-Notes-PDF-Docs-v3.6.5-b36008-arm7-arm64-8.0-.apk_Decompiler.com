package pa;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class jg {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f34793a;

    public jg(String str) {
        this.f34793a = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof jg) && this.f34793a.equals(((jg) obj).f34793a);
    }

    public final int hashCode() {
        return ((((this.f34793a.hashCode() ^ 1000003) * 1000003) ^ 1231) * 1000003) ^ 1;
    }

    public final String toString() {
        return a2.b.k(new StringBuilder("MLKitLoggingOptions{libraryName="), this.f34793a, ", enableFirelog=true, firelogEventType=1}");
    }
}
