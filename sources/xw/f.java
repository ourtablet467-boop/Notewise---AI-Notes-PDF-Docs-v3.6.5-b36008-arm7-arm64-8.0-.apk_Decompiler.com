package xw;

import android.text.TextPaint;
import cy.u;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class f extends k2.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f45717b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f45718c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextPaint f45719d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final yw.a f45720e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final u f45721f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f45722g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f45723h;

    public f(int i11, int i12, TextPaint textPaint, yw.a aVar, u uVar, boolean z5, boolean z11) {
        this.f45717b = i11;
        this.f45718c = i12;
        this.f45719d = textPaint;
        this.f45720e = aVar;
        this.f45721f = uVar;
        this.f45722g = z5;
        this.f45723h = z11;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof f) {
            f fVar = (f) obj;
            if (this.f45722g == fVar.f45722g && this.f45723h == fVar.f45723h && this.f45717b == fVar.f45717b && this.f45718c == fVar.f45718c && Objects.equals(this.f45719d, fVar.f45719d) && Objects.equals(this.f45720e, fVar.f45720e) && Objects.equals(this.f45721f, fVar.f45721f)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f45721f) + ((Objects.hashCode(this.f45720e) + ((Objects.hashCode(this.f45719d) + ((((((Boolean.hashCode(this.f45723h) + (Boolean.hashCode(this.f45722g) * 31)) * 31) + this.f45717b) * 31) + this.f45718c) * 31)) * 31)) * 31);
    }

    public final String toString() {
        Object[] objArr = {Integer.valueOf(this.f45717b), Integer.valueOf(this.f45718c), this.f45719d, this.f45720e, this.f45721f, Boolean.valueOf(this.f45722g), Boolean.valueOf(this.f45723h)};
        String[] strArrSplit = "b;c;d;e;f;g;h".length() == 0 ? new String[0] : "b;c;d;e;f;g;h".split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(f.class, sb2, "[");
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
