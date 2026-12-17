package we;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class d implements Comparable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j f44198b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f44199c;

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public d(int i11, j jVar) {
        if (jVar == null) {
            throw new NullPointerException("Null fieldPath");
        }
        this.f44198b = jVar;
        if (i11 == 0) {
            throw new NullPointerException("Null kind");
        }
        this.f44199c = i11;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        d dVar = (d) obj;
        int iCompareTo = this.f44198b.compareTo(dVar.f44198b);
        return iCompareTo != 0 ? iCompareTo : z.d.a(this.f44199c, dVar.f44199c);
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof d) {
                d dVar = (d) obj;
                if (this.f44198b.equals(dVar.f44198b) && z.d.b(this.f44199c, dVar.f44199c)) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return ((this.f44198b.hashCode() ^ 1000003) * 1000003) ^ z.d.e(this.f44199c);
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder("Segment{fieldPath=");
        sb2.append(this.f44198b);
        sb2.append(", kind=");
        int i11 = this.f44199c;
        if (i11 == 1) {
            str = "ASCENDING";
        } else if (i11 != 2) {
            str = i11 != 3 ? "null" : "CONTAINS";
        } else {
            str = "DESCENDING";
        }
        sb2.append(str);
        sb2.append("}");
        return sb2.toString();
    }
}
