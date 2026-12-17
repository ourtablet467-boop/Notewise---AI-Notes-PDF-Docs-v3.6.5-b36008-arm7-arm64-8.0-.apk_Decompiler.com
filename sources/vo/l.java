package vo;

import java.util.Objects;
import java.util.Optional;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class l extends k2.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Optional f43512b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f43513c;

    public l(Optional optional, boolean z5) {
        this.f43512b = optional;
        this.f43513c = z5;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof l) {
            l lVar = (l) obj;
            if (this.f43513c == lVar.f43513c && Objects.equals(this.f43512b, lVar.f43512b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f43512b) + (Boolean.hashCode(this.f43513c) * 31);
    }

    public final String toString() {
        Object[] objArr = {this.f43512b, Boolean.valueOf(this.f43513c)};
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
