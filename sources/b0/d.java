package b0;

import android.view.View;
import c0.k;
import c0.m;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public class d {
    public int A;
    public float B;
    public final int[] C;
    public float D;
    public boolean E;
    public boolean F;
    public int G;
    public int H;
    public final c I;
    public final c J;
    public final c K;
    public final c L;
    public final c M;
    public final c N;
    public final c O;
    public final c P;
    public final c[] Q;
    public final ArrayList R;
    public final boolean[] S;
    public d T;
    public int U;
    public int V;
    public float W;
    public int X;
    public int Y;
    public int Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public int f1967a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public c0.c f1968b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public int f1969b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public c0.c f1970c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public int f1971c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public float f1973d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public float f1975e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public View f1977f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public int f1979g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public String f1981h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public int f1983i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f1984j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public int f1985j0;
    public boolean k;
    public final float[] k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f1986l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final d[] f1987l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f1988m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final d[] f1989m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f1990n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public int f1991n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f1992o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public int f1993o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f1994p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public final int[] f1995p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f1996q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f1997r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f1998s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int[] f1999t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f2000u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f2001v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public float f2002w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f2003x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f2004y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public float f2005z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f1966a = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public k f1972d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public m f1974e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean[] f1976f = {true, true};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f1978g = true;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f1980h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f1982i = -1;

    public d() {
        new HashMap();
        this.k = false;
        this.f1986l = false;
        this.f1988m = false;
        this.f1990n = false;
        this.f1992o = -1;
        this.f1994p = -1;
        this.f1996q = 0;
        this.f1997r = 0;
        this.f1998s = 0;
        this.f1999t = new int[2];
        this.f2000u = 0;
        this.f2001v = 0;
        this.f2002w = 1.0f;
        this.f2003x = 0;
        this.f2004y = 0;
        this.f2005z = 1.0f;
        this.A = -1;
        this.B = 1.0f;
        this.C = new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE};
        this.D = Float.NaN;
        this.E = false;
        this.F = false;
        this.G = 0;
        this.H = 0;
        c cVar = new c(this, 2);
        this.I = cVar;
        c cVar2 = new c(this, 3);
        this.J = cVar2;
        c cVar3 = new c(this, 4);
        this.K = cVar3;
        c cVar4 = new c(this, 5);
        this.L = cVar4;
        c cVar5 = new c(this, 6);
        this.M = cVar5;
        c cVar6 = new c(this, 8);
        this.N = cVar6;
        c cVar7 = new c(this, 9);
        this.O = cVar7;
        c cVar8 = new c(this, 7);
        this.P = cVar8;
        this.Q = new c[]{cVar, cVar3, cVar2, cVar4, cVar5, cVar8};
        ArrayList arrayList = new ArrayList();
        this.R = arrayList;
        this.S = new boolean[2];
        this.f1995p0 = new int[]{1, 1};
        this.T = null;
        this.U = 0;
        this.V = 0;
        this.W = 0.0f;
        this.X = -1;
        this.Y = 0;
        this.Z = 0;
        this.f1967a0 = 0;
        this.f1973d0 = 0.5f;
        this.f1975e0 = 0.5f;
        this.f1979g0 = 0;
        this.f1981h0 = null;
        this.f1983i0 = 0;
        this.f1985j0 = 0;
        this.k0 = new float[]{-1.0f, -1.0f};
        this.f1987l0 = new d[]{null, null};
        this.f1989m0 = new d[]{null, null};
        this.f1991n0 = -1;
        this.f1993o0 = -1;
        arrayList.add(cVar);
        arrayList.add(cVar2);
        arrayList.add(cVar3);
        arrayList.add(cVar4);
        arrayList.add(cVar6);
        arrayList.add(cVar7);
        arrayList.add(cVar8);
        arrayList.add(cVar5);
    }

    public static void G(int i11, int i12, String str, StringBuilder sb2) {
        if (i11 == i12) {
            return;
        }
        sb2.append(str);
        sb2.append(" :   ");
        sb2.append(i11);
        sb2.append(",\n");
    }

    public static void H(StringBuilder sb2, String str, float f10, float f11) {
        if (f10 == f11) {
            return;
        }
        sb2.append(str);
        sb2.append(" :   ");
        sb2.append(f10);
        sb2.append(",\n");
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static void o(StringBuilder sb2, String str, int i11, int i12, int i13, int i14, int i15, float f10, int i16) {
        String str2;
        sb2.append(str);
        sb2.append(" :  {\n");
        if (i16 == 1) {
            str2 = "FIXED";
        } else if (i16 == 2) {
            str2 = "WRAP_CONTENT";
        } else if (i16 == 3) {
            str2 = "MATCH_CONSTRAINT";
        } else {
            if (i16 != 4) {
                throw null;
            }
            str2 = "MATCH_PARENT";
        }
        if (!"FIXED".equals(str2)) {
            a2.b.q(sb2, "      behavior", " :   ", str2, ",\n");
        }
        G(i11, 0, "      size", sb2);
        G(i12, 0, "      min", sb2);
        G(i13, Integer.MAX_VALUE, "      max", sb2);
        G(i14, 0, "      matchMin", sb2);
        G(i15, 0, "      matchDef", sb2);
        H(sb2, "      matchPercent", f10, 1.0f);
        sb2.append("    },\n");
    }

    public static void p(StringBuilder sb2, String str, c cVar) {
        if (cVar.f1962f == null) {
            return;
        }
        xt.c.j(sb2, "    ", str, " : [ '");
        sb2.append(cVar.f1962f);
        sb2.append("'");
        if (cVar.f1964h != Integer.MIN_VALUE || cVar.f1963g != 0) {
            sb2.append(",");
            sb2.append(cVar.f1963g);
            if (cVar.f1964h != Integer.MIN_VALUE) {
                sb2.append(",");
                sb2.append(cVar.f1964h);
                sb2.append(",");
            }
        }
        sb2.append(" ] ,\n");
    }

    public boolean A() {
        return this.k || (this.I.f1959c && this.K.f1959c);
    }

    public boolean B() {
        return this.f1986l || (this.J.f1959c && this.L.f1959c);
    }

    public void C() {
        this.I.j();
        this.J.j();
        this.K.j();
        this.L.j();
        this.M.j();
        this.N.j();
        this.O.j();
        this.P.j();
        this.T = null;
        this.D = Float.NaN;
        this.U = 0;
        this.V = 0;
        this.W = 0.0f;
        this.X = -1;
        this.Y = 0;
        this.Z = 0;
        this.f1967a0 = 0;
        this.f1969b0 = 0;
        this.f1971c0 = 0;
        this.f1973d0 = 0.5f;
        this.f1975e0 = 0.5f;
        int[] iArr = this.f1995p0;
        iArr[0] = 1;
        iArr[1] = 1;
        this.f1977f0 = null;
        this.f1979g0 = 0;
        this.f1983i0 = 0;
        this.f1985j0 = 0;
        float[] fArr = this.k0;
        fArr[0] = -1.0f;
        fArr[1] = -1.0f;
        this.f1992o = -1;
        this.f1994p = -1;
        int[] iArr2 = this.C;
        iArr2[0] = Integer.MAX_VALUE;
        iArr2[1] = Integer.MAX_VALUE;
        this.f1997r = 0;
        this.f1998s = 0;
        this.f2002w = 1.0f;
        this.f2005z = 1.0f;
        this.f2001v = Integer.MAX_VALUE;
        this.f2004y = Integer.MAX_VALUE;
        this.f2000u = 0;
        this.f2003x = 0;
        this.A = -1;
        this.B = 1.0f;
        boolean[] zArr = this.f1976f;
        zArr[0] = true;
        zArr[1] = true;
        this.F = false;
        boolean[] zArr2 = this.S;
        zArr2[0] = false;
        zArr2[1] = false;
        this.f1978g = true;
        int[] iArr3 = this.f1999t;
        iArr3[0] = 0;
        iArr3[1] = 0;
        this.f1980h = -1;
        this.f1982i = -1;
    }

    public final void D() {
        d dVar = this.T;
        if (dVar != null && (dVar instanceof e)) {
            ((e) dVar).getClass();
        }
        ArrayList arrayList = this.R;
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            ((c) arrayList.get(i11)).j();
        }
    }

    public final void E() {
        this.k = false;
        this.f1986l = false;
        this.f1988m = false;
        this.f1990n = false;
        ArrayList arrayList = this.R;
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            c cVar = (c) arrayList.get(i11);
            cVar.f1959c = false;
            cVar.f1958b = 0;
        }
    }

    public void F(ko.h hVar) {
        this.I.k();
        this.J.k();
        this.K.k();
        this.L.k();
        this.M.k();
        this.P.k();
        this.N.k();
        this.O.k();
    }

    public final void I(int i11) {
        this.f1967a0 = i11;
        this.E = i11 > 0;
    }

    public final void J(int i11, int i12) {
        if (this.k) {
            return;
        }
        this.I.l(i11);
        this.K.l(i12);
        this.Y = i11;
        this.U = i12 - i11;
        this.k = true;
    }

    public final void K(int i11, int i12) {
        if (this.f1986l) {
            return;
        }
        this.J.l(i11);
        this.L.l(i12);
        this.Z = i11;
        this.V = i12 - i11;
        if (this.E) {
            this.M.l(i11 + this.f1967a0);
        }
        this.f1986l = true;
    }

    public final void L(int i11) {
        this.V = i11;
        int i12 = this.f1971c0;
        if (i11 < i12) {
            this.V = i12;
        }
    }

    public final void M(int i11) {
        this.f1995p0[0] = i11;
    }

    public final void N(int i11) {
        this.f1995p0[1] = i11;
    }

    public final void O(int i11) {
        this.U = i11;
        int i12 = this.f1969b0;
        if (i11 < i12) {
            this.U = i12;
        }
    }

    public void P(boolean z5, boolean z11) {
        int i11;
        int i12;
        k kVar = this.f1972d;
        boolean z12 = z5 & kVar.f3877g;
        m mVar = this.f1974e;
        boolean z13 = z11 & mVar.f3877g;
        int i13 = kVar.f3878h.f3855g;
        int i14 = mVar.f3878h.f3855g;
        int i15 = kVar.f3879i.f3855g;
        int i16 = mVar.f3879i.f3855g;
        int i17 = i16 - i14;
        if (i15 - i13 < 0 || i17 < 0 || i13 == Integer.MIN_VALUE || i13 == Integer.MAX_VALUE || i14 == Integer.MIN_VALUE || i14 == Integer.MAX_VALUE || i15 == Integer.MIN_VALUE || i15 == Integer.MAX_VALUE || i16 == Integer.MIN_VALUE || i16 == Integer.MAX_VALUE) {
            i15 = 0;
            i16 = 0;
            i13 = 0;
            i14 = 0;
        }
        int i18 = i15 - i13;
        int i19 = i16 - i14;
        if (z12) {
            this.Y = i13;
        }
        if (z13) {
            this.Z = i14;
        }
        if (this.f1979g0 == 8) {
            this.U = 0;
            this.V = 0;
            return;
        }
        int[] iArr = this.f1995p0;
        if (z12) {
            if (iArr[0] == 1 && i18 < (i12 = this.U)) {
                i18 = i12;
            }
            this.U = i18;
            int i21 = this.f1969b0;
            if (i18 < i21) {
                this.U = i21;
            }
        }
        if (z13) {
            if (iArr[1] == 1 && i19 < (i11 = this.V)) {
                i19 = i11;
            }
            this.V = i19;
            int i22 = this.f1971c0;
            if (i19 < i22) {
                this.V = i22;
            }
        }
    }

    public void Q(z.b bVar, boolean z5) {
        int i11;
        int i12;
        m mVar;
        k kVar;
        bVar.getClass();
        int iN = z.b.n(this.I);
        int iN2 = z.b.n(this.J);
        int iN3 = z.b.n(this.K);
        int iN4 = z.b.n(this.L);
        if (z5 && (kVar = this.f1972d) != null) {
            c0.f fVar = kVar.f3878h;
            if (fVar.f3858j) {
                c0.f fVar2 = kVar.f3879i;
                if (fVar2.f3858j) {
                    iN = fVar.f3855g;
                    iN3 = fVar2.f3855g;
                }
            }
        }
        if (z5 && (mVar = this.f1974e) != null) {
            c0.f fVar3 = mVar.f3878h;
            if (fVar3.f3858j) {
                c0.f fVar4 = mVar.f3879i;
                if (fVar4.f3858j) {
                    iN2 = fVar3.f3855g;
                    iN4 = fVar4.f3855g;
                }
            }
        }
        int i13 = iN4 - iN2;
        if (iN3 - iN < 0 || i13 < 0 || iN == Integer.MIN_VALUE || iN == Integer.MAX_VALUE || iN2 == Integer.MIN_VALUE || iN2 == Integer.MAX_VALUE || iN3 == Integer.MIN_VALUE || iN3 == Integer.MAX_VALUE || iN4 == Integer.MIN_VALUE || iN4 == Integer.MAX_VALUE) {
            iN = 0;
            iN2 = 0;
            iN3 = 0;
            iN4 = 0;
        }
        int i14 = iN3 - iN;
        int i15 = iN4 - iN2;
        this.Y = iN;
        this.Z = iN2;
        if (this.f1979g0 == 8) {
            this.U = 0;
            this.V = 0;
            return;
        }
        int[] iArr = this.f1995p0;
        int i16 = iArr[0];
        if (i16 == 1 && i14 < (i12 = this.U)) {
            i14 = i12;
        }
        if (iArr[1] == 1 && i15 < (i11 = this.V)) {
            i15 = i11;
        }
        this.U = i14;
        this.V = i15;
        int i17 = this.f1971c0;
        if (i15 < i17) {
            this.V = i17;
        }
        int i18 = this.f1969b0;
        if (i14 < i18) {
            this.U = i18;
        }
        int i19 = this.f2001v;
        if (i19 > 0 && i16 == 3) {
            this.U = Math.min(this.U, i19);
        }
        int i21 = this.f2004y;
        if (i21 > 0 && iArr[1] == 3) {
            this.V = Math.min(this.V, i21);
        }
        int i22 = this.U;
        if (i14 != i22) {
            this.f1980h = i22;
        }
        int i23 = this.V;
        if (i15 != i23) {
            this.f1982i = i23;
        }
    }

    public final void a(e eVar, z.b bVar, HashSet hashSet, int i11, boolean z5) {
        if (z5) {
            if (!hashSet.contains(this)) {
                return;
            }
            j.b(eVar, bVar, this);
            hashSet.remove(this);
            b(bVar, eVar.W(64));
        }
        if (i11 == 0) {
            HashSet hashSet2 = this.I.f1957a;
            if (hashSet2 != null) {
                Iterator it = hashSet2.iterator();
                while (it.hasNext()) {
                    ((c) it.next()).f1960d.a(eVar, bVar, hashSet, i11, true);
                }
            }
            HashSet hashSet3 = this.K.f1957a;
            if (hashSet3 != null) {
                Iterator it2 = hashSet3.iterator();
                while (it2.hasNext()) {
                    ((c) it2.next()).f1960d.a(eVar, bVar, hashSet, i11, true);
                }
            }
        } else {
            HashSet hashSet4 = this.J.f1957a;
            if (hashSet4 != null) {
                Iterator it3 = hashSet4.iterator();
                while (it3.hasNext()) {
                    ((c) it3.next()).f1960d.a(eVar, bVar, hashSet, i11, true);
                }
            }
            HashSet hashSet5 = this.L.f1957a;
            if (hashSet5 != null) {
                Iterator it4 = hashSet5.iterator();
                while (it4.hasNext()) {
                    ((c) it4.next()).f1960d.a(eVar, bVar, hashSet, i11, true);
                }
            }
            HashSet hashSet6 = this.M.f1957a;
            if (hashSet6 != null) {
                Iterator it5 = hashSet6.iterator();
                while (it5.hasNext()) {
                    ((c) it5.next()).f1960d.a(eVar, bVar, hashSet, i11, true);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:121:0x0213  */
    /* JADX WARN: Code duplicated, block: B:125:0x021d  */
    /* JADX WARN: Code duplicated, block: B:128:0x0226  */
    /* JADX WARN: Code duplicated, block: B:130:0x022c  */
    /* JADX WARN: Code duplicated, block: B:131:0x0237  */
    /* JADX WARN: Code duplicated, block: B:134:0x0243  */
    /* JADX WARN: Code duplicated, block: B:135:0x024d  */
    /* JADX WARN: Code duplicated, block: B:145:0x0277  */
    /* JADX WARN: Code duplicated, block: B:157:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:161:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:164:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:165:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:168:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:170:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:173:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:174:0x02ee  */
    /* JADX WARN: Code duplicated, block: B:177:0x0310  */
    /* JADX WARN: Code duplicated, block: B:179:0x031a  */
    /* JADX WARN: Code duplicated, block: B:183:0x0322  */
    /* JADX WARN: Code duplicated, block: B:187:0x032c  */
    /* JADX WARN: Code duplicated, block: B:249:0x03e9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x006b  */
    /* JADX WARN: Code duplicated, block: B:250:0x03eb A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:255:0x0407 A[PHI: r13
      0x0407: PHI (r13v40 int) = (r13v23 int), (r13v23 int), (r13v37 int), (r13v23 int), (r13v23 int), (r13v23 int), (r13v23 int), (r13v23 int) binds: [B:257:0x0411, B:258:0x0413, B:252:0x03f8, B:239:0x03c9, B:245:0x03d8, B:247:0x03dc, B:248:0x03de, B:244:0x03d3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:257:0x0411 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:258:0x0413 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:268:0x043d  */
    /* JADX WARN: Code duplicated, block: B:26:0x0077  */
    /* JADX WARN: Code duplicated, block: B:272:0x0459  */
    /* JADX WARN: Code duplicated, block: B:274:0x045f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:276:0x0464  */
    /* JADX WARN: Code duplicated, block: B:279:0x046a  */
    /* JADX WARN: Code duplicated, block: B:284:0x047b  */
    /* JADX WARN: Code duplicated, block: B:287:0x0486  */
    /* JADX WARN: Code duplicated, block: B:290:0x048d  */
    /* JADX WARN: Code duplicated, block: B:292:0x0491  */
    /* JADX WARN: Code duplicated, block: B:295:0x04b7  */
    /* JADX WARN: Code duplicated, block: B:314:0x0503  */
    /* JADX WARN: Code duplicated, block: B:330:0x05a8  */
    /* JADX WARN: Code duplicated, block: B:346:0x0608  */
    /* JADX WARN: Code duplicated, block: B:349:0x0620  */
    /* JADX WARN: Code duplicated, block: B:352:0x0625  */
    /* JADX WARN: Code duplicated, block: B:389:0x06e8  */
    /* JADX WARN: Code duplicated, block: B:38:0x009b  */
    /* JADX WARN: Code duplicated, block: B:391:0x06ee  */
    /* JADX WARN: Code duplicated, block: B:393:0x06f6  */
    /* JADX WARN: Code duplicated, block: B:394:0x071f  */
    /* JADX WARN: Code duplicated, block: B:397:0x074d  */
    /* JADX WARN: Code duplicated, block: B:400:0x0092 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x00a5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:44:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:46:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:50:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:54:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:57:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:61:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:64:0x0106  */
    /* JADX WARN: Code duplicated, block: B:67:0x0118  */
    /* JADX WARN: Code duplicated, block: B:71:0x0128  */
    /* JADX WARN: Code duplicated, block: B:75:0x0132  */
    /* JADX WARN: Code duplicated, block: B:79:0x014a  */
    /* JADX WARN: Code duplicated, block: B:82:0x0155  */
    /* JADX WARN: Code duplicated, block: B:86:0x016d  */
    /* JADX WARN: Code duplicated, block: B:89:0x0178  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v9, types: [boolean] */
    /* JADX WARN: Type inference failed for: r17v14, types: [boolean] */
    /* JADX WARN: Type inference failed for: r17v15, types: [boolean] */
    /* JADX WARN: Type inference failed for: r18v10, types: [boolean] */
    /* JADX WARN: Type inference failed for: r18v11 */
    /* JADX WARN: Type inference failed for: r18v32 */
    /* JADX WARN: Type inference failed for: r27v3 */
    /* JADX WARN: Type inference failed for: r27v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r27v6 */
    /* JADX WARN: Type inference failed for: r27v7 */
    /* JADX WARN: Type inference failed for: r27v8 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v19, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r4v20, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v21, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v42 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r58v0, types: [b0.d] */
    public void b(z.b bVar, boolean z5) {
        int i11;
        int i12;
        int i13;
        int i14;
        boolean[] zArr;
        int i15;
        int i16;
        boolean z11;
        HashSet hashSet;
        d dVar;
        e eVar;
        WeakReference weakReference;
        WeakReference weakReference2;
        d dVar2;
        e eVar2;
        WeakReference weakReference3;
        WeakReference weakReference4;
        boolean[] zArr2;
        c cVar;
        boolean[] zArr3;
        boolean z12;
        boolean z13;
        int i17;
        int i18;
        int i19;
        int i21;
        int i22;
        int[] iArr;
        int i23;
        boolean z14;
        int i24;
        boolean z15;
        float f10;
        int i25;
        int i26;
        c cVar2;
        int i27;
        int i28;
        int i29;
        boolean z16;
        int i31;
        boolean z17;
        boolean z18;
        c cVar3;
        int i32;
        c cVar4;
        z.e eVar3;
        z.e eVar4;
        z.e eVar5;
        boolean z19;
        ?? r11;
        ?? r12;
        int i33;
        z.e eVar6;
        z.e eVar7;
        z.e eVar8;
        int i34;
        int i35;
        boolean z21;
        int i36;
        z.e eVar9;
        ?? r27;
        m mVar;
        boolean z22;
        k kVar;
        int i37;
        int i38;
        boolean zX;
        int i39;
        boolean zY;
        k kVar2;
        m mVar2;
        boolean z23;
        ArrayList arrayList;
        int size;
        int i41;
        HashSet hashSet2;
        z.b bVar2 = bVar;
        c cVar5 = this.I;
        z.e eVarK = bVar2.k(cVar5);
        c cVar6 = this.K;
        z.e eVarK2 = bVar2.k(cVar6);
        c cVar7 = this.J;
        z.e eVarK3 = bVar2.k(cVar7);
        c cVar8 = this.L;
        z.e eVarK4 = bVar2.k(cVar8);
        c cVar9 = this.M;
        z.e eVarK5 = bVar2.k(cVar9);
        d dVar3 = this.T;
        if (dVar3 != null) {
            int[] iArr2 = dVar3.f1995p0;
            i11 = 0;
            i13 = iArr2[0] == 2 ? 1 : 0;
            int i42 = iArr2[1] == 2 ? 1 : 0;
            int i43 = this.f1996q;
            if (i43 != 1) {
                if (i43 == 2) {
                    i13 = 0;
                } else if (i43 != 3) {
                }
                i12 = i42;
            } else {
                i12 = 0;
            }
            i14 = this.f1979g0;
            zArr = this.S;
            i15 = i12;
            if (i14 == 8) {
                arrayList = this.R;
                size = arrayList.size();
                i16 = i13;
                i41 = i11;
                while (true) {
                    if (i41 < size) {
                        if (!zArr[i11] || zArr[1]) {
                            break;
                            break;
                        }
                        return;
                    }
                    int i44 = size;
                    hashSet2 = ((c) arrayList.get(i41)).f1957a;
                    if (hashSet2 != null && hashSet2.size() > 0) {
                        break;
                    }
                    i41++;
                    size = i44;
                }
            } else {
                i16 = i13;
            }
            z11 = this.k;
            if (z11 || this.f1986l) {
                if (z11) {
                    bVar2.d(eVarK, this.Y);
                    bVar2.d(eVarK2, this.Y + this.U);
                    if (i16 != 0 && (dVar2 = this.T) != null) {
                        eVar2 = (e) dVar2;
                        weakReference3 = eVar2.H0;
                        if (weakReference3 != null || weakReference3.get() == null || cVar5.d() > ((c) eVar2.H0.get()).d()) {
                            eVar2.H0 = new WeakReference(cVar5);
                        }
                        weakReference4 = eVar2.J0;
                        if (weakReference4 != null || weakReference4.get() == null || cVar6.d() > ((c) eVar2.J0.get()).d()) {
                            eVar2.J0 = new WeakReference(cVar6);
                        }
                    }
                }
                if (this.f1986l) {
                    bVar2.d(eVarK3, this.Z);
                    bVar2.d(eVarK4, this.Z + this.V);
                    hashSet = cVar9.f1957a;
                    if (hashSet != null && hashSet.size() > 0) {
                        bVar2.d(eVarK5, this.Z + this.f1967a0);
                    }
                    if (i15 != 0 && (dVar = this.T) != null) {
                        eVar = (e) dVar;
                        weakReference = eVar.G0;
                        if (weakReference != null || weakReference.get() == null || cVar7.d() > ((c) eVar.G0.get()).d()) {
                            eVar.G0 = new WeakReference(cVar7);
                        }
                        weakReference2 = eVar.I0;
                        if (weakReference2 != null || weakReference2.get() == null || cVar8.d() > ((c) eVar.I0.get()).d()) {
                            eVar.I0 = new WeakReference(cVar8);
                        }
                    }
                }
                if (this.k && this.f1986l) {
                    ?? r13 = i11;
                    this.k = r13;
                    this.f1986l = r13;
                    return;
                }
            }
            zArr2 = this.f1976f;
            if (z5 || (kVar2 = this.f1972d) == null || (mVar2 = this.f1974e) == null) {
                cVar = cVar9;
                zArr3 = zArr2;
            } else {
                cVar = cVar9;
                c0.f fVar = kVar2.f3878h;
                zArr3 = zArr2;
                if (fVar.f3858j && kVar2.f3879i.f3858j && mVar2.f3878h.f3858j && mVar2.f3879i.f3858j) {
                    bVar2.d(eVarK, fVar.f3855g);
                    bVar2.d(eVarK2, this.f1972d.f3879i.f3855g);
                    bVar2.d(eVarK3, this.f1974e.f3878h.f3855g);
                    bVar2.d(eVarK4, this.f1974e.f3879i.f3855g);
                    bVar2.d(eVarK5, this.f1974e.k.f3855g);
                    if (this.T == null) {
                        z23 = false;
                    } else {
                        if (i16 != 0 && zArr3[0] && !x()) {
                            bVar2.f(bVar2.k(this.T.K), eVarK2, 0, 8);
                        }
                        if (i15 == 0 || !zArr3[1] || y()) {
                            z23 = false;
                        } else {
                            z23 = false;
                            bVar2.f(bVar2.k(this.T.L), eVarK4, 0, 8);
                        }
                    }
                    this.k = z23;
                    this.f1986l = z23;
                    return;
                }
            }
            if (this.T != null) {
                if (w(0)) {
                    ((e) this.T).R(this, 0);
                    zX = true;
                    i39 = 1;
                } else {
                    zX = x();
                    i39 = 1;
                }
                if (w(i39)) {
                    ((e) this.T).R(this, i39);
                    zY = true;
                } else {
                    zY = y();
                }
                if (zX && i16 != 0 && this.f1979g0 != 8 && cVar5.f1962f == null && cVar6.f1962f == null) {
                    bVar2.f(bVar2.k(this.T.K), eVarK2, 0, 1);
                }
                if (!zY && i15 != 0 && this.f1979g0 != 8 && cVar7.f1962f == null && cVar8.f1962f == null && cVar == null) {
                    bVar2.f(bVar2.k(this.T.L), eVarK4, 0, 1);
                }
                z13 = zY;
                z12 = zX;
            } else {
                cVar5 = cVar5;
                z12 = false;
                z13 = false;
            }
            i17 = this.U;
            i18 = this.f1969b0;
            if (i17 >= i18) {
                i18 = i17;
            }
            i19 = this.V;
            i21 = this.f1971c0;
            if (i19 < i21) {
                i22 = i21;
            } else {
                i22 = i19;
            }
            iArr = this.f1995p0;
            i23 = iArr[0];
            if (i23 != 3) {
                z14 = true;
            } else {
                z14 = false;
            }
            i24 = iArr[1];
            if (i24 != 3) {
                z15 = true;
            } else {
                z15 = false;
            }
            int i45 = this.X;
            this.A = i45;
            f10 = this.W;
            this.B = f10;
            i25 = this.f1997r;
            i26 = this.f1998s;
            if (f10 > 0.0f) {
                cVar2 = cVar8;
                if (this.f1979g0 != 8) {
                    if (i23 == 3 || i25 != 0) {
                        i28 = i25;
                    } else {
                        i28 = 3;
                    }
                    if (i24 == 3 || i26 != 0) {
                        i38 = i26;
                    } else {
                        i38 = 3;
                    }
                    if (i23 == 3 || i24 != 3 || i28 != 3 || i38 != 3) {
                        if (i23 != 3 && i28 == 3) {
                            this.A = 0;
                            i18 = (int) (f10 * i19);
                            if (i24 != 3) {
                                cVar = cVar;
                                i27 = i22;
                                i28 = 4;
                                z16 = false;
                            }
                            i29 = i38;
                            int[] iArr3 = this.f1999t;
                            iArr3[0] = i28;
                            iArr3[1] = i29;
                            if (z16) {
                                int i46 = this.A;
                                i31 = -1;
                                if (i46 != 0) {
                                }
                                if (z16) {
                                    z17 = false;
                                } else {
                                    z17 = false;
                                }
                                if (iArr[0] == 2) {
                                    z18 = false;
                                } else {
                                    z18 = false;
                                }
                                if (z18) {
                                    i18 = 0;
                                }
                                cVar3 = this.P;
                                boolean z24 = !cVar3.h();
                                char c8 = '\b';
                                boolean z25 = zArr[0];
                                boolean z26 = zArr[1];
                                i32 = this.f1992o;
                                int[] iArr4 = this.C;
                                if (i32 != 2) {
                                    cVar4 = cVar;
                                    eVar3 = eVarK;
                                    eVar4 = eVarK2;
                                    eVar5 = eVarK5;
                                    z19 = z12;
                                    r11 = i16;
                                    r12 = i15;
                                    i33 = i28;
                                } else {
                                    cVar4 = cVar;
                                    eVar3 = eVarK;
                                    eVar4 = eVarK2;
                                    eVar5 = eVarK5;
                                    z19 = z12;
                                    r11 = i16;
                                    r12 = i15;
                                    i33 = i28;
                                }
                                if (z5) {
                                    eVar6 = eVarK3;
                                    eVar7 = eVarK4;
                                    eVar8 = eVar5;
                                    i34 = 0;
                                    i35 = 8;
                                    z21 = true;
                                    i36 = 1;
                                } else {
                                    eVar6 = eVarK3;
                                    eVar7 = eVarK4;
                                    eVar8 = eVar5;
                                    i34 = 0;
                                    i35 = 8;
                                    z21 = true;
                                    i36 = 1;
                                }
                                if (this.f1994p == 2) {
                                    i36 = i34;
                                }
                                if (i36 != 0) {
                                    eVar9 = eVar6;
                                } else {
                                    eVar9 = eVar6;
                                }
                                if (z16) {
                                    if (this.A == 1) {
                                        float f11 = this.B;
                                        z.a aVarL = bVar2.l();
                                        aVarL.f47294d.m(eVar7, -1.0f);
                                        aVarL.f47294d.m(eVar9, 1.0f);
                                        aVarL.f47294d.m(eVar4, f11);
                                        aVarL.f47294d.m(eVar3, -f11);
                                        bVar2.c(aVarL);
                                    } else {
                                        float f12 = this.B;
                                        z.a aVarL2 = bVar2.l();
                                        aVarL2.f47294d.m(eVar4, -1.0f);
                                        aVarL2.f47294d.m(eVar3, 1.0f);
                                        aVarL2.f47294d.m(eVar7, f12);
                                        aVarL2.f47294d.m(eVar9, -f12);
                                        bVar2.c(aVarL2);
                                    }
                                }
                                if (cVar3.h()) {
                                    d dVar4 = cVar3.f1962f.f1960d;
                                    float radians = (float) Math.toRadians(this.D + 90.0f);
                                    int iE = cVar3.e();
                                    z.e eVarK6 = bVar2.k(i(2));
                                    z.e eVarK7 = bVar2.k(i(3));
                                    z.e eVarK8 = bVar2.k(i(4));
                                    z.e eVarK9 = bVar2.k(i(5));
                                    z.e eVarK10 = bVar2.k(dVar4.i(2));
                                    z.e eVarK11 = bVar2.k(dVar4.i(3));
                                    z.e eVarK12 = bVar2.k(dVar4.i(4));
                                    z.e eVarK13 = bVar2.k(dVar4.i(5));
                                    z.a aVarL3 = bVar2.l();
                                    double d11 = radians;
                                    double dSin = Math.sin(d11);
                                    double d12 = iE;
                                    aVarL3.f47294d.m(eVarK11, 0.5f);
                                    aVarL3.f47294d.m(eVarK13, 0.5f);
                                    aVarL3.f47294d.m(eVarK7, -0.5f);
                                    aVarL3.f47294d.m(eVarK9, -0.5f);
                                    aVarL3.f47292b = -((float) (dSin * d12));
                                    bVar2.c(aVarL3);
                                    z.a aVarL4 = bVar2.l();
                                    float fCos = (float) (Math.cos(d11) * d12);
                                    aVarL4.f47294d.m(eVarK10, 0.5f);
                                    aVarL4.f47294d.m(eVarK12, 0.5f);
                                    aVarL4.f47294d.m(eVarK6, -0.5f);
                                    aVarL4.f47294d.m(eVarK8, -0.5f);
                                    aVarL4.f47292b = -fCos;
                                    bVar2.c(aVarL4);
                                }
                                this.k = false;
                                this.f1986l = false;
                            }
                            i31 = -1;
                            if (z16) {
                                z17 = false;
                            } else {
                                z17 = false;
                            }
                            if (iArr[0] == 2) {
                                z18 = false;
                            } else {
                                z18 = false;
                            }
                            if (z18) {
                                i18 = 0;
                            }
                            cVar3 = this.P;
                            boolean z27 = !cVar3.h();
                            char c11 = '\b';
                            boolean z28 = zArr[0];
                            boolean z29 = zArr[1];
                            i32 = this.f1992o;
                            int[] iArr5 = this.C;
                            if (i32 != 2) {
                                cVar4 = cVar;
                                eVar3 = eVarK;
                                eVar4 = eVarK2;
                                eVar5 = eVarK5;
                                z19 = z12;
                                r11 = i16;
                                r12 = i15;
                                i33 = i28;
                            } else {
                                cVar4 = cVar;
                                eVar3 = eVarK;
                                eVar4 = eVarK2;
                                eVar5 = eVarK5;
                                z19 = z12;
                                r11 = i16;
                                r12 = i15;
                                i33 = i28;
                            }
                            if (z5) {
                                eVar6 = eVarK3;
                                eVar7 = eVarK4;
                                eVar8 = eVar5;
                                i34 = 0;
                                i35 = 8;
                                z21 = true;
                                i36 = 1;
                            } else {
                                eVar6 = eVarK3;
                                eVar7 = eVarK4;
                                eVar8 = eVar5;
                                i34 = 0;
                                i35 = 8;
                                z21 = true;
                                i36 = 1;
                            }
                            if (this.f1994p == 2) {
                                i36 = i34;
                            }
                            if (i36 != 0) {
                                eVar9 = eVar6;
                            } else {
                                eVar9 = eVar6;
                            }
                            if (z16) {
                                if (this.A == 1) {
                                    float f13 = this.B;
                                    z.a aVarL5 = bVar2.l();
                                    aVarL5.f47294d.m(eVar7, -1.0f);
                                    aVarL5.f47294d.m(eVar9, 1.0f);
                                    aVarL5.f47294d.m(eVar4, f13);
                                    aVarL5.f47294d.m(eVar3, -f13);
                                    bVar2.c(aVarL5);
                                } else {
                                    float f14 = this.B;
                                    z.a aVarL6 = bVar2.l();
                                    aVarL6.f47294d.m(eVar4, -1.0f);
                                    aVarL6.f47294d.m(eVar3, 1.0f);
                                    aVarL6.f47294d.m(eVar7, f14);
                                    aVarL6.f47294d.m(eVar9, -f14);
                                    bVar2.c(aVarL6);
                                }
                            }
                            if (cVar3.h()) {
                                d dVar5 = cVar3.f1962f.f1960d;
                                float radians2 = (float) Math.toRadians(this.D + 90.0f);
                                int iE2 = cVar3.e();
                                z.e eVarK14 = bVar2.k(i(2));
                                z.e eVarK15 = bVar2.k(i(3));
                                z.e eVarK16 = bVar2.k(i(4));
                                z.e eVarK17 = bVar2.k(i(5));
                                z.e eVarK18 = bVar2.k(dVar5.i(2));
                                z.e eVarK19 = bVar2.k(dVar5.i(3));
                                z.e eVarK110 = bVar2.k(dVar5.i(4));
                                z.e eVarK111 = bVar2.k(dVar5.i(5));
                                z.a aVarL7 = bVar2.l();
                                double d13 = radians2;
                                double dSin2 = Math.sin(d13);
                                double d14 = iE2;
                                aVarL7.f47294d.m(eVarK19, 0.5f);
                                aVarL7.f47294d.m(eVarK111, 0.5f);
                                aVarL7.f47294d.m(eVarK15, -0.5f);
                                aVarL7.f47294d.m(eVarK17, -0.5f);
                                aVarL7.f47292b = -((float) (dSin2 * d14));
                                bVar2.c(aVarL7);
                                z.a aVarL8 = bVar2.l();
                                float fCos2 = (float) (Math.cos(d13) * d14);
                                aVarL8.f47294d.m(eVarK18, 0.5f);
                                aVarL8.f47294d.m(eVarK110, 0.5f);
                                aVarL8.f47294d.m(eVarK14, -0.5f);
                                aVarL8.f47294d.m(eVarK16, -0.5f);
                                aVarL8.f47292b = -fCos2;
                                bVar2.c(aVarL8);
                            }
                            this.k = false;
                            this.f1986l = false;
                        }
                        if (i24 != 3 && i38 == 3) {
                            this.A = 1;
                            if (i45 == -1) {
                                this.B = 1.0f / f10;
                            }
                            i27 = (int) (this.B * i17);
                            if (i23 != 3) {
                                i28 = i28;
                                i29 = 4;
                            }
                        }
                        z16 = true;
                        i29 = i38;
                        int[] iArr6 = this.f1999t;
                        iArr6[0] = i28;
                        iArr6[1] = i29;
                        if (z16) {
                            int i47 = this.A;
                            i31 = -1;
                            boolean z31 = i47 != 0 || i47 == -1;
                            if (z16 || !((i37 = this.A) == 1 || i37 == i31)) {
                                z17 = false;
                            } else {
                                z17 = true;
                            }
                            if (iArr[0] == 2 || !(this instanceof e)) {
                                z18 = false;
                            } else {
                                z18 = true;
                            }
                            if (z18) {
                                i18 = 0;
                            }
                            cVar3 = this.P;
                            boolean z210 = !cVar3.h();
                            char c12 = '\b';
                            boolean z211 = zArr[0];
                            boolean z212 = zArr[1];
                            i32 = this.f1992o;
                            int[] iArr7 = this.C;
                            if (i32 != 2 || this.k) {
                                cVar4 = cVar;
                                eVar3 = eVarK;
                                eVar4 = eVarK2;
                                eVar5 = eVarK5;
                                z19 = z12;
                                r11 = i16;
                                r12 = i15;
                                i33 = i28;
                            } else {
                                if (z5 && (kVar = this.f1972d) != null) {
                                    c0.f fVar2 = kVar.f3878h;
                                    if (fVar2.f3858j && kVar.f3879i.f3858j) {
                                        if (z5) {
                                            bVar2.d(eVarK, fVar2.f3855g);
                                            bVar2.d(eVarK2, this.f1972d.f3879i.f3855g);
                                            if (this.T != null && i16 != 0 && zArr3[0] && !x()) {
                                                bVar2.f(bVar2.k(this.T.K), eVarK2, 0, 8);
                                            }
                                        }
                                        cVar4 = cVar;
                                        eVar3 = eVarK;
                                        eVar4 = eVarK2;
                                        eVar5 = eVarK5;
                                        z19 = z12;
                                        r11 = i16;
                                        r12 = i15;
                                        i33 = i28;
                                    } else {
                                        c12 = '\b';
                                    }
                                }
                                d dVar6 = this.T;
                                z.e eVarK20 = dVar6 != null ? bVar2.k(dVar6.K) : null;
                                d dVar7 = this.T;
                                z.e eVarK21 = dVar7 != null ? bVar2.k(dVar7.I) : null;
                                ?? r14 = i16;
                                i33 = i28;
                                z19 = z12;
                                boolean z32 = z31;
                                eVar3 = eVarK;
                                ?? r15 = i15;
                                eVar4 = eVarK2;
                                cVar4 = cVar;
                                eVar5 = eVarK5;
                                bVar2 = bVar;
                                d(bVar2, true, r14, r15, zArr3[0], eVarK21, eVarK20, iArr[0], z18, this.I, this.K, this.Y, i18, this.f1969b0, iArr7[0], this.f1973d0, z32, iArr[1] == 3, z19, z13, z211, i33, i29, this.f2000u, this.f2001v, this.f2002w, z210);
                                r11 = r14;
                                r12 = r15;
                            }
                            if (z5 || (mVar = this.f1974e) == null) {
                                eVar6 = eVarK3;
                                eVar7 = eVarK4;
                                eVar8 = eVar5;
                                i34 = 0;
                                i35 = 8;
                                z21 = true;
                                i36 = 1;
                            } else {
                                c0.f fVar3 = mVar.f3878h;
                                if (fVar3.f3858j && mVar.f3879i.f3858j) {
                                    int i48 = fVar3.f3855g;
                                    eVar6 = eVarK3;
                                    bVar2.d(eVar6, i48);
                                    eVar7 = eVarK4;
                                    bVar2.d(eVar7, this.f1974e.f3879i.f3855g);
                                    eVar8 = eVar5;
                                    bVar2.d(eVar8, this.f1974e.k.f3855g);
                                    d dVar8 = this.T;
                                    if (dVar8 == null || z13 || r12 == 0) {
                                        i34 = 0;
                                        i35 = 8;
                                        z22 = true;
                                    } else {
                                        z22 = true;
                                        z22 = true;
                                        if (zArr3[1]) {
                                            i34 = 0;
                                            i35 = 8;
                                            bVar2.f(bVar2.k(dVar8.L), eVar7, 0, 8);
                                        } else {
                                            i34 = 0;
                                            i35 = 8;
                                        }
                                    }
                                    i36 = i34;
                                    z21 = z22;
                                } else {
                                    eVar6 = eVarK3;
                                    eVar7 = eVarK4;
                                    eVar8 = eVar5;
                                    i34 = 0;
                                    i35 = 8;
                                    z21 = true;
                                    i36 = 1;
                                }
                            }
                            if (this.f1994p == 2) {
                                i36 = i34;
                            }
                            if (i36 != 0 || this.f1986l) {
                                eVar9 = eVar6;
                            } else {
                                int i49 = (iArr[z21 ? 1 : 0] == 2 && (this instanceof e)) ? z21 ? 1 : 0 : i34;
                                int i51 = i49 != 0 ? i34 : i27;
                                d dVar9 = this.T;
                                z.e eVarK22 = dVar9 != null ? bVar2.k(dVar9.L) : null;
                                d dVar10 = this.T;
                                z.e eVarK23 = dVar10 != null ? bVar2.k(dVar10.J) : null;
                                int i52 = this.f1967a0;
                                if (i52 > 0 || this.f1979g0 == i35) {
                                    r27 = z210;
                                    c cVar10 = cVar4;
                                    if (cVar10.f1962f != null) {
                                        bVar2.e(eVar8, eVar6, i52, i35);
                                        bVar2.e(eVar8, bVar2.k(cVar10.f1962f), cVar10.e(), i35);
                                        if (r12 != 0) {
                                            bVar2.f(eVarK22, bVar2.k(cVar2), i34, 5);
                                        }
                                        r27 = i34;
                                    } else if (this.f1979g0 == i35) {
                                        bVar2.e(eVar8, eVar6, cVar10.e(), i35);
                                        r27 = z210;
                                    } else {
                                        bVar2.e(eVar8, eVar6, i52, i35);
                                        r27 = z210;
                                    }
                                }
                                r27 = z210;
                                boolean z33 = zArr3[z21 ? 1 : 0];
                                int i53 = i34;
                                int i54 = iArr[z21 ? 1 : 0];
                                int i55 = this.Z;
                                int i56 = this.f1971c0;
                                int i57 = iArr7[z21 ? 1 : 0];
                                float f15 = this.f1975e0;
                                int i58 = iArr[i53];
                                boolean z34 = z21 ? 1 : 0;
                                ?? r18 = z21;
                                if (i58 != 3) {
                                    r18 = i53;
                                }
                                eVar9 = eVar6;
                                bVar2 = bVar;
                                d(bVar2, false, r12, r11, z33, eVarK23, eVarK22, i54, i49, this.J, this.L, i55, i51, i56, i57, f15, z17, r18, z13, z19, z212, i29, i33, this.f2003x, this.f2004y, this.f2005z, r27);
                            }
                            if (z16) {
                                if (this.A == 1) {
                                    float f16 = this.B;
                                    z.a aVarL9 = bVar2.l();
                                    aVarL9.f47294d.m(eVar7, -1.0f);
                                    aVarL9.f47294d.m(eVar9, 1.0f);
                                    aVarL9.f47294d.m(eVar4, f16);
                                    aVarL9.f47294d.m(eVar3, -f16);
                                    bVar2.c(aVarL9);
                                } else {
                                    float f17 = this.B;
                                    z.a aVarL10 = bVar2.l();
                                    aVarL10.f47294d.m(eVar4, -1.0f);
                                    aVarL10.f47294d.m(eVar3, 1.0f);
                                    aVarL10.f47294d.m(eVar7, f17);
                                    aVarL10.f47294d.m(eVar9, -f17);
                                    bVar2.c(aVarL10);
                                }
                            }
                            if (cVar3.h()) {
                                d dVar11 = cVar3.f1962f.f1960d;
                                float radians3 = (float) Math.toRadians(this.D + 90.0f);
                                int iE3 = cVar3.e();
                                z.e eVarK112 = bVar2.k(i(2));
                                z.e eVarK113 = bVar2.k(i(3));
                                z.e eVarK114 = bVar2.k(i(4));
                                z.e eVarK115 = bVar2.k(i(5));
                                z.e eVarK116 = bVar2.k(dVar11.i(2));
                                z.e eVarK117 = bVar2.k(dVar11.i(3));
                                z.e eVarK118 = bVar2.k(dVar11.i(4));
                                z.e eVarK119 = bVar2.k(dVar11.i(5));
                                z.a aVarL11 = bVar2.l();
                                double d15 = radians3;
                                double dSin3 = Math.sin(d15);
                                double d16 = iE3;
                                aVarL11.f47294d.m(eVarK117, 0.5f);
                                aVarL11.f47294d.m(eVarK119, 0.5f);
                                aVarL11.f47294d.m(eVarK113, -0.5f);
                                aVarL11.f47294d.m(eVarK115, -0.5f);
                                aVarL11.f47292b = -((float) (dSin3 * d16));
                                bVar2.c(aVarL11);
                                z.a aVarL12 = bVar2.l();
                                float fCos3 = (float) (Math.cos(d15) * d16);
                                aVarL12.f47294d.m(eVarK116, 0.5f);
                                aVarL12.f47294d.m(eVarK118, 0.5f);
                                aVarL12.f47294d.m(eVarK112, -0.5f);
                                aVarL12.f47294d.m(eVarK114, -0.5f);
                                aVarL12.f47292b = -fCos3;
                                bVar2.c(aVarL12);
                            }
                            this.k = false;
                            this.f1986l = false;
                        }
                        i31 = -1;
                        if (z16) {
                            z17 = false;
                        } else {
                            z17 = false;
                        }
                        if (iArr[0] == 2) {
                            z18 = false;
                        } else {
                            z18 = false;
                        }
                        if (z18) {
                            i18 = 0;
                        }
                        cVar3 = this.P;
                        boolean z213 = !cVar3.h();
                        char c13 = '\b';
                        boolean z214 = zArr[0];
                        boolean z215 = zArr[1];
                        i32 = this.f1992o;
                        int[] iArr8 = this.C;
                        if (i32 != 2) {
                            cVar4 = cVar;
                            eVar3 = eVarK;
                            eVar4 = eVarK2;
                            eVar5 = eVarK5;
                            z19 = z12;
                            r11 = i16;
                            r12 = i15;
                            i33 = i28;
                        } else {
                            cVar4 = cVar;
                            eVar3 = eVarK;
                            eVar4 = eVarK2;
                            eVar5 = eVarK5;
                            z19 = z12;
                            r11 = i16;
                            r12 = i15;
                            i33 = i28;
                        }
                        if (z5) {
                            eVar6 = eVarK3;
                            eVar7 = eVarK4;
                            eVar8 = eVar5;
                            i34 = 0;
                            i35 = 8;
                            z21 = true;
                            i36 = 1;
                        } else {
                            eVar6 = eVarK3;
                            eVar7 = eVarK4;
                            eVar8 = eVar5;
                            i34 = 0;
                            i35 = 8;
                            z21 = true;
                            i36 = 1;
                        }
                        if (this.f1994p == 2) {
                            i36 = i34;
                        }
                        if (i36 != 0) {
                            eVar9 = eVar6;
                        } else {
                            eVar9 = eVar6;
                        }
                        if (z16) {
                            if (this.A == 1) {
                                float f18 = this.B;
                                z.a aVarL13 = bVar2.l();
                                aVarL13.f47294d.m(eVar7, -1.0f);
                                aVarL13.f47294d.m(eVar9, 1.0f);
                                aVarL13.f47294d.m(eVar4, f18);
                                aVarL13.f47294d.m(eVar3, -f18);
                                bVar2.c(aVarL13);
                            } else {
                                float f19 = this.B;
                                z.a aVarL14 = bVar2.l();
                                aVarL14.f47294d.m(eVar4, -1.0f);
                                aVarL14.f47294d.m(eVar3, 1.0f);
                                aVarL14.f47294d.m(eVar7, f19);
                                aVarL14.f47294d.m(eVar9, -f19);
                                bVar2.c(aVarL14);
                            }
                        }
                        if (cVar3.h()) {
                            d dVar12 = cVar3.f1962f.f1960d;
                            float radians4 = (float) Math.toRadians(this.D + 90.0f);
                            int iE4 = cVar3.e();
                            z.e eVarK1110 = bVar2.k(i(2));
                            z.e eVarK1111 = bVar2.k(i(3));
                            z.e eVarK1112 = bVar2.k(i(4));
                            z.e eVarK1113 = bVar2.k(i(5));
                            z.e eVarK1114 = bVar2.k(dVar12.i(2));
                            z.e eVarK1115 = bVar2.k(dVar12.i(3));
                            z.e eVarK1116 = bVar2.k(dVar12.i(4));
                            z.e eVarK1117 = bVar2.k(dVar12.i(5));
                            z.a aVarL15 = bVar2.l();
                            double d17 = radians4;
                            double dSin4 = Math.sin(d17);
                            double d18 = iE4;
                            aVarL15.f47294d.m(eVarK1115, 0.5f);
                            aVarL15.f47294d.m(eVarK1117, 0.5f);
                            aVarL15.f47294d.m(eVarK1111, -0.5f);
                            aVarL15.f47294d.m(eVarK1113, -0.5f);
                            aVarL15.f47292b = -((float) (dSin4 * d18));
                            bVar2.c(aVarL15);
                            z.a aVarL16 = bVar2.l();
                            float fCos4 = (float) (Math.cos(d17) * d18);
                            aVarL16.f47294d.m(eVarK1114, 0.5f);
                            aVarL16.f47294d.m(eVarK1116, 0.5f);
                            aVarL16.f47294d.m(eVarK1110, -0.5f);
                            aVarL16.f47294d.m(eVarK1112, -0.5f);
                            aVarL16.f47292b = -fCos4;
                            bVar2.c(aVarL16);
                        }
                        this.k = false;
                        this.f1986l = false;
                    }
                    if (i45 == -1) {
                        if (z14 && !z15) {
                            this.A = 0;
                        } else if (!z14 && z15) {
                            this.A = 1;
                            if (i45 == -1) {
                                this.B = 1.0f / f10;
                            }
                        }
                    }
                    if (this.A == 0 && (!cVar7.h() || !cVar2.h())) {
                        this.A = 1;
                    } else if (this.A == 1 && (!cVar5.h() || !cVar6.h())) {
                        this.A = 0;
                    }
                    if (this.A == -1 && (!cVar7.h() || !cVar2.h() || !cVar5.h() || !cVar6.h())) {
                        if (cVar7.h() && cVar2.h()) {
                            this.A = 0;
                        } else if (cVar5.h() && cVar6.h()) {
                            this.B = 1.0f / this.B;
                            this.A = 1;
                        }
                    }
                    if (this.A == -1) {
                        int i59 = this.f2000u;
                        if (i59 > 0 && this.f2003x == 0) {
                            this.A = 0;
                        } else if (i59 == 0 && this.f2003x > 0) {
                            this.B = 1.0f / this.B;
                            this.A = 1;
                        }
                    }
                    i27 = i22;
                    z16 = true;
                    i29 = i38;
                    int[] iArr9 = this.f1999t;
                    iArr9[0] = i28;
                    iArr9[1] = i29;
                    if (z16) {
                        int i410 = this.A;
                        i31 = -1;
                        if (i410 != 0) {
                        }
                        if (z16) {
                            z17 = false;
                        } else {
                            z17 = false;
                        }
                        if (iArr[0] == 2) {
                            z18 = false;
                        } else {
                            z18 = false;
                        }
                        if (z18) {
                            i18 = 0;
                        }
                        cVar3 = this.P;
                        boolean z216 = !cVar3.h();
                        char c14 = '\b';
                        boolean z217 = zArr[0];
                        boolean z218 = zArr[1];
                        i32 = this.f1992o;
                        int[] iArr10 = this.C;
                        if (i32 != 2) {
                            cVar4 = cVar;
                            eVar3 = eVarK;
                            eVar4 = eVarK2;
                            eVar5 = eVarK5;
                            z19 = z12;
                            r11 = i16;
                            r12 = i15;
                            i33 = i28;
                        } else {
                            cVar4 = cVar;
                            eVar3 = eVarK;
                            eVar4 = eVarK2;
                            eVar5 = eVarK5;
                            z19 = z12;
                            r11 = i16;
                            r12 = i15;
                            i33 = i28;
                        }
                        if (z5) {
                            eVar6 = eVarK3;
                            eVar7 = eVarK4;
                            eVar8 = eVar5;
                            i34 = 0;
                            i35 = 8;
                            z21 = true;
                            i36 = 1;
                        } else {
                            eVar6 = eVarK3;
                            eVar7 = eVarK4;
                            eVar8 = eVar5;
                            i34 = 0;
                            i35 = 8;
                            z21 = true;
                            i36 = 1;
                        }
                        if (this.f1994p == 2) {
                            i36 = i34;
                        }
                        if (i36 != 0) {
                            eVar9 = eVar6;
                        } else {
                            eVar9 = eVar6;
                        }
                        if (z16) {
                            if (this.A == 1) {
                                float f110 = this.B;
                                z.a aVarL17 = bVar2.l();
                                aVarL17.f47294d.m(eVar7, -1.0f);
                                aVarL17.f47294d.m(eVar9, 1.0f);
                                aVarL17.f47294d.m(eVar4, f110);
                                aVarL17.f47294d.m(eVar3, -f110);
                                bVar2.c(aVarL17);
                            } else {
                                float f111 = this.B;
                                z.a aVarL18 = bVar2.l();
                                aVarL18.f47294d.m(eVar4, -1.0f);
                                aVarL18.f47294d.m(eVar3, 1.0f);
                                aVarL18.f47294d.m(eVar7, f111);
                                aVarL18.f47294d.m(eVar9, -f111);
                                bVar2.c(aVarL18);
                            }
                        }
                        if (cVar3.h()) {
                            d dVar13 = cVar3.f1962f.f1960d;
                            float radians5 = (float) Math.toRadians(this.D + 90.0f);
                            int iE5 = cVar3.e();
                            z.e eVarK1118 = bVar2.k(i(2));
                            z.e eVarK1119 = bVar2.k(i(3));
                            z.e eVarK11110 = bVar2.k(i(4));
                            z.e eVarK11111 = bVar2.k(i(5));
                            z.e eVarK11112 = bVar2.k(dVar13.i(2));
                            z.e eVarK11113 = bVar2.k(dVar13.i(3));
                            z.e eVarK11114 = bVar2.k(dVar13.i(4));
                            z.e eVarK11115 = bVar2.k(dVar13.i(5));
                            z.a aVarL19 = bVar2.l();
                            double d19 = radians5;
                            double dSin5 = Math.sin(d19);
                            double d110 = iE5;
                            aVarL19.f47294d.m(eVarK11113, 0.5f);
                            aVarL19.f47294d.m(eVarK11115, 0.5f);
                            aVarL19.f47294d.m(eVarK1119, -0.5f);
                            aVarL19.f47294d.m(eVarK11111, -0.5f);
                            aVarL19.f47292b = -((float) (dSin5 * d110));
                            bVar2.c(aVarL19);
                            z.a aVarL110 = bVar2.l();
                            float fCos5 = (float) (Math.cos(d19) * d110);
                            aVarL110.f47294d.m(eVarK11112, 0.5f);
                            aVarL110.f47294d.m(eVarK11114, 0.5f);
                            aVarL110.f47294d.m(eVarK1118, -0.5f);
                            aVarL110.f47294d.m(eVarK11110, -0.5f);
                            aVarL110.f47292b = -fCos5;
                            bVar2.c(aVarL110);
                        }
                        this.k = false;
                        this.f1986l = false;
                    }
                    i31 = -1;
                    if (z16) {
                        z17 = false;
                    } else {
                        z17 = false;
                    }
                    if (iArr[0] == 2) {
                        z18 = false;
                    } else {
                        z18 = false;
                    }
                    if (z18) {
                        i18 = 0;
                    }
                    cVar3 = this.P;
                    boolean z219 = !cVar3.h();
                    char c15 = '\b';
                    boolean z2110 = zArr[0];
                    boolean z2111 = zArr[1];
                    i32 = this.f1992o;
                    int[] iArr11 = this.C;
                    if (i32 != 2) {
                        cVar4 = cVar;
                        eVar3 = eVarK;
                        eVar4 = eVarK2;
                        eVar5 = eVarK5;
                        z19 = z12;
                        r11 = i16;
                        r12 = i15;
                        i33 = i28;
                    } else {
                        cVar4 = cVar;
                        eVar3 = eVarK;
                        eVar4 = eVarK2;
                        eVar5 = eVarK5;
                        z19 = z12;
                        r11 = i16;
                        r12 = i15;
                        i33 = i28;
                    }
                    if (z5) {
                        eVar6 = eVarK3;
                        eVar7 = eVarK4;
                        eVar8 = eVar5;
                        i34 = 0;
                        i35 = 8;
                        z21 = true;
                        i36 = 1;
                    } else {
                        eVar6 = eVarK3;
                        eVar7 = eVarK4;
                        eVar8 = eVar5;
                        i34 = 0;
                        i35 = 8;
                        z21 = true;
                        i36 = 1;
                    }
                    if (this.f1994p == 2) {
                        i36 = i34;
                    }
                    if (i36 != 0) {
                        eVar9 = eVar6;
                    } else {
                        eVar9 = eVar6;
                    }
                    if (z16) {
                        if (this.A == 1) {
                            float f112 = this.B;
                            z.a aVarL111 = bVar2.l();
                            aVarL111.f47294d.m(eVar7, -1.0f);
                            aVarL111.f47294d.m(eVar9, 1.0f);
                            aVarL111.f47294d.m(eVar4, f112);
                            aVarL111.f47294d.m(eVar3, -f112);
                            bVar2.c(aVarL111);
                        } else {
                            float f113 = this.B;
                            z.a aVarL112 = bVar2.l();
                            aVarL112.f47294d.m(eVar4, -1.0f);
                            aVarL112.f47294d.m(eVar3, 1.0f);
                            aVarL112.f47294d.m(eVar7, f113);
                            aVarL112.f47294d.m(eVar9, -f113);
                            bVar2.c(aVarL112);
                        }
                    }
                    if (cVar3.h()) {
                        d dVar14 = cVar3.f1962f.f1960d;
                        float radians6 = (float) Math.toRadians(this.D + 90.0f);
                        int iE6 = cVar3.e();
                        z.e eVarK11116 = bVar2.k(i(2));
                        z.e eVarK11117 = bVar2.k(i(3));
                        z.e eVarK11118 = bVar2.k(i(4));
                        z.e eVarK11119 = bVar2.k(i(5));
                        z.e eVarK111110 = bVar2.k(dVar14.i(2));
                        z.e eVarK111111 = bVar2.k(dVar14.i(3));
                        z.e eVarK111112 = bVar2.k(dVar14.i(4));
                        z.e eVarK111113 = bVar2.k(dVar14.i(5));
                        z.a aVarL113 = bVar2.l();
                        double d111 = radians6;
                        double dSin6 = Math.sin(d111);
                        double d112 = iE6;
                        aVarL113.f47294d.m(eVarK111111, 0.5f);
                        aVarL113.f47294d.m(eVarK111113, 0.5f);
                        aVarL113.f47294d.m(eVarK11117, -0.5f);
                        aVarL113.f47294d.m(eVarK11119, -0.5f);
                        aVarL113.f47292b = -((float) (dSin6 * d112));
                        bVar2.c(aVarL113);
                        z.a aVarL114 = bVar2.l();
                        float fCos6 = (float) (Math.cos(d111) * d112);
                        aVarL114.f47294d.m(eVarK111110, 0.5f);
                        aVarL114.f47294d.m(eVarK111112, 0.5f);
                        aVarL114.f47294d.m(eVarK11116, -0.5f);
                        aVarL114.f47294d.m(eVarK11118, -0.5f);
                        aVarL114.f47292b = -fCos6;
                        bVar2.c(aVarL114);
                    }
                    this.k = false;
                    this.f1986l = false;
                }
                z16 = false;
                int[] iArr12 = this.f1999t;
                iArr12[0] = i28;
                iArr12[1] = i29;
                if (z16) {
                    int i411 = this.A;
                    i31 = -1;
                    if (i411 != 0) {
                    }
                    if (z16) {
                        z17 = false;
                    } else {
                        z17 = false;
                    }
                    if (iArr[0] == 2) {
                        z18 = false;
                    } else {
                        z18 = false;
                    }
                    if (z18) {
                        i18 = 0;
                    }
                    cVar3 = this.P;
                    boolean z2112 = !cVar3.h();
                    char c16 = '\b';
                    boolean z2113 = zArr[0];
                    boolean z2114 = zArr[1];
                    i32 = this.f1992o;
                    int[] iArr13 = this.C;
                    if (i32 != 2) {
                        cVar4 = cVar;
                        eVar3 = eVarK;
                        eVar4 = eVarK2;
                        eVar5 = eVarK5;
                        z19 = z12;
                        r11 = i16;
                        r12 = i15;
                        i33 = i28;
                    } else {
                        cVar4 = cVar;
                        eVar3 = eVarK;
                        eVar4 = eVarK2;
                        eVar5 = eVarK5;
                        z19 = z12;
                        r11 = i16;
                        r12 = i15;
                        i33 = i28;
                    }
                    if (z5) {
                        eVar6 = eVarK3;
                        eVar7 = eVarK4;
                        eVar8 = eVar5;
                        i34 = 0;
                        i35 = 8;
                        z21 = true;
                        i36 = 1;
                    } else {
                        eVar6 = eVarK3;
                        eVar7 = eVarK4;
                        eVar8 = eVar5;
                        i34 = 0;
                        i35 = 8;
                        z21 = true;
                        i36 = 1;
                    }
                    if (this.f1994p == 2) {
                        i36 = i34;
                    }
                    if (i36 != 0) {
                        eVar9 = eVar6;
                    } else {
                        eVar9 = eVar6;
                    }
                    if (z16) {
                        if (this.A == 1) {
                            float f114 = this.B;
                            z.a aVarL115 = bVar2.l();
                            aVarL115.f47294d.m(eVar7, -1.0f);
                            aVarL115.f47294d.m(eVar9, 1.0f);
                            aVarL115.f47294d.m(eVar4, f114);
                            aVarL115.f47294d.m(eVar3, -f114);
                            bVar2.c(aVarL115);
                        } else {
                            float f115 = this.B;
                            z.a aVarL116 = bVar2.l();
                            aVarL116.f47294d.m(eVar4, -1.0f);
                            aVarL116.f47294d.m(eVar3, 1.0f);
                            aVarL116.f47294d.m(eVar7, f115);
                            aVarL116.f47294d.m(eVar9, -f115);
                            bVar2.c(aVarL116);
                        }
                    }
                    if (cVar3.h()) {
                        d dVar15 = cVar3.f1962f.f1960d;
                        float radians7 = (float) Math.toRadians(this.D + 90.0f);
                        int iE7 = cVar3.e();
                        z.e eVarK111114 = bVar2.k(i(2));
                        z.e eVarK111115 = bVar2.k(i(3));
                        z.e eVarK111116 = bVar2.k(i(4));
                        z.e eVarK111117 = bVar2.k(i(5));
                        z.e eVarK111118 = bVar2.k(dVar15.i(2));
                        z.e eVarK111119 = bVar2.k(dVar15.i(3));
                        z.e eVarK1111110 = bVar2.k(dVar15.i(4));
                        z.e eVarK1111111 = bVar2.k(dVar15.i(5));
                        z.a aVarL117 = bVar2.l();
                        double d113 = radians7;
                        double dSin7 = Math.sin(d113);
                        double d114 = iE7;
                        aVarL117.f47294d.m(eVarK111119, 0.5f);
                        aVarL117.f47294d.m(eVarK1111111, 0.5f);
                        aVarL117.f47294d.m(eVarK111115, -0.5f);
                        aVarL117.f47294d.m(eVarK111117, -0.5f);
                        aVarL117.f47292b = -((float) (dSin7 * d114));
                        bVar2.c(aVarL117);
                        z.a aVarL118 = bVar2.l();
                        float fCos7 = (float) (Math.cos(d113) * d114);
                        aVarL118.f47294d.m(eVarK111118, 0.5f);
                        aVarL118.f47294d.m(eVarK1111110, 0.5f);
                        aVarL118.f47294d.m(eVarK111114, -0.5f);
                        aVarL118.f47294d.m(eVarK111116, -0.5f);
                        aVarL118.f47292b = -fCos7;
                        bVar2.c(aVarL118);
                    }
                    this.k = false;
                    this.f1986l = false;
                }
                i31 = -1;
                if (z16) {
                    z17 = false;
                } else {
                    z17 = false;
                }
                if (iArr[0] == 2) {
                    z18 = false;
                } else {
                    z18 = false;
                }
                if (z18) {
                    i18 = 0;
                }
                cVar3 = this.P;
                boolean z2115 = !cVar3.h();
                char c17 = '\b';
                boolean z2116 = zArr[0];
                boolean z2117 = zArr[1];
                i32 = this.f1992o;
                int[] iArr14 = this.C;
                if (i32 != 2) {
                    cVar4 = cVar;
                    eVar3 = eVarK;
                    eVar4 = eVarK2;
                    eVar5 = eVarK5;
                    z19 = z12;
                    r11 = i16;
                    r12 = i15;
                    i33 = i28;
                } else {
                    cVar4 = cVar;
                    eVar3 = eVarK;
                    eVar4 = eVarK2;
                    eVar5 = eVarK5;
                    z19 = z12;
                    r11 = i16;
                    r12 = i15;
                    i33 = i28;
                }
                if (z5) {
                    eVar6 = eVarK3;
                    eVar7 = eVarK4;
                    eVar8 = eVar5;
                    i34 = 0;
                    i35 = 8;
                    z21 = true;
                    i36 = 1;
                } else {
                    eVar6 = eVarK3;
                    eVar7 = eVarK4;
                    eVar8 = eVar5;
                    i34 = 0;
                    i35 = 8;
                    z21 = true;
                    i36 = 1;
                }
                if (this.f1994p == 2) {
                    i36 = i34;
                }
                if (i36 != 0) {
                    eVar9 = eVar6;
                } else {
                    eVar9 = eVar6;
                }
                if (z16) {
                    if (this.A == 1) {
                        float f116 = this.B;
                        z.a aVarL119 = bVar2.l();
                        aVarL119.f47294d.m(eVar7, -1.0f);
                        aVarL119.f47294d.m(eVar9, 1.0f);
                        aVarL119.f47294d.m(eVar4, f116);
                        aVarL119.f47294d.m(eVar3, -f116);
                        bVar2.c(aVarL119);
                    } else {
                        float f117 = this.B;
                        z.a aVarL1110 = bVar2.l();
                        aVarL1110.f47294d.m(eVar4, -1.0f);
                        aVarL1110.f47294d.m(eVar3, 1.0f);
                        aVarL1110.f47294d.m(eVar7, f117);
                        aVarL1110.f47294d.m(eVar9, -f117);
                        bVar2.c(aVarL1110);
                    }
                }
                if (cVar3.h()) {
                    d dVar16 = cVar3.f1962f.f1960d;
                    float radians8 = (float) Math.toRadians(this.D + 90.0f);
                    int iE8 = cVar3.e();
                    z.e eVarK1111112 = bVar2.k(i(2));
                    z.e eVarK1111113 = bVar2.k(i(3));
                    z.e eVarK1111114 = bVar2.k(i(4));
                    z.e eVarK1111115 = bVar2.k(i(5));
                    z.e eVarK1111116 = bVar2.k(dVar16.i(2));
                    z.e eVarK1111117 = bVar2.k(dVar16.i(3));
                    z.e eVarK1111118 = bVar2.k(dVar16.i(4));
                    z.e eVarK1111119 = bVar2.k(dVar16.i(5));
                    z.a aVarL1111 = bVar2.l();
                    double d115 = radians8;
                    double dSin8 = Math.sin(d115);
                    double d116 = iE8;
                    aVarL1111.f47294d.m(eVarK1111117, 0.5f);
                    aVarL1111.f47294d.m(eVarK1111119, 0.5f);
                    aVarL1111.f47294d.m(eVarK1111113, -0.5f);
                    aVarL1111.f47294d.m(eVarK1111115, -0.5f);
                    aVarL1111.f47292b = -((float) (dSin8 * d116));
                    bVar2.c(aVarL1111);
                    z.a aVarL1112 = bVar2.l();
                    float fCos8 = (float) (Math.cos(d115) * d116);
                    aVarL1112.f47294d.m(eVarK1111116, 0.5f);
                    aVarL1112.f47294d.m(eVarK1111118, 0.5f);
                    aVarL1112.f47294d.m(eVarK1111112, -0.5f);
                    aVarL1112.f47294d.m(eVarK1111114, -0.5f);
                    aVarL1112.f47292b = -fCos8;
                    bVar2.c(aVarL1112);
                }
                this.k = false;
                this.f1986l = false;
            }
            cVar2 = cVar8;
            eVarK4 = eVarK4;
            i27 = i22;
            i28 = i25;
            i29 = i26;
            z16 = false;
            int[] iArr15 = this.f1999t;
            iArr15[0] = i28;
            iArr15[1] = i29;
            if (z16) {
                int i412 = this.A;
                i31 = -1;
                if (i412 != 0) {
                }
                if (z16) {
                    z17 = false;
                } else {
                    z17 = false;
                }
                if (iArr[0] == 2) {
                    z18 = false;
                } else {
                    z18 = false;
                }
                if (z18) {
                    i18 = 0;
                }
                cVar3 = this.P;
                boolean z2118 = !cVar3.h();
                char c18 = '\b';
                boolean z2119 = zArr[0];
                boolean z21110 = zArr[1];
                i32 = this.f1992o;
                int[] iArr16 = this.C;
                if (i32 != 2) {
                    cVar4 = cVar;
                    eVar3 = eVarK;
                    eVar4 = eVarK2;
                    eVar5 = eVarK5;
                    z19 = z12;
                    r11 = i16;
                    r12 = i15;
                    i33 = i28;
                } else {
                    cVar4 = cVar;
                    eVar3 = eVarK;
                    eVar4 = eVarK2;
                    eVar5 = eVarK5;
                    z19 = z12;
                    r11 = i16;
                    r12 = i15;
                    i33 = i28;
                }
                if (z5) {
                    eVar6 = eVarK3;
                    eVar7 = eVarK4;
                    eVar8 = eVar5;
                    i34 = 0;
                    i35 = 8;
                    z21 = true;
                    i36 = 1;
                } else {
                    eVar6 = eVarK3;
                    eVar7 = eVarK4;
                    eVar8 = eVar5;
                    i34 = 0;
                    i35 = 8;
                    z21 = true;
                    i36 = 1;
                }
                if (this.f1994p == 2) {
                    i36 = i34;
                }
                if (i36 != 0) {
                    eVar9 = eVar6;
                } else {
                    eVar9 = eVar6;
                }
                if (z16) {
                    if (this.A == 1) {
                        float f118 = this.B;
                        z.a aVarL1113 = bVar2.l();
                        aVarL1113.f47294d.m(eVar7, -1.0f);
                        aVarL1113.f47294d.m(eVar9, 1.0f);
                        aVarL1113.f47294d.m(eVar4, f118);
                        aVarL1113.f47294d.m(eVar3, -f118);
                        bVar2.c(aVarL1113);
                    } else {
                        float f119 = this.B;
                        z.a aVarL1114 = bVar2.l();
                        aVarL1114.f47294d.m(eVar4, -1.0f);
                        aVarL1114.f47294d.m(eVar3, 1.0f);
                        aVarL1114.f47294d.m(eVar7, f119);
                        aVarL1114.f47294d.m(eVar9, -f119);
                        bVar2.c(aVarL1114);
                    }
                }
                if (cVar3.h()) {
                    d dVar17 = cVar3.f1962f.f1960d;
                    float radians9 = (float) Math.toRadians(this.D + 90.0f);
                    int iE9 = cVar3.e();
                    z.e eVarK11111110 = bVar2.k(i(2));
                    z.e eVarK11111111 = bVar2.k(i(3));
                    z.e eVarK11111112 = bVar2.k(i(4));
                    z.e eVarK11111113 = bVar2.k(i(5));
                    z.e eVarK11111114 = bVar2.k(dVar17.i(2));
                    z.e eVarK11111115 = bVar2.k(dVar17.i(3));
                    z.e eVarK11111116 = bVar2.k(dVar17.i(4));
                    z.e eVarK11111117 = bVar2.k(dVar17.i(5));
                    z.a aVarL1115 = bVar2.l();
                    double d117 = radians9;
                    double dSin9 = Math.sin(d117);
                    double d118 = iE9;
                    aVarL1115.f47294d.m(eVarK11111115, 0.5f);
                    aVarL1115.f47294d.m(eVarK11111117, 0.5f);
                    aVarL1115.f47294d.m(eVarK11111111, -0.5f);
                    aVarL1115.f47294d.m(eVarK11111113, -0.5f);
                    aVarL1115.f47292b = -((float) (dSin9 * d118));
                    bVar2.c(aVarL1115);
                    z.a aVarL1116 = bVar2.l();
                    float fCos9 = (float) (Math.cos(d117) * d118);
                    aVarL1116.f47294d.m(eVarK11111114, 0.5f);
                    aVarL1116.f47294d.m(eVarK11111116, 0.5f);
                    aVarL1116.f47294d.m(eVarK11111110, -0.5f);
                    aVarL1116.f47294d.m(eVarK11111112, -0.5f);
                    aVarL1116.f47292b = -fCos9;
                    bVar2.c(aVarL1116);
                }
                this.k = false;
                this.f1986l = false;
            }
            i31 = -1;
            if (z16) {
                z17 = false;
            } else {
                z17 = false;
            }
            if (iArr[0] == 2) {
                z18 = false;
            } else {
                z18 = false;
            }
            if (z18) {
                i18 = 0;
            }
            cVar3 = this.P;
            boolean z21111 = !cVar3.h();
            char c19 = '\b';
            boolean z21112 = zArr[0];
            boolean z21113 = zArr[1];
            i32 = this.f1992o;
            int[] iArr17 = this.C;
            if (i32 != 2) {
                cVar4 = cVar;
                eVar3 = eVarK;
                eVar4 = eVarK2;
                eVar5 = eVarK5;
                z19 = z12;
                r11 = i16;
                r12 = i15;
                i33 = i28;
            } else {
                cVar4 = cVar;
                eVar3 = eVarK;
                eVar4 = eVarK2;
                eVar5 = eVarK5;
                z19 = z12;
                r11 = i16;
                r12 = i15;
                i33 = i28;
            }
            if (z5) {
                eVar6 = eVarK3;
                eVar7 = eVarK4;
                eVar8 = eVar5;
                i34 = 0;
                i35 = 8;
                z21 = true;
                i36 = 1;
            } else {
                eVar6 = eVarK3;
                eVar7 = eVarK4;
                eVar8 = eVar5;
                i34 = 0;
                i35 = 8;
                z21 = true;
                i36 = 1;
            }
            if (this.f1994p == 2) {
                i36 = i34;
            }
            if (i36 != 0) {
                eVar9 = eVar6;
            } else {
                eVar9 = eVar6;
            }
            if (z16) {
                if (this.A == 1) {
                    float f1110 = this.B;
                    z.a aVarL1117 = bVar2.l();
                    aVarL1117.f47294d.m(eVar7, -1.0f);
                    aVarL1117.f47294d.m(eVar9, 1.0f);
                    aVarL1117.f47294d.m(eVar4, f1110);
                    aVarL1117.f47294d.m(eVar3, -f1110);
                    bVar2.c(aVarL1117);
                } else {
                    float f1111 = this.B;
                    z.a aVarL1118 = bVar2.l();
                    aVarL1118.f47294d.m(eVar4, -1.0f);
                    aVarL1118.f47294d.m(eVar3, 1.0f);
                    aVarL1118.f47294d.m(eVar7, f1111);
                    aVarL1118.f47294d.m(eVar9, -f1111);
                    bVar2.c(aVarL1118);
                }
            }
            if (cVar3.h()) {
                d dVar18 = cVar3.f1962f.f1960d;
                float radians10 = (float) Math.toRadians(this.D + 90.0f);
                int iE10 = cVar3.e();
                z.e eVarK11111118 = bVar2.k(i(2));
                z.e eVarK11111119 = bVar2.k(i(3));
                z.e eVarK111111110 = bVar2.k(i(4));
                z.e eVarK111111111 = bVar2.k(i(5));
                z.e eVarK111111112 = bVar2.k(dVar18.i(2));
                z.e eVarK111111113 = bVar2.k(dVar18.i(3));
                z.e eVarK111111114 = bVar2.k(dVar18.i(4));
                z.e eVarK111111115 = bVar2.k(dVar18.i(5));
                z.a aVarL1119 = bVar2.l();
                double d119 = radians10;
                double dSin10 = Math.sin(d119);
                double d1110 = iE10;
                aVarL1119.f47294d.m(eVarK111111113, 0.5f);
                aVarL1119.f47294d.m(eVarK111111115, 0.5f);
                aVarL1119.f47294d.m(eVarK11111119, -0.5f);
                aVarL1119.f47294d.m(eVarK111111111, -0.5f);
                aVarL1119.f47292b = -((float) (dSin10 * d1110));
                bVar2.c(aVarL1119);
                z.a aVarL11110 = bVar2.l();
                float fCos10 = (float) (Math.cos(d119) * d1110);
                aVarL11110.f47294d.m(eVarK111111112, 0.5f);
                aVarL11110.f47294d.m(eVarK111111114, 0.5f);
                aVarL11110.f47294d.m(eVarK11111118, -0.5f);
                aVarL11110.f47294d.m(eVarK111111110, -0.5f);
                aVarL11110.f47292b = -fCos10;
                bVar2.c(aVarL11110);
            }
            this.k = false;
            this.f1986l = false;
        }
        i11 = 0;
        i12 = i11;
        i13 = i12;
        i14 = this.f1979g0;
        zArr = this.S;
        i15 = i12;
        if (i14 == 8) {
            arrayList = this.R;
            size = arrayList.size();
            i16 = i13;
            i41 = i11;
            while (true) {
                if (i41 < size) {
                    if (!zArr[i11]) {
                        break;
                    } else {
                        return;
                    }
                }
                int i413 = size;
                hashSet2 = ((c) arrayList.get(i41)).f1957a;
                if (hashSet2 != null) {
                    break;
                    break;
                }
                i41++;
                size = i413;
            }
        } else {
            i16 = i13;
        }
        z11 = this.k;
        if (z11) {
            if (z11) {
                bVar2.d(eVarK, this.Y);
                bVar2.d(eVarK2, this.Y + this.U);
                if (i16 != 0) {
                    eVar2 = (e) dVar2;
                    weakReference3 = eVar2.H0;
                    if (weakReference3 != null) {
                        eVar2.H0 = new WeakReference(cVar5);
                    } else {
                        eVar2.H0 = new WeakReference(cVar5);
                    }
                    weakReference4 = eVar2.J0;
                    if (weakReference4 != null) {
                        eVar2.J0 = new WeakReference(cVar6);
                    } else {
                        eVar2.J0 = new WeakReference(cVar6);
                    }
                }
            }
            if (this.f1986l) {
                bVar2.d(eVarK3, this.Z);
                bVar2.d(eVarK4, this.Z + this.V);
                hashSet = cVar9.f1957a;
                if (hashSet != null) {
                    bVar2.d(eVarK5, this.Z + this.f1967a0);
                }
                if (i15 != 0) {
                    eVar = (e) dVar;
                    weakReference = eVar.G0;
                    if (weakReference != null) {
                        eVar.G0 = new WeakReference(cVar7);
                    } else {
                        eVar.G0 = new WeakReference(cVar7);
                    }
                    weakReference2 = eVar.I0;
                    if (weakReference2 != null) {
                        eVar.I0 = new WeakReference(cVar8);
                    } else {
                        eVar.I0 = new WeakReference(cVar8);
                    }
                }
            }
            if (this.k) {
                ?? r16 = i11;
                this.k = r16;
                this.f1986l = r16;
                return;
            }
        } else {
            if (z11) {
                bVar2.d(eVarK, this.Y);
                bVar2.d(eVarK2, this.Y + this.U);
                if (i16 != 0) {
                    eVar2 = (e) dVar2;
                    weakReference3 = eVar2.H0;
                    if (weakReference3 != null) {
                        eVar2.H0 = new WeakReference(cVar5);
                    } else {
                        eVar2.H0 = new WeakReference(cVar5);
                    }
                    weakReference4 = eVar2.J0;
                    if (weakReference4 != null) {
                        eVar2.J0 = new WeakReference(cVar6);
                    } else {
                        eVar2.J0 = new WeakReference(cVar6);
                    }
                }
            }
            if (this.f1986l) {
                bVar2.d(eVarK3, this.Z);
                bVar2.d(eVarK4, this.Z + this.V);
                hashSet = cVar9.f1957a;
                if (hashSet != null) {
                    bVar2.d(eVarK5, this.Z + this.f1967a0);
                }
                if (i15 != 0) {
                    eVar = (e) dVar;
                    weakReference = eVar.G0;
                    if (weakReference != null) {
                        eVar.G0 = new WeakReference(cVar7);
                    } else {
                        eVar.G0 = new WeakReference(cVar7);
                    }
                    weakReference2 = eVar.I0;
                    if (weakReference2 != null) {
                        eVar.I0 = new WeakReference(cVar8);
                    } else {
                        eVar.I0 = new WeakReference(cVar8);
                    }
                }
            }
            if (this.k) {
                ?? r17 = i11;
                this.k = r17;
                this.f1986l = r17;
                return;
            }
        }
        zArr2 = this.f1976f;
        if (z5) {
            cVar = cVar9;
            zArr3 = zArr2;
        } else {
            cVar = cVar9;
            zArr3 = zArr2;
        }
        if (this.T != null) {
            if (w(0)) {
                ((e) this.T).R(this, 0);
                zX = true;
                i39 = 1;
            } else {
                zX = x();
                i39 = 1;
            }
            if (w(i39)) {
                ((e) this.T).R(this, i39);
                zY = true;
            } else {
                zY = y();
            }
            if (zX) {
            }
            if (!zY) {
                bVar2.f(bVar2.k(this.T.L), eVarK4, 0, 1);
            }
            z13 = zY;
            z12 = zX;
        } else {
            cVar5 = cVar5;
            z12 = false;
            z13 = false;
        }
        i17 = this.U;
        i18 = this.f1969b0;
        if (i17 >= i18) {
            i18 = i17;
        }
        i19 = this.V;
        i21 = this.f1971c0;
        if (i19 < i21) {
            i22 = i21;
        } else {
            i22 = i19;
        }
        iArr = this.f1995p0;
        i23 = iArr[0];
        if (i23 != 3) {
            z14 = true;
        } else {
            z14 = false;
        }
        i24 = iArr[1];
        if (i24 != 3) {
            z15 = true;
        } else {
            z15 = false;
        }
        int i414 = this.X;
        this.A = i414;
        f10 = this.W;
        this.B = f10;
        i25 = this.f1997r;
        i26 = this.f1998s;
        if (f10 > 0.0f) {
            cVar2 = cVar8;
            if (this.f1979g0 != 8) {
                if (i23 == 3) {
                    i28 = i25;
                } else {
                    i28 = i25;
                }
                if (i24 == 3) {
                    i38 = i26;
                } else {
                    i38 = i26;
                }
                if (i23 == 3) {
                    if (i23 != 3) {
                        if (i24 != 3) {
                            i27 = i22;
                        } else {
                            i27 = i22;
                        }
                        z16 = true;
                    } else {
                        if (i24 != 3) {
                            i27 = i22;
                        } else {
                            i27 = i22;
                        }
                        z16 = true;
                    }
                } else if (i23 != 3) {
                    if (i24 != 3) {
                        i27 = i22;
                    } else {
                        i27 = i22;
                    }
                    z16 = true;
                } else {
                    if (i24 != 3) {
                        i27 = i22;
                    } else {
                        i27 = i22;
                    }
                    z16 = true;
                }
                i29 = i38;
                int[] iArr18 = this.f1999t;
                iArr18[0] = i28;
                iArr18[1] = i29;
                if (z16) {
                    int i415 = this.A;
                    i31 = -1;
                    if (i415 != 0) {
                    }
                    if (z16) {
                        z17 = false;
                    } else {
                        z17 = false;
                    }
                    if (iArr[0] == 2) {
                        z18 = false;
                    } else {
                        z18 = false;
                    }
                    if (z18) {
                        i18 = 0;
                    }
                    cVar3 = this.P;
                    boolean z21114 = !cVar3.h();
                    char c110 = '\b';
                    boolean z21115 = zArr[0];
                    boolean z21116 = zArr[1];
                    i32 = this.f1992o;
                    int[] iArr19 = this.C;
                    if (i32 != 2) {
                        cVar4 = cVar;
                        eVar3 = eVarK;
                        eVar4 = eVarK2;
                        eVar5 = eVarK5;
                        z19 = z12;
                        r11 = i16;
                        r12 = i15;
                        i33 = i28;
                    } else {
                        cVar4 = cVar;
                        eVar3 = eVarK;
                        eVar4 = eVarK2;
                        eVar5 = eVarK5;
                        z19 = z12;
                        r11 = i16;
                        r12 = i15;
                        i33 = i28;
                    }
                    if (z5) {
                        eVar6 = eVarK3;
                        eVar7 = eVarK4;
                        eVar8 = eVar5;
                        i34 = 0;
                        i35 = 8;
                        z21 = true;
                        i36 = 1;
                    } else {
                        eVar6 = eVarK3;
                        eVar7 = eVarK4;
                        eVar8 = eVar5;
                        i34 = 0;
                        i35 = 8;
                        z21 = true;
                        i36 = 1;
                    }
                    if (this.f1994p == 2) {
                        i36 = i34;
                    }
                    if (i36 != 0) {
                        eVar9 = eVar6;
                    } else {
                        eVar9 = eVar6;
                    }
                    if (z16) {
                        if (this.A == 1) {
                            float f1112 = this.B;
                            z.a aVarL11111 = bVar2.l();
                            aVarL11111.f47294d.m(eVar7, -1.0f);
                            aVarL11111.f47294d.m(eVar9, 1.0f);
                            aVarL11111.f47294d.m(eVar4, f1112);
                            aVarL11111.f47294d.m(eVar3, -f1112);
                            bVar2.c(aVarL11111);
                        } else {
                            float f1113 = this.B;
                            z.a aVarL11112 = bVar2.l();
                            aVarL11112.f47294d.m(eVar4, -1.0f);
                            aVarL11112.f47294d.m(eVar3, 1.0f);
                            aVarL11112.f47294d.m(eVar7, f1113);
                            aVarL11112.f47294d.m(eVar9, -f1113);
                            bVar2.c(aVarL11112);
                        }
                    }
                    if (cVar3.h()) {
                        d dVar19 = cVar3.f1962f.f1960d;
                        float radians11 = (float) Math.toRadians(this.D + 90.0f);
                        int iE11 = cVar3.e();
                        z.e eVarK111111116 = bVar2.k(i(2));
                        z.e eVarK111111117 = bVar2.k(i(3));
                        z.e eVarK111111118 = bVar2.k(i(4));
                        z.e eVarK111111119 = bVar2.k(i(5));
                        z.e eVarK1111111110 = bVar2.k(dVar19.i(2));
                        z.e eVarK1111111111 = bVar2.k(dVar19.i(3));
                        z.e eVarK1111111112 = bVar2.k(dVar19.i(4));
                        z.e eVarK1111111113 = bVar2.k(dVar19.i(5));
                        z.a aVarL11113 = bVar2.l();
                        double d1111 = radians11;
                        double dSin11 = Math.sin(d1111);
                        double d1112 = iE11;
                        aVarL11113.f47294d.m(eVarK1111111111, 0.5f);
                        aVarL11113.f47294d.m(eVarK1111111113, 0.5f);
                        aVarL11113.f47294d.m(eVarK111111117, -0.5f);
                        aVarL11113.f47294d.m(eVarK111111119, -0.5f);
                        aVarL11113.f47292b = -((float) (dSin11 * d1112));
                        bVar2.c(aVarL11113);
                        z.a aVarL11114 = bVar2.l();
                        float fCos11 = (float) (Math.cos(d1111) * d1112);
                        aVarL11114.f47294d.m(eVarK1111111110, 0.5f);
                        aVarL11114.f47294d.m(eVarK1111111112, 0.5f);
                        aVarL11114.f47294d.m(eVarK111111116, -0.5f);
                        aVarL11114.f47294d.m(eVarK111111118, -0.5f);
                        aVarL11114.f47292b = -fCos11;
                        bVar2.c(aVarL11114);
                    }
                    this.k = false;
                    this.f1986l = false;
                }
                i31 = -1;
                if (z16) {
                    z17 = false;
                } else {
                    z17 = false;
                }
                if (iArr[0] == 2) {
                    z18 = false;
                } else {
                    z18 = false;
                }
                if (z18) {
                    i18 = 0;
                }
                cVar3 = this.P;
                boolean z21117 = !cVar3.h();
                char c111 = '\b';
                boolean z21118 = zArr[0];
                boolean z21119 = zArr[1];
                i32 = this.f1992o;
                int[] iArr110 = this.C;
                if (i32 != 2) {
                    cVar4 = cVar;
                    eVar3 = eVarK;
                    eVar4 = eVarK2;
                    eVar5 = eVarK5;
                    z19 = z12;
                    r11 = i16;
                    r12 = i15;
                    i33 = i28;
                } else {
                    cVar4 = cVar;
                    eVar3 = eVarK;
                    eVar4 = eVarK2;
                    eVar5 = eVarK5;
                    z19 = z12;
                    r11 = i16;
                    r12 = i15;
                    i33 = i28;
                }
                if (z5) {
                    eVar6 = eVarK3;
                    eVar7 = eVarK4;
                    eVar8 = eVar5;
                    i34 = 0;
                    i35 = 8;
                    z21 = true;
                    i36 = 1;
                } else {
                    eVar6 = eVarK3;
                    eVar7 = eVarK4;
                    eVar8 = eVar5;
                    i34 = 0;
                    i35 = 8;
                    z21 = true;
                    i36 = 1;
                }
                if (this.f1994p == 2) {
                    i36 = i34;
                }
                if (i36 != 0) {
                    eVar9 = eVar6;
                } else {
                    eVar9 = eVar6;
                }
                if (z16) {
                    if (this.A == 1) {
                        float f1114 = this.B;
                        z.a aVarL11115 = bVar2.l();
                        aVarL11115.f47294d.m(eVar7, -1.0f);
                        aVarL11115.f47294d.m(eVar9, 1.0f);
                        aVarL11115.f47294d.m(eVar4, f1114);
                        aVarL11115.f47294d.m(eVar3, -f1114);
                        bVar2.c(aVarL11115);
                    } else {
                        float f1115 = this.B;
                        z.a aVarL11116 = bVar2.l();
                        aVarL11116.f47294d.m(eVar4, -1.0f);
                        aVarL11116.f47294d.m(eVar3, 1.0f);
                        aVarL11116.f47294d.m(eVar7, f1115);
                        aVarL11116.f47294d.m(eVar9, -f1115);
                        bVar2.c(aVarL11116);
                    }
                }
                if (cVar3.h()) {
                    d dVar110 = cVar3.f1962f.f1960d;
                    float radians12 = (float) Math.toRadians(this.D + 90.0f);
                    int iE12 = cVar3.e();
                    z.e eVarK1111111114 = bVar2.k(i(2));
                    z.e eVarK1111111115 = bVar2.k(i(3));
                    z.e eVarK1111111116 = bVar2.k(i(4));
                    z.e eVarK1111111117 = bVar2.k(i(5));
                    z.e eVarK1111111118 = bVar2.k(dVar110.i(2));
                    z.e eVarK1111111119 = bVar2.k(dVar110.i(3));
                    z.e eVarK11111111110 = bVar2.k(dVar110.i(4));
                    z.e eVarK11111111111 = bVar2.k(dVar110.i(5));
                    z.a aVarL11117 = bVar2.l();
                    double d1113 = radians12;
                    double dSin12 = Math.sin(d1113);
                    double d1114 = iE12;
                    aVarL11117.f47294d.m(eVarK1111111119, 0.5f);
                    aVarL11117.f47294d.m(eVarK11111111111, 0.5f);
                    aVarL11117.f47294d.m(eVarK1111111115, -0.5f);
                    aVarL11117.f47294d.m(eVarK1111111117, -0.5f);
                    aVarL11117.f47292b = -((float) (dSin12 * d1114));
                    bVar2.c(aVarL11117);
                    z.a aVarL11118 = bVar2.l();
                    float fCos12 = (float) (Math.cos(d1113) * d1114);
                    aVarL11118.f47294d.m(eVarK1111111118, 0.5f);
                    aVarL11118.f47294d.m(eVarK11111111110, 0.5f);
                    aVarL11118.f47294d.m(eVarK1111111114, -0.5f);
                    aVarL11118.f47294d.m(eVarK1111111116, -0.5f);
                    aVarL11118.f47292b = -fCos12;
                    bVar2.c(aVarL11118);
                }
                this.k = false;
                this.f1986l = false;
            }
            z16 = false;
            int[] iArr111 = this.f1999t;
            iArr111[0] = i28;
            iArr111[1] = i29;
            if (z16) {
                int i416 = this.A;
                i31 = -1;
                if (i416 != 0) {
                }
                if (z16) {
                    z17 = false;
                } else {
                    z17 = false;
                }
                if (iArr[0] == 2) {
                    z18 = false;
                } else {
                    z18 = false;
                }
                if (z18) {
                    i18 = 0;
                }
                cVar3 = this.P;
                boolean z211110 = !cVar3.h();
                char c112 = '\b';
                boolean z211111 = zArr[0];
                boolean z211112 = zArr[1];
                i32 = this.f1992o;
                int[] iArr112 = this.C;
                if (i32 != 2) {
                    cVar4 = cVar;
                    eVar3 = eVarK;
                    eVar4 = eVarK2;
                    eVar5 = eVarK5;
                    z19 = z12;
                    r11 = i16;
                    r12 = i15;
                    i33 = i28;
                } else {
                    cVar4 = cVar;
                    eVar3 = eVarK;
                    eVar4 = eVarK2;
                    eVar5 = eVarK5;
                    z19 = z12;
                    r11 = i16;
                    r12 = i15;
                    i33 = i28;
                }
                if (z5) {
                    eVar6 = eVarK3;
                    eVar7 = eVarK4;
                    eVar8 = eVar5;
                    i34 = 0;
                    i35 = 8;
                    z21 = true;
                    i36 = 1;
                } else {
                    eVar6 = eVarK3;
                    eVar7 = eVarK4;
                    eVar8 = eVar5;
                    i34 = 0;
                    i35 = 8;
                    z21 = true;
                    i36 = 1;
                }
                if (this.f1994p == 2) {
                    i36 = i34;
                }
                if (i36 != 0) {
                    eVar9 = eVar6;
                } else {
                    eVar9 = eVar6;
                }
                if (z16) {
                    if (this.A == 1) {
                        float f1116 = this.B;
                        z.a aVarL11119 = bVar2.l();
                        aVarL11119.f47294d.m(eVar7, -1.0f);
                        aVarL11119.f47294d.m(eVar9, 1.0f);
                        aVarL11119.f47294d.m(eVar4, f1116);
                        aVarL11119.f47294d.m(eVar3, -f1116);
                        bVar2.c(aVarL11119);
                    } else {
                        float f1117 = this.B;
                        z.a aVarL111110 = bVar2.l();
                        aVarL111110.f47294d.m(eVar4, -1.0f);
                        aVarL111110.f47294d.m(eVar3, 1.0f);
                        aVarL111110.f47294d.m(eVar7, f1117);
                        aVarL111110.f47294d.m(eVar9, -f1117);
                        bVar2.c(aVarL111110);
                    }
                }
                if (cVar3.h()) {
                    d dVar111 = cVar3.f1962f.f1960d;
                    float radians13 = (float) Math.toRadians(this.D + 90.0f);
                    int iE13 = cVar3.e();
                    z.e eVarK11111111112 = bVar2.k(i(2));
                    z.e eVarK11111111113 = bVar2.k(i(3));
                    z.e eVarK11111111114 = bVar2.k(i(4));
                    z.e eVarK11111111115 = bVar2.k(i(5));
                    z.e eVarK11111111116 = bVar2.k(dVar111.i(2));
                    z.e eVarK11111111117 = bVar2.k(dVar111.i(3));
                    z.e eVarK11111111118 = bVar2.k(dVar111.i(4));
                    z.e eVarK11111111119 = bVar2.k(dVar111.i(5));
                    z.a aVarL111111 = bVar2.l();
                    double d1115 = radians13;
                    double dSin13 = Math.sin(d1115);
                    double d1116 = iE13;
                    aVarL111111.f47294d.m(eVarK11111111117, 0.5f);
                    aVarL111111.f47294d.m(eVarK11111111119, 0.5f);
                    aVarL111111.f47294d.m(eVarK11111111113, -0.5f);
                    aVarL111111.f47294d.m(eVarK11111111115, -0.5f);
                    aVarL111111.f47292b = -((float) (dSin13 * d1116));
                    bVar2.c(aVarL111111);
                    z.a aVarL111112 = bVar2.l();
                    float fCos13 = (float) (Math.cos(d1115) * d1116);
                    aVarL111112.f47294d.m(eVarK11111111116, 0.5f);
                    aVarL111112.f47294d.m(eVarK11111111118, 0.5f);
                    aVarL111112.f47294d.m(eVarK11111111112, -0.5f);
                    aVarL111112.f47294d.m(eVarK11111111114, -0.5f);
                    aVarL111112.f47292b = -fCos13;
                    bVar2.c(aVarL111112);
                }
                this.k = false;
                this.f1986l = false;
            }
            i31 = -1;
            if (z16) {
                z17 = false;
            } else {
                z17 = false;
            }
            if (iArr[0] == 2) {
                z18 = false;
            } else {
                z18 = false;
            }
            if (z18) {
                i18 = 0;
            }
            cVar3 = this.P;
            boolean z211113 = !cVar3.h();
            char c113 = '\b';
            boolean z211114 = zArr[0];
            boolean z211115 = zArr[1];
            i32 = this.f1992o;
            int[] iArr113 = this.C;
            if (i32 != 2) {
                cVar4 = cVar;
                eVar3 = eVarK;
                eVar4 = eVarK2;
                eVar5 = eVarK5;
                z19 = z12;
                r11 = i16;
                r12 = i15;
                i33 = i28;
            } else {
                cVar4 = cVar;
                eVar3 = eVarK;
                eVar4 = eVarK2;
                eVar5 = eVarK5;
                z19 = z12;
                r11 = i16;
                r12 = i15;
                i33 = i28;
            }
            if (z5) {
                eVar6 = eVarK3;
                eVar7 = eVarK4;
                eVar8 = eVar5;
                i34 = 0;
                i35 = 8;
                z21 = true;
                i36 = 1;
            } else {
                eVar6 = eVarK3;
                eVar7 = eVarK4;
                eVar8 = eVar5;
                i34 = 0;
                i35 = 8;
                z21 = true;
                i36 = 1;
            }
            if (this.f1994p == 2) {
                i36 = i34;
            }
            if (i36 != 0) {
                eVar9 = eVar6;
            } else {
                eVar9 = eVar6;
            }
            if (z16) {
                if (this.A == 1) {
                    float f1118 = this.B;
                    z.a aVarL111113 = bVar2.l();
                    aVarL111113.f47294d.m(eVar7, -1.0f);
                    aVarL111113.f47294d.m(eVar9, 1.0f);
                    aVarL111113.f47294d.m(eVar4, f1118);
                    aVarL111113.f47294d.m(eVar3, -f1118);
                    bVar2.c(aVarL111113);
                } else {
                    float f1119 = this.B;
                    z.a aVarL111114 = bVar2.l();
                    aVarL111114.f47294d.m(eVar4, -1.0f);
                    aVarL111114.f47294d.m(eVar3, 1.0f);
                    aVarL111114.f47294d.m(eVar7, f1119);
                    aVarL111114.f47294d.m(eVar9, -f1119);
                    bVar2.c(aVarL111114);
                }
            }
            if (cVar3.h()) {
                d dVar112 = cVar3.f1962f.f1960d;
                float radians14 = (float) Math.toRadians(this.D + 90.0f);
                int iE14 = cVar3.e();
                z.e eVarK111111111110 = bVar2.k(i(2));
                z.e eVarK111111111111 = bVar2.k(i(3));
                z.e eVarK111111111112 = bVar2.k(i(4));
                z.e eVarK111111111113 = bVar2.k(i(5));
                z.e eVarK111111111114 = bVar2.k(dVar112.i(2));
                z.e eVarK111111111115 = bVar2.k(dVar112.i(3));
                z.e eVarK111111111116 = bVar2.k(dVar112.i(4));
                z.e eVarK111111111117 = bVar2.k(dVar112.i(5));
                z.a aVarL111115 = bVar2.l();
                double d1117 = radians14;
                double dSin14 = Math.sin(d1117);
                double d1118 = iE14;
                aVarL111115.f47294d.m(eVarK111111111115, 0.5f);
                aVarL111115.f47294d.m(eVarK111111111117, 0.5f);
                aVarL111115.f47294d.m(eVarK111111111111, -0.5f);
                aVarL111115.f47294d.m(eVarK111111111113, -0.5f);
                aVarL111115.f47292b = -((float) (dSin14 * d1118));
                bVar2.c(aVarL111115);
                z.a aVarL111116 = bVar2.l();
                float fCos14 = (float) (Math.cos(d1117) * d1118);
                aVarL111116.f47294d.m(eVarK111111111114, 0.5f);
                aVarL111116.f47294d.m(eVarK111111111116, 0.5f);
                aVarL111116.f47294d.m(eVarK111111111110, -0.5f);
                aVarL111116.f47294d.m(eVarK111111111112, -0.5f);
                aVarL111116.f47292b = -fCos14;
                bVar2.c(aVarL111116);
            }
            this.k = false;
            this.f1986l = false;
        }
        cVar2 = cVar8;
        eVarK4 = eVarK4;
        i27 = i22;
        i28 = i25;
        i29 = i26;
        z16 = false;
        int[] iArr114 = this.f1999t;
        iArr114[0] = i28;
        iArr114[1] = i29;
        if (z16) {
            int i417 = this.A;
            i31 = -1;
            if (i417 != 0) {
            }
            if (z16) {
                z17 = false;
            } else {
                z17 = false;
            }
            if (iArr[0] == 2) {
                z18 = false;
            } else {
                z18 = false;
            }
            if (z18) {
                i18 = 0;
            }
            cVar3 = this.P;
            boolean z211116 = !cVar3.h();
            char c114 = '\b';
            boolean z211117 = zArr[0];
            boolean z211118 = zArr[1];
            i32 = this.f1992o;
            int[] iArr115 = this.C;
            if (i32 != 2) {
                cVar4 = cVar;
                eVar3 = eVarK;
                eVar4 = eVarK2;
                eVar5 = eVarK5;
                z19 = z12;
                r11 = i16;
                r12 = i15;
                i33 = i28;
            } else {
                cVar4 = cVar;
                eVar3 = eVarK;
                eVar4 = eVarK2;
                eVar5 = eVarK5;
                z19 = z12;
                r11 = i16;
                r12 = i15;
                i33 = i28;
            }
            if (z5) {
                eVar6 = eVarK3;
                eVar7 = eVarK4;
                eVar8 = eVar5;
                i34 = 0;
                i35 = 8;
                z21 = true;
                i36 = 1;
            } else {
                eVar6 = eVarK3;
                eVar7 = eVarK4;
                eVar8 = eVar5;
                i34 = 0;
                i35 = 8;
                z21 = true;
                i36 = 1;
            }
            if (this.f1994p == 2) {
                i36 = i34;
            }
            if (i36 != 0) {
                eVar9 = eVar6;
            } else {
                eVar9 = eVar6;
            }
            if (z16) {
                if (this.A == 1) {
                    float f11110 = this.B;
                    z.a aVarL111117 = bVar2.l();
                    aVarL111117.f47294d.m(eVar7, -1.0f);
                    aVarL111117.f47294d.m(eVar9, 1.0f);
                    aVarL111117.f47294d.m(eVar4, f11110);
                    aVarL111117.f47294d.m(eVar3, -f11110);
                    bVar2.c(aVarL111117);
                } else {
                    float f11111 = this.B;
                    z.a aVarL111118 = bVar2.l();
                    aVarL111118.f47294d.m(eVar4, -1.0f);
                    aVarL111118.f47294d.m(eVar3, 1.0f);
                    aVarL111118.f47294d.m(eVar7, f11111);
                    aVarL111118.f47294d.m(eVar9, -f11111);
                    bVar2.c(aVarL111118);
                }
            }
            if (cVar3.h()) {
                d dVar113 = cVar3.f1962f.f1960d;
                float radians15 = (float) Math.toRadians(this.D + 90.0f);
                int iE15 = cVar3.e();
                z.e eVarK111111111118 = bVar2.k(i(2));
                z.e eVarK111111111119 = bVar2.k(i(3));
                z.e eVarK1111111111110 = bVar2.k(i(4));
                z.e eVarK1111111111111 = bVar2.k(i(5));
                z.e eVarK1111111111112 = bVar2.k(dVar113.i(2));
                z.e eVarK1111111111113 = bVar2.k(dVar113.i(3));
                z.e eVarK1111111111114 = bVar2.k(dVar113.i(4));
                z.e eVarK1111111111115 = bVar2.k(dVar113.i(5));
                z.a aVarL111119 = bVar2.l();
                double d1119 = radians15;
                double dSin15 = Math.sin(d1119);
                double d11110 = iE15;
                aVarL111119.f47294d.m(eVarK1111111111113, 0.5f);
                aVarL111119.f47294d.m(eVarK1111111111115, 0.5f);
                aVarL111119.f47294d.m(eVarK111111111119, -0.5f);
                aVarL111119.f47294d.m(eVarK1111111111111, -0.5f);
                aVarL111119.f47292b = -((float) (dSin15 * d11110));
                bVar2.c(aVarL111119);
                z.a aVarL1111110 = bVar2.l();
                float fCos15 = (float) (Math.cos(d1119) * d11110);
                aVarL1111110.f47294d.m(eVarK1111111111112, 0.5f);
                aVarL1111110.f47294d.m(eVarK1111111111114, 0.5f);
                aVarL1111110.f47294d.m(eVarK111111111118, -0.5f);
                aVarL1111110.f47294d.m(eVarK1111111111110, -0.5f);
                aVarL1111110.f47292b = -fCos15;
                bVar2.c(aVarL1111110);
            }
            this.k = false;
            this.f1986l = false;
        }
        i31 = -1;
        if (z16) {
            z17 = false;
        } else {
            z17 = false;
        }
        if (iArr[0] == 2) {
            z18 = false;
        } else {
            z18 = false;
        }
        if (z18) {
            i18 = 0;
        }
        cVar3 = this.P;
        boolean z211119 = !cVar3.h();
        char c115 = '\b';
        boolean z2111110 = zArr[0];
        boolean z2111111 = zArr[1];
        i32 = this.f1992o;
        int[] iArr116 = this.C;
        if (i32 != 2) {
            cVar4 = cVar;
            eVar3 = eVarK;
            eVar4 = eVarK2;
            eVar5 = eVarK5;
            z19 = z12;
            r11 = i16;
            r12 = i15;
            i33 = i28;
        } else {
            cVar4 = cVar;
            eVar3 = eVarK;
            eVar4 = eVarK2;
            eVar5 = eVarK5;
            z19 = z12;
            r11 = i16;
            r12 = i15;
            i33 = i28;
        }
        if (z5) {
            eVar6 = eVarK3;
            eVar7 = eVarK4;
            eVar8 = eVar5;
            i34 = 0;
            i35 = 8;
            z21 = true;
            i36 = 1;
        } else {
            eVar6 = eVarK3;
            eVar7 = eVarK4;
            eVar8 = eVar5;
            i34 = 0;
            i35 = 8;
            z21 = true;
            i36 = 1;
        }
        if (this.f1994p == 2) {
            i36 = i34;
        }
        if (i36 != 0) {
            eVar9 = eVar6;
        } else {
            eVar9 = eVar6;
        }
        if (z16) {
            if (this.A == 1) {
                float f11112 = this.B;
                z.a aVarL1111111 = bVar2.l();
                aVarL1111111.f47294d.m(eVar7, -1.0f);
                aVarL1111111.f47294d.m(eVar9, 1.0f);
                aVarL1111111.f47294d.m(eVar4, f11112);
                aVarL1111111.f47294d.m(eVar3, -f11112);
                bVar2.c(aVarL1111111);
            } else {
                float f11113 = this.B;
                z.a aVarL1111112 = bVar2.l();
                aVarL1111112.f47294d.m(eVar4, -1.0f);
                aVarL1111112.f47294d.m(eVar3, 1.0f);
                aVarL1111112.f47294d.m(eVar7, f11113);
                aVarL1111112.f47294d.m(eVar9, -f11113);
                bVar2.c(aVarL1111112);
            }
        }
        if (cVar3.h()) {
            d dVar114 = cVar3.f1962f.f1960d;
            float radians16 = (float) Math.toRadians(this.D + 90.0f);
            int iE16 = cVar3.e();
            z.e eVarK1111111111116 = bVar2.k(i(2));
            z.e eVarK1111111111117 = bVar2.k(i(3));
            z.e eVarK1111111111118 = bVar2.k(i(4));
            z.e eVarK1111111111119 = bVar2.k(i(5));
            z.e eVarK11111111111110 = bVar2.k(dVar114.i(2));
            z.e eVarK11111111111111 = bVar2.k(dVar114.i(3));
            z.e eVarK11111111111112 = bVar2.k(dVar114.i(4));
            z.e eVarK11111111111113 = bVar2.k(dVar114.i(5));
            z.a aVarL1111113 = bVar2.l();
            double d11111 = radians16;
            double dSin16 = Math.sin(d11111);
            double d11112 = iE16;
            aVarL1111113.f47294d.m(eVarK11111111111111, 0.5f);
            aVarL1111113.f47294d.m(eVarK11111111111113, 0.5f);
            aVarL1111113.f47294d.m(eVarK1111111111117, -0.5f);
            aVarL1111113.f47294d.m(eVarK1111111111119, -0.5f);
            aVarL1111113.f47292b = -((float) (dSin16 * d11112));
            bVar2.c(aVarL1111113);
            z.a aVarL1111114 = bVar2.l();
            float fCos16 = (float) (Math.cos(d11111) * d11112);
            aVarL1111114.f47294d.m(eVarK11111111111110, 0.5f);
            aVarL1111114.f47294d.m(eVarK11111111111112, 0.5f);
            aVarL1111114.f47294d.m(eVarK1111111111116, -0.5f);
            aVarL1111114.f47294d.m(eVarK1111111111118, -0.5f);
            aVarL1111114.f47292b = -fCos16;
            bVar2.c(aVarL1111114);
        }
        this.k = false;
        this.f1986l = false;
    }

    public boolean c() {
        return this.f1979g0 != 8;
    }

    /* JADX WARN: Code duplicated, block: B:220:0x046e  */
    /* JADX WARN: Code duplicated, block: B:222:0x0474  */
    /* JADX WARN: Code duplicated, block: B:229:0x0490  */
    /* JADX WARN: Code duplicated, block: B:231:0x04b5  */
    /* JADX WARN: Code duplicated, block: B:240:0x04d4  */
    /* JADX WARN: Code duplicated, block: B:257:0x0509  */
    /* JADX WARN: Code duplicated, block: B:259:0x050f  */
    /* JADX WARN: Code duplicated, block: B:270:0x0524  */
    /* JADX WARN: Code duplicated, block: B:275:0x0530  */
    /* JADX WARN: Code duplicated, block: B:277:0x0536  */
    /* JADX WARN: Code duplicated, block: B:278:0x0539  */
    /* JADX WARN: Code duplicated, block: B:281:0x0541  */
    /* JADX WARN: Code duplicated, block: B:287:0x0550 A[PHI: r3
      0x0550: PHI (r3v20 int) = (r3v19 int), (r3v24 int), (r3v24 int), (r3v24 int) binds: [B:280:0x053f, B:282:0x0545, B:283:0x0547, B:285:0x054b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:290:0x0562 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:291:0x0564  */
    /* JADX WARN: Code duplicated, block: B:292:0x0569  */
    /* JADX WARN: Code duplicated, block: B:294:0x056d  */
    /* JADX WARN: Code duplicated, block: B:303:0x0589  */
    /* JADX WARN: Code duplicated, block: B:337:0x05f2  */
    public final void d(z.b bVar, boolean z5, boolean z11, boolean z12, boolean z13, z.e eVar, z.e eVar2, int i11, boolean z14, c cVar, c cVar2, int i12, int i13, int i14, int i15, float f10, boolean z15, boolean z16, boolean z17, boolean z18, boolean z19, int i16, int i17, int i18, int i19, float f11, boolean z21) {
        boolean z22;
        boolean z23;
        int iMin;
        boolean z24;
        int i21;
        int i22;
        boolean z25;
        z.e eVarK;
        z.e eVarK2;
        c cVar3;
        z.e eVar3;
        int i23;
        int i24;
        boolean z26;
        boolean z27;
        boolean z28;
        boolean z29;
        d dVar;
        boolean z31;
        int iMin2;
        boolean z32;
        int i25;
        int iE;
        int i26;
        int i27;
        HashSet hashSet;
        boolean z33;
        int i28;
        int i29;
        int i31;
        int i32;
        int i33;
        boolean z34;
        boolean z35;
        int i34;
        bVar = bVar;
        int i35 = i18;
        int i36 = i19;
        z.e eVarK3 = bVar.k(cVar);
        z.e eVarK4 = bVar.k(cVar2);
        z.e eVarK5 = bVar.k(cVar.f1962f);
        z.e eVarK6 = bVar.k(cVar2.f1962f);
        boolean zH = cVar.h();
        boolean zH2 = cVar2.h();
        boolean zH3 = this.P.h();
        int i37 = zH2 ? (zH ? 1 : 0) + 1 : zH ? 1 : 0;
        if (zH3) {
            i37++;
        }
        int i38 = i37;
        int i39 = z15 ? 3 : i16;
        int iE2 = z.d.e(i11);
        boolean z36 = (iE2 == 0 || iE2 == 1 || iE2 != 2 || i39 == 4) ? false : true;
        int i41 = this.f1980h;
        if (i41 == -1 || !z5) {
            i41 = i13;
            z22 = z36;
        } else {
            this.f1980h = -1;
            z22 = false;
        }
        int i42 = this.f1982i;
        if (i42 == -1 || z5) {
            z23 = z22;
        } else {
            this.f1982i = -1;
            i41 = i42;
            z23 = false;
        }
        boolean z37 = z23;
        if (this.f1979g0 == 8) {
            z24 = false;
            iMin = 0;
        } else {
            iMin = i41;
            z24 = z37;
        }
        if (z21) {
            if (!zH && !zH2 && !zH3) {
                bVar.d(eVarK3, i12);
            } else if (zH && !zH2) {
                i21 = 8;
                bVar.e(eVarK3, eVarK5, cVar.e(), 8);
            }
            i21 = 8;
        } else {
            i21 = 8;
        }
        if (z24) {
            if (i38 == 2 || z15 || !(i39 == 1 || i39 == 0)) {
                if (i35 == -2) {
                    i35 = iMin;
                }
                if (i36 == -2) {
                    i36 = iMin;
                }
                if (iMin > 0 && i39 != 1) {
                    iMin = 0;
                }
                if (i35 > 0) {
                    bVar.f(eVarK4, eVarK3, i35, 8);
                    iMin = Math.max(iMin, i35);
                }
                if (i36 > 0) {
                    if (!z11 || i39 != 1) {
                        bVar.g(eVarK4, eVarK3, i36, 8);
                    }
                    iMin = Math.min(iMin, i36);
                }
                if (i39 == 1) {
                    if (z11) {
                        bVar.e(eVarK4, eVarK3, iMin, 8);
                    } else if (z17) {
                        bVar.e(eVarK4, eVarK3, iMin, 5);
                        bVar.g(eVarK4, eVarK3, iMin, 8);
                    } else {
                        bVar.e(eVarK4, eVarK3, iMin, 5);
                        bVar.g(eVarK4, eVarK3, iMin, 8);
                    }
                } else if (i39 == 2) {
                    int i43 = cVar.f1961e;
                    if (i43 == 3 || i43 == 5) {
                        eVarK = bVar.k(this.T.i(3));
                        eVarK2 = bVar.k(this.T.i(5));
                    } else {
                        eVarK = bVar.k(this.T.i(2));
                        eVarK2 = bVar.k(this.T.i(4));
                    }
                    z.a aVarL = bVar.l();
                    int i44 = i35;
                    aVarL.f47294d.m(eVarK4, -1.0f);
                    aVarL.f47294d.m(eVarK3, 1.0f);
                    aVarL.f47294d.m(eVarK2, f11);
                    aVarL.f47294d.m(eVarK, -f11);
                    bVar.c(aVarL);
                    if (z11) {
                        z24 = false;
                    }
                    z25 = z13;
                    i22 = i44;
                } else {
                    i22 = i35;
                    z25 = true;
                }
            } else {
                int iMax = Math.max(i35, iMin);
                if (i36 > 0) {
                    iMax = Math.min(i36, iMax);
                }
                bVar.e(eVarK4, eVarK3, iMax, 8);
                z25 = z13;
                i22 = i35;
                z24 = false;
            }
            if (z21 || z17) {
                boolean z38 = z25;
                if (i38 >= 2 && z11 && z38) {
                    bVar.f(eVarK3, eVar, 0, 8);
                    c cVar4 = this.M;
                    boolean z39 = z5 || cVar4.f1962f == null;
                    if (!z5 && (cVar3 = cVar4.f1962f) != null) {
                        d dVar2 = cVar3.f1960d;
                        if (dVar2.W != 0.0f) {
                            int[] iArr = dVar2.f1995p0;
                            if (iArr[0] == 3 && iArr[1] == 3) {
                                z39 = true;
                            } else {
                                z39 = false;
                            }
                        } else {
                            z39 = false;
                        }
                    }
                    if (z39) {
                        bVar.f(eVar2, eVarK4, 0, 8);
                        return;
                    }
                    return;
                }
                return;
            }
            if (zH || zH2 || zH3) {
                if (zH && !zH2) {
                    cVar2 = cVar2;
                    eVarK4 = eVarK4;
                    z25 = z25;
                    eVar3 = eVarK6;
                    z31 = z11;
                    i34 = (z11 && (cVar.f1962f.f1960d instanceof a)) ? 8 : 5;
                } else if (zH || !zH2) {
                    eVar3 = eVarK6;
                    if (zH && zH2) {
                        d dVar3 = cVar.f1962f.f1960d;
                        d dVar4 = cVar2.f1962f.f1960d;
                        z25 = z25;
                        d dVar5 = this.T;
                        int i45 = 6;
                        if (z24) {
                            if (i39 == 0) {
                                if (i36 != 0 || i22 != 0) {
                                    i32 = 5;
                                    i33 = 5;
                                    z34 = true;
                                    z35 = false;
                                    z27 = true;
                                } else if (eVarK5.f47322g && eVar3.f47322g) {
                                    bVar.e(eVarK3, eVarK5, cVar.e(), 8);
                                    bVar.e(eVarK4, eVar3, -cVar2.e(), 8);
                                    return;
                                } else {
                                    i32 = 8;
                                    i33 = 8;
                                    z34 = false;
                                    z35 = true;
                                    z27 = false;
                                }
                                if ((dVar3 instanceof a) || (dVar4 instanceof a)) {
                                    bVar = bVar;
                                    i39 = i39;
                                    eVarK3 = eVarK3;
                                    eVarK4 = eVarK4;
                                    z28 = z35;
                                    eVar2 = eVar2;
                                    i23 = i32;
                                    eVarK5 = eVarK5;
                                    i45 = 6;
                                    z26 = z34;
                                    i24 = 4;
                                } else {
                                    bVar = bVar;
                                    eVarK3 = eVarK3;
                                    eVarK4 = eVarK4;
                                    z28 = z35;
                                    i23 = i32;
                                    eVarK5 = eVarK5;
                                    i45 = 6;
                                    z26 = z34;
                                    i24 = i33;
                                    i39 = i39;
                                    eVar2 = eVar2;
                                }
                            } else {
                                if (i39 == 2) {
                                    if ((dVar3 instanceof a) || (dVar4 instanceof a)) {
                                        i23 = 5;
                                    } else {
                                        bVar = bVar;
                                        i39 = i39;
                                        eVarK3 = eVarK3;
                                        eVarK4 = eVarK4;
                                        eVarK5 = eVarK5;
                                        i45 = 6;
                                        i23 = 5;
                                        i24 = 5;
                                    }
                                    z26 = true;
                                    z27 = true;
                                    z28 = false;
                                    eVar2 = eVar2;
                                } else if (i39 == 1) {
                                    i23 = 8;
                                } else if (i39 == 3) {
                                    i39 = i39;
                                    if (this.A != -1) {
                                        if (z15) {
                                            if (i17 == 2 || i17 == 1) {
                                                i29 = 5;
                                                i31 = 4;
                                            } else {
                                                i29 = 8;
                                                i31 = 5;
                                            }
                                            i24 = i31;
                                            z26 = true;
                                            z27 = true;
                                            z28 = true;
                                        } else {
                                            if (i36 > 0) {
                                                bVar = bVar;
                                                eVar2 = eVar2;
                                                eVarK3 = eVarK3;
                                                eVarK4 = eVarK4;
                                                eVarK5 = eVarK5;
                                                i45 = 6;
                                                i23 = 5;
                                            } else if (i36 != 0 || i22 != 0) {
                                                bVar = bVar;
                                                eVar2 = eVar2;
                                                eVarK3 = eVarK3;
                                                eVarK4 = eVarK4;
                                                eVarK5 = eVarK5;
                                                i45 = 6;
                                                i23 = 5;
                                                i24 = 4;
                                            } else if (z18) {
                                                i29 = (dVar3 == dVar5 || dVar4 == dVar5) ? 5 : 4;
                                                i24 = 4;
                                                z26 = true;
                                                z27 = true;
                                                z28 = true;
                                            } else {
                                                bVar = bVar;
                                                eVar2 = eVar2;
                                                eVarK3 = eVarK3;
                                                eVarK4 = eVarK4;
                                                eVarK5 = eVarK5;
                                                i45 = 6;
                                                i23 = 5;
                                                i24 = 8;
                                            }
                                            z26 = true;
                                            z27 = true;
                                            z28 = true;
                                        }
                                        i23 = i29;
                                        bVar = bVar;
                                    } else if (z18) {
                                        bVar = bVar;
                                        eVar2 = eVar2;
                                        eVarK3 = eVarK3;
                                        eVarK4 = eVarK4;
                                        eVarK5 = eVarK5;
                                        i23 = 8;
                                        i45 = z11 ? 5 : 4;
                                    } else {
                                        bVar = bVar;
                                        eVar2 = eVar2;
                                        eVarK3 = eVarK3;
                                        eVarK4 = eVarK4;
                                        eVarK5 = eVarK5;
                                        i23 = 8;
                                        i45 = 8;
                                    }
                                    i24 = 5;
                                    z26 = true;
                                    z27 = true;
                                    z28 = true;
                                } else {
                                    i23 = 5;
                                    i24 = 4;
                                    z26 = false;
                                    z27 = false;
                                }
                                i24 = 4;
                                z26 = true;
                                z27 = true;
                                z28 = false;
                                eVar2 = eVar2;
                            }
                            if (z27 || eVarK5 != eVar3 || dVar3 == dVar5) {
                                z29 = true;
                            } else {
                                z27 = false;
                                z29 = false;
                            }
                            if (z26) {
                                if (z24 && !z16 && !z18 && eVarK5 == eVar && eVar3 == eVar2) {
                                    i45 = 8;
                                    z31 = false;
                                    i28 = 8;
                                    z33 = false;
                                } else {
                                    z31 = z11;
                                    z33 = z29;
                                    i28 = i23;
                                }
                                z.e eVar4 = eVarK5;
                                dVar = dVar4;
                                bVar.b(eVarK3, eVar4, cVar.e(), f10, eVar3, eVarK4, cVar2.e(), i45);
                                eVarK5 = eVar4;
                                i23 = i28;
                                z29 = z33;
                            } else {
                                dVar = dVar4;
                                z31 = z11;
                            }
                            if (this.f1979g0 != 8 && ((hashSet = cVar2.f1957a) == null || hashSet.size() <= 0)) {
                                return;
                            }
                            if (z27) {
                                if (z31 && eVarK5 != eVar3 && !z24 && ((dVar3 instanceof a) || (dVar instanceof a))) {
                                    i23 = 6;
                                }
                                bVar.f(eVarK3, eVarK5, cVar.e(), i23);
                                bVar.g(eVarK4, eVar3, -cVar2.e(), i23);
                            }
                            if (z31 || !z19 || (dVar3 instanceof a) || (dVar instanceof a) || dVar == dVar5) {
                                iMin2 = i24;
                                z32 = z29;
                            } else {
                                iMin2 = 6;
                                i23 = 6;
                                z32 = true;
                            }
                            if (z32) {
                                if (z28 && (!z18 || z12)) {
                                    if (dVar3 != dVar5 && dVar != dVar5) {
                                        i45 = iMin2;
                                    }
                                    if ((dVar3 instanceof h) || (dVar instanceof h)) {
                                        i45 = 5;
                                    }
                                    if ((dVar3 instanceof a) || (dVar instanceof a)) {
                                        i45 = 5;
                                    }
                                    if (z18) {
                                        i27 = 5;
                                    } else {
                                        i27 = i45;
                                    }
                                    iMin2 = Math.max(i27, iMin2);
                                }
                                if (z31) {
                                    iMin2 = Math.min(i23, iMin2);
                                    if (z15 || z18 || !(dVar3 == dVar5 || dVar == dVar5)) {
                                        i26 = iMin2;
                                    } else {
                                        i26 = 4;
                                    }
                                } else {
                                    i26 = iMin2;
                                }
                                bVar.e(eVarK3, eVarK5, cVar.e(), i26);
                                bVar.e(eVarK4, eVar3, -cVar2.e(), i26);
                            }
                            if (z31) {
                                if (eVar == eVarK5) {
                                    iE = cVar.e();
                                } else {
                                    iE = 0;
                                }
                                if (eVarK5 != eVar) {
                                    bVar.f(eVarK3, eVar, iE, 5);
                                }
                            }
                            if (z31 || !z24 || i14 != 0 || i22 != 0) {
                                i25 = 5;
                            } else if (z24 && i39 == 3) {
                                bVar.f(eVarK4, eVarK3, 0, 8);
                                i25 = 5;
                            } else {
                                i25 = 5;
                                bVar.f(eVarK4, eVarK3, 0, 5);
                            }
                        } else {
                            if (eVarK5.f47322g && eVar3.f47322g) {
                                bVar.b(eVarK3, eVarK5, cVar.e(), f10, eVar3, eVarK4, cVar2.e(), 8);
                                if (z11 && z25) {
                                    int iE3 = cVar2.f1962f != null ? cVar2.e() : 0;
                                    if (eVar3 != eVar2) {
                                        bVar.f(eVar2, eVarK4, iE3, 5);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            i23 = 5;
                            i24 = 4;
                            z26 = true;
                            z27 = true;
                        }
                        z28 = false;
                        if (z27) {
                            z29 = true;
                        } else {
                            z29 = true;
                        }
                        if (z26) {
                            if (z24) {
                                z31 = z11;
                                z33 = z29;
                                i28 = i23;
                            } else {
                                z31 = z11;
                                z33 = z29;
                                i28 = i23;
                            }
                            z.e eVar5 = eVarK5;
                            dVar = dVar4;
                            bVar.b(eVarK3, eVar5, cVar.e(), f10, eVar3, eVarK4, cVar2.e(), i45);
                            eVarK5 = eVar5;
                            i23 = i28;
                            z29 = z33;
                        } else {
                            dVar = dVar4;
                            z31 = z11;
                        }
                        if (this.f1979g0 != 8) {
                        }
                        if (z27) {
                            if (z31) {
                                i23 = 6;
                            }
                            bVar.f(eVarK3, eVarK5, cVar.e(), i23);
                            bVar.g(eVarK4, eVar3, -cVar2.e(), i23);
                        }
                        if (z31) {
                            iMin2 = i24;
                            z32 = z29;
                        } else {
                            iMin2 = i24;
                            z32 = z29;
                        }
                        if (z32) {
                            if (z28) {
                                if (dVar3 != dVar5) {
                                    i45 = iMin2;
                                }
                                if (dVar3 instanceof h) {
                                    i45 = 5;
                                } else {
                                    i45 = 5;
                                }
                                if (dVar3 instanceof a) {
                                    i45 = 5;
                                } else {
                                    i45 = 5;
                                }
                                if (z18) {
                                    i27 = 5;
                                } else {
                                    i27 = i45;
                                }
                                iMin2 = Math.max(i27, iMin2);
                            }
                            if (z31) {
                                iMin2 = Math.min(i23, iMin2);
                                if (z15) {
                                    i26 = iMin2;
                                } else {
                                    i26 = iMin2;
                                }
                            } else {
                                i26 = iMin2;
                            }
                            bVar.e(eVarK3, eVarK5, cVar.e(), i26);
                            bVar.e(eVarK4, eVar3, -cVar2.e(), i26);
                        }
                        if (z31) {
                            if (eVar == eVarK5) {
                                iE = cVar.e();
                            } else {
                                iE = 0;
                            }
                            if (eVarK5 != eVar) {
                                bVar.f(eVarK3, eVar, iE, 5);
                            }
                        }
                        if (z31) {
                            i25 = 5;
                        } else {
                            i25 = 5;
                        }
                    }
                    i34 = i25;
                } else {
                    eVar3 = eVarK6;
                    bVar.e(eVarK4, eVar3, -cVar2.e(), 8);
                    if (z11) {
                        bVar.f(eVarK3, eVar, 0, 5);
                        cVar2 = cVar2;
                        i25 = 5;
                        eVarK4 = eVarK4;
                        z25 = z25;
                    }
                    z31 = z11;
                    i34 = i25;
                }
                if (z31 || !z25) {
                    return;
                }
                int iE4 = cVar2.f1962f != null ? cVar2.e() : 0;
                if (eVar3 != eVar2) {
                    bVar.f(eVar2, eVarK4, iE4, i34);
                    return;
                }
                return;
            }
            eVar3 = eVarK6;
            i25 = 5;
            z31 = z11;
            i34 = i25;
            if (z31) {
                return;
            } else {
                return;
            }
        }
        if (z14) {
            bVar.e(eVarK4, eVarK3, 0, 3);
            if (i14 > 0) {
                bVar.f(eVarK4, eVarK3, i14, i21);
            }
            if (i15 < Integer.MAX_VALUE) {
                bVar.g(eVarK4, eVarK3, i15, i21);
            }
        } else {
            bVar.e(eVarK4, eVarK3, iMin, i21);
        }
        z25 = z13;
        i22 = i35;
        if (z21) {
        }
        boolean z310 = z25;
        if (i38 >= 2) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:123:0x025a  */
    public final void e(int i11, d dVar, int i12, int i13) {
        boolean z5;
        if (i11 != 7) {
            if (i11 != 8 || (i12 != 2 && i12 != 4)) {
                if (i11 != 9 || (i12 != 3 && i12 != 5)) {
                    if (i11 == 8 && i12 == 8) {
                        i(2).a(dVar.i(2), 0);
                        i(4).a(dVar.i(4), 0);
                        i(8).a(dVar.i(i12), 0);
                        return;
                    }
                    if (i11 == 9 && i12 == 9) {
                        i(3).a(dVar.i(3), 0);
                        i(5).a(dVar.i(5), 0);
                        i(9).a(dVar.i(i12), 0);
                        return;
                    }
                    c cVarI = i(i11);
                    c cVarI2 = dVar.i(i12);
                    if (cVarI.i(cVarI2)) {
                        if (i11 == 6) {
                            c cVarI3 = i(3);
                            c cVarI4 = i(5);
                            if (cVarI3 != null) {
                                cVarI3.j();
                            }
                            if (cVarI4 != null) {
                                cVarI4.j();
                            }
                        } else if (i11 == 3 || i11 == 5) {
                            c cVarI5 = i(6);
                            if (cVarI5 != null) {
                                cVarI5.j();
                            }
                            c cVarI6 = i(7);
                            if (cVarI6.f1962f != cVarI2) {
                                cVarI6.j();
                            }
                            c cVarF = i(i11).f();
                            c cVarI7 = i(9);
                            if (cVarI7.h()) {
                                cVarF.j();
                                cVarI7.j();
                            }
                        } else if (i11 == 2 || i11 == 4) {
                            c cVarI8 = i(7);
                            if (cVarI8.f1962f != cVarI2) {
                                cVarI8.j();
                            }
                            c cVarF2 = i(i11).f();
                            c cVarI9 = i(8);
                            if (cVarI9.h()) {
                                cVarF2.j();
                                cVarI9.j();
                            }
                        }
                        cVarI.a(cVarI2, i13);
                    }
                }
                c cVarI10 = dVar.i(i12);
                i(3).a(cVarI10, 0);
                i(5).a(cVarI10, 0);
                i(9).a(cVarI10, 0);
                return;
            }
            c cVarI11 = i(2);
            c cVarI12 = dVar.i(i12);
            c cVarI13 = i(4);
            cVarI11.a(cVarI12, 0);
            cVarI13.a(cVarI12, 0);
            i(8).a(cVarI12, 0);
            return;
        }
        if (i12 != 7) {
            if (i12 == 2 || i12 == 4) {
                e(2, dVar, i12, 0);
                e(4, dVar, i12, 0);
                i(7).a(dVar.i(i12), 0);
                return;
            } else {
                if (i12 != 3) {
                    if (i12 == 5) {
                    }
                }
                e(3, dVar, i12, 0);
                e(5, dVar, i12, 0);
                i(7).a(dVar.i(i12), 0);
                return;
            }
        }
        c cVarI14 = i(2);
        c cVarI15 = i(4);
        c cVarI16 = i(3);
        c cVarI17 = i(5);
        boolean z11 = true;
        if (cVarI14 != null && cVarI14.h()) {
            z5 = false;
        } else if (cVarI15 == null || !cVarI15.h()) {
            e(2, dVar, 2, 0);
            e(4, dVar, 4, 0);
            z5 = true;
        } else {
            z5 = false;
        }
        if (cVarI16 != null && cVarI16.h()) {
            z11 = false;
        } else if (cVarI17 == null || !cVarI17.h()) {
            e(3, dVar, 3, 0);
            e(5, dVar, 5, 0);
        } else {
            z11 = false;
        }
        if (z5 && z11) {
            i(7).a(dVar.i(7), 0);
        } else if (z5) {
            i(8).a(dVar.i(8), 0);
        } else if (z11) {
            i(9).a(dVar.i(9), 0);
        }
    }

    public final void f(c cVar, c cVar2, int i11) {
        if (cVar.f1960d == this) {
            e(cVar.f1961e, cVar2.f1960d, cVar2.f1961e, i11);
        }
    }

    public final void g(z.b bVar) {
        bVar.k(this.I);
        bVar.k(this.J);
        bVar.k(this.K);
        bVar.k(this.L);
        if (this.f1967a0 > 0) {
            bVar.k(this.M);
        }
    }

    public final void h() {
        if (this.f1972d == null) {
            k kVar = new k(this);
            kVar.f3878h.f3853e = 4;
            kVar.f3879i.f3853e = 5;
            kVar.f3876f = 0;
            this.f1972d = kVar;
        }
        if (this.f1974e == null) {
            m mVar = new m(this);
            c0.f fVar = new c0.f(mVar);
            mVar.k = fVar;
            mVar.f3864l = null;
            mVar.f3878h.f3853e = 6;
            mVar.f3879i.f3853e = 7;
            fVar.f3853e = 8;
            mVar.f3876f = 1;
            this.f1974e = mVar;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public c i(int i11) {
        switch (z.d.e(i11)) {
            case 0:
                return null;
            case 1:
                return this.I;
            case 2:
                return this.J;
            case 3:
                return this.K;
            case 4:
                return this.L;
            case 5:
                return this.M;
            case 6:
                return this.P;
            case 7:
                return this.N;
            case 8:
                return this.O;
            default:
                throw new AssertionError(a2.b.t(i11));
        }
    }

    public final int j(int i11) {
        int[] iArr = this.f1995p0;
        if (i11 == 0) {
            return iArr[0];
        }
        if (i11 == 1) {
            return iArr[1];
        }
        return 0;
    }

    public final int k() {
        if (this.f1979g0 == 8) {
            return 0;
        }
        return this.V;
    }

    public final d l(int i11) {
        c cVar;
        c cVar2;
        if (i11 == 0) {
            c cVar3 = this.K;
            c cVar4 = cVar3.f1962f;
            if (cVar4 != null && cVar4.f1962f == cVar3) {
                return cVar4.f1960d;
            }
        } else if (i11 == 1 && (cVar2 = (cVar = this.L).f1962f) != null && cVar2.f1962f == cVar) {
            return cVar2.f1960d;
        }
        return null;
    }

    public final d m(int i11) {
        c cVar;
        c cVar2;
        if (i11 == 0) {
            c cVar3 = this.I;
            c cVar4 = cVar3.f1962f;
            if (cVar4 != null && cVar4.f1962f == cVar3) {
                return cVar4.f1960d;
            }
        } else if (i11 == 1 && (cVar2 = (cVar = this.J).f1962f) != null && cVar2.f1962f == cVar) {
            return cVar2.f1960d;
        }
        return null;
    }

    public void n(StringBuilder sb2) {
        sb2.append("  " + this.f1984j + ":{\n");
        StringBuilder sb3 = new StringBuilder("    actualWidth:");
        sb3.append(this.U);
        sb2.append(sb3.toString());
        sb2.append("\n");
        sb2.append("    actualHeight:" + this.V);
        sb2.append("\n");
        sb2.append("    actualLeft:" + this.Y);
        sb2.append("\n");
        sb2.append("    actualTop:" + this.Z);
        sb2.append("\n");
        p(sb2, "left", this.I);
        p(sb2, "top", this.J);
        p(sb2, "right", this.K);
        p(sb2, "bottom", this.L);
        p(sb2, "baseline", this.M);
        p(sb2, "centerX", this.N);
        p(sb2, "centerY", this.O);
        int i11 = this.U;
        int i12 = this.f1969b0;
        int[] iArr = this.C;
        int i13 = iArr[0];
        int i14 = this.f2000u;
        int i15 = this.f1997r;
        float f10 = this.f2002w;
        int[] iArr2 = this.f1995p0;
        int i16 = iArr2[0];
        float[] fArr = this.k0;
        float f11 = fArr[0];
        o(sb2, "    width", i11, i12, i13, i14, i15, f10, i16);
        int i17 = this.V;
        int i18 = this.f1971c0;
        int i19 = iArr[1];
        int i21 = this.f2003x;
        int i22 = this.f1998s;
        float f12 = this.f2005z;
        int i23 = iArr2[1];
        float f13 = fArr[1];
        o(sb2, "    height", i17, i18, i19, i21, i22, f12, i23);
        float f14 = this.W;
        int i24 = this.X;
        if (f14 != 0.0f) {
            sb2.append("    dimensionRatio");
            sb2.append(" :  [");
            sb2.append(f14);
            sb2.append(",");
            sb2.append(i24);
            sb2.append("");
            sb2.append("],\n");
        }
        H(sb2, "    horizontalBias", this.f1973d0, 0.5f);
        H(sb2, "    verticalBias", this.f1975e0, 0.5f);
        G(this.f1983i0, 0, "    horizontalChainStyle", sb2);
        G(this.f1985j0, 0, "    verticalChainStyle", sb2);
        sb2.append("  }");
    }

    public final int q() {
        if (this.f1979g0 == 8) {
            return 0;
        }
        return this.U;
    }

    public final int r() {
        d dVar = this.T;
        return (dVar == null || !(dVar instanceof e)) ? this.Y : ((e) dVar).f2012x0 + this.Y;
    }

    public final int s() {
        d dVar = this.T;
        return (dVar == null || !(dVar instanceof e)) ? this.Z : ((e) dVar).f2013y0 + this.Z;
    }

    public final boolean t(int i11) {
        if (i11 == 0) {
            if ((this.I.f1962f != null ? 1 : 0) + (this.K.f1962f != null ? 1 : 0) < 2) {
                return true;
            }
            return false;
        }
        if ((this.J.f1962f != null ? 1 : 0) + (this.L.f1962f != null ? 1 : 0) + (this.M.f1962f != null ? 1 : 0) < 2) {
            return true;
        }
        return false;
    }

    public String toString() {
        StringBuilder sbC = z.d.c("");
        sbC.append(this.f1981h0 != null ? a2.b.k(new StringBuilder("id: "), this.f1981h0, " ") : "");
        sbC.append("(");
        sbC.append(this.Y);
        sbC.append(", ");
        sbC.append(this.Z);
        sbC.append(") - (");
        sbC.append(this.U);
        sbC.append(" x ");
        return a2.b.g(this.V, ")", sbC);
    }

    public final boolean u(int i11, int i12) {
        c cVar;
        c cVar2;
        c cVar3;
        c cVar4;
        if (i11 == 0) {
            c cVar5 = this.I;
            c cVar6 = cVar5.f1962f;
            if (cVar6 != null && cVar6.f1959c && (cVar4 = (cVar3 = this.K).f1962f) != null && cVar4.f1959c) {
                if ((cVar4.d() - cVar3.e()) - (cVar5.e() + cVar5.f1962f.d()) >= i12) {
                    return true;
                }
            }
            return false;
        }
        c cVar7 = this.J;
        c cVar8 = cVar7.f1962f;
        if (cVar8 != null && cVar8.f1959c && (cVar2 = (cVar = this.L).f1962f) != null && cVar2.f1959c) {
            if ((cVar2.d() - cVar.e()) - (cVar7.e() + cVar7.f1962f.d()) >= i12) {
                return true;
            }
        }
        return false;
    }

    public final void v(int i11, int i12, int i13, int i14, d dVar) {
        i(i11).b(dVar.i(i12), i13, i14, true);
    }

    public final boolean w(int i11) {
        c cVar;
        c cVar2;
        int i12 = i11 * 2;
        c[] cVarArr = this.Q;
        c cVar3 = cVarArr[i12];
        c cVar4 = cVar3.f1962f;
        return (cVar4 == null || cVar4.f1962f == cVar3 || (cVar2 = (cVar = cVarArr[i12 + 1]).f1962f) == null || cVar2.f1962f != cVar) ? false : true;
    }

    public final boolean x() {
        c cVar = this.I;
        c cVar2 = cVar.f1962f;
        if (cVar2 == null || cVar2.f1962f != cVar) {
            c cVar3 = this.K;
            c cVar4 = cVar3.f1962f;
            if (cVar4 == null || cVar4.f1962f != cVar3) {
                return false;
            }
        }
        return true;
    }

    public final boolean y() {
        c cVar = this.J;
        c cVar2 = cVar.f1962f;
        if (cVar2 == null || cVar2.f1962f != cVar) {
            c cVar3 = this.L;
            c cVar4 = cVar3.f1962f;
            if (cVar4 == null || cVar4.f1962f != cVar3) {
                return false;
            }
        }
        return true;
    }

    public final boolean z() {
        return this.f1978g && this.f1979g0 != 8;
    }
}
