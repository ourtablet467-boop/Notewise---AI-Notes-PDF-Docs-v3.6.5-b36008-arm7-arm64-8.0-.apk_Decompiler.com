package pw;

import android.graphics.PointF;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class o extends k2.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f35913b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f35914c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f35915d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final PointF f35916e;

    public o(float f10, float f11, PointF pointF, String str) {
        this.f35913b = str;
        this.f35914c = f10;
        this.f35915d = f11;
        this.f35916e = pointF;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof o) {
            o oVar = (o) obj;
            if (this.f35914c == oVar.f35914c && this.f35915d == oVar.f35915d && Objects.equals(this.f35913b, oVar.f35913b) && Objects.equals(this.f35916e, oVar.f35916e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f35916e) + a2.b.b(a2.b.a(Float.hashCode(this.f35914c) * 31, this.f35915d, 31), 31, this.f35913b);
    }

    public final String toString() {
        Object[] objArr = {this.f35913b, Float.valueOf(this.f35914c), Float.valueOf(this.f35915d), this.f35916e};
        String[] strArrSplit = "b;c;d;e".length() == 0 ? new String[0] : "b;c;d;e".split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(o.class, sb2, "[");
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
