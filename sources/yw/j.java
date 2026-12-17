package yw;

import java.nio.ByteBuffer;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class j extends k2.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ByteBuffer f47171b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int[] f47172c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int[] f47173d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int[] f47174e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int[] f47175f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f47176g;

    public j(ByteBuffer byteBuffer, int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4, int i11) {
        this.f47171b = byteBuffer;
        this.f47172c = iArr;
        this.f47173d = iArr2;
        this.f47174e = iArr3;
        this.f47175f = iArr4;
        this.f47176g = i11;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof j) {
            j jVar = (j) obj;
            if (this.f47176g == jVar.f47176g && Objects.equals(this.f47171b, jVar.f47171b) && Objects.equals(this.f47172c, jVar.f47172c) && Objects.equals(this.f47173d, jVar.f47173d) && Objects.equals(this.f47174e, jVar.f47174e) && Objects.equals(this.f47175f, jVar.f47175f)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f47175f) + ((Objects.hashCode(this.f47174e) + ((Objects.hashCode(this.f47173d) + ((Objects.hashCode(this.f47172c) + ((Objects.hashCode(this.f47171b) + (this.f47176g * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        Object[] objArr = {this.f47171b, this.f47172c, this.f47173d, this.f47174e, this.f47175f, Integer.valueOf(this.f47176g)};
        String[] strArrSplit = "b;c;d;e;f;g".length() == 0 ? new String[0] : "b;c;d;e;f;g".split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(j.class, sb2, "[");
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
