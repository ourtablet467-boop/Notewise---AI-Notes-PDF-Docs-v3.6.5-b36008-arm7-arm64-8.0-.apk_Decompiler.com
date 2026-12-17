package yy;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class h extends k2.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f47228b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f47229c;

    public h(String str, String str2) {
        this.f47228b = str;
        this.f47229c = str2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof h) {
            h hVar = (h) obj;
            if (Objects.equals(this.f47228b, hVar.f47228b) && Objects.equals(this.f47229c, hVar.f47229c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f47229c) + (Objects.hashCode(this.f47228b) * 31);
    }

    public final String toString() {
        Object[] objArr = {this.f47228b, this.f47229c};
        String[] strArrSplit = "b;c".length() == 0 ? new String[0] : "b;c".split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(h.class, sb2, "[");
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
