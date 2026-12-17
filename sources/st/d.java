package st;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class d extends k2.a implements a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f39416b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f39417c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f39418d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f39419e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f39420f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f39421g;

    public d(String str, String str2, float f10, float f11, float f12, float f13) {
        this.f39416b = str;
        this.f39417c = str2;
        this.f39418d = f10;
        this.f39419e = f11;
        this.f39420f = f12;
        this.f39421g = f13;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof d) {
            d dVar = (d) obj;
            if (this.f39418d == dVar.f39418d && this.f39419e == dVar.f39419e && this.f39420f == dVar.f39420f && this.f39421g == dVar.f39421g && Objects.equals(this.f39416b, dVar.f39416b) && Objects.equals(this.f39417c, dVar.f39417c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f39417c) + a2.b.b(a2.b.a(a2.b.a(a2.b.a(Float.hashCode(this.f39418d) * 31, this.f39419e, 31), this.f39420f, 31), this.f39421g, 31), 31, this.f39416b);
    }

    public final String toString() {
        Object[] objArr = {this.f39416b, this.f39417c, Float.valueOf(this.f39418d), Float.valueOf(this.f39419e), Float.valueOf(this.f39420f), Float.valueOf(this.f39421g)};
        String[] strArrSplit = "b;c;d;e;f;g".length() == 0 ? new String[0] : "b;c;d;e;f;g".split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(d.class, sb2, "[");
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
