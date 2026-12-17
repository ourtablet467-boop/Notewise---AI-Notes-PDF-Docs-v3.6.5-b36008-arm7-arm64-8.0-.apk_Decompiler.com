package sn;

import com.huawei.hms.feature.dynamic.e.b;
import java.util.Objects;
import s.f;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends k2.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f39356b;

    public a(String str) {
        this.f39356b = str;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof a) && Objects.equals(this.f39356b, ((a) obj).f39356b);
    }

    public final int hashCode() {
        return Objects.hashCode(this.f39356b);
    }

    public final String toString() {
        Object[] objArr = {this.f39356b};
        String[] strArrSplit = b.f10563a.length() == 0 ? new String[0] : b.f10563a.split(";");
        StringBuilder sb2 = new StringBuilder();
        f.v(a.class, sb2, "[");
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
