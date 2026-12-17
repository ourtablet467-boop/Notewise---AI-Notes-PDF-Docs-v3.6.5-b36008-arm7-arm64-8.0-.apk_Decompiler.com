package st;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends k2.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e f39414b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f f39415c;

    public c(e eVar, f fVar) {
        this.f39414b = eVar;
        this.f39415c = fVar;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof c) {
            c cVar = (c) obj;
            if (Objects.equals(this.f39414b, cVar.f39414b) && Objects.equals(this.f39415c, cVar.f39415c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f39415c) + (Objects.hashCode(this.f39414b) * 31);
    }

    public final String toString() {
        Object[] objArr = {this.f39414b, this.f39415c};
        String[] strArrSplit = "b;c".length() == 0 ? new String[0] : "b;c".split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(c.class, sb2, "[");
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
