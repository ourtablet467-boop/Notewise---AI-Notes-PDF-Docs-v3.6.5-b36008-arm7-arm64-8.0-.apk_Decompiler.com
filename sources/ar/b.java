package ar;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends k2.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f1391b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f1392c;

    public b(a aVar, long j11) {
        this.f1391b = aVar;
        this.f1392c = j11;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof b) {
            b bVar = (b) obj;
            if (this.f1392c == bVar.f1392c && Objects.equals(this.f1391b, bVar.f1391b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f1391b) + (Long.hashCode(this.f1392c) * 31);
    }

    public final String toString() {
        Object[] objArr = {this.f1391b, Long.valueOf(this.f1392c)};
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
