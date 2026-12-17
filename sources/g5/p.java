package g5;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f20143a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f20144b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int[] f20145c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c f20146d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f20147e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f20148f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f20149g;

    public p(c cVar, ArrayList arrayList, int[] iArr, int[] iArr2) {
        int i11;
        int i12;
        this.f20143a = arrayList;
        this.f20144b = iArr;
        this.f20145c = iArr2;
        Arrays.fill(iArr, 0);
        Arrays.fill(iArr2, 0);
        this.f20146d = cVar;
        int iL = cVar.l();
        this.f20147e = iL;
        int iK = cVar.k();
        this.f20148f = iK;
        this.f20149g = true;
        o oVar = arrayList.isEmpty() ? null : (o) arrayList.get(0);
        if (oVar == null || oVar.f20126a != 0 || oVar.f20127b != 0) {
            arrayList.add(0, new o(0, 0, 0));
        }
        arrayList.add(new o(iL, iK, 0));
        int size = arrayList.size();
        int i13 = 0;
        while (i13 < size) {
            Object obj = arrayList.get(i13);
            i13++;
            o oVar2 = (o) obj;
            for (int i14 = 0; i14 < oVar2.f20128c; i14++) {
                int i15 = oVar2.f20126a + i14;
                int i16 = oVar2.f20127b + i14;
                int i17 = cVar.a(i15, i16) ? 1 : 2;
                iArr[i15] = (i16 << 4) | i17;
                iArr2[i16] = (i15 << 4) | i17;
            }
        }
        if (this.f20149g) {
            int size2 = arrayList.size();
            int i18 = 0;
            int i19 = 0;
            while (i19 < size2) {
                Object obj2 = arrayList.get(i19);
                i19++;
                o oVar3 = (o) obj2;
                while (true) {
                    i11 = oVar3.f20126a;
                    if (i18 < i11) {
                        if (iArr[i18] != 0) {
                            break;
                            break;
                        }
                        int size3 = arrayList.size();
                        int i21 = 0;
                        int i22 = 0;
                        while (true) {
                            if (i21 >= size3) {
                                break;
                            }
                            o oVar4 = (o) arrayList.get(i21);
                            while (true) {
                                i12 = oVar4.f20127b;
                                if (i22 < i12) {
                                    if (iArr2[i22] == 0 && cVar.c(i18, i22)) {
                                        int i23 = cVar.a(i18, i22) ? 8 : 4;
                                        iArr[i18] = (i22 << 4) | i23;
                                        iArr2[i22] = i23 | (i18 << 4);
                                        break;
                                    }
                                    i22++;
                                }
                            }
                            i22 = oVar4.f20128c + i12;
                            i21++;
                        }
                        i18++;
                    }
                }
                i18 = oVar3.f20128c + i11;
            }
        }
    }

    public static q b(ArrayDeque arrayDeque, int i11, boolean z5) {
        q qVar;
        Iterator it = arrayDeque.iterator();
        while (true) {
            if (!it.hasNext()) {
                qVar = null;
                break;
            }
            qVar = (q) it.next();
            if (qVar.f20153a == i11 && qVar.f20155c == z5) {
                it.remove();
                break;
            }
        }
        while (it.hasNext()) {
            q qVar2 = (q) it.next();
            if (z5) {
                qVar2.f20154b--;
            } else {
                qVar2.f20154b++;
            }
        }
        return qVar;
    }

    public final void a(n0 n0Var) {
        int[] iArr;
        c cVar;
        int i11;
        int i12;
        ArrayList arrayList;
        p pVar = this;
        g gVar = n0Var instanceof g ? (g) n0Var : new g(n0Var);
        ArrayDeque arrayDeque = new ArrayDeque();
        ArrayList arrayList2 = pVar.f20143a;
        boolean z5 = true;
        int size = arrayList2.size() - 1;
        int i13 = pVar.f20147e;
        int i14 = pVar.f20148f;
        int i15 = i13;
        while (size >= 0) {
            o oVar = (o) arrayList2.get(size);
            int i16 = oVar.f20126a;
            int i17 = oVar.f20128c;
            int i18 = i16 + i17;
            int i19 = oVar.f20127b;
            int i21 = i19 + i17;
            while (true) {
                iArr = pVar.f20144b;
                cVar = pVar.f20146d;
                boolean z11 = z5;
                i11 = 0;
                if (i15 <= i18) {
                    break;
                }
                i15--;
                int i22 = iArr[i15];
                if ((i22 & 12) != 0) {
                    arrayList = arrayList2;
                    int i23 = i22 >> 4;
                    q qVarB = b(arrayDeque, i23, false);
                    if (qVarB != null) {
                        int i24 = (i13 - qVarB.f20154b) - 1;
                        gVar.d(i15, i24);
                        if ((i22 & 4) != 0) {
                            gVar.q(i24, z11 ? 1 : 0, cVar.i(i15, i23));
                        }
                    } else {
                        arrayDeque.add(new q(i15, (i13 - i15) - (z11 ? 1 : 0), z11));
                    }
                } else {
                    arrayList = arrayList2;
                    gVar.k(i15, z11 ? 1 : 0);
                    i13--;
                }
                arrayList2 = arrayList;
                z5 = true;
            }
            ArrayList arrayList3 = arrayList2;
            while (i14 > i21) {
                i14--;
                int i25 = pVar.f20145c[i14];
                if ((i25 & 12) != 0) {
                    int i26 = i25 >> 4;
                    q qVarB2 = b(arrayDeque, i26, true);
                    if (qVarB2 == null) {
                        arrayDeque.add(new q(i14, i13 - i15, false));
                        i12 = 0;
                    } else {
                        i12 = 0;
                        gVar.d((i13 - qVarB2.f20154b) - 1, i15);
                        if ((i25 & 4) != 0) {
                            gVar.q(i15, 1, cVar.i(i26, i14));
                        }
                    }
                } else {
                    i12 = i11;
                    gVar.g(i15, 1);
                    i13++;
                }
                pVar = this;
                i11 = i12;
            }
            int i27 = i19;
            int i28 = i16;
            while (i11 < i17) {
                if ((iArr[i28] & 15) == 2) {
                    gVar.q(i28, 1, cVar.i(i28, i27));
                }
                i28++;
                i27++;
                i11++;
            }
            size--;
            pVar = this;
            z5 = true;
            i14 = i19;
            i15 = i16;
            arrayList2 = arrayList3;
        }
        gVar.a();
    }
}
