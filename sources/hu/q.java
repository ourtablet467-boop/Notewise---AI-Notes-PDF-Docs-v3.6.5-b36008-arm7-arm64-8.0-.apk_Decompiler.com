package hu;

import com.huawei.hms.support.sms.common.IRf.AWAT;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class q extends k2.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f22600b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f22601c;

    public q(String str, String str2) {
        this.f22600b = str;
        this.f22601c = str2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof q) {
            q qVar = (q) obj;
            if (Objects.equals(this.f22600b, qVar.f22600b) && Objects.equals(this.f22601c, qVar.f22601c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f22601c) + (Objects.hashCode(this.f22600b) * 31);
    }

    public final String toString() {
        Object[] objArr = {this.f22600b, this.f22601c};
        String str = AWAT.JZaBZiOYnl;
        String[] strArrSplit = str.length() == 0 ? new String[0] : str.split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(q.class, sb2, "[");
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
