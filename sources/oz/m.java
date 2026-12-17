package oz;

import android.graphics.Matrix;
import na.jd;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class m extends k2.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f33690b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f33691c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f33692d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f33693e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f33694f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f33695g;

    public m(float f10, float f11, float f12, float f13, float f14, float f15) {
        this.f33690b = f10;
        this.f33691c = f11;
        this.f33692d = f12;
        this.f33693e = f13;
        this.f33694f = f14;
        this.f33695g = f15;
    }

    public static m m0(float f10, float f11, float f12, float f13) {
        return new m(f10, f11, f12, f13, jd.j(f10, f11, f12, f13), jd.i(f10, f11, f12, f13));
    }

    public static m n0(float f10, float f11, float f12, float f13, Matrix matrix) {
        float[] fArr = {f10, f11, f12, f13};
        matrix.mapPoints(fArr);
        return new m(fArr[0], fArr[1], fArr[2], fArr[3], jd.j(fArr[0], fArr[1], fArr[2], fArr[3]), jd.i(fArr[0], fArr[1], fArr[2], fArr[3]));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return this.f33690b == mVar.f33690b && this.f33691c == mVar.f33691c && this.f33692d == mVar.f33692d && this.f33693e == mVar.f33693e && this.f33694f == mVar.f33694f && this.f33695g == mVar.f33695g;
    }

    public final int hashCode() {
        return Float.hashCode(this.f33695g) + a2.b.a(a2.b.a(a2.b.a(a2.b.a(Float.hashCode(this.f33690b) * 31, this.f33691c, 31), this.f33692d, 31), this.f33693e, 31), this.f33694f, 31);
    }

    public final m o0(Matrix matrix) {
        float[] fArr = {this.f33690b, this.f33691c, this.f33692d, this.f33693e};
        matrix.mapPoints(fArr);
        return m0(fArr[0], fArr[1], fArr[2], fArr[3]);
    }

    public final String toString() {
        Object[] objArr = {Float.valueOf(this.f33690b), Float.valueOf(this.f33691c), Float.valueOf(this.f33692d), Float.valueOf(this.f33693e), Float.valueOf(this.f33694f), Float.valueOf(this.f33695g)};
        String[] strArrSplit = "b;c;d;e;f;g".length() == 0 ? new String[0] : "b;c;d;e;f;g".split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(m.class, sb2, "[");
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
