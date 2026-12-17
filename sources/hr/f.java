package hr;

import android.graphics.Bitmap;
import ar.m;
import java.util.Objects;
import uc.f1;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class f extends k2.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e f22492b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f22493c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f1 f22494d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Bitmap f22495e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final d f22496f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f22497g;

    public f(e eVar, String str, f1 f1Var, Bitmap bitmap, d dVar, long j11) {
        this.f22492b = eVar;
        this.f22493c = str;
        this.f22494d = f1Var;
        this.f22495e = bitmap;
        this.f22496f = dVar;
        this.f22497g = j11;
    }

    public static f m0(m mVar, ar.b bVar) {
        return new f(e.f22489c, null, null, null, new d(mVar, bVar), System.currentTimeMillis());
    }

    public final boolean equals(Object obj) {
        if (obj instanceof f) {
            f fVar = (f) obj;
            if (this.f22497g == fVar.f22497g && Objects.equals(this.f22492b, fVar.f22492b) && Objects.equals(this.f22493c, fVar.f22493c) && Objects.equals(this.f22494d, fVar.f22494d) && Objects.equals(this.f22495e, fVar.f22495e) && Objects.equals(this.f22496f, fVar.f22496f)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f22496f) + ((Objects.hashCode(this.f22495e) + ((Objects.hashCode(this.f22494d) + a2.b.b((Objects.hashCode(this.f22492b) + (Long.hashCode(this.f22497g) * 31)) * 31, 31, this.f22493c)) * 31)) * 31);
    }

    public final boolean n0(f fVar) {
        d dVar;
        if (this.f22492b != fVar.f22492b) {
            return false;
        }
        d dVar2 = this.f22496f;
        return (dVar2 == null || (dVar = fVar.f22496f) == null) ? equals(fVar) : Objects.equals(dVar2.f22486b.f1446b, dVar.f22486b.f1446b);
    }

    public final String toString() {
        Object[] objArr = {this.f22492b, this.f22493c, this.f22494d, this.f22495e, this.f22496f, Long.valueOf(this.f22497g)};
        String[] strArrSplit = "b;c;d;e;f;g".length() == 0 ? new String[0] : "b;c;d;e;f;g".split(";");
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
