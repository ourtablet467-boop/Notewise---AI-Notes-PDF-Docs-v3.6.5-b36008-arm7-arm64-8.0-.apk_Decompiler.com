package s50;

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.jvm.internal.Intrinsics;
import n50.u0;
import n50.v0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public class y {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f38992b = AtomicIntegerFieldUpdater.newUpdater(y.class, "_size$volatile");
    private volatile /* synthetic */ int _size$volatile;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public u0[] f38993a;

    public final void a(u0 u0Var) {
        u0Var.c((v0) this);
        u0[] u0VarArr = this.f38993a;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f38992b;
        if (u0VarArr == null) {
            u0VarArr = new u0[4];
            this.f38993a = u0VarArr;
        } else if (atomicIntegerFieldUpdater.get(this) >= u0VarArr.length) {
            Object[] objArrCopyOf = Arrays.copyOf(u0VarArr, atomicIntegerFieldUpdater.get(this) * 2);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(...)");
            u0VarArr = (u0[]) objArrCopyOf;
            this.f38993a = u0VarArr;
        }
        int i11 = atomicIntegerFieldUpdater.get(this);
        atomicIntegerFieldUpdater.set(this, i11 + 1);
        u0VarArr[i11] = u0Var;
        u0Var.f29879c = i11;
        c(i11);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0045  */
    /* JADX WARN: Code duplicated, block: B:14:0x0052  */
    /* JADX WARN: Code duplicated, block: B:17:0x0063  */
    /* JADX WARN: Code duplicated, block: B:21:0x0075 A[LOOP:0: B:9:0x003a->B:21:0x0075, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:24:0x007a A[EDGE_INSN: B:24:0x007a->B:22:0x007a BREAK  A[LOOP:0: B:9:0x003a->B:21:0x0075], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:25:0x007a A[EDGE_INSN: B:25:0x007a->B:22:0x007a BREAK  A[LOOP:0: B:9:0x003a->B:21:0x0075], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:? A[SYNTHETIC] */
    public final u0 b(int i11) {
        int i12;
        int i13;
        Object[] objArr;
        int i14;
        Comparable comparable;
        Comparable comparable2;
        Comparable comparable3;
        Object obj;
        Object[] objArr2 = this.f38993a;
        Intrinsics.checkNotNull(objArr2);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f38992b;
        atomicIntegerFieldUpdater.set(this, atomicIntegerFieldUpdater.get(this) - 1);
        if (i11 < atomicIntegerFieldUpdater.get(this)) {
            d(i11, atomicIntegerFieldUpdater.get(this));
            int i15 = (i11 - 1) / 2;
            if (i11 > 0) {
                u0 u0Var = objArr2[i11];
                Intrinsics.checkNotNull(u0Var);
                Object obj2 = objArr2[i15];
                Intrinsics.checkNotNull(obj2);
                if (u0Var.compareTo(obj2) < 0) {
                    d(i11, i15);
                    c(i15);
                } else {
                    while (true) {
                        i12 = i11 * 2;
                        i13 = i12 + 1;
                        if (i13 >= atomicIntegerFieldUpdater.get(this)) {
                            break;
                        }
                        objArr = this.f38993a;
                        Intrinsics.checkNotNull(objArr);
                        i14 = i12 + 2;
                        if (i14 < atomicIntegerFieldUpdater.get(this)) {
                            comparable3 = objArr[i14];
                            Intrinsics.checkNotNull(comparable3);
                            obj = objArr[i13];
                            Intrinsics.checkNotNull(obj);
                            if (comparable3.compareTo(obj) >= 0) {
                                i14 = i13;
                            }
                        } else {
                            i14 = i13;
                        }
                        comparable = objArr[i11];
                        Intrinsics.checkNotNull(comparable);
                        comparable2 = objArr[i14];
                        Intrinsics.checkNotNull(comparable2);
                        if (comparable.compareTo(comparable2) <= 0) {
                            break;
                        }
                        d(i11, i14);
                        i11 = i14;
                    }
                }
            } else {
                while (true) {
                    i12 = i11 * 2;
                    i13 = i12 + 1;
                    if (i13 >= atomicIntegerFieldUpdater.get(this)) {
                        break;
                        break;
                    }
                    objArr = this.f38993a;
                    Intrinsics.checkNotNull(objArr);
                    i14 = i12 + 2;
                    if (i14 < atomicIntegerFieldUpdater.get(this)) {
                        comparable3 = objArr[i14];
                        Intrinsics.checkNotNull(comparable3);
                        obj = objArr[i13];
                        Intrinsics.checkNotNull(obj);
                        if (comparable3.compareTo(obj) >= 0) {
                            i14 = i13;
                        }
                    } else {
                        i14 = i13;
                    }
                    comparable = objArr[i11];
                    Intrinsics.checkNotNull(comparable);
                    comparable2 = objArr[i14];
                    Intrinsics.checkNotNull(comparable2);
                    if (comparable.compareTo(comparable2) <= 0) {
                        break;
                        break;
                    }
                    d(i11, i14);
                    i11 = i14;
                }
            }
        }
        u0 u0Var2 = objArr2[atomicIntegerFieldUpdater.get(this)];
        Intrinsics.checkNotNull(u0Var2);
        u0Var2.c(null);
        u0Var2.f29879c = -1;
        objArr2[atomicIntegerFieldUpdater.get(this)] = null;
        return u0Var2;
    }

    public final void c(int i11) {
        while (i11 > 0) {
            u0[] u0VarArr = this.f38993a;
            Intrinsics.checkNotNull(u0VarArr);
            int i12 = (i11 - 1) / 2;
            u0 u0Var = u0VarArr[i12];
            Intrinsics.checkNotNull(u0Var);
            u0 u0Var2 = u0VarArr[i11];
            Intrinsics.checkNotNull(u0Var2);
            if (u0Var.compareTo(u0Var2) <= 0) {
                return;
            }
            d(i11, i12);
            i11 = i12;
        }
    }

    public final void d(int i11, int i12) {
        u0[] u0VarArr = this.f38993a;
        Intrinsics.checkNotNull(u0VarArr);
        u0 u0Var = u0VarArr[i12];
        Intrinsics.checkNotNull(u0Var);
        u0 u0Var2 = u0VarArr[i11];
        Intrinsics.checkNotNull(u0Var2);
        u0VarArr[i11] = u0Var;
        u0VarArr[i12] = u0Var2;
        u0Var.f29879c = i11;
        u0Var2.f29879c = i12;
    }
}
