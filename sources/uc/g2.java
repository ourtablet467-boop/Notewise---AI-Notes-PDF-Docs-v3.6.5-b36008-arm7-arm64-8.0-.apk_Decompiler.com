package uc;

import java.math.RoundingMode;
import java.util.Arrays;
import java.util.Objects;
import oa.yb;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class g2 extends androidx.datastore.preferences.protobuf.k {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object[] f41191d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f41192e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f41193f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f41194g;

    public g2(int i11) {
        super(i11);
        this.f41191d = null;
        this.f41192e = 0;
        this.f41193f = 0;
    }

    public static Object[] l0(int i11, int i12, Object[] objArr) {
        int i13;
        Object[] objArr2 = new Object[i11];
        int i14 = i11 - 1;
        for (int i15 = 0; i15 < i12; i15++) {
            Object obj = objArr[i15];
            Objects.requireNonNull(obj);
            int iJ = c0.J(obj.hashCode());
            while (true) {
                i13 = iJ & i14;
                if (objArr2[i13] == null) {
                    break;
                }
                iJ++;
            }
            objArr2[i13] = obj;
        }
        return objArr2;
    }

    @Override // androidx.datastore.preferences.protobuf.k
    public final androidx.datastore.preferences.protobuf.k B() {
        if (this.f41191d != null) {
            int iK = h2.k(this.f876b);
            if (iK * 2 < this.f41191d.length) {
                this.f41191d = l0(iK, this.f876b, (Object[]) this.f877c);
                RoundingMode roundingMode = RoundingMode.UNNECESSARY;
                this.f41192e = yb.c(iK) * 13;
                this.f41193f = (int) (((double) iK) * 0.7d);
            }
            Object[] objArr = this.f41191d;
            int length = objArr.length;
            RoundingMode roundingMode2 = RoundingMode.UNNECESSARY;
            int iC = yb.c(length) * 13;
            int length2 = objArr.length - 1;
            int i11 = 0;
            int i12 = 0;
            while (i11 < objArr.length) {
                if (i11 != i12 || objArr[i11] != null) {
                    int i13 = i11 + iC;
                    for (int i14 = i13 - 1; i14 >= i12; i14--) {
                        if (objArr[i14 & length2] == null) {
                            i12 = i13;
                            i11 = i14 + 1;
                        }
                    }
                    return new f2(this);
                }
                i12 = i11 + iC;
                if (objArr[(i12 - 1) & length2] != null) {
                    i12 = i11 + 1;
                }
                i11 = i12;
            }
        }
        return this;
    }

    @Override // androidx.datastore.preferences.protobuf.k
    public final androidx.datastore.preferences.protobuf.k a(Object obj) {
        obj.getClass();
        if (this.f41191d != null) {
            return k0(obj);
        }
        if (this.f876b == 0) {
            b(obj);
            return this;
        }
        j0(((Object[]) this.f877c).length);
        Object obj2 = ((Object[]) this.f877c)[0];
        this.f876b--;
        return k0(obj2).a(obj);
    }

    @Override // androidx.datastore.preferences.protobuf.k
    public final h2 c() {
        int i11 = this.f876b;
        if (i11 == 0) {
            int i12 = h2.f41204c;
            return a4.f41120j;
        }
        if (i11 == 1) {
            Object obj = ((Object[]) this.f877c)[0];
            Objects.requireNonNull(obj);
            int i13 = h2.f41204c;
            return new i2(obj);
        }
        Object[] objArrCopyOf = (Object[]) this.f877c;
        if (i11 != objArrCopyOf.length) {
            objArrCopyOf = Arrays.copyOf(objArrCopyOf, i11);
        }
        int i14 = this.f41194g;
        Object[] objArr = this.f41191d;
        Objects.requireNonNull(objArr);
        return new a4(objArrCopyOf, i14, objArr, this.f41191d.length - 1);
    }

    @Override // androidx.datastore.preferences.protobuf.k
    public final androidx.datastore.preferences.protobuf.k e() {
        g2 g2Var = new g2(this);
        Object[] objArr = this.f41191d;
        g2Var.f41191d = objArr == null ? null : (Object[]) objArr.clone();
        g2Var.f41192e = this.f41192e;
        g2Var.f41193f = this.f41193f;
        g2Var.f41194g = this.f41194g;
        return g2Var;
    }

    public final void j0(int i11) {
        int length;
        Object[] objArr = this.f41191d;
        if (objArr != null) {
            if (i11 > this.f41193f && objArr.length < 1073741824) {
                length = objArr.length * 2;
                this.f41191d = l0(length, this.f876b, (Object[]) this.f877c);
            }
        }
        length = h2.k(i11);
        this.f41191d = new Object[length];
        RoundingMode roundingMode = RoundingMode.UNNECESSARY;
        this.f41192e = yb.c(length) * 13;
        this.f41193f = (int) (((double) length) * 0.7d);
    }

    public final androidx.datastore.preferences.protobuf.k k0(Object obj) {
        Objects.requireNonNull(this.f41191d);
        int iHashCode = obj.hashCode();
        int iJ = c0.J(iHashCode);
        int length = this.f41191d.length - 1;
        for (int i11 = iJ; i11 - iJ < this.f41192e; i11++) {
            int i12 = i11 & length;
            Object obj2 = this.f41191d[i12];
            if (obj2 == null) {
                b(obj);
                this.f41191d[i12] = obj;
                this.f41194g += iHashCode;
                j0(this.f876b);
                return this;
            }
            if (obj2.equals(obj)) {
                return this;
            }
        }
        f2 f2Var = new f2(this);
        f2Var.a(obj);
        return f2Var;
    }
}
