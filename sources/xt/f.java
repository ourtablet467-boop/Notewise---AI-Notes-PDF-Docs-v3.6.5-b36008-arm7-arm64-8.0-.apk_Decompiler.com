package xt;

import java.util.Objects;
import uc.f1;
import uc.w3;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class f extends k2.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f1 f45585b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f1 f45586c;

    public f(f1 f1Var, f1 f1Var2) {
        if (f1Var.isEmpty() != f1Var2.isEmpty()) {
            int i11 = f1.f41183c;
            f1Var = w3.f41348e;
            f1Var2 = f1Var;
        }
        this.f45585b = f1Var;
        this.f45586c = f1Var2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof f) {
            f fVar = (f) obj;
            if (Objects.equals(this.f45585b, fVar.f45585b) && Objects.equals(this.f45586c, fVar.f45586c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f45586c) + (Objects.hashCode(this.f45585b) * 31);
    }

    public final String toString() {
        Object[] objArr = {this.f45585b, this.f45586c};
        String[] strArrSplit = "b;c".length() == 0 ? new String[0] : "b;c".split(";");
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
