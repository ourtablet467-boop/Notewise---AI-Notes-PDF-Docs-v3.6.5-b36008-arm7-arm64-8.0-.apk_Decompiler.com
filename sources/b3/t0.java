package b3;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2295a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f2296b;

    public t0(int i11, boolean z5) {
        this.f2295a = i11;
        this.f2296b = z5;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && t0.class == obj.getClass()) {
                t0 t0Var = (t0) obj;
                if (this.f2295a == t0Var.f2295a && this.f2296b == t0Var.f2296b) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return (this.f2295a * 31) + (this.f2296b ? 1 : 0);
    }
}
