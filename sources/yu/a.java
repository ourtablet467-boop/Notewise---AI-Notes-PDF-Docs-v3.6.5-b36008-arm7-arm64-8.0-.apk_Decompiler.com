package yu;

import java.util.Objects;
import uc.f1;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends k2.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f1 f47109b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f47110c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final i f47111d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final i f47112e;

    public a(f1 f1Var, boolean z5, i iVar, i iVar2) {
        this.f47109b = f1Var;
        this.f47110c = z5;
        this.f47111d = iVar;
        this.f47112e = iVar2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (this.f47110c == aVar.f47110c && Objects.equals(this.f47109b, aVar.f47109b) && Objects.equals(this.f47111d, aVar.f47111d) && Objects.equals(this.f47112e, aVar.f47112e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f47112e) + ((Objects.hashCode(this.f47111d) + ((Objects.hashCode(this.f47109b) + (Boolean.hashCode(this.f47110c) * 31)) * 31)) * 31);
    }

    public final String toString() {
        Object[] objArr = {this.f47109b, Boolean.valueOf(this.f47110c), this.f47111d, this.f47112e};
        String[] strArrSplit = "b;c;d;e".length() == 0 ? new String[0] : "b;c;d;e".split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(a.class, sb2, "[");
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
