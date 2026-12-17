package we;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class f implements Comparable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final f f44201d = new f("", "");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f44202b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f44203c;

    public f(String str, String str2) {
        this.f44202b = str;
        this.f44203c = str2;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        f fVar = (f) obj;
        int iCompareTo = this.f44202b.compareTo(fVar.f44202b);
        return iCompareTo != 0 ? iCompareTo : this.f44203c.compareTo(fVar.f44203c);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && f.class == obj.getClass()) {
            f fVar = (f) obj;
            if (this.f44202b.equals(fVar.f44202b) && this.f44203c.equals(fVar.f44203c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f44203c.hashCode() + (this.f44202b.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("DatabaseId(");
        sb2.append(this.f44202b);
        sb2.append(", ");
        return a2.b.k(sb2, this.f44203c, ")");
    }
}
