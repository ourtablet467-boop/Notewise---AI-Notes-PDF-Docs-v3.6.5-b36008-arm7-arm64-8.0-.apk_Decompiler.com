package ma;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class d0 extends b0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a1 f28728b = new a1(false);

    public final boolean equals(Object obj) {
        if (obj != this) {
            return (obj instanceof d0) && ((d0) obj).f28728b.equals(this.f28728b);
        }
        return true;
    }

    public final int hashCode() {
        return this.f28728b.hashCode();
    }
}
