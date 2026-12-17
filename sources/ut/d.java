package ut;

import android.graphics.RectF;
import java.util.Objects;
import uc.h2;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class d extends k2.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f41568b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final RectF f41569c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final RectF f41570d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final h2 f41571e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final h2 f41572f;

    public d(String str, RectF rectF, RectF rectF2, h2 h2Var, h2 h2Var2) {
        this.f41568b = str;
        this.f41569c = rectF;
        this.f41570d = rectF2;
        this.f41571e = h2Var;
        this.f41572f = h2Var2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof d) {
            d dVar = (d) obj;
            if (Objects.equals(this.f41568b, dVar.f41568b) && Objects.equals(this.f41569c, dVar.f41569c) && Objects.equals(this.f41570d, dVar.f41570d) && Objects.equals(this.f41571e, dVar.f41571e) && Objects.equals(this.f41572f, dVar.f41572f)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f41572f) + ((Objects.hashCode(this.f41571e) + ((Objects.hashCode(this.f41570d) + ((Objects.hashCode(this.f41569c) + (Objects.hashCode(this.f41568b) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        Object[] objArr = {this.f41568b, this.f41569c, this.f41570d, this.f41571e, this.f41572f};
        String[] strArrSplit = "b;c;d;e;f".length() == 0 ? new String[0] : "b;c;d;e;f".split(";");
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
