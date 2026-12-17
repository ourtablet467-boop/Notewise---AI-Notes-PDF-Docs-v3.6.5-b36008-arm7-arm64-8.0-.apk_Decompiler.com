package ut;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class i extends k2.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final i f41605e = new i(false, false, null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f41606b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f41607c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final nw.c f41608d;

    public i(boolean z5, boolean z11, nw.c cVar) {
        this.f41606b = z5;
        this.f41607c = z11;
        this.f41608d = cVar;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof i) {
            i iVar = (i) obj;
            if (this.f41606b == iVar.f41606b && this.f41607c == iVar.f41607c && Objects.equals(this.f41608d, iVar.f41608d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f41608d) + k2.a.U(Boolean.hashCode(this.f41606b) * 31, 31, this.f41607c);
    }

    public final String toString() {
        Object[] objArr = {Boolean.valueOf(this.f41606b), Boolean.valueOf(this.f41607c), this.f41608d};
        String[] strArrSplit = "b;c;d".length() == 0 ? new String[0] : "b;c;d".split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(i.class, sb2, "[");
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
