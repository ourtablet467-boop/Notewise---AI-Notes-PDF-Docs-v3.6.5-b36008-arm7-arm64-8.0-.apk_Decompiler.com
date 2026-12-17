package z;

import ay.w;
import java.util.ArrayList;
import java.util.Arrays;
import ko.h;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static boolean f47296q;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c f47300d;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final h f47308m;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public a f47311p;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f47297a = 1000;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f47298b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f47299c = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f47301e = 32;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f47302f = 32;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f47304h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean[] f47305i = new boolean[32];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f47306j = 1;
    public int k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f47307l = 32;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public e[] f47309n = new e[1000];

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f47310o = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public a[] f47303g = new a[32];

    public b() {
        s();
        h hVar = new h(21);
        hVar.f26573c = new u0.d();
        hVar.f26574d = new u0.d();
        hVar.f26575e = new e[32];
        this.f47308m = hVar;
        c cVar = new c(hVar);
        cVar.f47312f = new e[128];
        cVar.f47313g = new e[128];
        cVar.f47314h = 0;
        cVar.f47315i = new p00.e(cVar);
        this.f47300d = cVar;
        this.f47311p = new a(hVar);
    }

    public static int n(Object obj) {
        e eVar = ((b0.c) obj).f1965i;
        if (eVar != null) {
            return (int) (eVar.f47321f + 0.5f);
        }
        return 0;
    }

    public final e a(int i11) {
        u0.d dVar = (u0.d) this.f47308m.f26574d;
        int i12 = dVar.f40617c;
        Object obj = null;
        if (i12 > 0) {
            int i13 = i12 - 1;
            Object[] objArr = dVar.f40616b;
            Object obj2 = objArr[i13];
            objArr[i13] = null;
            dVar.f40617c = i13;
            obj = obj2;
        }
        e eVar = (e) obj;
        if (eVar == null) {
            eVar = new e(i11);
            eVar.f47327m = i11;
        } else {
            eVar.c();
            eVar.f47327m = i11;
        }
        int i14 = this.f47310o;
        int i15 = this.f47297a;
        if (i14 >= i15) {
            int i16 = i15 * 2;
            this.f47297a = i16;
            this.f47309n = (e[]) Arrays.copyOf(this.f47309n, i16);
        }
        e[] eVarArr = this.f47309n;
        int i17 = this.f47310o;
        this.f47310o = i17 + 1;
        eVarArr[i17] = eVar;
        return eVar;
    }

    public final void b(e eVar, e eVar2, int i11, float f10, e eVar3, e eVar4, int i12, int i13) {
        a aVarL = l();
        if (eVar2 == eVar3) {
            aVarL.f47294d.m(eVar, 1.0f);
            aVarL.f47294d.m(eVar4, 1.0f);
            aVarL.f47294d.m(eVar2, -2.0f);
        } else if (f10 == 0.5f) {
            aVarL.f47294d.m(eVar, 1.0f);
            aVarL.f47294d.m(eVar2, -1.0f);
            aVarL.f47294d.m(eVar3, -1.0f);
            aVarL.f47294d.m(eVar4, 1.0f);
            if (i11 > 0 || i12 > 0) {
                aVarL.f47292b = (-i11) + i12;
            }
        } else if (f10 <= 0.0f) {
            aVarL.f47294d.m(eVar, -1.0f);
            aVarL.f47294d.m(eVar2, 1.0f);
            aVarL.f47292b = i11;
        } else if (f10 >= 1.0f) {
            aVarL.f47294d.m(eVar4, -1.0f);
            aVarL.f47294d.m(eVar3, 1.0f);
            aVarL.f47292b = -i12;
        } else {
            float f11 = 1.0f - f10;
            aVarL.f47294d.m(eVar, f11 * 1.0f);
            aVarL.f47294d.m(eVar2, f11 * (-1.0f));
            aVarL.f47294d.m(eVar3, (-1.0f) * f10);
            aVarL.f47294d.m(eVar4, 1.0f * f10);
            if (i11 > 0 || i12 > 0) {
                aVarL.f47292b = (i12 * f10) + ((-i11) * f11);
            }
        }
        if (i13 != 8) {
            aVarL.a(this, i13);
        }
        c(aVarL);
    }

    /* JADX WARN: Code duplicated, block: B:120:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:58:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:76:0x0109  */
    public final void c(a aVar) {
        boolean z5;
        boolean z11;
        e eVarF;
        if (this.k + 1 >= this.f47307l || this.f47306j + 1 >= this.f47302f) {
            o();
        }
        if (aVar.f47295e) {
            z5 = false;
        } else {
            ArrayList arrayList = aVar.f47293c;
            if (this.f47303g.length != 0) {
                boolean z12 = false;
                while (!z12) {
                    int i11 = aVar.f47294d.i();
                    for (int i12 = 0; i12 < i11; i12++) {
                        e eVarK = aVar.f47294d.k(i12);
                        if (eVarK.f47319d != -1 || eVarK.f47322g) {
                            arrayList.add(eVarK);
                        }
                    }
                    int size = arrayList.size();
                    if (size > 0) {
                        for (int i13 = 0; i13 < size; i13++) {
                            e eVar = (e) arrayList.get(i13);
                            if (eVar.f47322g) {
                                aVar.h(this, eVar, true);
                            } else {
                                aVar.i(this, this.f47303g[eVar.f47319d], true);
                            }
                        }
                        arrayList.clear();
                    } else {
                        z12 = true;
                    }
                }
                if (aVar.f47291a != null && aVar.f47294d.i() == 0) {
                    aVar.f47295e = true;
                    this.f47298b = true;
                }
            }
            if (aVar.e()) {
                return;
            }
            float f10 = aVar.f47292b;
            float f11 = 0.0f;
            if (f10 < 0.0f) {
                aVar.f47292b = f10 * (-1.0f);
                w wVar = aVar.f47294d;
                int i14 = wVar.f1890d;
                for (int i15 = 0; i14 != -1 && i15 < wVar.f1888b; i15++) {
                    float[] fArr = (float[]) wVar.k;
                    fArr[i14] = fArr[i14] * (-1.0f);
                    i14 = ((int[]) wVar.f1896j)[i14];
                }
            }
            int i16 = aVar.f47294d.i();
            float f12 = 0.0f;
            float f13 = 0.0f;
            e eVar2 = null;
            e eVar3 = null;
            int i17 = 0;
            boolean z13 = false;
            boolean z14 = false;
            while (i17 < i16) {
                float fL = aVar.f47294d.l(i17);
                e eVarK2 = aVar.f47294d.k(i17);
                float f14 = f11;
                if (eVarK2.f47327m == 1) {
                    if (eVar2 == null) {
                        if (eVarK2.f47326l <= 1) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        eVar2 = eVarK2;
                        f12 = fL;
                    } else {
                        if (f12 > fL) {
                            if (eVarK2.f47326l > 1) {
                                z13 = false;
                            }
                            eVar2 = eVarK2;
                            f12 = fL;
                        } else if (z13 || eVarK2.f47326l > 1) {
                        }
                        z13 = true;
                        eVar2 = eVarK2;
                        f12 = fL;
                    }
                } else if (eVar2 == null && fL < f14) {
                    if (eVar3 == null) {
                        if (eVarK2.f47326l <= 1) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        eVar3 = eVarK2;
                        f13 = fL;
                    } else {
                        if (f13 > fL) {
                            if (eVarK2.f47326l > 1) {
                                z14 = false;
                            }
                            eVar3 = eVarK2;
                            f13 = fL;
                        } else if (z14 || eVarK2.f47326l > 1) {
                        }
                        z14 = true;
                        eVar3 = eVarK2;
                        f13 = fL;
                    }
                }
                i17++;
                f11 = f14;
            }
            float f15 = f11;
            if (eVar2 == null) {
                eVar2 = eVar3;
            }
            if (eVar2 == null) {
                z11 = true;
            } else {
                aVar.g(eVar2);
                z11 = false;
            }
            if (aVar.f47294d.i() == 0) {
                aVar.f47295e = true;
            }
            if (z11) {
                if (this.f47306j + 1 >= this.f47302f) {
                    o();
                }
                e eVarA = a(3);
                int i18 = this.f47299c + 1;
                this.f47299c = i18;
                this.f47306j++;
                eVarA.f47318c = i18;
                h hVar = this.f47308m;
                ((e[]) hVar.f26575e)[i18] = eVarA;
                aVar.f47291a = eVarA;
                int i19 = this.k;
                h(aVar);
                if (this.k == i19 + 1) {
                    a aVar2 = this.f47311p;
                    aVar2.f47291a = null;
                    aVar2.f47294d.g();
                    for (int i21 = 0; i21 < aVar.f47294d.i(); i21++) {
                        aVar2.f47294d.a(aVar.f47294d.k(i21), aVar.f47294d.l(i21), true);
                    }
                    r(this.f47311p);
                    if (eVarA.f47319d == -1) {
                        if (aVar.f47291a == eVarA && (eVarF = aVar.f(null, eVarA)) != null) {
                            aVar.g(eVarF);
                        }
                        if (!aVar.f47295e) {
                            aVar.f47291a.e(this, aVar);
                        }
                        ((u0.d) hVar.f26573c).a(aVar);
                        this.k--;
                    }
                    z5 = true;
                } else {
                    z5 = false;
                }
            } else {
                z5 = false;
            }
            e eVar4 = aVar.f47291a;
            if (eVar4 == null) {
                return;
            }
            if (eVar4.f47327m != 1 && aVar.f47292b < f15) {
                return;
            }
        }
        if (z5) {
            return;
        }
        h(aVar);
    }

    public final void d(e eVar, int i11) {
        int i12 = eVar.f47319d;
        if (i12 == -1) {
            eVar.d(this, i11);
            for (int i13 = 0; i13 < this.f47299c + 1; i13++) {
                e eVar2 = ((e[]) this.f47308m.f26575e)[i13];
            }
            return;
        }
        if (i12 == -1) {
            a aVarL = l();
            aVarL.f47291a = eVar;
            float f10 = i11;
            eVar.f47321f = f10;
            aVarL.f47292b = f10;
            aVarL.f47295e = true;
            c(aVarL);
            return;
        }
        a aVar = this.f47303g[i12];
        if (aVar.f47295e) {
            aVar.f47292b = i11;
            return;
        }
        if (aVar.f47294d.i() == 0) {
            aVar.f47295e = true;
            aVar.f47292b = i11;
            return;
        }
        a aVarL2 = l();
        if (i11 < 0) {
            aVarL2.f47292b = i11 * (-1);
            aVarL2.f47294d.m(eVar, 1.0f);
        } else {
            aVarL2.f47292b = i11;
            aVarL2.f47294d.m(eVar, -1.0f);
        }
        c(aVarL2);
    }

    public final void e(e eVar, e eVar2, int i11, int i12) {
        if (i12 == 8 && eVar2.f47322g && eVar.f47319d == -1) {
            eVar.d(this, eVar2.f47321f + i11);
            return;
        }
        a aVarL = l();
        boolean z5 = false;
        if (i11 != 0) {
            if (i11 < 0) {
                i11 *= -1;
                z5 = true;
            }
            aVarL.f47292b = i11;
        }
        if (z5) {
            aVarL.f47294d.m(eVar, 1.0f);
            aVarL.f47294d.m(eVar2, -1.0f);
        } else {
            aVarL.f47294d.m(eVar, -1.0f);
            aVarL.f47294d.m(eVar2, 1.0f);
        }
        if (i12 != 8) {
            aVarL.a(this, i12);
        }
        c(aVarL);
    }

    public final void f(e eVar, e eVar2, int i11, int i12) {
        a aVarL = l();
        e eVarM = m();
        eVarM.f47320e = 0;
        aVarL.b(eVar, eVar2, eVarM, i11);
        if (i12 != 8) {
            aVarL.f47294d.m(j(i12), (int) (aVarL.f47294d.h(eVarM) * (-1.0f)));
        }
        c(aVarL);
    }

    public final void g(e eVar, e eVar2, int i11, int i12) {
        a aVarL = l();
        e eVarM = m();
        eVarM.f47320e = 0;
        aVarL.c(eVar, eVar2, eVarM, i11);
        if (i12 != 8) {
            aVarL.f47294d.m(j(i12), (int) (aVarL.f47294d.h(eVarM) * (-1.0f)));
        }
        c(aVarL);
    }

    public final void h(a aVar) {
        int i11;
        if (aVar.f47295e) {
            aVar.f47291a.d(this, aVar.f47292b);
        } else {
            a[] aVarArr = this.f47303g;
            int i12 = this.k;
            aVarArr[i12] = aVar;
            e eVar = aVar.f47291a;
            eVar.f47319d = i12;
            this.k = i12 + 1;
            eVar.e(this, aVar);
        }
        if (this.f47298b) {
            int i13 = 0;
            while (i13 < this.k) {
                if (this.f47303g[i13] == null) {
                    System.out.println("WTF");
                }
                a aVar2 = this.f47303g[i13];
                if (aVar2 != null && aVar2.f47295e) {
                    aVar2.f47291a.d(this, aVar2.f47292b);
                    ((u0.d) this.f47308m.f26573c).a(aVar2);
                    this.f47303g[i13] = null;
                    int i14 = i13 + 1;
                    int i15 = i14;
                    while (true) {
                        i11 = this.k;
                        if (i14 >= i11) {
                            break;
                        }
                        a[] aVarArr2 = this.f47303g;
                        int i16 = i14 - 1;
                        a aVar3 = aVarArr2[i14];
                        aVarArr2[i16] = aVar3;
                        e eVar2 = aVar3.f47291a;
                        if (eVar2.f47319d == i14) {
                            eVar2.f47319d = i16;
                        }
                        i15 = i14;
                        i14++;
                    }
                    if (i15 < i11) {
                        this.f47303g[i15] = null;
                    }
                    this.k = i11 - 1;
                    i13--;
                }
                i13++;
            }
            this.f47298b = false;
        }
    }

    public final void i() {
        for (int i11 = 0; i11 < this.k; i11++) {
            a aVar = this.f47303g[i11];
            aVar.f47291a.f47321f = aVar.f47292b;
        }
    }

    public final e j(int i11) {
        if (this.f47306j + 1 >= this.f47302f) {
            o();
        }
        e eVarA = a(4);
        float[] fArr = eVarA.f47324i;
        int i12 = this.f47299c + 1;
        this.f47299c = i12;
        this.f47306j++;
        eVarA.f47318c = i12;
        eVarA.f47320e = i11;
        ((e[]) this.f47308m.f26575e)[i12] = eVarA;
        c cVar = this.f47300d;
        cVar.f47315i.f34063c = eVarA;
        Arrays.fill(fArr, 0.0f);
        fArr[eVarA.f47320e] = 1.0f;
        cVar.j(eVarA);
        return eVarA;
    }

    public final e k(Object obj) {
        if (obj != null) {
            if (this.f47306j + 1 >= this.f47302f) {
                o();
            }
            if (obj instanceof b0.c) {
                b0.c cVar = (b0.c) obj;
                e eVar = cVar.f1965i;
                if (eVar == null) {
                    cVar.k();
                    eVar = cVar.f1965i;
                }
                int i11 = eVar.f47318c;
                h hVar = this.f47308m;
                if (i11 != -1 && i11 <= this.f47299c && ((e[]) hVar.f26575e)[i11] != null) {
                    return eVar;
                }
                if (i11 != -1) {
                    eVar.c();
                }
                int i12 = this.f47299c + 1;
                this.f47299c = i12;
                this.f47306j++;
                eVar.f47318c = i12;
                eVar.f47327m = 1;
                ((e[]) hVar.f26575e)[i12] = eVar;
                return eVar;
            }
        }
        return null;
    }

    public final a l() {
        Object obj;
        h hVar = this.f47308m;
        u0.d dVar = (u0.d) hVar.f26573c;
        int i11 = dVar.f40617c;
        if (i11 > 0) {
            int i12 = i11 - 1;
            Object[] objArr = dVar.f40616b;
            obj = objArr[i12];
            objArr[i12] = null;
            dVar.f40617c = i12;
        } else {
            obj = null;
        }
        a aVar = (a) obj;
        if (aVar == null) {
            return new a(hVar);
        }
        aVar.f47291a = null;
        aVar.f47294d.g();
        aVar.f47292b = 0.0f;
        aVar.f47295e = false;
        return aVar;
    }

    public final e m() {
        if (this.f47306j + 1 >= this.f47302f) {
            o();
        }
        e eVarA = a(3);
        int i11 = this.f47299c + 1;
        this.f47299c = i11;
        this.f47306j++;
        eVarA.f47318c = i11;
        ((e[]) this.f47308m.f26575e)[i11] = eVarA;
        return eVarA;
    }

    public final void o() {
        int i11 = this.f47301e * 2;
        this.f47301e = i11;
        this.f47303g = (a[]) Arrays.copyOf(this.f47303g, i11);
        h hVar = this.f47308m;
        hVar.f26575e = (e[]) Arrays.copyOf((e[]) hVar.f26575e, this.f47301e);
        int i12 = this.f47301e;
        this.f47305i = new boolean[i12];
        this.f47302f = i12;
        this.f47307l = i12;
    }

    public final void p() {
        c cVar = this.f47300d;
        if (cVar.e()) {
            i();
            return;
        }
        if (!this.f47304h) {
            q(cVar);
            return;
        }
        for (int i11 = 0; i11 < this.k; i11++) {
            if (!this.f47303g[i11].f47295e) {
                q(cVar);
                return;
            }
        }
        i();
    }

    public final void q(c cVar) {
        for (int i11 = 0; i11 < this.k; i11++) {
            a aVar = this.f47303g[i11];
            int i12 = 1;
            if (aVar.f47291a.f47327m != 1) {
                float f10 = 0.0f;
                if (aVar.f47292b < 0.0f) {
                    boolean z5 = false;
                    int i13 = 0;
                    while (!z5) {
                        i13 += i12;
                        float f11 = Float.MAX_VALUE;
                        int i14 = -1;
                        int i15 = -1;
                        int i16 = 0;
                        int i17 = 0;
                        while (i16 < this.k) {
                            a aVar2 = this.f47303g[i16];
                            if (aVar2.f47291a.f47327m != i12 && !aVar2.f47295e && aVar2.f47292b < f10) {
                                int i18 = aVar2.f47294d.i();
                                int i19 = 0;
                                while (i19 < i18) {
                                    e eVarK = aVar2.f47294d.k(i19);
                                    float fH = aVar2.f47294d.h(eVarK);
                                    if (fH > f10) {
                                        for (int i21 = 0; i21 < 9; i21++) {
                                            float f12 = eVarK.f47323h[i21] / fH;
                                            if ((f12 < f11 && i21 == i17) || i21 > i17) {
                                                i17 = i21;
                                                i15 = eVarK.f47318c;
                                                i14 = i16;
                                                f11 = f12;
                                            }
                                        }
                                    }
                                    i19++;
                                    f10 = 0.0f;
                                }
                            }
                            i16++;
                            f10 = 0.0f;
                            i12 = 1;
                        }
                        if (i14 != -1) {
                            a aVar3 = this.f47303g[i14];
                            aVar3.f47291a.f47319d = -1;
                            aVar3.g(((e[]) this.f47308m.f26575e)[i15]);
                            e eVar = aVar3.f47291a;
                            eVar.f47319d = i14;
                            eVar.e(this, aVar3);
                        } else {
                            z5 = true;
                        }
                        if (i13 > this.f47306j / 2) {
                            z5 = true;
                        }
                        f10 = 0.0f;
                        i12 = 1;
                    }
                    break;
                }
            }
        }
        r(cVar);
        i();
    }

    public final void r(a aVar) {
        boolean z5;
        int i11 = 0;
        for (int i12 = 0; i12 < this.f47306j; i12++) {
            this.f47305i[i12] = false;
        }
        boolean z11 = false;
        int i13 = 0;
        while (!z11) {
            int i14 = 1;
            i13++;
            if (i13 >= this.f47306j * 2) {
                return;
            }
            e eVar = aVar.f47291a;
            if (eVar != null) {
                this.f47305i[eVar.f47318c] = true;
            }
            e eVarD = aVar.d(this.f47305i);
            if (eVarD != null) {
                boolean[] zArr = this.f47305i;
                int i15 = eVarD.f47318c;
                if (zArr[i15]) {
                    return;
                } else {
                    zArr[i15] = true;
                }
            }
            if (eVarD != null) {
                float f10 = Float.MAX_VALUE;
                int i16 = i11;
                int i17 = -1;
                while (i16 < this.k) {
                    a aVar2 = this.f47303g[i16];
                    if (aVar2.f47291a.f47327m != i14 && !aVar2.f47295e) {
                        w wVar = aVar2.f47294d;
                        int i18 = wVar.f1890d;
                        if (i18 == -1) {
                            z5 = false;
                            break;
                        }
                        int i19 = 0;
                        while (true) {
                            if (i18 == -1 || i19 >= wVar.f1888b) {
                                z5 = false;
                                break;
                            } else if (((int[]) wVar.f1895i)[i18] == eVarD.f47318c) {
                                z5 = true;
                                break;
                            } else {
                                i18 = ((int[]) wVar.f1896j)[i18];
                                i19++;
                            }
                        }
                        if (z5) {
                            float fH = aVar2.f47294d.h(eVarD);
                            if (fH < 0.0f) {
                                float f11 = (-aVar2.f47292b) / fH;
                                if (f11 < f10) {
                                    f10 = f11;
                                    i17 = i16;
                                }
                            }
                        }
                    }
                    i16++;
                    i14 = 1;
                }
                if (i17 > -1) {
                    a aVar3 = this.f47303g[i17];
                    aVar3.f47291a.f47319d = -1;
                    aVar3.g(eVarD);
                    e eVar2 = aVar3.f47291a;
                    eVar2.f47319d = i17;
                    eVar2.e(this, aVar3);
                }
            } else {
                z11 = true;
            }
            i11 = 0;
        }
    }

    public final void s() {
        for (int i11 = 0; i11 < this.k; i11++) {
            a aVar = this.f47303g[i11];
            if (aVar != null) {
                ((u0.d) this.f47308m.f26573c).a(aVar);
            }
            this.f47303g[i11] = null;
        }
    }

    public final void t() {
        h hVar;
        int i11 = 0;
        while (true) {
            hVar = this.f47308m;
            e[] eVarArr = (e[]) hVar.f26575e;
            if (i11 >= eVarArr.length) {
                break;
            }
            e eVar = eVarArr[i11];
            if (eVar != null) {
                eVar.c();
            }
            i11++;
        }
        u0.d dVar = (u0.d) hVar.f26574d;
        e[] eVarArr2 = this.f47309n;
        int length = this.f47310o;
        dVar.getClass();
        if (length > eVarArr2.length) {
            length = eVarArr2.length;
        }
        for (int i12 = 0; i12 < length; i12++) {
            e eVar2 = eVarArr2[i12];
            int i13 = dVar.f40617c;
            Object[] objArr = dVar.f40616b;
            if (i13 < objArr.length) {
                objArr[i13] = eVar2;
                dVar.f40617c = i13 + 1;
            }
        }
        this.f47310o = 0;
        Arrays.fill((e[]) hVar.f26575e, (Object) null);
        this.f47299c = 0;
        c cVar = this.f47300d;
        cVar.f47314h = 0;
        cVar.f47292b = 0.0f;
        this.f47306j = 1;
        for (int i14 = 0; i14 < this.k; i14++) {
            a aVar = this.f47303g[i14];
        }
        s();
        this.k = 0;
        this.f47311p = new a(hVar);
    }
}
