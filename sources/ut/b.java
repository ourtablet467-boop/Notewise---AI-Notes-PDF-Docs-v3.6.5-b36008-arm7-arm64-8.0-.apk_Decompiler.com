package ut;

import android.graphics.PointF;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends k2.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f41559b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f41560c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final wt.b f41561d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final PointF f41562e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f41563f;

    public b(boolean z5, String str, wt.b bVar, PointF pointF, boolean z11) {
        this.f41559b = z5;
        this.f41560c = str;
        this.f41561d = bVar;
        this.f41562e = pointF;
        this.f41563f = z11;
    }

    public static b m0() {
        return new b(true, null, null, null, false);
    }

    public static b n0(String str, wt.b bVar, PointF pointF) {
        return new b(true, str, bVar, new PointF(pointF.x, pointF.y), false);
    }

    public static b o0() {
        return new b(true, null, null, null, true);
    }

    public static b p0() {
        return new b(false, null, null, null, false);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof b) {
            b bVar = (b) obj;
            if (this.f41559b == bVar.f41559b && this.f41563f == bVar.f41563f && Objects.equals(this.f41560c, bVar.f41560c) && Objects.equals(this.f41561d, bVar.f41561d) && Objects.equals(this.f41562e, bVar.f41562e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f41562e) + ((Objects.hashCode(this.f41561d) + a2.b.b(k2.a.U(Boolean.hashCode(this.f41559b) * 31, 31, this.f41563f), 31, this.f41560c)) * 31);
    }

    public final String toString() {
        Object[] objArr = {Boolean.valueOf(this.f41559b), this.f41560c, this.f41561d, this.f41562e, Boolean.valueOf(this.f41563f)};
        String[] strArrSplit = "b;c;d;e;f".length() == 0 ? new String[0] : "b;c;d;e;f".split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(b.class, sb2, "[");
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
