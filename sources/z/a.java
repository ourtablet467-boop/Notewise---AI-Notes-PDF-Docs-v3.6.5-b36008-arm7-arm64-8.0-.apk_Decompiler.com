package z;

import ay.w;
import c3.lLkm.QMGcFKCmWznq;
import java.util.ArrayList;
import ko.h;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes2.dex */
public class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final w f47294d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public e f47291a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f47292b = 0.0f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f47293c = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f47295e = false;

    public a(h hVar) {
        this.f47294d = new w(this, hVar);
    }

    public final void a(b bVar, int i11) {
        this.f47294d.m(bVar.j(i11), 1.0f);
        this.f47294d.m(bVar.j(i11), -1.0f);
    }

    public final void b(e eVar, e eVar2, e eVar3, int i11) {
        boolean z5 = false;
        if (i11 != 0) {
            if (i11 < 0) {
                i11 *= -1;
                z5 = true;
            }
            this.f47292b = i11;
        }
        if (z5) {
            this.f47294d.m(eVar, 1.0f);
            this.f47294d.m(eVar2, -1.0f);
            this.f47294d.m(eVar3, -1.0f);
        } else {
            this.f47294d.m(eVar, -1.0f);
            this.f47294d.m(eVar2, 1.0f);
            this.f47294d.m(eVar3, 1.0f);
        }
    }

    public final void c(e eVar, e eVar2, e eVar3, int i11) {
        boolean z5 = false;
        if (i11 != 0) {
            if (i11 < 0) {
                i11 *= -1;
                z5 = true;
            }
            this.f47292b = i11;
        }
        if (z5) {
            this.f47294d.m(eVar, 1.0f);
            this.f47294d.m(eVar2, -1.0f);
            this.f47294d.m(eVar3, 1.0f);
        } else {
            this.f47294d.m(eVar, -1.0f);
            this.f47294d.m(eVar2, 1.0f);
            this.f47294d.m(eVar3, -1.0f);
        }
    }

    public e d(boolean[] zArr) {
        return f(zArr, null);
    }

    public boolean e() {
        return this.f47291a == null && this.f47292b == 0.0f && this.f47294d.i() == 0;
    }

    public final e f(boolean[] zArr, e eVar) {
        int i11;
        int i12 = this.f47294d.i();
        e eVar2 = null;
        float f10 = 0.0f;
        for (int i13 = 0; i13 < i12; i13++) {
            float fL = this.f47294d.l(i13);
            if (fL < 0.0f) {
                e eVarK = this.f47294d.k(i13);
                if ((zArr == null || !zArr[eVarK.f47318c]) && eVarK != eVar && (((i11 = eVarK.f47327m) == 3 || i11 == 4) && fL < f10)) {
                    f10 = fL;
                    eVar2 = eVarK;
                }
            }
        }
        return eVar2;
    }

    public final void g(e eVar) {
        e eVar2 = this.f47291a;
        if (eVar2 != null) {
            this.f47294d.m(eVar2, -1.0f);
            this.f47291a.f47319d = -1;
            this.f47291a = null;
        }
        float fN = this.f47294d.n(eVar, true) * (-1.0f);
        this.f47291a = eVar;
        if (fN == 1.0f) {
            return;
        }
        this.f47292b /= fN;
        w wVar = this.f47294d;
        int i11 = wVar.f1890d;
        for (int i12 = 0; i11 != -1 && i12 < wVar.f1888b; i12++) {
            float[] fArr = (float[]) wVar.k;
            fArr[i11] = fArr[i11] / fN;
            i11 = ((int[]) wVar.f1896j)[i11];
        }
    }

    public final void h(b bVar, e eVar, boolean z5) {
        if (eVar.f47322g) {
            float fH = this.f47294d.h(eVar);
            this.f47292b = (eVar.f47321f * fH) + this.f47292b;
            this.f47294d.n(eVar, z5);
            if (z5) {
                eVar.b(this);
            }
            if (this.f47294d.i() == 0) {
                this.f47295e = true;
                bVar.f47298b = true;
            }
        }
    }

    public void i(b bVar, a aVar, boolean z5) {
        w wVar = this.f47294d;
        wVar.getClass();
        float fH = wVar.h(aVar.f47291a);
        wVar.n(aVar.f47291a, z5);
        w wVar2 = aVar.f47294d;
        int i11 = wVar2.i();
        for (int i12 = 0; i12 < i11; i12++) {
            e eVarK = wVar2.k(i12);
            wVar.a(eVarK, wVar2.h(eVarK) * fH, z5);
        }
        this.f47292b = (aVar.f47292b * fH) + this.f47292b;
        if (z5) {
            aVar.f47291a.b(this);
        }
        if (this.f47291a == null || this.f47294d.i() != 0) {
            return;
        }
        this.f47295e = true;
        bVar.f47298b = true;
    }

    public String toString() {
        boolean z5;
        String strC = xt.c.c(this.f47291a == null ? "0" : QMGcFKCmWznq.QMHZuKeO + this.f47291a, " = ");
        if (this.f47292b != 0.0f) {
            StringBuilder sbC = d.c(strC);
            sbC.append(this.f47292b);
            strC = sbC.toString();
            z5 = true;
        } else {
            z5 = false;
        }
        int i11 = this.f47294d.i();
        for (int i12 = 0; i12 < i11; i12++) {
            e eVarK = this.f47294d.k(i12);
            if (eVarK != null) {
                float fL = this.f47294d.l(i12);
                if (fL != 0.0f) {
                    String string = eVarK.toString();
                    if (z5) {
                        if (fL > 0.0f) {
                            strC = xt.c.c(strC, " + ");
                        } else {
                            strC = xt.c.c(strC, " - ");
                            fL *= -1.0f;
                        }
                    } else if (fL < 0.0f) {
                        strC = xt.c.c(strC, "- ");
                        fL *= -1.0f;
                    }
                    strC = fL == 1.0f ? xt.c.c(strC, string) : strC + fL + " " + string;
                    z5 = true;
                }
            }
        }
        return !z5 ? xt.c.c(strC, "0.0") : strC;
    }
}
