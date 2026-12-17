package hv;

import android.graphics.Matrix;
import java.util.Objects;
import s.f;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends k2.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final nw.a f22604b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f22605c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f22606d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Matrix f22607e;

    public a(nw.a aVar, boolean z5, boolean z11, Matrix matrix) {
        this.f22604b = aVar;
        this.f22605c = z5;
        this.f22606d = z11;
        this.f22607e = matrix;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (this.f22605c == aVar.f22605c && this.f22606d == aVar.f22606d && Objects.equals(this.f22604b, aVar.f22604b) && Objects.equals(this.f22607e, aVar.f22607e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f22607e) + ((Objects.hashCode(this.f22604b) + k2.a.U(Boolean.hashCode(this.f22605c) * 31, 31, this.f22606d)) * 31);
    }

    public final String toString() {
        Object[] objArr = {this.f22604b, Boolean.valueOf(this.f22605c), Boolean.valueOf(this.f22606d), this.f22607e};
        String[] strArrSplit = "b;c;d;e".length() == 0 ? new String[0] : "b;c;d;e".split(";");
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
