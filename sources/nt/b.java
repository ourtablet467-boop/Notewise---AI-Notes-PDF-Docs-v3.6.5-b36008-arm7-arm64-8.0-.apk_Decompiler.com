package nt;

import android.graphics.RectF;
import java.util.Objects;
import s.f;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends k2.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final RectF f31000b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f31001c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f31002d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f31003e;

    public b(RectF rectF, String str, int i11, int i12) {
        this.f31000b = rectF;
        this.f31001c = str;
        this.f31002d = i11;
        this.f31003e = i12;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof b) {
            b bVar = (b) obj;
            if (this.f31002d == bVar.f31002d && this.f31003e == bVar.f31003e && Objects.equals(this.f31000b, bVar.f31000b) && Objects.equals(this.f31001c, bVar.f31001c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f31001c) + ((Objects.hashCode(this.f31000b) + (((this.f31002d * 31) + this.f31003e) * 31)) * 31);
    }

    public final String toString() {
        Object[] objArr = {this.f31000b, this.f31001c, Integer.valueOf(this.f31002d), Integer.valueOf(this.f31003e)};
        String[] strArrSplit = "b;c;d;e".length() == 0 ? new String[0] : "b;c;d;e".split(";");
        StringBuilder sb2 = new StringBuilder();
        f.v(b.class, sb2, "[");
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
