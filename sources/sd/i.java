package sd;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f39264a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f39265b;

    public i(q qVar, boolean z5) {
        this.f39264a = qVar;
        this.f39265b = z5;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof i) {
            i iVar = (i) obj;
            if (iVar.f39264a.equals(this.f39264a) && iVar.f39265b == this.f39265b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f39264a.hashCode() ^ 1000003) * 1000003) ^ Boolean.valueOf(this.f39265b).hashCode();
    }
}
