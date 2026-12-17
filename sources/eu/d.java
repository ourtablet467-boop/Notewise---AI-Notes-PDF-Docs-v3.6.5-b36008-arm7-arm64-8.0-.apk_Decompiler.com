package eu;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class d extends k2.a implements b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final d f18296b = new d();

    public final boolean equals(Object obj) {
        return obj instanceof d;
    }

    public final int hashCode() {
        return 0;
    }

    public final String toString() {
        Object[] objArr = new Object[0];
        String[] strArrSplit = "".length() == 0 ? new String[0] : "".split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(d.class, sb2, "[");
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
