package w;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import na.fe;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class h implements Cloneable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ boolean f43692b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ long[] f43693c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object[] f43694d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ int f43695e;

    public h(int i11) {
        if (i11 == 0) {
            this.f43693c = x.a.f44772b;
            this.f43694d = x.a.f44773c;
            return;
        }
        int i12 = i11 * 8;
        for (int i13 = 4; i13 < 32; i13++) {
            int i14 = (1 << i13) - 12;
            if (i12 <= i14) {
                i12 = i14;
                break;
            }
        }
        int i15 = i12 / 8;
        this.f43693c = new long[i15];
        this.f43694d = new Object[i15];
    }

    public final void a() {
        int i11 = this.f43695e;
        Object[] objArr = this.f43694d;
        for (int i12 = 0; i12 < i11; i12++) {
            objArr[i12] = null;
        }
        this.f43695e = 0;
        this.f43692b = false;
    }

    public final Object c(long j11) {
        Object obj;
        int iB = x.a.b(this.f43693c, this.f43695e, j11);
        if (iB < 0 || (obj = this.f43694d[iB]) == i.f43696a) {
            return null;
        }
        return obj;
    }

    public final Object clone() throws CloneNotSupportedException {
        Object objClone = super.clone();
        Intrinsics.checkNotNull(objClone, "null cannot be cast to non-null type androidx.collection.LongSparseArray<E of androidx.collection.LongSparseArray>");
        h hVar = (h) objClone;
        hVar.f43693c = (long[]) this.f43693c.clone();
        hVar.f43694d = (Object[]) this.f43694d.clone();
        return hVar;
    }

    public final int d(long j11) {
        if (this.f43692b) {
            int i11 = this.f43695e;
            long[] jArr = this.f43693c;
            Object[] objArr = this.f43694d;
            int i12 = 0;
            for (int i13 = 0; i13 < i11; i13++) {
                Object obj = objArr[i13];
                if (obj != i.f43696a) {
                    if (i13 != i12) {
                        jArr[i12] = jArr[i13];
                        objArr[i12] = obj;
                        objArr[i13] = null;
                    }
                    i12++;
                }
            }
            this.f43692b = false;
            this.f43695e = i12;
        }
        return x.a.b(this.f43693c, this.f43695e, j11);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final long e(int i11) {
        int i12;
        if (i11 < 0 || i11 >= (i12 = this.f43695e)) {
            x.a.c("Expected index to be within 0..size()-1, but was " + i11);
            throw null;
        }
        if (this.f43692b) {
            long[] jArr = this.f43693c;
            Object[] objArr = this.f43694d;
            int i13 = 0;
            for (int i14 = 0; i14 < i12; i14++) {
                Object obj = objArr[i14];
                if (obj != i.f43696a) {
                    if (i14 != i13) {
                        jArr[i13] = jArr[i14];
                        objArr[i13] = obj;
                        objArr[i14] = null;
                    }
                    i13++;
                }
            }
            this.f43692b = false;
            this.f43695e = i13;
        }
        return this.f43693c[i11];
    }

    public final void f(long j11, Object obj) {
        Object obj2 = i.f43696a;
        int iB = x.a.b(this.f43693c, this.f43695e, j11);
        if (iB >= 0) {
            this.f43694d[iB] = obj;
            return;
        }
        int i11 = ~iB;
        int i12 = this.f43695e;
        if (i11 < i12) {
            Object[] objArr = this.f43694d;
            if (objArr[i11] == obj2) {
                this.f43693c[i11] = j11;
                objArr[i11] = obj;
                return;
            }
        }
        if (this.f43692b) {
            long[] jArr = this.f43693c;
            if (i12 >= jArr.length) {
                Object[] objArr2 = this.f43694d;
                int i13 = 0;
                for (int i14 = 0; i14 < i12; i14++) {
                    Object obj3 = objArr2[i14];
                    if (obj3 != obj2) {
                        if (i14 != i13) {
                            jArr[i13] = jArr[i14];
                            objArr2[i13] = obj3;
                            objArr2[i14] = null;
                        }
                        i13++;
                    }
                }
                this.f43692b = false;
                this.f43695e = i13;
                i11 = ~x.a.b(this.f43693c, i13, j11);
            }
        }
        int i15 = this.f43695e;
        if (i15 >= this.f43693c.length) {
            int i16 = (i15 + 1) * 8;
            for (int i17 = 4; i17 < 32; i17++) {
                int i18 = (1 << i17) - 12;
                if (i16 <= i18) {
                    i16 = i18;
                    break;
                }
            }
            int i19 = i16 / 8;
            long[] jArrCopyOf = Arrays.copyOf(this.f43693c, i19);
            Intrinsics.checkNotNullExpressionValue(jArrCopyOf, "copyOf(...)");
            this.f43693c = jArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f43694d, i19);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(...)");
            this.f43694d = objArrCopyOf;
        }
        int i21 = this.f43695e - i11;
        if (i21 != 0) {
            long[] destination = this.f43693c;
            int i22 = i11 + 1;
            Intrinsics.checkNotNullParameter(destination, "<this>");
            Intrinsics.checkNotNullParameter(destination, "destination");
            System.arraycopy(destination, i11, destination, i22, i21);
            Object[] objArr3 = this.f43694d;
            fe.d(i22, i11, this.f43695e, objArr3, objArr3);
        }
        this.f43693c[i11] = j11;
        this.f43694d[i11] = obj;
        this.f43695e++;
    }

    public final void g(long j11) {
        int iB = x.a.b(this.f43693c, this.f43695e, j11);
        if (iB >= 0) {
            Object[] objArr = this.f43694d;
            Object obj = objArr[iB];
            Object obj2 = i.f43696a;
            if (obj != obj2) {
                objArr[iB] = obj2;
                this.f43692b = true;
            }
        }
    }

    public final int h() {
        if (this.f43692b) {
            int i11 = this.f43695e;
            long[] jArr = this.f43693c;
            Object[] objArr = this.f43694d;
            int i12 = 0;
            for (int i13 = 0; i13 < i11; i13++) {
                Object obj = objArr[i13];
                if (obj != i.f43696a) {
                    if (i13 != i12) {
                        jArr[i12] = jArr[i13];
                        objArr[i12] = obj;
                        objArr[i13] = null;
                    }
                    i12++;
                }
            }
            this.f43692b = false;
            this.f43695e = i12;
        }
        return this.f43695e;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final Object i(int i11) {
        int i12;
        if (i11 < 0 || i11 >= (i12 = this.f43695e)) {
            x.a.c("Expected index to be within 0..size()-1, but was " + i11);
            throw null;
        }
        if (this.f43692b) {
            long[] jArr = this.f43693c;
            Object[] objArr = this.f43694d;
            int i13 = 0;
            for (int i14 = 0; i14 < i12; i14++) {
                Object obj = objArr[i14];
                if (obj != i.f43696a) {
                    if (i14 != i13) {
                        jArr[i13] = jArr[i14];
                        objArr[i13] = obj;
                        objArr[i14] = null;
                    }
                    i13++;
                }
            }
            this.f43692b = false;
            this.f43695e = i13;
        }
        return this.f43694d[i11];
    }

    public final String toString() {
        if (h() <= 0) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(this.f43695e * 28);
        sb2.append('{');
        int i11 = this.f43695e;
        for (int i12 = 0; i12 < i11; i12++) {
            if (i12 > 0) {
                sb2.append(", ");
            }
            sb2.append(e(i12));
            sb2.append('=');
            Object objI = i(i12);
            if (objI != sb2) {
                sb2.append(objI);
            } else {
                sb2.append("(this Map)");
            }
        }
        sb2.append('}');
        return sb2.toString();
    }

    public h() {
        this(10);
    }
}
