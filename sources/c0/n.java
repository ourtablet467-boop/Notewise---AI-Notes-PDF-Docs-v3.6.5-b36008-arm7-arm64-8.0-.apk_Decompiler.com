package c0;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static int f3865f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList f3866a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3867b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3868c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ArrayList f3869d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3870e;

    public final void a(ArrayList arrayList) {
        int size = this.f3866a.size();
        if (this.f3870e != -1 && size > 0) {
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                n nVar = (n) arrayList.get(i11);
                if (this.f3870e == nVar.f3867b) {
                    c(this.f3868c, nVar);
                }
            }
        }
        if (size == 0) {
            arrayList.remove(this);
        }
    }

    public final int b(z.b bVar, int i11) {
        int iN;
        int iN2;
        ArrayList arrayList = this.f3866a;
        if (arrayList.size() == 0) {
            return 0;
        }
        b0.e eVar = (b0.e) ((b0.d) arrayList.get(0)).T;
        bVar.t();
        eVar.b(bVar, false);
        for (int i12 = 0; i12 < arrayList.size(); i12++) {
            ((b0.d) arrayList.get(i12)).b(bVar, false);
        }
        if (i11 == 0 && eVar.f2014z0 > 0) {
            b0.j.a(eVar, bVar, arrayList, 0);
        }
        if (i11 == 1 && eVar.A0 > 0) {
            b0.j.a(eVar, bVar, arrayList, 1);
        }
        try {
            bVar.p();
        } catch (Exception e10) {
            System.err.println(e10.toString() + "\n" + Arrays.toString(e10.getStackTrace()).replace("[", "   at ").replace(",", "\n   at").replace("]", ""));
        }
        this.f3869d = new ArrayList();
        for (int i13 = 0; i13 < arrayList.size(); i13++) {
            b0.d dVar = (b0.d) arrayList.get(i13);
            p30.c cVar = new p30.c(5);
            new WeakReference(dVar);
            z.b.n(dVar.I);
            z.b.n(dVar.J);
            z.b.n(dVar.K);
            z.b.n(dVar.L);
            z.b.n(dVar.M);
            this.f3869d.add(cVar);
        }
        if (i11 == 0) {
            iN = z.b.n(eVar.I);
            iN2 = z.b.n(eVar.K);
            bVar.t();
        } else {
            iN = z.b.n(eVar.J);
            iN2 = z.b.n(eVar.L);
            bVar.t();
        }
        return iN2 - iN;
    }

    public final void c(int i11, n nVar) {
        int i12 = nVar.f3867b;
        ArrayList arrayList = this.f3866a;
        int size = arrayList.size();
        int i13 = 0;
        while (i13 < size) {
            Object obj = arrayList.get(i13);
            i13++;
            b0.d dVar = (b0.d) obj;
            ArrayList arrayList2 = nVar.f3866a;
            if (!arrayList2.contains(dVar)) {
                arrayList2.add(dVar);
            }
            if (i11 == 0) {
                dVar.f1991n0 = i12;
            } else {
                dVar.f1993o0 = i12;
            }
        }
        this.f3870e = i12;
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        int i11 = this.f3868c;
        if (i11 == 0) {
            str = "Horizontal";
        } else if (i11 == 1) {
            str = "Vertical";
        } else {
            str = i11 == 2 ? "Both" : "Unknown";
        }
        sb2.append(str);
        sb2.append(" [");
        String strG = a2.b.g(this.f3867b, "] <", sb2);
        ArrayList arrayList = this.f3866a;
        int size = arrayList.size();
        int i12 = 0;
        while (i12 < size) {
            Object obj = arrayList.get(i12);
            i12++;
            StringBuilder sbD = z.d.d(strG, " ");
            sbD.append(((b0.d) obj).f1981h0);
            strG = sbD.toString();
        }
        return xt.c.c(strG, " >");
    }
}
