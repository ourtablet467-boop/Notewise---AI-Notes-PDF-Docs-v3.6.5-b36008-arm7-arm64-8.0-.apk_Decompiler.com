package vp;

import java.util.Objects;
import java.util.Optional;
import s.f;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends k2.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Optional f43525b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Optional f43526c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f43527d;

    public b(Optional optional, Optional optional2, int i11) {
        this.f43525b = optional;
        this.f43526c = optional2;
        this.f43527d = i11;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof b) {
            b bVar = (b) obj;
            if (this.f43527d == bVar.f43527d && Objects.equals(this.f43525b, bVar.f43525b) && Objects.equals(this.f43526c, bVar.f43526c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f43526c) + ((Objects.hashCode(this.f43525b) + (this.f43527d * 31)) * 31);
    }

    public final String toString() {
        Object[] objArr = {this.f43525b, this.f43526c, Integer.valueOf(this.f43527d)};
        String[] strArrSplit = "b;c;d".length() == 0 ? new String[0] : "b;c;d".split(";");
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
