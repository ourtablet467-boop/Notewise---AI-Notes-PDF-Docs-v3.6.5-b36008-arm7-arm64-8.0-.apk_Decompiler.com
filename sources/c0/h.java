package c0;

import java.util.ArrayList;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f3861a = new b();

    /* JADX WARN: Code duplicated, block: B:58:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:62:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:67:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:69:0x00d2  */
    public static boolean a(b0.d dVar) {
        boolean z5;
        int[] iArr = dVar.f1995p0;
        int i11 = iArr[0];
        int i12 = iArr[1];
        b0.d dVar2 = dVar.T;
        b0.e eVar = dVar2 != null ? (b0.e) dVar2 : null;
        if (eVar != null) {
            int i13 = eVar.f1995p0[0];
        }
        if (eVar != null) {
            int i14 = eVar.f1995p0[1];
        }
        if (i11 != 1 && !dVar.A() && i11 != 2 && (i11 != 3 || dVar.f1997r != 0 || dVar.W != 0.0f || !dVar.t(0))) {
            if (i11 != 3 || dVar.f1997r != 1 || !dVar.u(0, dVar.q())) {
                z5 = false;
            }
            if (i12 == 1 && !dVar.B() && i12 != 2 && (i12 != 3 || dVar.f1998s != 0 || dVar.W != 0.0f || !dVar.t(1))) {
                if (i12 != 3 || dVar.f1998s != 1 || !dVar.u(1, dVar.k())) {
                    z = false;
                }
                if (dVar.W > 0.0f || (!z5 && !z)) {
                    if (z5 || !z) {
                        return false;
                    }
                }
                return true;
            }
            if (dVar.W > 0.0f) {
                if (z5) {
                }
                return false;
            }
            if (z5) {
            }
            return false;
            return true;
        }
        z5 = true;
        boolean z11 = i12 == 1 ? true : true;
        if (dVar.W > 0.0f) {
            if (z5) {
            }
            return false;
        }
        if (z5) {
        }
        return false;
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0050  */
    /* JADX WARN: Code duplicated, block: B:32:0x0056  */
    /* JADX WARN: Code duplicated, block: B:35:0x0061  */
    /* JADX WARN: Code duplicated, block: B:48:0x0086  */
    /* JADX WARN: Code duplicated, block: B:51:0x008f  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a0 A[LOOP:2: B:49:0x0088->B:54:0x00a0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:55:0x00a5 A[EDGE_INSN: B:55:0x00a5->B:56:0x00a6 BREAK  A[LOOP:2: B:49:0x0088->B:54:0x00a0]] */
    /* JADX WARN: Code duplicated, block: B:57:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:61:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:63:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:67:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:71:0x0105  */
    /* JADX WARN: Code duplicated, block: B:72:0x0118  */
    /* JADX WARN: Code duplicated, block: B:77:0x0082 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:82:0x00a5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:83:0x009d A[SYNTHETIC] */
    public static n b(b0.d dVar, int i11, ArrayList arrayList, n nVar) {
        int i12;
        ArrayList arrayList2;
        b0.h hVar;
        b0.i iVar;
        int i13;
        int i14;
        int i15;
        n nVar2;
        int i16 = i11 == 0 ? dVar.f1991n0 : dVar.f1993o0;
        int i17 = 0;
        if (i16 != -1 && (nVar == null || i16 != nVar.f3867b)) {
            int i18 = 0;
            while (true) {
                if (i18 < arrayList.size()) {
                    n nVar3 = (n) arrayList.get(i18);
                    if (nVar3.f3867b == i16) {
                        if (nVar != null) {
                            nVar.c(i11, nVar3);
                            arrayList.remove(nVar);
                        }
                        nVar = nVar3;
                        break;
                    }
                    i18++;
                }
            }
            if (nVar == null) {
                if (dVar instanceof b0.i) {
                    break;
                    break;
                }
                iVar = (b0.i) dVar;
                i13 = 0;
                while (true) {
                    if (i13 < iVar.f2047r0) {
                        i14 = -1;
                        break;
                    }
                    b0.d dVar2 = iVar.q0[i13];
                    if ((i11 != 0 && (i14 = dVar2.f1991n0) != -1) || (i11 == 1 && (i14 = dVar2.f1993o0) != -1)) {
                        break;
                        break;
                    }
                }
                if (i14 != -1) {
                    break;
                    break;
                }
                i15 = 0;
                while (true) {
                    if (i15 < arrayList.size()) {
                        break;
                    }
                    nVar2 = (n) arrayList.get(i15);
                    if (nVar2.f3867b == i14) {
                        nVar = nVar2;
                        break;
                    }
                    i15++;
                }
                if (nVar == null) {
                    nVar = new n();
                    nVar.f3866a = new ArrayList();
                    nVar.f3869d = null;
                    nVar.f3870e = -1;
                    int i19 = n.f3865f;
                    n.f3865f = i19 + 1;
                    nVar.f3867b = i19;
                    nVar.f3868c = i11;
                }
                arrayList.add(nVar);
            }
            i12 = nVar.f3867b;
            arrayList2 = nVar.f3866a;
            if (arrayList2.contains(dVar)) {
                return nVar;
            }
            arrayList2.add(dVar);
            if (dVar instanceof b0.h) {
                hVar = (b0.h) dVar;
                b0.c cVar = hVar.f2044t0;
                if (hVar.f2045u0 == 0) {
                    i17 = 1;
                }
                cVar.c(i17, nVar, arrayList);
            }
            if (i11 == 0) {
                dVar.f1991n0 = i12;
                dVar.I.c(i11, nVar, arrayList);
                dVar.K.c(i11, nVar, arrayList);
            } else {
                dVar.f1993o0 = i12;
                dVar.J.c(i11, nVar, arrayList);
                dVar.M.c(i11, nVar, arrayList);
                dVar.L.c(i11, nVar, arrayList);
            }
            dVar.P.c(i11, nVar, arrayList);
            return nVar;
        }
        if (i16 != -1) {
            return nVar;
        }
        if (nVar == null) {
            if (dVar instanceof b0.i) {
                break;
                break;
            }
            iVar = (b0.i) dVar;
            i13 = 0;
            while (true) {
                if (i13 < iVar.f2047r0) {
                    i14 = -1;
                    break;
                }
                b0.d dVar3 = iVar.q0[i13];
                i13 = i11 != 0 ? i13 + 1 : i13 + 1;
            }
            if (i14 != -1) {
                break;
                break;
            }
            i15 = 0;
            while (true) {
                if (i15 < arrayList.size()) {
                    break;
                    break;
                }
                nVar2 = (n) arrayList.get(i15);
                if (nVar2.f3867b == i14) {
                    nVar = nVar2;
                    break;
                }
                i15++;
            }
            if (nVar == null) {
                nVar = new n();
                nVar.f3866a = new ArrayList();
                nVar.f3869d = null;
                nVar.f3870e = -1;
                int i110 = n.f3865f;
                n.f3865f = i110 + 1;
                nVar.f3867b = i110;
                nVar.f3868c = i11;
            }
            arrayList.add(nVar);
        }
        i12 = nVar.f3867b;
        arrayList2 = nVar.f3866a;
        if (arrayList2.contains(dVar)) {
            return nVar;
        }
        arrayList2.add(dVar);
        if (dVar instanceof b0.h) {
            hVar = (b0.h) dVar;
            b0.c cVar2 = hVar.f2044t0;
            if (hVar.f2045u0 == 0) {
                i17 = 1;
            }
            cVar2.c(i17, nVar, arrayList);
        }
        if (i11 == 0) {
            dVar.f1991n0 = i12;
            dVar.I.c(i11, nVar, arrayList);
            dVar.K.c(i11, nVar, arrayList);
        } else {
            dVar.f1993o0 = i12;
            dVar.J.c(i11, nVar, arrayList);
            dVar.M.c(i11, nVar, arrayList);
            dVar.L.c(i11, nVar, arrayList);
        }
        dVar.P.c(i11, nVar, arrayList);
        return nVar;
    }

    public static void c(int i11, b0.d dVar, e0.e eVar, boolean z5) {
        b0.c cVar;
        b0.c cVar2;
        boolean z11;
        b0.c cVar3;
        b0.c cVar4;
        if (dVar.f1988m) {
            return;
        }
        if (!(dVar instanceof b0.e) && dVar.z() && a(dVar)) {
            b0.e.V(dVar, eVar, new b());
        }
        b0.c cVarI = dVar.i(2);
        b0.c cVarI2 = dVar.i(4);
        int iD = cVarI.d();
        int iD2 = cVarI2.d();
        HashSet<b0.c> hashSet = cVarI.f1957a;
        if (hashSet != null && cVarI.f1959c) {
            for (b0.c cVar5 : hashSet) {
                b0.d dVar2 = cVar5.f1960d;
                int i12 = i11 + 1;
                boolean zA = a(dVar2);
                b0.c cVar6 = dVar2.I;
                b0.c cVar7 = dVar2.K;
                if (dVar2.z() && zA) {
                    z11 = true;
                    b0.e.V(dVar2, eVar, new b());
                } else {
                    z11 = true;
                }
                boolean z12 = ((cVar5 == cVar6 && (cVar4 = cVar7.f1962f) != null && cVar4.f1959c) || (cVar5 == cVar7 && (cVar3 = cVar6.f1962f) != null && cVar3.f1959c)) ? z11 : false;
                int i13 = dVar2.f1995p0[0];
                if (i13 != 3 || zA) {
                    if (!dVar2.z()) {
                        if (cVar5 == cVar6 && cVar7.f1962f == null) {
                            int iE = cVar6.e() + iD;
                            dVar2.J(iE, dVar2.q() + iE);
                            c(i12, dVar2, eVar, z5);
                        } else if (cVar5 == cVar7 && cVar6.f1962f == null) {
                            int iE2 = iD - cVar7.e();
                            dVar2.J(iE2 - dVar2.q(), iE2);
                            c(i12, dVar2, eVar, z5);
                        } else if (z12 && !dVar2.x()) {
                            d(i12, dVar2, eVar, z5);
                        }
                    }
                } else if (i13 == 3 && dVar2.f2001v >= 0 && dVar2.f2000u >= 0 && (dVar2.f1979g0 == 8 || (dVar2.f1997r == 0 && dVar2.W == 0.0f))) {
                    if (!dVar2.x() && !dVar2.F && z12 && !dVar2.x()) {
                        e(i12, dVar, eVar, dVar2, z5);
                    }
                }
            }
        }
        if (dVar instanceof b0.h) {
            return;
        }
        HashSet<b0.c> hashSet2 = cVarI2.f1957a;
        if (hashSet2 != null && cVarI2.f1959c) {
            for (b0.c cVar8 : hashSet2) {
                b0.d dVar3 = cVar8.f1960d;
                int i14 = i11 + 1;
                boolean zA2 = a(dVar3);
                b0.c cVar9 = dVar3.I;
                b0.c cVar10 = dVar3.K;
                if (dVar3.z() && zA2) {
                    b0.e.V(dVar3, eVar, new b());
                }
                boolean z13 = (cVar8 == cVar9 && (cVar2 = cVar10.f1962f) != null && cVar2.f1959c) || (cVar8 == cVar10 && (cVar = cVar9.f1962f) != null && cVar.f1959c);
                int i15 = dVar3.f1995p0[0];
                if (i15 != 3 || zA2) {
                    if (!dVar3.z()) {
                        if (cVar8 == cVar9 && cVar10.f1962f == null) {
                            int iE3 = cVar9.e() + iD2;
                            dVar3.J(iE3, dVar3.q() + iE3);
                            c(i14, dVar3, eVar, z5);
                        } else if (cVar8 == cVar10 && cVar9.f1962f == null) {
                            int iE4 = iD2 - cVar10.e();
                            dVar3.J(iE4 - dVar3.q(), iE4);
                            c(i14, dVar3, eVar, z5);
                        } else if (z13 && !dVar3.x()) {
                            d(i14, dVar3, eVar, z5);
                        }
                    }
                } else if (i15 == 3 && dVar3.f2001v >= 0 && dVar3.f2000u >= 0) {
                    if (dVar3.f1979g0 == 8 || (dVar3.f1997r == 0 && dVar3.W == 0.0f)) {
                        if (!dVar3.x() && !dVar3.F && z13 && !dVar3.x()) {
                            e(i14, dVar, eVar, dVar3, z5);
                        }
                    }
                }
            }
        }
        dVar.f1988m = true;
    }

    public static void d(int i11, b0.d dVar, e0.e eVar, boolean z5) {
        float f10 = dVar.f1973d0;
        b0.c cVar = dVar.I;
        int iD = cVar.f1962f.d();
        b0.c cVar2 = dVar.K;
        int iD2 = cVar2.f1962f.d();
        int iE = cVar.e() + iD;
        int iE2 = iD2 - cVar2.e();
        if (iD == iD2) {
            f10 = 0.5f;
        } else {
            iD = iE;
            iD2 = iE2;
        }
        int iQ = dVar.q();
        int i12 = (iD2 - iD) - iQ;
        if (iD > iD2) {
            i12 = (iD - iD2) - iQ;
        }
        int i13 = ((int) (i12 > 0 ? (f10 * i12) + 0.5f : f10 * i12)) + iD;
        int i14 = i13 + iQ;
        if (iD > iD2) {
            i14 = i13 - iQ;
        }
        dVar.J(i13, i14);
        c(i11 + 1, dVar, eVar, z5);
    }

    public static void e(int i11, b0.d dVar, e0.e eVar, b0.d dVar2, boolean z5) {
        float f10 = dVar2.f1973d0;
        b0.c cVar = dVar2.I;
        int iE = cVar.e() + cVar.f1962f.d();
        b0.c cVar2 = dVar2.K;
        int iD = cVar2.f1962f.d() - cVar2.e();
        if (iD >= iE) {
            int iQ = dVar2.q();
            if (dVar2.f1979g0 != 8) {
                int i12 = dVar2.f1997r;
                if (i12 == 2) {
                    iQ = (int) (dVar2.f1973d0 * 0.5f * (dVar instanceof b0.e ? dVar.q() : dVar.T.q()));
                } else if (i12 == 0) {
                    iQ = iD - iE;
                }
                iQ = Math.max(dVar2.f2000u, iQ);
                int i13 = dVar2.f2001v;
                if (i13 > 0) {
                    iQ = Math.min(i13, iQ);
                }
            }
            int i14 = iE + ((int) ((f10 * ((iD - iE) - iQ)) + 0.5f));
            dVar2.J(i14, iQ + i14);
            c(i11 + 1, dVar2, eVar, z5);
        }
    }

    public static void f(int i11, b0.d dVar, e0.e eVar) {
        float f10 = dVar.f1975e0;
        b0.c cVar = dVar.J;
        int iD = cVar.f1962f.d();
        b0.c cVar2 = dVar.L;
        int iD2 = cVar2.f1962f.d();
        int iE = cVar.e() + iD;
        int iE2 = iD2 - cVar2.e();
        if (iD == iD2) {
            f10 = 0.5f;
        } else {
            iD = iE;
            iD2 = iE2;
        }
        int iK = dVar.k();
        int i12 = (iD2 - iD) - iK;
        if (iD > iD2) {
            i12 = (iD - iD2) - iK;
        }
        int i13 = (int) (i12 > 0 ? (f10 * i12) + 0.5f : f10 * i12);
        int i14 = iD + i13;
        int i15 = i14 + iK;
        if (iD > iD2) {
            i14 = iD - i13;
            i15 = i14 - iK;
        }
        dVar.K(i14, i15);
        i(i11 + 1, dVar, eVar);
    }

    public static void g(int i11, b0.d dVar, e0.e eVar, b0.d dVar2) {
        float f10 = dVar2.f1975e0;
        b0.c cVar = dVar2.J;
        int iE = cVar.e() + cVar.f1962f.d();
        b0.c cVar2 = dVar2.L;
        int iD = cVar2.f1962f.d() - cVar2.e();
        if (iD >= iE) {
            int iK = dVar2.k();
            if (dVar2.f1979g0 != 8) {
                int i12 = dVar2.f1998s;
                if (i12 == 2) {
                    iK = (int) (f10 * 0.5f * (dVar instanceof b0.e ? dVar.k() : dVar.T.k()));
                } else if (i12 == 0) {
                    iK = iD - iE;
                }
                iK = Math.max(dVar2.f2003x, iK);
                int i13 = dVar2.f2004y;
                if (i13 > 0) {
                    iK = Math.min(i13, iK);
                }
            }
            int i14 = iE + ((int) ((f10 * ((iD - iE) - iK)) + 0.5f));
            dVar2.K(i14, iK + i14);
            i(i11 + 1, dVar2, eVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x002a  */
    /* JADX WARN: Code duplicated, block: B:26:0x002e  */
    /* JADX WARN: Code duplicated, block: B:31:0x0035 A[ADDED_TO_REGION, REMOVE] */
    public static boolean h(int i11, int i12, int i13, int i14) {
        boolean z5;
        boolean z11;
        if (i13 != 1 && i13 != 2) {
            if (i13 != 4 || i11 == 2) {
                z5 = false;
            }
            if (i14 == 1 && i14 != 2) {
                if (i14 != 4 || i12 == 2) {
                    z11 = false;
                }
                return !z5 || z11;
            }
            if (z5) {
            }
        }
        z5 = true;
        z11 = i14 == 1 ? true : true;
        if (z5) {
        }
    }

    public static void i(int i11, b0.d dVar, e0.e eVar) {
        boolean z5;
        b0.c cVar;
        b0.c cVar2;
        b0.c cVar3;
        b0.c cVar4;
        if (dVar.f1990n) {
            return;
        }
        if (!(dVar instanceof b0.e) && dVar.z() && a(dVar)) {
            b0.e.V(dVar, eVar, new b());
        }
        b0.c cVarI = dVar.i(3);
        b0.c cVarI2 = dVar.i(5);
        int iD = cVarI.d();
        int iD2 = cVarI2.d();
        HashSet<b0.c> hashSet = cVarI.f1957a;
        if (hashSet != null && cVarI.f1959c) {
            for (b0.c cVar5 : hashSet) {
                b0.d dVar2 = cVar5.f1960d;
                int i12 = i11 + 1;
                boolean zA = a(dVar2);
                b0.c cVar6 = dVar2.J;
                b0.c cVar7 = dVar2.L;
                if (dVar2.z() && zA) {
                    b0.e.V(dVar2, eVar, new b());
                }
                boolean z11 = (cVar5 == cVar6 && (cVar4 = cVar7.f1962f) != null && cVar4.f1959c) || (cVar5 == cVar7 && (cVar3 = cVar6.f1962f) != null && cVar3.f1959c);
                int i13 = dVar2.f1995p0[1];
                if (i13 != 3 || zA) {
                    if (!dVar2.z()) {
                        if (cVar5 == cVar6 && cVar7.f1962f == null) {
                            int iE = cVar6.e() + iD;
                            dVar2.K(iE, dVar2.k() + iE);
                            i(i12, dVar2, eVar);
                        } else if (cVar5 == cVar7 && cVar6.f1962f == null) {
                            int iE2 = iD - cVar7.e();
                            dVar2.K(iE2 - dVar2.k(), iE2);
                            i(i12, dVar2, eVar);
                        } else if (z11 && !dVar2.y()) {
                            f(i12, dVar2, eVar);
                        }
                    }
                } else if (i13 == 3 && dVar2.f2004y >= 0 && dVar2.f2003x >= 0 && (dVar2.f1979g0 == 8 || (dVar2.f1998s == 0 && dVar2.W == 0.0f))) {
                    if (!dVar2.y() && !dVar2.F && z11 && !dVar2.y()) {
                        g(i12, dVar, eVar, dVar2);
                    }
                }
            }
        }
        boolean z12 = true;
        z12 = true;
        z12 = true;
        if (dVar instanceof b0.h) {
            return;
        }
        HashSet<b0.c> hashSet2 = cVarI2.f1957a;
        if (hashSet2 != null && cVarI2.f1959c) {
            for (b0.c cVar8 : hashSet2) {
                b0.d dVar3 = cVar8.f1960d;
                int i14 = i11 + 1;
                boolean zA2 = a(dVar3);
                b0.c cVar9 = dVar3.J;
                b0.c cVar10 = dVar3.L;
                if (dVar3.z() && zA2) {
                    b0.e.V(dVar3, eVar, new b());
                }
                boolean z13 = (cVar8 == cVar9 && (cVar2 = cVar10.f1962f) != null && cVar2.f1959c) || (cVar8 == cVar10 && (cVar = cVar9.f1962f) != null && cVar.f1959c);
                int i15 = dVar3.f1995p0[1];
                if (i15 != 3 || zA2) {
                    if (!dVar3.z()) {
                        if (cVar8 == cVar9 && cVar10.f1962f == null) {
                            int iE3 = cVar9.e() + iD2;
                            dVar3.K(iE3, dVar3.k() + iE3);
                            i(i14, dVar3, eVar);
                        } else if (cVar8 == cVar10 && cVar9.f1962f == null) {
                            int iE4 = iD2 - cVar10.e();
                            dVar3.K(iE4 - dVar3.k(), iE4);
                            i(i14, dVar3, eVar);
                        } else if (z13 && !dVar3.y()) {
                            f(i14, dVar3, eVar);
                        }
                    }
                } else if (i15 == 3 && dVar3.f2004y >= 0 && dVar3.f2003x >= 0 && (dVar3.f1979g0 == 8 || (dVar3.f1998s == 0 && dVar3.W == 0.0f))) {
                    if (!dVar3.y() && !dVar3.F && z13 && !dVar3.y()) {
                        g(i14, dVar, eVar, dVar3);
                    }
                }
            }
        }
        b0.c cVarI3 = dVar.i(6);
        if (cVarI3.f1957a != null && cVarI3.f1959c) {
            int iD3 = cVarI3.d();
            for (b0.c cVar11 : cVarI3.f1957a) {
                b0.d dVar4 = cVar11.f1960d;
                int i16 = i11 + 1;
                boolean zA3 = a(dVar4);
                b0.c cVar12 = dVar4.M;
                if (dVar4.z() && zA3) {
                    b0.e.V(dVar4, eVar, new b());
                }
                if (dVar4.f1995p0[z12 ? 1 : 0] != 3 || zA3) {
                    if (!dVar4.z()) {
                        if (cVar11 == cVar12) {
                            int iE5 = cVar11.e() + iD3;
                            if (dVar4.E) {
                                int i17 = iE5 - dVar4.f1967a0;
                                int i18 = dVar4.V + i17;
                                dVar4.Z = i17;
                                dVar4.J.l(i17);
                                dVar4.L.l(i18);
                                cVar12.l(iE5);
                                z5 = z12 ? 1 : 0;
                                dVar4.f1986l = z5;
                            } else {
                                z5 = z12 ? 1 : 0;
                            }
                            i(i16, dVar4, eVar);
                        }
                        z12 = z5;
                    }
                }
                z5 = z12 ? 1 : 0;
                z12 = z5;
            }
        }
        dVar.f1990n = z12;
    }
}
