package ma;

import com.google.android.gms.internal.mlkit_vision_digital_ink_common.zzcq;
import java.io.Serializable;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class p1 extends g0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final o1 f28867c = new o1(new p1(2, 0), 0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final q1 f28868d = new q1(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28869a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f28870b;

    public /* synthetic */ p1(int i11, int i12) {
        this.f28869a = i12;
        this.f28870b = i11;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // ma.g0
    public final Object a(k2 k2Var) {
        Object arrayList;
        Serializable arrayList2;
        switch (this.f28869a) {
            case 0:
                int iB1 = k2Var.b1();
                int i11 = iB1 - 1;
                if (i11 == 5 || i11 == 6) {
                    return this.f28870b + (-1) != 0 ? new v0(k2Var.S0()) : Double.valueOf(k2Var.I());
                }
                if (i11 != 8) {
                    throw new zzcq(k2.a.W("Expecting number, got: ", t0.c(iB1), "; at path ", k2Var.g1(false)));
                }
                k2Var.X0();
                return null;
            default:
                int iB2 = k2Var.b1();
                int i12 = iB2 - 1;
                if (i12 == 0) {
                    k2Var.T0();
                    arrayList = new ArrayList();
                } else if (i12 != 2) {
                    arrayList = null;
                } else {
                    k2Var.U0();
                    arrayList = new a1(true);
                }
                if (arrayList == null) {
                    return c(k2Var, iB2);
                }
                ArrayDeque arrayDeque = new ArrayDeque();
                while (true) {
                    while (true) {
                        if (k2Var.Z0()) {
                            String strK0 = arrayList instanceof Map ? k2Var.K0() : null;
                            int iB3 = k2Var.b1();
                            int i13 = iB3 - 1;
                            if (i13 == 0) {
                                k2Var.T0();
                                arrayList2 = new ArrayList();
                            } else if (i13 != 2) {
                                arrayList2 = null;
                            } else {
                                k2Var.U0();
                                arrayList2 = new a1(true);
                            }
                            Serializable serializableC = arrayList2 == null ? c(k2Var, iB3) : arrayList2;
                            if (arrayList instanceof List) {
                                ((List) arrayList).add(serializableC);
                            } else {
                                ((Map) arrayList).put(strK0, serializableC);
                            }
                            if (arrayList2 != null) {
                                arrayDeque.addLast(arrayList);
                                arrayList = serializableC;
                            }
                        } else {
                            if (arrayList instanceof List) {
                                k2Var.V0();
                            } else {
                                k2Var.W0();
                            }
                            if (arrayDeque.isEmpty()) {
                                return arrayList;
                            }
                            arrayList = arrayDeque.removeLast();
                        }
                    }
                }
                break;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public Serializable c(k2 k2Var, int i11) {
        int i12 = i11 - 1;
        if (i12 == 5) {
            return k2Var.S0();
        }
        if (i12 == 6) {
            return this.f28870b + (-1) != 0 ? new v0(k2Var.S0()) : Double.valueOf(k2Var.I());
        }
        if (i12 == 7) {
            return Boolean.valueOf(k2Var.a1());
        }
        if (i12 != 8) {
            throw new IllegalStateException("Unexpected token: ".concat(t0.c(i11)));
        }
        k2Var.X0();
        return null;
    }
}
