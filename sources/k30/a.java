package k30;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c30.c f25766a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c30.d f25767b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g f25768c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f25769d;

    public a(c30.c cVar, c30.d dVar, g gVar, int i11) {
        this.f25766a = cVar;
        this.f25767b = dVar;
        this.f25768c = gVar;
        this.f25769d = i11;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (!this.f25766a.equals(aVar.f25766a) || !this.f25767b.equals(aVar.f25767b) || !this.f25768c.equals(aVar.f25768c) || this.f25769d != aVar.f25769d) {
            return false;
        }
        Object obj2 = f30.b.f18988b;
        return obj2.equals(obj2);
    }

    public final int hashCode() {
        return ((((((((this.f25766a.hashCode() ^ 1000003) * 1000003) ^ this.f25767b.hashCode()) * 1000003) ^ this.f25768c.hashCode()) * 1000003) ^ this.f25769d) * 1000003) ^ f30.b.f18988b.hashCode();
    }

    public final String toString() {
        return "RegisteredView{instrumentSelector=" + this.f25766a + ", view=" + this.f25767b + "}";
    }
}
