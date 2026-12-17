package uc;

import java.math.RoundingMode;
import java.util.Collection;
import java.util.EnumSet;
import java.util.Set;
import java.util.SortedSet;
import oa.ac;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class h2 extends x0 implements Set {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f41204c = 0;

    public static c2 h() {
        return new c2(0);
    }

    public static int k(int i11) {
        int iMax = Math.max(i11, 2);
        boolean z5 = true;
        if (iMax < 751619276) {
            int iHighestOneBit = Integer.highestOneBit(iMax - 1) << 1;
            while (((double) iHighestOneBit) * 0.7d < iMax) {
                iHighestOneBit <<= 1;
            }
            return iHighestOneBit;
        }
        if (iMax >= 1073741824) {
            z5 = false;
        }
        tc.b.f(z5, "collection too large");
        return 1073741824;
    }

    public static h2 l(Collection collection) {
        if ((collection instanceof h2) && !(collection instanceof SortedSet)) {
            h2 h2Var = (h2) collection;
            if (!h2Var.f()) {
                return h2Var;
            }
        } else if (collection instanceof EnumSet) {
            EnumSet enumSetCopyOf = EnumSet.copyOf((EnumSet) collection);
            int size = enumSetCopyOf.size();
            if (size != 0) {
                return size != 1 ? new a1(enumSetCopyOf) : new i2((Enum) c0.v(enumSetCopyOf));
            }
            return a4.f41120j;
        }
        if (collection.isEmpty()) {
            return a4.f41120j;
        }
        Object[] array = collection.toArray();
        return n(array, collection instanceof Set ? array.length : m(array.length));
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 3 */
    public static int m(int i11) {
        int i12;
        if (i11 < 4) {
            return i11;
        }
        RoundingMode roundingMode = RoundingMode.CEILING;
        if (i11 < 0) {
            throw new IllegalArgumentException(a2.b.f(i11, "x (", ") must be >= 0"));
        }
        int iSqrt = (int) Math.sqrt(i11);
        switch (xc.d.f45217a[roundingMode.ordinal()]) {
            case 1:
                ac.c(iSqrt * iSqrt == i11);
            case 2:
            case 3:
                return Math.max(4, iSqrt);
            case 4:
            case 5:
                i12 = iSqrt * iSqrt;
                iSqrt += (~(~(i12 - i11))) >>> 31;
                return Math.max(4, iSqrt);
            case 6:
            case 7:
            case 8:
                i12 = (iSqrt * iSqrt) + iSqrt;
                iSqrt += (~(~(i12 - i11))) >>> 31;
                return Math.max(4, iSqrt);
            default:
                throw new AssertionError();
        }
    }

    public static h2 n(Object[] objArr, int i11) {
        int length = objArr.length;
        if (length == 0) {
            return a4.f41120j;
        }
        if (length == 1) {
            return new i2(objArr[0]);
        }
        androidx.datastore.preferences.protobuf.k g2Var = new g2(i11);
        for (Object obj : objArr) {
            g2Var = g2Var.a(obj);
        }
        return g2Var.B().c();
    }

    public static h2 p(Comparable comparable, Comparable comparable2, Comparable comparable3, Comparable comparable4, Comparable comparable5) {
        return new g2(5).a(comparable).a(comparable2).a(comparable3).a(comparable4).a(comparable5).B().c();
    }

    public static h2 q(Object obj, Object obj2) {
        return new g2(2).a(obj).a(obj2).B().c();
    }

    public static h2 r(Object obj, Object obj2, Object obj3) {
        return new g2(3).a(obj).a(obj2).a(obj3).B().c();
    }

    public static h2 u(Object obj, Object obj2, Object obj3, Object obj4) {
        return new g2(4).a(obj).a(obj2).a(obj3).a(obj4).B().c();
    }

    public static h2 v(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object... objArr) {
        tc.b.f(objArr.length <= 2147483641, "the total number of elements must fit in an int");
        androidx.datastore.preferences.protobuf.k kVarA = new g2(objArr.length + 6).a(obj).a(obj2).a(obj3).a(obj4).a(obj5).a(obj6);
        for (Object obj7 : objArr) {
            kVarA = kVarA.a(obj7);
        }
        return kVarA.B().c();
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof h2) && o() && ((h2) obj).o() && hashCode() != obj.hashCode()) {
            return false;
        }
        return c0.n(this, obj);
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return c0.x(this);
    }

    public boolean o() {
        return this instanceof a1;
    }
}
