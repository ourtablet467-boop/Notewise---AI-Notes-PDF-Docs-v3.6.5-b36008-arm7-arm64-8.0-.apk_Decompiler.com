package mr;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class g extends k2.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f29365b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f29366c;

    public g(String str, float f10) {
        this.f29365b = str;
        this.f29366c = f10;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof g) {
            g gVar = (g) obj;
            if (this.f29366c == gVar.f29366c && Objects.equals(this.f29365b, gVar.f29365b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f29365b) + a2.b.a(Boolean.hashCode(true) * 31, this.f29366c, 31);
    }

    public final String toString() {
        Object[] objArr = {this.f29365b, Float.valueOf(this.f29366c)};
        String[] strArrSplit = "b;c".length() == 0 ? new String[0] : "b;c".split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(g.class, sb2, "[");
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
