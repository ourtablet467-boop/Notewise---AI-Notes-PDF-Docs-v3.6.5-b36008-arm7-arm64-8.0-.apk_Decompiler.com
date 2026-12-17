package yx;

import android.util.Range;
import java.util.Objects;
import s.f;
import uc.f1;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends k2.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f1 f47177b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f47178c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Range f47179d;

    public a(f1 f1Var, String str, Range range) {
        this.f47177b = f1Var;
        this.f47178c = str;
        this.f47179d = range;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (Objects.equals(this.f47177b, aVar.f47177b) && Objects.equals(this.f47178c, aVar.f47178c) && Objects.equals(this.f47179d, aVar.f47179d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f47179d) + a2.b.b(Objects.hashCode(this.f47177b) * 31, 31, this.f47178c);
    }

    public final String toString() {
        Object[] objArr = {this.f47177b, this.f47178c, this.f47179d};
        String[] strArrSplit = "b;c;d".length() == 0 ? new String[0] : "b;c;d".split(";");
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
