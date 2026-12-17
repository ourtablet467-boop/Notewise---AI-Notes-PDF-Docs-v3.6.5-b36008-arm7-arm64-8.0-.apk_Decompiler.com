package nw;

import android.graphics.Matrix;
import android.graphics.RectF;
import cy.ca;
import java.util.Objects;
import s.f;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends k2.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f31048b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f31049c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ca f31050d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final RectF f31051e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Matrix f31052f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final b f31053g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f31054h;

    public a(String str, String str2, ca caVar, RectF rectF, Matrix matrix, b bVar, boolean z5) {
        this.f31048b = str;
        this.f31049c = str2;
        this.f31050d = caVar;
        this.f31051e = rectF;
        this.f31052f = matrix;
        this.f31053g = bVar;
        this.f31054h = z5;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (this.f31054h == aVar.f31054h && Objects.equals(this.f31048b, aVar.f31048b) && Objects.equals(this.f31049c, aVar.f31049c) && Objects.equals(this.f31050d, aVar.f31050d) && Objects.equals(this.f31051e, aVar.f31051e) && Objects.equals(this.f31052f, aVar.f31052f) && Objects.equals(this.f31053g, aVar.f31053g)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f31053g) + ((Objects.hashCode(this.f31052f) + ((Objects.hashCode(this.f31051e) + ((Objects.hashCode(this.f31050d) + a2.b.b(a2.b.b(Boolean.hashCode(this.f31054h) * 31, 31, this.f31048b), 31, this.f31049c)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        Object[] objArr = {this.f31048b, this.f31049c, this.f31050d, this.f31051e, this.f31052f, this.f31053g, Boolean.valueOf(this.f31054h)};
        String[] strArrSplit = "b;c;d;e;f;g;h".length() == 0 ? new String[0] : "b;c;d;e;f;g;h".split(";");
        StringBuilder sb2 = new StringBuilder();
        f.v(a.class, sb2, "[");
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
