package xw;

import cy.u;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class d extends k2.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f45704b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f45705c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f45706d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f45707e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final u f45708f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f45709g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final yw.a f45710h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f45711i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f45712j;
    public final float k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final float f45713l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final float f45714m;

    public d(String str, float f10, float f11, float f12, u uVar, float f13, yw.a aVar, boolean z5, boolean z11, float f14, float f15, float f16) {
        this.f45704b = str;
        this.f45705c = f10;
        this.f45706d = f11;
        this.f45707e = f12;
        this.f45708f = uVar;
        this.f45709g = f13;
        this.f45710h = aVar;
        this.f45711i = z5;
        this.f45712j = z11;
        this.k = f14;
        this.f45713l = f15;
        this.f45714m = f16;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof d) {
            d dVar = (d) obj;
            if (this.f45711i == dVar.f45711i && this.f45712j == dVar.f45712j && this.f45705c == dVar.f45705c && this.f45706d == dVar.f45706d && this.f45707e == dVar.f45707e && this.f45709g == dVar.f45709g && this.k == dVar.k && this.f45713l == dVar.f45713l && this.f45714m == dVar.f45714m && Objects.equals(this.f45704b, dVar.f45704b) && Objects.equals(this.f45708f, dVar.f45708f) && Objects.equals(this.f45710h, dVar.f45710h)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f45710h) + ((Objects.hashCode(this.f45708f) + a2.b.b(a2.b.a(a2.b.a(a2.b.a(a2.b.a(a2.b.a(a2.b.a(a2.b.a(k2.a.U(Boolean.hashCode(this.f45711i) * 31, 31, this.f45712j), this.f45705c, 31), this.f45706d, 31), this.f45707e, 31), this.f45709g, 31), this.k, 31), this.f45713l, 31), this.f45714m, 31), 31, this.f45704b)) * 31);
    }

    public final String toString() {
        Object[] objArr = {this.f45704b, Float.valueOf(this.f45705c), Float.valueOf(this.f45706d), Float.valueOf(this.f45707e), this.f45708f, Float.valueOf(this.f45709g), this.f45710h, Boolean.valueOf(this.f45711i), Boolean.valueOf(this.f45712j), Float.valueOf(this.k), Float.valueOf(this.f45713l), Float.valueOf(this.f45714m)};
        String[] strArrSplit = "b;c;d;e;f;g;h;i;j;k;l;m".length() == 0 ? new String[0] : "b;c;d;e;f;g;h;i;j;k;l;m".split(";");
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
