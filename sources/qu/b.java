package qu;

import android.graphics.Matrix;
import android.graphics.RectF;
import ay.d0;
import cy.m6;
import java.util.Objects;
import s.f;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends k2.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final m6 f36926b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d0 f36927c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f36928d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final RectF f36929e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Matrix f36930f;

    public b(m6 m6Var, d0 d0Var, String str, RectF rectF, Matrix matrix) {
        this.f36926b = m6Var;
        this.f36927c = d0Var;
        this.f36928d = str;
        this.f36929e = rectF;
        this.f36930f = matrix;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof b) {
            b bVar = (b) obj;
            if (Objects.equals(this.f36926b, bVar.f36926b) && Objects.equals(this.f36927c, bVar.f36927c) && Objects.equals(this.f36928d, bVar.f36928d) && Objects.equals(this.f36929e, bVar.f36929e) && Objects.equals(this.f36930f, bVar.f36930f)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f36930f) + ((Objects.hashCode(this.f36929e) + a2.b.b((Objects.hashCode(this.f36927c) + (Objects.hashCode(this.f36926b) * 31)) * 31, 31, this.f36928d)) * 31);
    }

    public final String toString() {
        Object[] objArr = {this.f36926b, this.f36927c, this.f36928d, this.f36929e, this.f36930f};
        String[] strArrSplit = "b;c;d;e;f".length() == 0 ? new String[0] : "b;c;d;e;f".split(";");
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
