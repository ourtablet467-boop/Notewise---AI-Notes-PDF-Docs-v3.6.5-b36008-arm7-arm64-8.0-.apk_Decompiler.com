package g5;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static ExecutorService f19955b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f19954a = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final d6.a f19956c = new d6.a(2);

    public static p e(c cVar) {
        int i11;
        s sVar;
        int i12;
        r rVar;
        o oVar;
        int i13;
        int i14;
        s sVar2;
        s sVar3;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i21;
        int i22;
        int iL = cVar.l();
        int iK = cVar.k();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        r rVar2 = new r();
        int i23 = 0;
        rVar2.f20157a = 0;
        rVar2.f20158b = iL;
        rVar2.f20159c = 0;
        rVar2.f20160d = iK;
        arrayList2.add(rVar2);
        int i24 = iL + iK;
        int i25 = 1;
        int i26 = (((i24 + 1) / 2) * 2) + 1;
        int[] iArr = new int[i26];
        int i27 = i26 / 2;
        int[] iArr2 = new int[i26];
        ArrayList arrayList3 = new ArrayList();
        while (!arrayList2.isEmpty()) {
            r rVar3 = (r) arrayList2.remove(arrayList2.size() - i25);
            if (rVar3.b() >= i25 && rVar3.a() >= i25) {
                int iA = ((rVar3.a() + rVar3.b()) + i25) / 2;
                int i28 = i25 + i27;
                iArr[i28] = rVar3.f20157a;
                iArr2[i28] = rVar3.f20158b;
                int i29 = i23;
                while (true) {
                    if (i29 >= iA) {
                        i11 = i27;
                        sVar = null;
                        break;
                    }
                    int i31 = Math.abs(rVar3.b() - rVar3.a()) % 2 == i25 ? i25 : i23;
                    int iB = rVar3.b() - rVar3.a();
                    int i32 = -i29;
                    int i33 = i32;
                    while (true) {
                        if (i33 > i29) {
                            i13 = i23;
                            i11 = i27;
                            i14 = iA;
                            sVar2 = null;
                            break;
                        }
                        if (i33 == i32 || (i33 != i29 && iArr[i33 + 1 + i27] > iArr[(i33 - 1) + i27])) {
                            i19 = iArr[i33 + 1 + i27];
                            i21 = i19;
                        } else {
                            i19 = iArr[(i33 - 1) + i27];
                            i21 = i19 + 1;
                        }
                        i11 = i27;
                        int i34 = ((i21 - rVar3.f20157a) + rVar3.f20159c) - i33;
                        int i35 = (i29 == 0 || i21 != i19) ? i34 : i34 - 1;
                        int i36 = i33;
                        int i37 = i34;
                        int i38 = i21;
                        i14 = iA;
                        while (i38 < rVar3.f20158b && i37 < rVar3.f20160d && cVar.c(i38, i37)) {
                            i38++;
                            i37++;
                        }
                        iArr[i36 + i11] = i38;
                        if (i31 != 0) {
                            int i39 = iB - i36;
                            i22 = i31;
                            if (i39 >= i32 + 1 && i39 <= i29 - 1 && iArr2[i39 + i11] <= i38) {
                                sVar2 = new s();
                                sVar2.f20172a = i19;
                                sVar2.f20173b = i35;
                                sVar2.f20174c = i38;
                                sVar2.f20175d = i37;
                                i13 = 0;
                                sVar2.f20176e = false;
                                break;
                            }
                        } else {
                            i22 = i31;
                        }
                        i33 = i36 + 2;
                        i23 = 0;
                        i27 = i11;
                        iA = i14;
                        i31 = i22;
                    }
                    if (sVar2 != null) {
                        sVar = sVar2;
                        break;
                    }
                    int i41 = (rVar3.b() - rVar3.a()) % 2 == 0 ? 1 : i13;
                    int iB2 = rVar3.b() - rVar3.a();
                    int i42 = i32;
                    while (true) {
                        if (i42 > i29) {
                            sVar3 = null;
                            break;
                        }
                        if (i42 == i32 || (i42 != i29 && iArr2[i42 + 1 + i11] < iArr2[(i42 - 1) + i11])) {
                            i15 = iArr2[i42 + 1 + i11];
                            i16 = i15;
                        } else {
                            i15 = iArr2[(i42 - 1) + i11];
                            i16 = i15 - 1;
                        }
                        int i43 = rVar3.f20160d - ((rVar3.f20158b - i16) - i42);
                        int i44 = (i29 == 0 || i16 != i15) ? i43 : i43 + 1;
                        int i45 = i41;
                        while (true) {
                            if (i16 > rVar3.f20157a && i43 > rVar3.f20159c) {
                                i17 = iB2;
                                if (!cVar.c(i16 - 1, i43 - 1)) {
                                    break;
                                }
                                i16--;
                                i43--;
                                iB2 = i17;
                            } else {
                                i17 = iB2;
                                break;
                            }
                        }
                        iArr2[i42 + i11] = i16;
                        if (i45 != 0 && (i18 = i17 - i42) >= i32 && i18 <= i29 && iArr[i18 + i11] >= i16) {
                            sVar3 = new s();
                            sVar3.f20172a = i16;
                            sVar3.f20173b = i43;
                            sVar3.f20174c = i15;
                            sVar3.f20175d = i44;
                            sVar3.f20176e = true;
                            break;
                        }
                        i42 += 2;
                        i41 = i45;
                        iB2 = i17;
                    }
                    if (sVar3 != null) {
                        sVar = sVar3;
                        break;
                    }
                    i29++;
                    i27 = i11;
                    iA = i14;
                    i25 = 1;
                    i23 = 0;
                }
            } else {
                i11 = i27;
                sVar = null;
                break;
            }
            if (sVar != null) {
                if (sVar.a() > 0) {
                    int i46 = sVar.f20175d;
                    int i47 = sVar.f20173b;
                    int i48 = i46 - i47;
                    int i49 = sVar.f20174c;
                    int i51 = sVar.f20172a;
                    int i52 = i49 - i51;
                    if (i48 == i52) {
                        oVar = new o(i51, i47, i52);
                    } else if (sVar.f20176e) {
                        oVar = new o(i51, i47, sVar.a());
                    } else {
                        oVar = i48 > i52 ? new o(i51, i47 + 1, sVar.a()) : new o(i51 + 1, i47, sVar.a());
                    }
                    arrayList.add(oVar);
                }
                if (arrayList3.isEmpty()) {
                    rVar = new r();
                    i12 = 1;
                } else {
                    i12 = 1;
                    rVar = (r) arrayList3.remove(arrayList3.size() - 1);
                }
                rVar.f20157a = rVar3.f20157a;
                rVar.f20159c = rVar3.f20159c;
                rVar.f20158b = sVar.f20172a;
                rVar.f20160d = sVar.f20173b;
                arrayList2.add(rVar);
                rVar3.f20158b = rVar3.f20158b;
                rVar3.f20160d = rVar3.f20160d;
                rVar3.f20157a = sVar.f20174c;
                rVar3.f20159c = sVar.f20175d;
                arrayList2.add(rVar3);
            } else {
                i12 = 1;
                arrayList3.add(rVar3);
            }
            i27 = i11;
            i25 = i12;
            i23 = 0;
        }
        Collections.sort(arrayList, f19956c);
        return new p(cVar, arrayList, iArr, iArr2);
    }

    public static int f(o1 o1Var, p0 p0Var, View view, View view2, androidx.recyclerview.widget.a aVar, boolean z5) {
        if (aVar.w() == 0 || o1Var.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z5) {
            return Math.abs(androidx.recyclerview.widget.a.L(view) - androidx.recyclerview.widget.a.L(view2)) + 1;
        }
        return Math.min(p0Var.n(), p0Var.d(view2) - p0Var.g(view));
    }

    public static int g(o1 o1Var, p0 p0Var, View view, View view2, androidx.recyclerview.widget.a aVar, boolean z5, boolean z11) {
        if (aVar.w() == 0 || o1Var.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        int iMax = z11 ? Math.max(0, (o1Var.b() - Math.max(androidx.recyclerview.widget.a.L(view), androidx.recyclerview.widget.a.L(view2))) - 1) : Math.max(0, Math.min(androidx.recyclerview.widget.a.L(view), androidx.recyclerview.widget.a.L(view2)));
        if (z5) {
            return Math.round((iMax * (Math.abs(p0Var.d(view2) - p0Var.g(view)) / (Math.abs(androidx.recyclerview.widget.a.L(view) - androidx.recyclerview.widget.a.L(view2)) + 1))) + (p0Var.m() - p0Var.g(view)));
        }
        return iMax;
    }

    public static int h(o1 o1Var, p0 p0Var, View view, View view2, androidx.recyclerview.widget.a aVar, boolean z5) {
        if (aVar.w() == 0 || o1Var.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z5) {
            return o1Var.b();
        }
        return (int) (((p0Var.d(view2) - p0Var.g(view)) / (Math.abs(androidx.recyclerview.widget.a.L(view) - androidx.recyclerview.widget.a.L(view2)) + 1)) * o1Var.b());
    }

    public abstract boolean a(int i11, int i12);

    public abstract boolean b(Object obj, Object obj2);

    public abstract boolean c(int i11, int i12);

    public abstract boolean d(Object obj, Object obj2);

    public Object i(int i11, int i12) {
        return null;
    }

    public Object j(Object obj, Object obj2) {
        return null;
    }

    public abstract int k();

    public abstract int l();
}
