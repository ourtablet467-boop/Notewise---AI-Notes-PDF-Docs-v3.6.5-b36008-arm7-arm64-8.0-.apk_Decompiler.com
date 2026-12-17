package be;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class b1 extends e2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f2728a;

    public b1(String str) {
        this.f2728a = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof e2)) {
            return false;
        }
        return this.f2728a.equals(((b1) ((e2) obj)).f2728a);
    }

    public final int hashCode() {
        return this.f2728a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return a2.b.k(new StringBuilder("Log{content="), this.f2728a, "}");
    }
}
