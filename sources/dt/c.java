package dt;

import android.graphics.RectF;
import android.util.Size;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends k2.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f17043b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final RectF f17044c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final RectF f17045d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Size f17046e;

    public c(String str, RectF rectF, RectF rectF2, Size size) {
        this.f17043b = str;
        this.f17044c = rectF;
        this.f17045d = rectF2;
        this.f17046e = size;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof c) {
            c cVar = (c) obj;
            if (Objects.equals(this.f17043b, cVar.f17043b) && Objects.equals(this.f17044c, cVar.f17044c) && Objects.equals(this.f17045d, cVar.f17045d) && Objects.equals(this.f17046e, cVar.f17046e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f17046e) + ((Objects.hashCode(this.f17045d) + ((Objects.hashCode(this.f17044c) + (Objects.hashCode(this.f17043b) * 31)) * 31)) * 31);
    }

    public final float m0() {
        return this.f17046e.getWidth() / this.f17044c.width();
    }

    public final String toString() {
        Object[] objArr = {this.f17043b, this.f17044c, this.f17045d, this.f17046e};
        String[] strArrSplit = "b;c;d;e".length() == 0 ? new String[0] : "b;c;d;e".split(";");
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
