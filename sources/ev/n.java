package ev;

import android.graphics.Path;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class n extends k2.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final n f18563e = new n(null, null, 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Path f18564b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Path f18565c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f18566d;

    public n(Path path, Path path2, int i11) {
        this.f18564b = path;
        this.f18565c = path2;
        this.f18566d = i11;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof n) {
            n nVar = (n) obj;
            if (this.f18566d == nVar.f18566d && Objects.equals(this.f18564b, nVar.f18564b) && Objects.equals(this.f18565c, nVar.f18565c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f18565c) + ((Objects.hashCode(this.f18564b) + (this.f18566d * 31)) * 31);
    }

    public final String toString() {
        Object[] objArr = {this.f18564b, this.f18565c, Integer.valueOf(this.f18566d)};
        String[] strArrSplit = "b;c;d".length() == 0 ? new String[0] : "b;c;d".split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(n.class, sb2, "[");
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
