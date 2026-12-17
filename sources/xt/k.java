package xt;

import android.graphics.Matrix;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class k extends k2.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f45630b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Matrix f45631c;

    public k(Matrix matrix, String str) {
        this.f45630b = str;
        this.f45631c = matrix;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof k) {
            k kVar = (k) obj;
            if (Objects.equals(this.f45630b, kVar.f45630b) && Objects.equals(this.f45631c, kVar.f45631c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f45631c) + (Objects.hashCode(this.f45630b) * 31);
    }

    public final String toString() {
        Object[] objArr = {this.f45630b, this.f45631c};
        String[] strArrSplit = "b;c".length() == 0 ? new String[0] : "b;c".split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(k.class, sb2, "[");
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
