package ut;

import android.graphics.RectF;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class j extends k2.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final j f41609d = new j(null, null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f41610b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final RectF f41611c;

    public j(String str, RectF rectF) {
        this.f41610b = str;
        this.f41611c = rectF;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof j) {
            j jVar = (j) obj;
            if (Objects.equals(this.f41610b, jVar.f41610b) && Objects.equals(this.f41611c, jVar.f41611c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f41611c) + (Objects.hashCode(this.f41610b) * 31);
    }

    public final String toString() {
        Object[] objArr = {this.f41610b, this.f41611c};
        String[] strArrSplit = "b;c".length() == 0 ? new String[0] : "b;c".split(";");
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
