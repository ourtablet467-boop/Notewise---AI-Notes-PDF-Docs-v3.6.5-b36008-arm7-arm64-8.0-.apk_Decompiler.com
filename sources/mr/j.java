package mr;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class j extends k2.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final us.e f29372b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f29373c;

    public j(us.e eVar, boolean z5) {
        this.f29372b = eVar;
        this.f29373c = z5;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof j) {
            j jVar = (j) obj;
            if (this.f29373c == jVar.f29373c && Objects.equals(this.f29372b, jVar.f29372b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f29372b) + (Boolean.hashCode(this.f29373c) * 31);
    }

    public final String toString() {
        Object[] objArr = {this.f29372b, Boolean.valueOf(this.f29373c)};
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
