package eu;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends k2.a implements b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float[] f18289b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float[] f18290c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f18291d;

    public c(float[] fArr, float[] fArr2, float f10) {
        this.f18289b = fArr;
        this.f18290c = fArr2;
        this.f18291d = f10;
    }

    public static c m0(float[] fArr, float[] fArr2) {
        return new c(fArr, fArr2, 25.0f);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof c) {
            c cVar = (c) obj;
            if (this.f18291d == cVar.f18291d && Objects.equals(this.f18289b, cVar.f18289b) && Objects.equals(this.f18290c, cVar.f18290c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f18290c.hashCode() + ((this.f18289b.hashCode() + a2.b.a(Float.hashCode(40.0f) * 31, this.f18291d, 31)) * 31);
    }

    public final String toString() {
        Object[] objArr = {this.f18289b, this.f18290c, Float.valueOf(this.f18291d)};
        String[] strArrSplit = "b;c;d".length() == 0 ? new String[0] : "b;c;d".split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(c.class, sb2, "[");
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
