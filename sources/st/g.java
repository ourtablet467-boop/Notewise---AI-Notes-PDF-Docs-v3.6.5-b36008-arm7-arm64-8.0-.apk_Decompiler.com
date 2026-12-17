package st;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class g extends k2.a implements a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e f39428b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f f39429c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f39430d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f39431e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f39432f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f39433g;

    public g(e eVar, f fVar, float f10, float f11, float f12, float f13) {
        this.f39428b = eVar;
        this.f39429c = fVar;
        this.f39430d = f10;
        this.f39431e = f11;
        this.f39432f = f12;
        this.f39433g = f13;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof g) {
            g gVar = (g) obj;
            if (this.f39430d == gVar.f39430d && this.f39431e == gVar.f39431e && this.f39432f == gVar.f39432f && this.f39433g == gVar.f39433g && Objects.equals(this.f39428b, gVar.f39428b) && Objects.equals(this.f39429c, gVar.f39429c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f39429c) + ((Objects.hashCode(this.f39428b) + a2.b.a(a2.b.a(a2.b.a(Float.hashCode(this.f39430d) * 31, this.f39431e, 31), this.f39432f, 31), this.f39433g, 31)) * 31);
    }

    public final String toString() {
        Object[] objArr = {this.f39428b, this.f39429c, Float.valueOf(this.f39430d), Float.valueOf(this.f39431e), Float.valueOf(this.f39432f), Float.valueOf(this.f39433g)};
        String[] strArrSplit = "b;c;d;e;f;g".length() == 0 ? new String[0] : "b;c;d;e;f;g".split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(g.class, sb2, "[");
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
