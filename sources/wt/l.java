package wt;

import android.graphics.Path;
import bt.QGKR.VoPyuxrK;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class l extends k2.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Path f44598b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f44599c;

    public l(Path path, float f10) {
        this.f44598b = path;
        this.f44599c = f10;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof l) {
            l lVar = (l) obj;
            if (this.f44599c == lVar.f44599c && Objects.equals(this.f44598b, lVar.f44598b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f44598b) + (Float.hashCode(this.f44599c) * 31);
    }

    public final String toString() {
        Object[] objArr = {this.f44598b, Float.valueOf(this.f44599c)};
        String[] strArrSplit = "b;c".length() == 0 ? new String[0] : "b;c".split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(l.class, sb2, "[");
        for (int i11 = 0; i11 < strArrSplit.length; i11++) {
            sb2.append(strArrSplit[i11]);
            sb2.append("=");
            sb2.append(objArr[i11]);
            if (i11 != strArrSplit.length - 1) {
                sb2.append(VoPyuxrK.xjur);
            }
        }
        sb2.append("]");
        return sb2.toString();
    }
}
