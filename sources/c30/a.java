package c30;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public abstract class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g30.b f3970b;

    public a(g30.b bVar) {
        this.f3970b = bVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof a) {
            return this.f3970b.equals(((a) obj).f3970b);
        }
        return false;
    }

    public final int hashCode() {
        return this.f3970b.hashCode();
    }

    public final String toString() {
        return getClass().getSimpleName() + "{descriptor=" + this.f3970b + '}';
    }
}
