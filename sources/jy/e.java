package jy;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class e extends k2.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f25358b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CharSequence f25359c;

    public e(int i11, String str) {
        this.f25358b = i11;
        this.f25359c = str;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof e) {
            e eVar = (e) obj;
            if (this.f25358b == eVar.f25358b && Objects.equals(this.f25359c, eVar.f25359c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f25359c) + (this.f25358b * 31);
    }

    public final String toString() {
        Object[] objArr = {Integer.valueOf(this.f25358b), this.f25359c};
        String[] strArrSplit = "b;c".length() == 0 ? new String[0] : "b;c".split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(e.class, sb2, "[");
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
