package yx;

import android.graphics.Matrix;
import java.util.Objects;
import s.f;
import uc.f1;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends k2.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f47186b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f47187c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f1 f47188d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Matrix f47189e;

    public c(String str, b bVar, f1 f1Var, Matrix matrix) {
        this.f47186b = str;
        this.f47187c = bVar;
        this.f47188d = f1Var;
        this.f47189e = matrix;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof c) {
            c cVar = (c) obj;
            if (Objects.equals(this.f47186b, cVar.f47186b) && Objects.equals(this.f47187c, cVar.f47187c) && Objects.equals(this.f47188d, cVar.f47188d) && Objects.equals(this.f47189e, cVar.f47189e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f47189e) + ((Objects.hashCode(this.f47188d) + ((Objects.hashCode(this.f47187c) + (Objects.hashCode(this.f47186b) * 31)) * 31)) * 31);
    }

    public final String toString() {
        Object[] objArr = {this.f47186b, this.f47187c, this.f47188d, this.f47189e};
        String[] strArrSplit = "b;c;d;e".length() == 0 ? new String[0] : "b;c;d;e".split(";");
        StringBuilder sb2 = new StringBuilder();
        f.v(c.class, sb2, "[");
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
