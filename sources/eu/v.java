package eu;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class v extends k2.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f18437b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f18438c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f18439d;

    public v(float f10, float f11, float f12) {
        this.f18437b = f10;
        this.f18438c = f11;
        this.f18439d = f12;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof v) {
            v vVar = (v) obj;
            if (this.f18437b == vVar.f18437b && this.f18438c == vVar.f18438c && this.f18439d == vVar.f18439d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.f18439d) + a2.b.a(Float.hashCode(this.f18437b) * 31, this.f18438c, 31);
    }

    public final float[] m0() {
        double radians = (float) Math.toRadians((this.f18439d + 180.0f) % 360.0f);
        return new float[]{(float) Math.cos(radians), (float) Math.sin(radians)};
    }

    public final float[] n0() {
        double radians = (float) Math.toRadians((this.f18439d + 180.0f) % 360.0f);
        float fCos = (float) Math.cos(radians);
        float f10 = this.f18438c;
        return new float[]{fCos * f10, f10 * ((float) Math.sin(radians))};
    }

    public final float[] o0() {
        float f10 = this.f18437b - this.f18438c;
        double radians = (float) Math.toRadians(this.f18439d);
        return new float[]{((float) Math.cos(radians)) * f10, f10 * ((float) Math.sin(radians))};
    }

    public final String toString() {
        Object[] objArr = {Float.valueOf(this.f18437b), Float.valueOf(this.f18438c), Float.valueOf(this.f18439d)};
        String[] strArrSplit = "b;c;d".length() == 0 ? new String[0] : "b;c;d".split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(v.class, sb2, "[");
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
