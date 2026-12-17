package qn;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class j extends k2.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f36831b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final rn.f f36832c;

    public j(long j11, rn.f fVar) {
        this.f36831b = j11;
        this.f36832c = fVar;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof j) {
            j jVar = (j) obj;
            if (this.f36831b == jVar.f36831b && Objects.equals(this.f36832c, jVar.f36832c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f36832c) + (Long.hashCode(this.f36831b) * 31);
    }

    public final String m0() {
        return this.f36832c.n().getUserId();
    }

    public final String toString() {
        Object[] objArr = {Long.valueOf(this.f36831b), this.f36832c};
        String[] strArrSplit = "b;c".length() == 0 ? new String[0] : "b;c".split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(j.class, sb2, "[");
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
