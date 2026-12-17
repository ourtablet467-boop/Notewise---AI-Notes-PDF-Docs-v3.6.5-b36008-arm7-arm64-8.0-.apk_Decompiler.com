package pw;

import android.graphics.PointF;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class n extends k2.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f35909b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final PointF f35910c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f35911d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f35912e;

    public n(float f10, float f11, PointF pointF, String str) {
        this.f35909b = str;
        this.f35910c = pointF;
        this.f35911d = f10;
        this.f35912e = f11;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof n) {
            n nVar = (n) obj;
            if (this.f35911d == nVar.f35911d && this.f35912e == nVar.f35912e && Objects.equals(this.f35909b, nVar.f35909b) && Objects.equals(this.f35910c, nVar.f35910c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f35910c) + a2.b.b(a2.b.a(Float.hashCode(this.f35911d) * 31, this.f35912e, 31), 31, this.f35909b);
    }

    public final String toString() {
        Object[] objArr = {this.f35909b, this.f35910c, Float.valueOf(this.f35911d), Float.valueOf(this.f35912e)};
        String[] strArrSplit = "b;c;d;e".length() == 0 ? new String[0] : "b;c;d;e".split(";");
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
