package s7;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f39031a;

    public k(String str) {
        this.f39031a = str;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof k) {
            return this.f39031a.equals(((k) obj).f39031a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f39031a.hashCode();
    }

    public final String toString() {
        return a2.b.k(new StringBuilder("StringHeaderFactory{value='"), this.f39031a, "'}");
    }
}
