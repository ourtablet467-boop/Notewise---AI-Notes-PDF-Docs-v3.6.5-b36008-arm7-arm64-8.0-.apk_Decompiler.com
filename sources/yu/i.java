package yu;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class i extends k2.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f47137b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f47138c;

    public i(String str, String str2) {
        this.f47137b = str;
        this.f47138c = str2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof i) {
            i iVar = (i) obj;
            if (Objects.equals(this.f47137b, iVar.f47137b) && Objects.equals(this.f47138c, iVar.f47138c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f47138c) + (Objects.hashCode(this.f47137b) * 31);
    }

    public final String toString() {
        Object[] objArr = {this.f47137b, this.f47138c};
        String[] strArrSplit = "b;c".length() == 0 ? new String[0] : "b;c".split(";");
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
