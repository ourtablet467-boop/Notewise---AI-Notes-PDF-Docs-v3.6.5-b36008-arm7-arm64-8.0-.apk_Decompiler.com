package lt;

import android.graphics.PointF;
import java.util.Objects;
import s.f;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends k2.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f28109d = new a(null, false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final PointF f28110b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f28111c;

    public a(PointF pointF, boolean z5) {
        this.f28110b = pointF;
        this.f28111c = z5;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (this.f28111c == aVar.f28111c && Objects.equals(this.f28110b, aVar.f28110b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f28110b) + (Boolean.hashCode(this.f28111c) * 31);
    }

    public final String toString() {
        Object[] objArr = {this.f28110b, Boolean.valueOf(this.f28111c)};
        String[] strArrSplit = "b;c".length() == 0 ? new String[0] : "b;c".split(";");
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
