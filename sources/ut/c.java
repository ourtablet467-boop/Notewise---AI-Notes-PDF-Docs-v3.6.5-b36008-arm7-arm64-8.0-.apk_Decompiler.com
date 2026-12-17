package ut;

import java.util.Objects;
import uc.f1;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends k2.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f41564b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f41565c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f1 f41566d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final f1 f41567e;

    public c(String str, String str2, f1 f1Var, f1 f1Var2) {
        this.f41564b = str;
        this.f41565c = str2;
        this.f41566d = f1Var;
        this.f41567e = f1Var2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof c) {
            c cVar = (c) obj;
            if (Objects.equals(this.f41564b, cVar.f41564b) && Objects.equals(this.f41565c, cVar.f41565c) && Objects.equals(this.f41566d, cVar.f41566d) && Objects.equals(this.f41567e, cVar.f41567e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f41567e) + ((Objects.hashCode(this.f41566d) + a2.b.b(Objects.hashCode(this.f41564b) * 31, 31, this.f41565c)) * 31);
    }

    public final String toString() {
        Object[] objArr = {this.f41564b, this.f41565c, this.f41566d, this.f41567e};
        String[] strArrSplit = "b;c;d;e".length() == 0 ? new String[0] : "b;c;d;e".split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(c.class, sb2, "[");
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
