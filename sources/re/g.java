package re;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f38098a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g0 f38099b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f38100c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f38101d;

    public g(g0 g0Var, f fVar, int i11, int i12) {
        this.f38098a = fVar;
        this.f38099b = g0Var;
        this.f38100c = i11;
        this.f38101d = i12;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof g) {
            g gVar = (g) obj;
            if (this.f38098a.equals(gVar.f38098a) && this.f38099b.equals(gVar.f38099b) && this.f38100c == gVar.f38100c && this.f38101d == gVar.f38101d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.f38099b.hashCode() + (this.f38098a.hashCode() * 31)) * 31) + this.f38100c) * 31) + this.f38101d;
    }
}
