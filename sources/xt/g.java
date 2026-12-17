package xt;

import com.huawei.hms.support.api.push.emHT.IXayQIX;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class g extends k2.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f45587b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f45588c;

    public g(boolean z5, boolean z11) {
        this.f45587b = z5;
        this.f45588c = z11;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof g) {
            g gVar = (g) obj;
            if (this.f45587b == gVar.f45587b && this.f45588c == gVar.f45588c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f45588c) + (Boolean.hashCode(this.f45587b) * 31);
    }

    public final String toString() {
        Object[] objArr = {Boolean.valueOf(this.f45587b), Boolean.valueOf(this.f45588c)};
        String[] strArrSplit = "b;c".length() == 0 ? new String[0] : "b;c".split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(g.class, sb2, "[");
        for (int i11 = 0; i11 < strArrSplit.length; i11++) {
            sb2.append(strArrSplit[i11]);
            sb2.append(IXayQIX.MdYopt);
            sb2.append(objArr[i11]);
            if (i11 != strArrSplit.length - 1) {
                sb2.append(", ");
            }
        }
        sb2.append("]");
        return sb2.toString();
    }
}
