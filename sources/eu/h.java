package eu;

import android.graphics.PointF;
import android.graphics.RectF;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class h extends k2.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final PointF f18311b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f18312c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final RectF f18313d;

    public h(PointF pointF, boolean z5, RectF rectF) {
        this.f18311b = pointF;
        this.f18312c = z5;
        this.f18313d = rectF;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof h) {
            h hVar = (h) obj;
            if (this.f18312c == hVar.f18312c && this.f18311b.equals(hVar.f18311b) && Objects.equals(this.f18313d, hVar.f18313d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f18313d) + ((this.f18311b.hashCode() + (Boolean.hashCode(this.f18312c) * 31)) * 31);
    }

    public final String toString() {
        Object[] objArr = {this.f18311b, Boolean.valueOf(this.f18312c), this.f18313d};
        String[] strArrSplit = "b;c;d".length() == 0 ? new String[0] : "b;c;d".split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(h.class, sb2, "[");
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
