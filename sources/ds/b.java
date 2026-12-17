package ds;

import java.util.Objects;
import s.f;
import uc.f1;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends k2.a implements c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f1 f17037b;

    public b(f1 f1Var) {
        this.f17037b = f1Var;
    }

    @Override // ds.c
    public final int E() {
        return 1;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof b) && Objects.equals(this.f17037b, ((b) obj).f17037b);
    }

    public final int hashCode() {
        return Objects.hashCode(this.f17037b);
    }

    public final String toString() {
        Object[] objArr = {this.f17037b};
        String[] strArrSplit = com.huawei.hms.feature.dynamic.e.b.f10563a.length() == 0 ? new String[0] : com.huawei.hms.feature.dynamic.e.b.f10563a.split(";");
        StringBuilder sb2 = new StringBuilder();
        f.v(b.class, sb2, "[");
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
