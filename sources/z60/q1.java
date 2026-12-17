package z60;

import java.util.ArrayList;
import java.util.BitSet;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class q1 extends d implements p1 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final BitSet f47651h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final BitSet f47652i;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LinkedList f47653e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f47654f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public c3.c f47655g;

    static {
        BitSet bitSet = new BitSet(16);
        f47651h = bitSet;
        bitSet.set(2);
        bitSet.set(1);
        bitSet.set(3);
        bitSet.set(4);
        bitSet.set(6);
        BitSet bitSet2 = new BitSet(16);
        f47652i = bitSet2;
        bitSet2.set(0);
        bitSet2.set(1);
        bitSet2.set(2);
        bitSet2.set(3);
        bitSet2.set(4);
        bitSet2.set(5);
        bitSet2.set(6);
    }

    public q1() {
        this.f47653e = new LinkedList();
        this.f47654f = false;
        this.f47655g = null;
    }

    @Override // z60.p1
    public final void a(c3.c cVar) {
        this.f47655g = cVar;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0089  */
    /* JADX WARN: Code duplicated, block: B:33:0x008b  */
    /* JADX WARN: Code duplicated, block: B:36:0x0090  */
    /* JADX WARN: Code duplicated, block: B:61:0x010c  */
    /* JADX WARN: Code duplicated, block: B:70:0x014b  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v15 */
    /* JADX WARN: Type inference failed for: r13v2, types: [z60.d] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v9 */
    @Override // z60.d
    public final h d(a2 a2Var) {
        boolean z5;
        ?? r13;
        int iF;
        int iE;
        float fFloatValue;
        boolean z11;
        c3.c cVar;
        m mVar;
        b2 b2Var = a2Var.f47438d;
        ?? r11 = 0;
        j0 j0Var = new j0(a2Var.f47436b, a2Var.f47435a, 0);
        c3.c cVar2 = null;
        a2Var.f47436b = null;
        a2Var.f47435a = null;
        ListIterator listIterator = this.f47653e.listIterator();
        while (listIterator.hasNext()) {
            d dVar = (d) listIterator.next();
            ?? r12 = r11;
            while (true) {
                z5 = true;
                r12 = r12;
                if (!(dVar instanceof i)) {
                    break;
                }
                if (r12 == 0) {
                    r12 = 1;
                }
                if (!listIterator.hasNext()) {
                    break;
                }
                dVar = (d) listIterator.next();
                r12 = r12;
            }
            c3.c cVar3 = new c3.c(6);
            cVar3.f3906c = r11;
            cVar3.f3905b = -1;
            cVar3.f3907d = dVar;
            if (listIterator.hasNext()) {
                d dVar2 = (d) listIterator.next();
                listIterator.previous();
                r13 = dVar2;
            } else {
                r13 = cVar2;
            }
            c3.c cVar4 = this.f47655g;
            int iE2 = cVar3.f3905b;
            if (iE2 < 0) {
                iE2 = ((d) cVar3.f3907d).e();
            }
            if (iE2 == 2) {
                if (cVar4 != null) {
                    int iF2 = cVar4.f3905b;
                    if (iF2 < 0) {
                        iF2 = ((d) cVar4.f3907d).f();
                    }
                    if (!f47651h.get(iF2) && r13 != 0) {
                        if (r13 != 0) {
                            iF = cVar3.f3905b;
                            if (iF < 0) {
                                iF = ((d) cVar3.f3907d).f();
                            }
                            if (iF == 2) {
                                cVar3.f3905b = r11;
                            }
                        }
                    }
                }
                cVar3.f3905b = r11;
            } else if (r13 != 0) {
                iF = cVar3.f3905b;
                if (iF < 0) {
                    iF = ((d) cVar3.f3907d).f();
                }
                if (iF == 2 && ((iE = r13.e()) == 3 || iE == 5 || iE == 6)) {
                    cVar3.f3905b = r11;
                }
            }
            while (true) {
                if (listIterator.hasNext()) {
                    int iF3 = cVar3.f3905b;
                    if (iF3 < 0) {
                        iF3 = ((d) cVar3.f3907d).f();
                    }
                    if (iF3 == 0 && (((d) cVar3.f3907d) instanceof n)) {
                        d dVar3 = (d) listIterator.next();
                        if ((dVar3 instanceof n) && f47652i.get(dVar3.f47476b)) {
                            cVar3.f3906c = z5;
                            m mVarG = ((n) ((d) cVar3.f3907d)).g(b2Var);
                            m mVarG2 = ((n) dVar3).g(b2Var);
                            r rVar = (r) b2Var;
                            rVar.getClass();
                            int i11 = mVarG.f47603b;
                            char c8 = mVarG.f47602a;
                            int i12 = mVarG2.f47603b;
                            char c11 = mVarG2.f47602a;
                            if (i11 == i12) {
                                b0 b0Var = r.f47662j[i11];
                                Object obj = b0Var.f47450e.get(new a0(c8, c11));
                                if (obj == null) {
                                    mVar = null;
                                } else {
                                    char cCharValue = ((Character) obj).charValue();
                                    int i13 = b0Var.f47446a;
                                    mVar = new m(i13, i13, cCharValue);
                                }
                            } else {
                                mVar = null;
                            }
                            if (mVar == null) {
                                int i14 = a2Var.f47437c;
                                rVar.getClass();
                                int i15 = mVarG.f47603b;
                                if (i15 == mVarG2.f47603b) {
                                    b0 b0Var2 = r.f47662j[i15];
                                    float fM = r.m(i14);
                                    HashMap map = d2.f47487d;
                                    float f10 = fM * 1.0f;
                                    Object obj2 = b0Var2.f47451f.get(new a0(c8, c11));
                                    if (obj2 == null) {
                                        fFloatValue = 0.0f;
                                    } else {
                                        fFloatValue = ((Float) obj2).floatValue() * f10;
                                    }
                                } else {
                                    fFloatValue = 0.0f;
                                }
                                listIterator.previous();
                                break;
                            }
                            z zVar = new z(mVar);
                            cVar3.f3906c = false;
                            cVar3.f3905b = -1;
                            cVar3.f3907d = zVar;
                            z5 = true;
                        } else {
                            listIterator.previous();
                        }
                    }
                }
                fFloatValue = 0.0f;
                break;
            }
            if (listIterator.previousIndex() != 0 && (cVar = this.f47655g) != null) {
                d dVar4 = (d) cVar.f3907d;
                if (!(dVar4 instanceof y1) && !(((d) cVar3.f3907d) instanceof y1)) {
                    int iF4 = cVar.f3905b;
                    if (iF4 < 0) {
                        iF4 = dVar4.f();
                    }
                    int iE3 = cVar3.f3905b;
                    if (iE3 < 0) {
                        iE3 = ((d) cVar3.f3907d).e();
                    }
                    j0Var.b(f0.a(iF4, iE3, a2Var));
                }
            }
            c3.c cVar5 = this.f47655g;
            Cloneable cloneable = (d) cVar3.f3907d;
            if (cloneable instanceof p1) {
                ((p1) cloneable).a(cVar5);
            }
            if (cVar3.f3906c) {
                ((n) ((d) cVar3.f3907d)).f47614e = true;
            }
            h hVarD = ((d) cVar3.f3907d).d(a2Var);
            if (cVar3.f3906c) {
                z11 = false;
                ((n) ((d) cVar3.f3907d)).f47614e = false;
            } else {
                z11 = false;
            }
            d dVar5 = (d) cVar3.f3907d;
            if ((dVar5 instanceof k) && ((k) dVar5).f47574h && (hVarD instanceof l)) {
                l lVar = (l) hVarD;
                lVar.f47546d += lVar.f47590l;
                lVar.f47590l = 0.0f;
            }
            if (r12 != 0 || ((dVar instanceof k) && Character.isDigit(((k) dVar).f47572f))) {
                int size = j0Var.f47551i.size();
                if (((ArrayList) j0Var.k) == null) {
                    j0Var.k = new ArrayList();
                }
                ((ArrayList) j0Var.k).add(Integer.valueOf(size));
            }
            j0Var.b(hVarD);
            a2Var.f47439e = hVarD.d();
            if (Math.abs(fFloatValue) > 1.0E-7f) {
                j0Var.b(new g0(fFloatValue, 0.0f, 0.0f, 0.0f));
            }
            if (!(((d) cVar3.f3907d) instanceof y1)) {
                this.f47655g = cVar3;
            }
            r11 = z11;
            cVar2 = null;
        }
        this.f47655g = cVar2;
        return j0Var;
    }

    @Override // z60.d
    public final int e() {
        LinkedList linkedList = this.f47653e;
        if (linkedList.size() == 0) {
            return 0;
        }
        return ((d) linkedList.get(0)).e();
    }

    @Override // z60.d
    public final int f() {
        LinkedList linkedList = this.f47653e;
        if (linkedList.size() == 0) {
            return 0;
        }
        return ((d) linkedList.get(linkedList.size() - 1)).f();
    }

    public final void g(d dVar) {
        if (dVar != null) {
            this.f47653e.add(dVar);
        }
    }

    public final d h() {
        LinkedList linkedList = this.f47653e;
        return linkedList.size() != 0 ? (d) linkedList.removeLast() : new y1(0.0f, 0.0f, 3);
    }

    public q1(d dVar) {
        LinkedList linkedList = new LinkedList();
        this.f47653e = linkedList;
        this.f47654f = false;
        this.f47655g = null;
        if (dVar != null) {
            if (dVar instanceof q1) {
                linkedList.addAll(((q1) dVar).f47653e);
            } else {
                linkedList.add(dVar);
            }
        }
    }
}
