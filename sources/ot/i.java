package ot;

import android.graphics.PointF;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class i extends k2.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g f33562b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final h f33563c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final PointF f33564d;

    public i(g gVar, h hVar, PointF pointF) {
        this.f33562b = gVar;
        this.f33563c = hVar;
        this.f33564d = pointF;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof i) {
            i iVar = (i) obj;
            if (Objects.equals(this.f33562b, iVar.f33562b) && Objects.equals(this.f33563c, iVar.f33563c) && Objects.equals(this.f33564d, iVar.f33564d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f33564d) + ((Objects.hashCode(this.f33563c) + (Objects.hashCode(this.f33562b) * 31)) * 31);
    }

    public final String toString() {
        Object[] objArr = {this.f33562b, this.f33563c, this.f33564d};
        String[] strArrSplit = "b;c;d".length() == 0 ? new String[0] : "b;c;d".split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(i.class, sb2, "[");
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
