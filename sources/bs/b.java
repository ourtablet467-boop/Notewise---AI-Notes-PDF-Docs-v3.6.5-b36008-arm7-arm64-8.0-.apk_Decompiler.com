package bs;

import android.graphics.Bitmap;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends k2.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Bitmap f3372b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f3373c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f3374d;

    public b(Bitmap bitmap, float f10, Object obj) {
        this.f3372b = bitmap;
        this.f3373c = f10;
        this.f3374d = obj;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof b) {
            b bVar = (b) obj;
            if (this.f3373c == bVar.f3373c && Objects.equals(this.f3372b, bVar.f3372b) && Objects.equals(this.f3374d, bVar.f3374d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f3374d) + ((Objects.hashCode(this.f3372b) + (Float.hashCode(this.f3373c) * 31)) * 31);
    }

    public final String toString() {
        Object[] objArr = {this.f3372b, Float.valueOf(this.f3373c), this.f3374d};
        String[] strArrSplit = "b;c;d".length() == 0 ? new String[0] : "b;c;d".split(";");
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
