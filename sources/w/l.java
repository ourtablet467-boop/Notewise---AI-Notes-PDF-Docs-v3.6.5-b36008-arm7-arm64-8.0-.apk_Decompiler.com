package w;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import na.fe;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class l implements Cloneable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ boolean f43707b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ int[] f43708c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object[] f43709d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ int f43710e;

    public l(int i11) {
        int i12;
        int i13 = 4;
        while (true) {
            i12 = 40;
            if (i13 >= 32) {
                break;
            }
            int i14 = (1 << i13) - 12;
            if (40 <= i14) {
                i12 = i14;
                break;
            }
            i13++;
        }
        int i15 = i12 / 4;
        this.f43708c = new int[i15];
        this.f43709d = new Object[i15];
    }

    public final void a(int i11, Object obj) {
        int i12 = this.f43710e;
        if (i12 != 0 && i11 <= this.f43708c[i12 - 1]) {
            e(i11, obj);
            return;
        }
        if (this.f43707b && i12 >= this.f43708c.length) {
            i.a(this);
        }
        int i13 = this.f43710e;
        if (i13 >= this.f43708c.length) {
            int i14 = (i13 + 1) * 4;
            for (int i15 = 4; i15 < 32; i15++) {
                int i16 = (1 << i15) - 12;
                if (i14 <= i16) {
                    i14 = i16;
                    break;
                }
            }
            int i17 = i14 / 4;
            int[] iArrCopyOf = Arrays.copyOf(this.f43708c, i17);
            Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(...)");
            this.f43708c = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f43709d, i17);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(...)");
            this.f43709d = objArrCopyOf;
        }
        this.f43708c[i13] = i11;
        this.f43709d[i13] = obj;
        this.f43710e = i13 + 1;
    }

    public final Object c(int i11) {
        Object obj;
        Intrinsics.checkNotNullParameter(this, "<this>");
        int iA = x.a.a(this.f43708c, this.f43710e, i11);
        if (iA < 0 || (obj = this.f43709d[iA]) == i.f43697b) {
            return null;
        }
        return obj;
    }

    public final Object clone() throws CloneNotSupportedException {
        Object objClone = super.clone();
        Intrinsics.checkNotNull(objClone, "null cannot be cast to non-null type androidx.collection.SparseArrayCompat<E of androidx.collection.SparseArrayCompat>");
        l lVar = (l) objClone;
        lVar.f43708c = (int[]) this.f43708c.clone();
        lVar.f43709d = (Object[]) this.f43709d.clone();
        return lVar;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final int d(int i11) {
        if (this.f43707b) {
            i.a(this);
        }
        if (i11 >= this.f43710e || i11 < 0) {
            throw new ArrayIndexOutOfBoundsException();
        }
        return this.f43708c[i11];
    }

    public final void e(int i11, Object obj) {
        int iA = x.a.a(this.f43708c, this.f43710e, i11);
        if (iA >= 0) {
            this.f43709d[iA] = obj;
            return;
        }
        int i12 = ~iA;
        int i13 = this.f43710e;
        if (i12 < i13) {
            Object[] objArr = this.f43709d;
            if (objArr[i12] == i.f43697b) {
                this.f43708c[i12] = i11;
                objArr[i12] = obj;
                return;
            }
        }
        if (this.f43707b && i13 >= this.f43708c.length) {
            i.a(this);
            i12 = ~x.a.a(this.f43708c, this.f43710e, i11);
        }
        int i14 = this.f43710e;
        if (i14 >= this.f43708c.length) {
            int i15 = (i14 + 1) * 4;
            for (int i16 = 4; i16 < 32; i16++) {
                int i17 = (1 << i16) - 12;
                if (i15 <= i17) {
                    i15 = i17;
                    break;
                }
            }
            int i18 = i15 / 4;
            int[] iArrCopyOf = Arrays.copyOf(this.f43708c, i18);
            Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(...)");
            this.f43708c = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f43709d, i18);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(...)");
            this.f43709d = objArrCopyOf;
        }
        int i19 = this.f43710e;
        if (i19 - i12 != 0) {
            int[] iArr = this.f43708c;
            int i21 = i12 + 1;
            fe.c(i21, i12, i19, iArr, iArr);
            Object[] objArr2 = this.f43709d;
            fe.d(i21, i12, this.f43710e, objArr2, objArr2);
        }
        this.f43708c[i12] = i11;
        this.f43709d[i12] = obj;
        this.f43710e++;
    }

    public final int f() {
        if (this.f43707b) {
            i.a(this);
        }
        return this.f43710e;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final Object g(int i11) {
        if (this.f43707b) {
            i.a(this);
        }
        if (i11 >= this.f43710e || i11 < 0) {
            throw new ArrayIndexOutOfBoundsException();
        }
        return this.f43709d[i11];
    }

    public final String toString() {
        if (f() <= 0) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(this.f43710e * 28);
        sb2.append('{');
        int i11 = this.f43710e;
        for (int i12 = 0; i12 < i11; i12++) {
            if (i12 > 0) {
                sb2.append(", ");
            }
            sb2.append(d(i12));
            sb2.append('=');
            Object objG = g(i12);
            if (objG != this) {
                sb2.append(objG);
            } else {
                sb2.append("(this Map)");
            }
        }
        sb2.append('}');
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
