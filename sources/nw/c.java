package nw;

import java.util.Objects;
import s.f;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends k2.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f31056b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f31057c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f31058d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f31059e;

    public c(boolean z5, a aVar, boolean z11, boolean z12) {
        this.f31056b = z5;
        this.f31057c = aVar;
        this.f31058d = z11;
        this.f31059e = z12;
    }

    public static c m0() {
        return new c(false, null, false, false);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof c) {
            c cVar = (c) obj;
            if (this.f31056b == cVar.f31056b && this.f31058d == cVar.f31058d && this.f31059e == cVar.f31059e && Objects.equals(this.f31057c, cVar.f31057c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f31057c) + k2.a.U(k2.a.U(Boolean.hashCode(this.f31056b) * 31, 31, this.f31058d), 31, this.f31059e);
    }

    public final String toString() {
        Object[] objArr = {Boolean.valueOf(this.f31056b), this.f31057c, Boolean.valueOf(this.f31058d), Boolean.valueOf(this.f31059e)};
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
