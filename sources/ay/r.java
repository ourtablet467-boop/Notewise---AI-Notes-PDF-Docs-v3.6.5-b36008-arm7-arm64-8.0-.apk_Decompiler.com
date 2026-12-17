package ay;

import android.graphics.RectF;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class r extends k2.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final r f1870d = new r(null, false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final RectF f1871b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f1872c;

    public r(RectF rectF, boolean z5) {
        this.f1871b = rectF;
        this.f1872c = z5;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof r) {
            r rVar = (r) obj;
            if (this.f1872c == rVar.f1872c && Objects.equals(this.f1871b, rVar.f1871b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f1871b) + (Boolean.hashCode(this.f1872c) * 31);
    }

    public final String toString() {
        Object[] objArr = {this.f1871b, Boolean.valueOf(this.f1872c)};
        String[] strArrSplit = "b;c".length() == 0 ? new String[0] : "b;c".split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(r.class, sb2, "[");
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
