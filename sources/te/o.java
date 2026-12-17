package te;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n f40314a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final we.h f40315b;

    public o(n nVar, we.h hVar) {
        this.f40314a = nVar;
        this.f40315b = hVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return this.f40314a.equals(oVar.f40314a) && this.f40315b.equals(oVar.f40315b);
    }

    public final int hashCode() {
        return this.f40315b.f44207b.hashCode() + ((this.f40314a.hashCode() + 2077) * 31);
    }
}
