package ay;

import java.util.HashMap;
import java.util.Objects;
import java.util.TreeSet;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class v extends k2.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TreeSet f1882b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f1883c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap f1884d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashMap f1885e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HashMap f1886f;

    public v(TreeSet treeSet, boolean z5, HashMap map, HashMap map2, HashMap map3) {
        this.f1882b = treeSet;
        this.f1883c = z5;
        this.f1884d = map;
        this.f1885e = map2;
        this.f1886f = map3;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof v) {
            v vVar = (v) obj;
            if (this.f1883c == vVar.f1883c && Objects.equals(this.f1882b, vVar.f1882b) && Objects.equals(this.f1884d, vVar.f1884d) && Objects.equals(this.f1885e, vVar.f1885e) && Objects.equals(this.f1886f, vVar.f1886f)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f1886f) + ((Objects.hashCode(this.f1885e) + ((Objects.hashCode(this.f1884d) + ((Objects.hashCode(this.f1882b) + (Boolean.hashCode(this.f1883c) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        Object[] objArr = {this.f1882b, Boolean.valueOf(this.f1883c), this.f1884d, this.f1885e, this.f1886f};
        String[] strArrSplit = "b;c;d;e;f".length() == 0 ? new String[0] : "b;c;d;e;f".split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(v.class, sb2, "[");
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
