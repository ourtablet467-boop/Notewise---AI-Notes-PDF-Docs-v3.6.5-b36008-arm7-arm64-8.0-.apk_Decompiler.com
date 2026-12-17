package ho;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends k2.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f22251b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final re.f f22252c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f22253d;

    public a(String str, re.f fVar, Object obj) {
        this.f22251b = str;
        this.f22252c = fVar;
        this.f22253d = obj;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (Objects.equals(this.f22251b, aVar.f22251b) && Objects.equals(this.f22252c, aVar.f22252c) && Objects.equals(this.f22253d, aVar.f22253d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f22253d) + ((Objects.hashCode(this.f22252c) + (Objects.hashCode(this.f22251b) * 31)) * 31);
    }

    public final String toString() {
        Object[] objArr = {this.f22251b, this.f22252c, this.f22253d};
        String[] strArrSplit = "b;c;d".length() == 0 ? new String[0] : "b;c;d".split(";");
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
