package we;

import com.tonyodev.fetch2.database.xo.vkdmqDzoxZk;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes2.dex */
public final class b implements Comparable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final b f44191e = new b(n.f44225c, h.b(), -1);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final up.n f44192f = new up.n(9);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n f44193b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final h f44194c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f44195d;

    public b(n nVar, h hVar, int i11) {
        if (nVar == null) {
            throw new NullPointerException("Null readTime");
        }
        this.f44193b = nVar;
        if (hVar == null) {
            throw new NullPointerException("Null documentKey");
        }
        this.f44194c = hVar;
        this.f44195d = i11;
    }

    public static b b(k kVar) {
        return new b(kVar.f44217d, kVar.f44214a, -1);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final int compareTo(b bVar) {
        int iCompareTo = this.f44193b.compareTo(bVar.f44193b);
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        int iCompareTo2 = this.f44194c.compareTo(bVar.f44194c);
        return iCompareTo2 != 0 ? iCompareTo2 : Integer.compare(this.f44195d, bVar.f44195d);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof b) {
            b bVar = (b) obj;
            if (this.f44193b.equals(bVar.f44193b) && this.f44194c.equals(bVar.f44194c) && this.f44195d == bVar.f44195d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.f44193b.f44226b.hashCode() ^ 1000003) * 1000003) ^ this.f44194c.f44207b.hashCode()) * 1000003) ^ this.f44195d;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(vkdmqDzoxZk.AUeQsMlKJg);
        sb2.append(this.f44193b);
        sb2.append(", documentKey=");
        sb2.append(this.f44194c);
        sb2.append(", largestBatchId=");
        return a2.b.g(this.f44195d, "}", sb2);
    }
}
