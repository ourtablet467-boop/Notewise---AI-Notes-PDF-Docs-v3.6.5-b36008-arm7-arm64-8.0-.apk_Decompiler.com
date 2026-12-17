package tc;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class w extends n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f40220b;

    public w(Object obj) {
        this.f40220b = obj;
    }

    @Override // tc.n
    public final Object a() {
        return this.f40220b;
    }

    @Override // tc.n
    public final boolean b() {
        return true;
    }

    @Override // tc.n
    public final Object c() {
        return this.f40220b;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof w) {
            return this.f40220b.equals(((w) obj).f40220b);
        }
        return false;
    }

    public final int hashCode() {
        return this.f40220b.hashCode() + 1502476572;
    }

    public final String toString() {
        return "Optional.of(" + this.f40220b + ")";
    }
}
