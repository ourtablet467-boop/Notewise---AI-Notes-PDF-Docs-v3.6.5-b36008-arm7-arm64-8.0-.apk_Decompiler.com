package oz;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class l extends k2.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final l f33687d = new l(k.f33685d, 0.0d);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k f33688b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final double f33689c;

    public l(k kVar, double d11) {
        this.f33688b = kVar;
        this.f33689c = d11;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return this.f33689c == lVar.f33689c && Objects.equals(this.f33688b, lVar.f33688b);
    }

    public final int hashCode() {
        return Objects.hashCode(this.f33688b) + (Double.hashCode(this.f33689c) * 31);
    }

    public final String toString() {
        Object[] objArr = {this.f33688b, Double.valueOf(this.f33689c)};
        String[] strArrSplit = "b;c".length() == 0 ? new String[0] : "b;c".split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(l.class, sb2, "[");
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
