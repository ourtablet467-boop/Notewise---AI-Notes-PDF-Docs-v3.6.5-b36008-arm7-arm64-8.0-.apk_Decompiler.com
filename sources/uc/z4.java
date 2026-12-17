package uc;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class z4 {
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof z4) {
            a5 a5Var = (a5) this;
            a5 a5Var2 = (a5) ((z4) obj);
            if (tc.b.r(a5Var.f41125b, a5Var2.f41125b) && tc.b.r(a5Var.f41126c, a5Var2.f41126c) && tc.b.r(a5Var.f41127d, a5Var2.f41127d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        a5 a5Var = (a5) this;
        return Arrays.hashCode(new Object[]{a5Var.f41125b, a5Var.f41126c, a5Var.f41127d});
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("(");
        a5 a5Var = (a5) this;
        sb2.append(a5Var.f41125b);
        sb2.append(",");
        sb2.append(a5Var.f41126c);
        sb2.append(")=");
        sb2.append(a5Var.f41127d);
        return sb2.toString();
    }
}
