package ar;

import android.graphics.Rect;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class e extends k2.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d f1401b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Rect f1402c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Rect f1403d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Rect f1404e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f1405f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f1406g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f1407h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f1408i;

    public e(d dVar, Rect rect, Rect rect2, Rect rect3, int i11, int i12, int i13, int i14) {
        this.f1401b = dVar;
        this.f1402c = rect;
        this.f1403d = rect2;
        this.f1404e = rect3;
        this.f1405f = i11;
        this.f1406g = i12;
        this.f1407h = i13;
        this.f1408i = i14;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof e) {
            e eVar = (e) obj;
            if (this.f1405f == eVar.f1405f && this.f1406g == eVar.f1406g && this.f1407h == eVar.f1407h && this.f1408i == eVar.f1408i && Objects.equals(this.f1401b, eVar.f1401b) && Objects.equals(this.f1402c, eVar.f1402c) && Objects.equals(this.f1403d, eVar.f1403d) && Objects.equals(this.f1404e, eVar.f1404e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f1404e) + ((Objects.hashCode(this.f1403d) + ((Objects.hashCode(this.f1402c) + ((Objects.hashCode(this.f1401b) + (((((((this.f1405f * 31) + this.f1406g) * 31) + this.f1407h) * 31) + this.f1408i) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        Object[] objArr = {this.f1401b, this.f1402c, this.f1403d, this.f1404e, Integer.valueOf(this.f1405f), Integer.valueOf(this.f1406g), Integer.valueOf(this.f1407h), Integer.valueOf(this.f1408i)};
        String[] strArrSplit = "b;c;d;e;f;g;h;i".length() == 0 ? new String[0] : "b;c;d;e;f;g;h;i".split(";");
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
