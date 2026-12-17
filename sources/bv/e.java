package bv;

import android.graphics.RectF;
import java.util.Objects;
import kv.zBv.URuwyANFoMYWXf;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class e extends k2.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3685b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final RectF f3686c;

    public e(String str, RectF rectF) {
        this.f3685b = str;
        this.f3686c = rectF;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof e) {
            e eVar = (e) obj;
            if (Objects.equals(this.f3685b, eVar.f3685b) && Objects.equals(this.f3686c, eVar.f3686c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f3686c) + (Objects.hashCode(this.f3685b) * 31);
    }

    public final String toString() {
        Object[] objArr = {this.f3685b, this.f3686c};
        String[] strArrSplit = "b;c".length() == 0 ? new String[0] : "b;c".split(URuwyANFoMYWXf.GTsWtClJqIj);
        StringBuilder sb2 = new StringBuilder();
        s.f.v(e.class, sb2, "[");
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
