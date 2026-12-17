package r2;

import android.util.Pair;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class c1 extends k2.t0 {
    public static final /* synthetic */ int k = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f37260b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b3.g1 f37261c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f37262d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f37263e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int[] f37264f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int[] f37265g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final k2.t0[] f37266h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object[] f37267i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final HashMap f37268j;

    /* JADX WARN: Illegal instructions before constructor call */
    public c1(ArrayList arrayList, b3.g1 g1Var) {
        k2.t0[] t0VarArr = new k2.t0[arrayList.size()];
        int size = arrayList.size();
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        while (i13 < size) {
            Object obj = arrayList.get(i13);
            i13++;
            t0VarArr[i12] = ((o0) obj).a();
            i12++;
        }
        Object[] objArr = new Object[arrayList.size()];
        int size2 = arrayList.size();
        int i14 = 0;
        while (i14 < size2) {
            Object obj2 = arrayList.get(i14);
            i14++;
            objArr[i11] = ((o0) obj2).getUid();
            i11++;
        }
        this(t0VarArr, objArr, g1Var);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002f  */
    /* JADX WARN: Code duplicated, block: B:16:0x0037  */
    /* JADX WARN: Code duplicated, block: B:18:0x0039  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x0021 -> B:12:0x0022). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // k2.t0
    public final int a(boolean r8) {
        /*
            r7 = this;
            r4 = r7
            int r0 = r4.f37260b
            r6 = 4
            r6 = -1
            r1 = r6
            if (r0 != 0) goto La
            r6 = 6
            goto L38
        La:
            r6 = 1
            r6 = 0
            r0 = r6
            if (r8 == 0) goto L21
            r6 = 1
            b3.g1 r2 = r4.f37261c
            r6 = 5
            int[] r2 = r2.f2177b
            r6 = 7
            int r3 = r2.length
            r6 = 7
            if (r3 <= 0) goto L1f
            r6 = 7
            r0 = r2[r0]
            r6 = 6
            goto L22
        L1f:
            r6 = 1
            r0 = r1
        L21:
            r6 = 5
        L22:
            k2.t0[] r2 = r4.f37266h
            r6 = 5
            r3 = r2[r0]
            r6 = 7
            boolean r6 = r3.p()
            r3 = r6
            if (r3 == 0) goto L39
            r6 = 6
            int r6 = r4.q(r0, r8)
            r0 = r6
            if (r0 != r1) goto L21
            r6 = 3
        L38:
            return r1
        L39:
            r6 = 4
            int[] r1 = r4.f37265g
            r6 = 7
            r1 = r1[r0]
            r6 = 3
            r0 = r2[r0]
            r6 = 2
            int r6 = r0.a(r8)
            r8 = r6
            int r8 = r8 + r1
            r6 = 3
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: r2.c1.a(boolean):int");
    }

    @Override // k2.t0
    public final int b(Object obj) {
        int iB;
        if (obj instanceof Pair) {
            Pair pair = (Pair) obj;
            Object obj2 = pair.first;
            Object obj3 = pair.second;
            Integer num = (Integer) this.f37268j.get(obj2);
            int iIntValue = num == null ? -1 : num.intValue();
            if (iIntValue != -1 && (iB = this.f37266h[iIntValue].b(obj3)) != -1) {
                return this.f37264f[iIntValue] + iB;
            }
        }
        return -1;
    }

    @Override // k2.t0
    public final int c(boolean z5) {
        int iR;
        int i11 = this.f37260b;
        if (i11 != 0) {
            if (z5) {
                int[] iArr = this.f37261c.f2177b;
                iR = iArr.length > 0 ? iArr[iArr.length - 1] : -1;
            } else {
                iR = i11 - 1;
            }
            do {
                k2.t0[] t0VarArr = this.f37266h;
                if (!t0VarArr[iR].p()) {
                    return t0VarArr[iR].c(z5) + this.f37265g[iR];
                }
                iR = r(iR, z5);
            } while (iR != -1);
        }
        return -1;
    }

    @Override // k2.t0
    public final int e(int i11, int i12, boolean z5) {
        int[] iArr = this.f37265g;
        int i13 = 0;
        int iD = n2.d0.d(iArr, i11 + 1, false, false);
        int i14 = iArr[iD];
        k2.t0[] t0VarArr = this.f37266h;
        k2.t0 t0Var = t0VarArr[iD];
        int i15 = i11 - i14;
        if (i12 != 2) {
            i13 = i12;
        }
        int iE = t0Var.e(i15, i13, z5);
        if (iE != -1) {
            return i14 + iE;
        }
        int iQ = q(iD, z5);
        while (iQ != -1 && t0VarArr[iQ].p()) {
            iQ = q(iQ, z5);
        }
        if (iQ != -1) {
            return t0VarArr[iQ].a(z5) + iArr[iQ];
        }
        if (i12 == 2) {
            return a(z5);
        }
        return -1;
    }

    @Override // k2.t0
    public final k2.r0 f(int i11, k2.r0 r0Var, boolean z5) {
        int[] iArr = this.f37264f;
        int iD = n2.d0.d(iArr, i11 + 1, false, false);
        int i12 = this.f37265g[iD];
        this.f37266h[iD].f(i11 - iArr[iD], r0Var, z5);
        r0Var.f25574c += i12;
        if (z5) {
            Object obj = this.f37267i[iD];
            Object obj2 = r0Var.f25573b;
            obj2.getClass();
            r0Var.f25573b = Pair.create(obj, obj2);
        }
        return r0Var;
    }

    @Override // k2.t0
    public final k2.r0 g(Object obj, k2.r0 r0Var) {
        Pair pair = (Pair) obj;
        Object obj2 = pair.first;
        Object obj3 = pair.second;
        Integer num = (Integer) this.f37268j.get(obj2);
        int iIntValue = num == null ? -1 : num.intValue();
        int i11 = this.f37265g[iIntValue];
        this.f37266h[iIntValue].g(obj3, r0Var);
        r0Var.f25574c += i11;
        r0Var.f25573b = obj;
        return r0Var;
    }

    @Override // k2.t0
    public final int h() {
        return this.f37263e;
    }

    @Override // k2.t0
    public final int k(int i11, int i12, boolean z5) {
        int[] iArr = this.f37265g;
        int i13 = 0;
        int iD = n2.d0.d(iArr, i11 + 1, false, false);
        int i14 = iArr[iD];
        k2.t0[] t0VarArr = this.f37266h;
        k2.t0 t0Var = t0VarArr[iD];
        int i15 = i11 - i14;
        if (i12 != 2) {
            i13 = i12;
        }
        int iK = t0Var.k(i15, i13, z5);
        if (iK != -1) {
            return i14 + iK;
        }
        int iR = r(iD, z5);
        while (iR != -1 && t0VarArr[iR].p()) {
            iR = r(iR, z5);
        }
        if (iR != -1) {
            return t0VarArr[iR].c(z5) + iArr[iR];
        }
        if (i12 == 2) {
            return c(z5);
        }
        return -1;
    }

    @Override // k2.t0
    public final Object l(int i11) {
        int[] iArr = this.f37264f;
        int iD = n2.d0.d(iArr, i11 + 1, false, false);
        return Pair.create(this.f37267i[iD], this.f37266h[iD].l(i11 - iArr[iD]));
    }

    @Override // k2.t0
    public final k2.s0 m(int i11, k2.s0 s0Var, long j11) {
        int[] iArr = this.f37265g;
        int iD = n2.d0.d(iArr, i11 + 1, false, false);
        int i12 = iArr[iD];
        int i13 = this.f37264f[iD];
        this.f37266h[iD].m(i11 - i12, s0Var, j11);
        Object objCreate = this.f37267i[iD];
        if (!k2.s0.f25604q.equals(s0Var.f25606a)) {
            objCreate = Pair.create(objCreate, s0Var.f25606a);
        }
        s0Var.f25606a = objCreate;
        s0Var.f25618n += i13;
        s0Var.f25619o += i13;
        return s0Var;
    }

    @Override // k2.t0
    public final int o() {
        return this.f37262d;
    }

    public final int q(int i11, boolean z5) {
        if (!z5) {
            if (i11 < this.f37260b - 1) {
                return i11 + 1;
            }
            return -1;
        }
        b3.g1 g1Var = this.f37261c;
        int i12 = g1Var.f2178c[i11] + 1;
        int[] iArr = g1Var.f2177b;
        if (i12 < iArr.length) {
            return iArr[i12];
        }
        return -1;
    }

    public final int r(int i11, boolean z5) {
        if (!z5) {
            if (i11 > 0) {
                return i11 - 1;
            }
            return -1;
        }
        b3.g1 g1Var = this.f37261c;
        int i12 = g1Var.f2178c[i11] - 1;
        if (i12 >= 0) {
            return g1Var.f2177b[i12];
        }
        return -1;
    }

    public c1(k2.t0[] t0VarArr, Object[] objArr, b3.g1 g1Var) {
        this.f37261c = g1Var;
        this.f37260b = g1Var.f2177b.length;
        int length = t0VarArr.length;
        this.f37266h = t0VarArr;
        this.f37264f = new int[length];
        this.f37265g = new int[length];
        this.f37267i = objArr;
        this.f37268j = new HashMap();
        int length2 = t0VarArr.length;
        int i11 = 0;
        int iO = 0;
        int iH = 0;
        int i12 = 0;
        while (i11 < length2) {
            k2.t0 t0Var = t0VarArr[i11];
            this.f37266h[i12] = t0Var;
            this.f37265g[i12] = iO;
            this.f37264f[i12] = iH;
            iO += t0Var.o();
            iH += this.f37266h[i12].h();
            this.f37268j.put(objArr[i12], Integer.valueOf(i12));
            i11++;
            i12++;
        }
        this.f37262d = iO;
        this.f37263e = iH;
    }
}
