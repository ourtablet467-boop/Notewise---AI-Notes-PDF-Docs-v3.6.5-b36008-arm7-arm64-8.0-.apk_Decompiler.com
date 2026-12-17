package t2;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final g f39571d = new d4.e().a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f39572a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f39573b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f39574c;

    public g(d4.e eVar) {
        this.f39572a = eVar.f16414a;
        this.f39573b = eVar.f16415b;
        this.f39574c = eVar.f16416c;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && g.class == obj.getClass()) {
                g gVar = (g) obj;
                if (this.f39572a == gVar.f39572a && this.f39573b == gVar.f39573b && this.f39574c == gVar.f39574c) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return ((this.f39572a ? 1 : 0) << 2) + ((this.f39573b ? 1 : 0) << 1) + (this.f39574c ? 1 : 0);
    }
}
