package wt;

import android.graphics.RectF;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class n extends k2.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f44607b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f44608c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f44609d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f44610e;

    public n(float f10, float f11, float f12, float f13) {
        this.f44607b = f10;
        this.f44608c = f11;
        this.f44609d = f12;
        this.f44610e = f13;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof n) {
            n nVar = (n) obj;
            if (this.f44607b == nVar.f44607b && this.f44608c == nVar.f44608c && this.f44609d == nVar.f44609d && this.f44610e == nVar.f44610e) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.f44610e) + a2.b.a(a2.b.a(Float.hashCode(this.f44607b) * 31, this.f44608c, 31), this.f44609d, 31);
    }

    public final RectF m0() {
        float f10 = this.f44607b;
        float f11 = this.f44609d;
        float fMin = Math.min(f10, f11);
        float f12 = this.f44608c;
        float f13 = this.f44610e;
        return new RectF(fMin, Math.min(f12, f13), Math.max(f10, f11), Math.max(f12, f13));
    }

    public final String toString() {
        Object[] objArr = {Float.valueOf(this.f44607b), Float.valueOf(this.f44608c), Float.valueOf(this.f44609d), Float.valueOf(this.f44610e)};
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
