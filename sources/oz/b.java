package oz;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class b extends k2.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f33653b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f33654c;

    public b(int i11, boolean z5) {
        this.f33653b = z5;
        this.f33654c = i11;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f33653b == bVar.f33653b && this.f33654c == bVar.f33654c;
    }

    public final int hashCode() {
        return (Boolean.hashCode(this.f33653b) * 31) + this.f33654c;
    }

    public final String toString() {
        Object[] objArr = {Boolean.valueOf(this.f33653b), Integer.valueOf(this.f33654c)};
        String[] strArrSplit = "b;c".length() == 0 ? new String[0] : "b;c".split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(b.class, sb2, "[");
        for (int i11 = 0; i11 < strArrSplit.length; i11++) {
            sb2.append(strArrSplit[i11]);
            sb2.append("=");
            sb2.append(objArr[i11]);
            if (i11 != strArrSplit.length - 1) {
                sb2.append(", ");
            }
        }
        sb2.append("]");
        return sb2.toString();
    }
}
