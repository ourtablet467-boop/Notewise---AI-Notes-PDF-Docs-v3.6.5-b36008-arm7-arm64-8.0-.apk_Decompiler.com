package uc;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class o0 extends t3 implements Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Comparator[] f41270b;

    public o0(a0 a0Var, a0 a0Var2) {
        this.f41270b = new Comparator[]{a0Var, a0Var2};
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i11 = 0;
        while (true) {
            Comparator[] comparatorArr = this.f41270b;
            if (i11 >= comparatorArr.length) {
                return 0;
            }
            int iCompare = comparatorArr[i11].compare(obj, obj2);
            if (iCompare != 0) {
                return iCompare;
            }
            i11++;
        }
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof o0) {
            return Arrays.equals(this.f41270b, ((o0) obj).f41270b);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f41270b);
    }

    public final String toString() {
        return a2.b.k(new StringBuilder("Ordering.compound("), Arrays.toString(this.f41270b), ")");
    }
}
