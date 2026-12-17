package j3;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a0 f24552c = new a0(0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f24553a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f24554b;

    public a0(long j11, long j12) {
        this.f24553a = j11;
        this.f24554b = j12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && a0.class == obj.getClass()) {
            a0 a0Var = (a0) obj;
            if (this.f24553a == a0Var.f24553a && this.f24554b == a0Var.f24554b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((int) this.f24553a) * 31) + ((int) this.f24554b);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("[timeUs=");
        sb2.append(this.f24553a);
        sb2.append(", position=");
        return a2.b.j(sb2, this.f24554b, "]");
    }
}
