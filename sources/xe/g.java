package xe;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final we.j f45224a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p f45225b;

    public g(we.j jVar, p pVar) {
        this.f45224a = jVar;
        this.f45225b = pVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || g.class != obj.getClass()) {
            return false;
        }
        g gVar = (g) obj;
        if (this.f45224a.equals(gVar.f45224a)) {
            return this.f45225b.equals(gVar.f45225b);
        }
        return false;
    }

    public final int hashCode() {
        return this.f45225b.hashCode() + (this.f45224a.hashCode() * 31);
    }
}
