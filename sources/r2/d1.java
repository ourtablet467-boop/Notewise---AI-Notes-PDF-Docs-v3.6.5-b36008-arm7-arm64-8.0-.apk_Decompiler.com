package r2;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class d1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final d1 f37289c = new d1(0, false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f37290a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f37291b;

    public d1(int i11, boolean z5) {
        this.f37290a = i11;
        this.f37291b = z5;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && d1.class == obj.getClass()) {
                d1 d1Var = (d1) obj;
                if (this.f37290a == d1Var.f37290a && this.f37291b == d1Var.f37291b) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return (this.f37290a << 1) + (this.f37291b ? 1 : 0);
    }
}
