package g5;

import android.os.Trace;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.internal.measurement.ke;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class k1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f20092a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ArrayList f20093b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f20094c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f20095d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f20096e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f20097f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public j1 f20098g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f20099h;

    public k1(RecyclerView recyclerView) {
        this.f20099h = recyclerView;
        ArrayList arrayList = new ArrayList();
        this.f20092a = arrayList;
        this.f20093b = null;
        this.f20094c = new ArrayList();
        this.f20095d = Collections.unmodifiableList(arrayList);
        this.f20096e = 2;
        this.f20097f = 2;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0071  */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public final void a(s1 s1Var, boolean z5) {
        RecyclerView.l(s1Var);
        View view = s1Var.f20180a;
        RecyclerView recyclerView = this.f20099h;
        u1 u1Var = recyclerView.N0;
        if (u1Var != null) {
            t1 t1Var = u1Var.f20209e;
            v0.q0.m(view, t1Var != null ? (v0.b) t1Var.f20202e.remove(view) : null);
        }
        if (z5) {
            ArrayList arrayList = recyclerView.f1234p;
            if (arrayList.size() > 0) {
                arrayList.get(0).getClass();
                throw new ClassCastException();
            }
            u0 u0Var = recyclerView.f1230n;
            if (u0Var != null) {
                u0Var.k(s1Var);
            }
            if (recyclerView.G0 != null) {
                recyclerView.f1223h.p(s1Var);
            }
            if (RecyclerView.f1210c1) {
                Objects.toString(s1Var);
            }
        }
        s1Var.f20197s = null;
        s1Var.f20196r = null;
        j1 j1VarC = c();
        j1VarC.getClass();
        int i11 = s1Var.f20185f;
        ArrayList arrayList2 = j1VarC.a(i11).f20057a;
        if (((i1) j1VarC.f20070a.get(i11)).f20058b <= arrayList2.size()) {
            gi.c.b(view);
        } else {
            if (RecyclerView.f1209b1 && arrayList2.contains(s1Var)) {
                throw new IllegalArgumentException("this scrap item already exists");
            }
            s1Var.o();
            arrayList2.add(s1Var);
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final int b(int i11) {
        RecyclerView recyclerView = this.f20099h;
        if (i11 >= 0 && i11 < recyclerView.G0.b()) {
            return !recyclerView.G0.f20136g ? i11 : recyclerView.f1221f.t(i11, 0);
        }
        StringBuilder sbM = a2.b.m(i11, "invalid position ", ". State item count is ");
        sbM.append(recyclerView.G0.b());
        sbM.append(recyclerView.C());
        throw new IndexOutOfBoundsException(sbM.toString());
    }

    public final j1 c() {
        if (this.f20098g == null) {
            this.f20098g = new j1();
            e();
        }
        return this.f20098g;
    }

    public final View d(int i11) {
        return l(i11, LongCompanionObject.MAX_VALUE).f20180a;
    }

    public final void e() {
        RecyclerView recyclerView;
        u0 u0Var;
        j1 j1Var = this.f20098g;
        if (j1Var != null && (u0Var = (recyclerView = this.f20099h).f1230n) != null && recyclerView.f1241t) {
            j1Var.f20072c.add(u0Var);
        }
    }

    public final void f(u0 u0Var, boolean z5) {
        j1 j1Var = this.f20098g;
        if (j1Var != null) {
            SparseArray sparseArray = j1Var.f20070a;
            Set set = j1Var.f20072c;
            set.remove(u0Var);
            if (set.size() == 0 && !z5) {
                for (int i11 = 0; i11 < sparseArray.size(); i11++) {
                    ArrayList arrayList = ((i1) sparseArray.get(sparseArray.keyAt(i11))).f20057a;
                    for (int i12 = 0; i12 < arrayList.size(); i12++) {
                        gi.c.b(((s1) arrayList.get(i12)).f20180a);
                    }
                }
            }
        }
    }

    public final void g() {
        ArrayList arrayList = this.f20094c;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            h(size);
        }
        arrayList.clear();
        if (RecyclerView.f1213g1) {
            w wVar = this.f20099h.F0;
            int[] iArr = wVar.f20237a;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            wVar.f20240d = 0;
        }
    }

    public final void h(int i11) {
        boolean z5 = RecyclerView.f1209b1;
        ArrayList arrayList = this.f20094c;
        s1 s1Var = (s1) arrayList.get(i11);
        if (RecyclerView.f1210c1) {
            Objects.toString(s1Var);
        }
        a(s1Var, true);
        arrayList.remove(i11);
    }

    public final void i(View view) {
        s1 s1VarO = RecyclerView.O(view);
        boolean zL = s1VarO.l();
        RecyclerView recyclerView = this.f20099h;
        if (zL) {
            recyclerView.removeDetachedView(view, false);
        }
        if (s1VarO.k()) {
            s1VarO.f20192n.m(s1VarO);
        } else if (s1VarO.r()) {
            s1VarO.f20189j &= -33;
        }
        j(s1VarO);
        if (recyclerView.f1233o0 != null && !s1VarO.i()) {
            recyclerView.f1233o0.d(s1VarO);
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0046  */
    /* JADX WARN: Unreachable blocks removed: 4, instructions: 4 */
    public final void j(s1 s1Var) {
        boolean z5;
        boolean z11;
        RecyclerView recyclerView = this.f20099h;
        w wVar = recyclerView.F0;
        boolean zK = s1Var.k();
        View view = s1Var.f20180a;
        boolean z12 = false;
        boolean z13 = true;
        if (zK || view.getParent() != null) {
            StringBuilder sb2 = new StringBuilder("Scrapped or attached views may not be recycled. isScrap:");
            sb2.append(s1Var.k());
            sb2.append(" isAttached:");
            if (view.getParent() != null) {
                z12 = true;
            }
            sb2.append(z12);
            sb2.append(recyclerView.C());
            throw new IllegalArgumentException(sb2.toString());
        }
        if (s1Var.l()) {
            StringBuilder sb3 = new StringBuilder("Tmp detached view should be removed from RecyclerView before it can be recycled: ");
            sb3.append(s1Var);
            throw new IllegalArgumentException(df.f.j(recyclerView, sb3));
        }
        if (s1Var.q()) {
            throw new IllegalArgumentException(df.f.j(recyclerView, new StringBuilder("Trying to recycle an ignored view holder. You should first call stopIgnoringView(view) before calling recycle.")));
        }
        if ((s1Var.f20189j & 16) == 0) {
            WeakHashMap weakHashMap = v0.q0.f41885a;
            if (view.hasTransientState()) {
                z5 = true;
            } else {
                z5 = false;
            }
        } else {
            z5 = false;
        }
        u0 u0Var = recyclerView.f1230n;
        boolean z14 = u0Var != null && z5 && u0Var.i(s1Var);
        boolean z15 = RecyclerView.f1209b1;
        ArrayList arrayList = this.f20094c;
        if (z15 && arrayList.contains(s1Var)) {
            StringBuilder sb4 = new StringBuilder("cached view received recycle internal? ");
            sb4.append(s1Var);
            throw new IllegalArgumentException(df.f.j(recyclerView, sb4));
        }
        if (z14 || s1Var.i()) {
            if (this.f20097f <= 0 || (s1Var.f20189j & 526) != 0) {
                z11 = false;
            } else {
                int size = arrayList.size();
                if (size >= this.f20097f && size > 0) {
                    h(0);
                    size--;
                }
                if (RecyclerView.f1213g1 && size > 0) {
                    int i11 = s1Var.f20182c;
                    if (wVar.f20237a != null) {
                        int i12 = wVar.f20240d * 2;
                        int i13 = 0;
                        while (true) {
                            if (i13 < i12) {
                                if (wVar.f20237a[i13] != i11) {
                                    i13 += 2;
                                }
                            }
                        }
                    }
                    int i14 = size - 1;
                    loop1: while (i14 >= 0) {
                        int i15 = ((s1) arrayList.get(i14)).f20182c;
                        if (wVar.f20237a == null) {
                            break;
                        }
                        int i16 = wVar.f20240d * 2;
                        int i17 = 0;
                        while (true) {
                            if (i17 >= i16) {
                                break loop1;
                            } else if (wVar.f20237a[i17] == i15) {
                                break;
                            } else {
                                i17 += 2;
                            }
                        }
                        i14--;
                    }
                    size = i14 + 1;
                }
                arrayList.add(size, s1Var);
                z11 = true;
            }
            if (z11) {
                z13 = false;
            } else {
                a(s1Var, true);
            }
            z12 = z11;
        } else {
            if (RecyclerView.f1210c1) {
                recyclerView.C();
            }
            z13 = false;
        }
        recyclerView.f1223h.p(s1Var);
        if (!z12 && !z13 && z5) {
            gi.c.b(view);
            s1Var.f20197s = null;
            s1Var.f20196r = null;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void k(View view) {
        a1 a1Var;
        s1 s1VarO = RecyclerView.O(view);
        int i11 = s1VarO.f20189j & 12;
        RecyclerView recyclerView = this.f20099h;
        if (i11 == 0 && s1VarO.m() && (a1Var = recyclerView.f1233o0) != null) {
            n nVar = (n) a1Var;
            if (s1VarO.e().isEmpty() && nVar.f20115g && !s1VarO.h()) {
                if (this.f20093b == null) {
                    this.f20093b = new ArrayList();
                }
                s1VarO.f20192n = this;
                s1VarO.f20193o = true;
                this.f20093b.add(s1VarO);
                return;
            }
        }
        if (s1VarO.h() && !s1VarO.j() && !recyclerView.f1230n.f20206b) {
            throw new IllegalArgumentException(df.f.j(recyclerView, new StringBuilder("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool.")));
        }
        s1VarO.f20192n = this;
        s1VarO.f20193o = false;
        this.f20092a.add(s1VarO);
    }

    /* JADX WARN: Code duplicated, block: B:120:0x0207  */
    /* JADX WARN: Code duplicated, block: B:187:0x0358 A[EDGE_INSN: B:187:0x0358->B:188:0x035a BREAK  A[LOOP:4: B:182:0x0340->B:186:0x0355]] */
    /* JADX WARN: Code duplicated, block: B:353:0x0624  */
    /* JADX WARN: Code duplicated, block: B:354:0x062e  */
    /* JADX WARN: Code duplicated, block: B:356:0x0634  */
    /* JADX WARN: Code duplicated, block: B:357:0x063e  */
    /* JADX WARN: Code duplicated, block: B:35:0x007e A[EDGE_INSN: B:35:0x007e->B:36:0x0080 BREAK  A[LOOP:0: B:14:0x0026->B:20:0x0040]] */
    /* JADX WARN: Code duplicated, block: B:360:0x0644 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:362:0x0647  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v79 */
    /* JADX WARN: Type inference failed for: r7v81 */
    /* JADX WARN: Type inference failed for: r7v84 */
    /* JADX WARN: Type inference failed for: r7v96 */
    public final s1 l(int i11, long j11) {
        int i12;
        s1 s1VarG;
        int i13;
        long j12;
        long j13;
        boolean z5;
        boolean z11;
        boolean z12;
        v0.b bVar;
        ViewGroup.LayoutParams layoutParams;
        d1 d1Var;
        RecyclerView recyclerViewH;
        s1 s1Var;
        int i14;
        View view;
        ?? r11;
        int size;
        int iT;
        RecyclerView recyclerView = this.f20099h;
        o1 o1Var = recyclerView.G0;
        if (i11 < 0 || i11 >= o1Var.b()) {
            StringBuilder sbN = n2.q.n(i11, i11, "Invalid item position ", "(", "). Item count:");
            sbN.append(o1Var.b());
            sbN.append(recyclerView.C());
            throw new IndexOutOfBoundsException(sbN.toString());
        }
        if (o1Var.f20136g) {
            ArrayList arrayList = this.f20093b;
            if (arrayList != null && (size = arrayList.size()) != 0) {
                int i15 = 0;
                while (true) {
                    if (i15 >= size) {
                        if (recyclerView.f1230n.f20206b && (iT = recyclerView.f1221f.t(i11, 0)) > 0 && iT < recyclerView.f1230n.a()) {
                            long jB = recyclerView.f1230n.b(iT);
                            int i16 = 0;
                            while (true) {
                                if (i16 >= size) {
                                    s1VarG = null;
                                    break;
                                }
                                s1 s1Var2 = (s1) this.f20093b.get(i16);
                                if (!s1Var2.r() && s1Var2.f20184e == jB) {
                                    s1Var2.a(32);
                                    s1VarG = s1Var2;
                                    break;
                                }
                                i16++;
                            }
                        } else {
                            s1VarG = null;
                            break;
                        }
                    } else {
                        s1VarG = (s1) this.f20093b.get(i15);
                        if (!s1VarG.r() && s1VarG.d() == i11) {
                            s1VarG.a(32);
                            break;
                        }
                        i15++;
                    }
                }
            } else {
                s1VarG = null;
                break;
            }
            i12 = s1VarG != null ? 1 : 0;
        } else {
            i12 = 0;
            s1VarG = null;
        }
        ArrayList arrayList2 = this.f20092a;
        ArrayList arrayList3 = this.f20094c;
        if (s1VarG == null) {
            int size2 = arrayList2.size();
            int i17 = 0;
            while (true) {
                if (i17 >= size2) {
                    ArrayList arrayList4 = (ArrayList) recyclerView.f1222g.f9686f;
                    int size3 = arrayList4.size();
                    int i18 = 0;
                    while (true) {
                        if (i18 >= size3) {
                            i13 = 1;
                            view = null;
                            break;
                        }
                        view = (View) arrayList4.get(i18);
                        s1 s1VarO = RecyclerView.O(view);
                        i13 = 1;
                        if (s1VarO.d() == i11 && !s1VarO.h() && !s1VarO.j()) {
                            break;
                        }
                        i18++;
                    }
                    if (view == null) {
                        int size4 = arrayList3.size();
                        int i19 = 0;
                        while (true) {
                            if (i19 >= size4) {
                                s1VarG = null;
                                break;
                            }
                            s1 s1Var3 = (s1) arrayList3.get(i19);
                            if (!s1Var3.h() && s1Var3.d() == i11 && !s1Var3.f()) {
                                arrayList3.remove(i19);
                                if (RecyclerView.f1210c1) {
                                    s1Var3.toString();
                                }
                                s1VarG = s1Var3;
                                break;
                            }
                            i19++;
                        }
                    } else {
                        s1 s1VarO2 = RecyclerView.O(view);
                        com.google.firebase.storage.d0 d0Var = recyclerView.f1222g;
                        bf.b bVar2 = (bf.b) d0Var.f9685e;
                        int iIndexOfChild = ((RecyclerView) ((k9.i) d0Var.f9684d).f26186c).indexOfChild(view);
                        if (iIndexOfChild < 0) {
                            throw new IllegalArgumentException("view is not a child, cannot hide " + view);
                        }
                        if (!bVar2.A(iIndexOfChild)) {
                            throw new RuntimeException("trying to unhide a view that was not hidden" + view);
                        }
                        bVar2.w(iIndexOfChild);
                        d0Var.M(view);
                        com.google.firebase.storage.d0 d0Var2 = recyclerView.f1222g;
                        bf.b bVar3 = (bf.b) d0Var2.f9685e;
                        int iIndexOfChild2 = ((RecyclerView) ((k9.i) d0Var2.f9684d).f26186c).indexOfChild(view);
                        int iX = (iIndexOfChild2 == -1 || bVar3.A(iIndexOfChild2)) ? -1 : iIndexOfChild2 - bVar3.x(iIndexOfChild2);
                        if (iX == -1) {
                            StringBuilder sb2 = new StringBuilder("layout index should not be -1 after unhiding a view:");
                            sb2.append(s1VarO2);
                            throw new IllegalStateException(df.f.j(recyclerView, sb2));
                        }
                        recyclerView.f1222g.r(iX);
                        k(view);
                        s1VarO2.a(8224);
                        s1VarG = s1VarO2;
                        break;
                    }
                } else {
                    s1 s1Var4 = (s1) arrayList2.get(i17);
                    if (!s1Var4.r() && s1Var4.d() == i11 && !s1Var4.h() && (o1Var.f20136g || !s1Var4.j())) {
                        s1Var4.a(32);
                        s1VarG = s1Var4;
                        i13 = 1;
                        break;
                    }
                    i17++;
                }
            }
            if (s1VarG != null) {
                if (!s1VarG.j()) {
                    int i21 = s1VarG.f20182c;
                    if (i21 < 0 || i21 >= recyclerView.f1230n.a()) {
                        StringBuilder sb3 = new StringBuilder("Inconsistency detected. Invalid view holder adapter position");
                        sb3.append(s1VarG);
                        throw new IndexOutOfBoundsException(df.f.j(recyclerView, sb3));
                    }
                    if (o1Var.f20136g || recyclerView.f1230n.c(s1VarG.f20182c) == s1VarG.f20185f) {
                        u0 u0Var = recyclerView.f1230n;
                        if (!u0Var.f20206b || s1VarG.f20184e == u0Var.b(s1VarG.f20182c)) {
                            r11 = i13;
                        } else {
                            r11 = 0;
                        }
                    } else {
                        r11 = 0;
                    }
                } else {
                    if (RecyclerView.f1209b1 && !o1Var.f20136g) {
                        throw new IllegalStateException(df.f.j(recyclerView, new StringBuilder("should not receive a removed view unless it is pre layout")));
                    }
                    r11 = o1Var.f20136g;
                }
                if (r11 == 0) {
                    s1VarG.a(4);
                    if (s1VarG.k()) {
                        recyclerView.removeDetachedView(s1VarG.f20180a, false);
                        s1VarG.f20192n.m(s1VarG);
                    } else if (s1VarG.r()) {
                        s1VarG.f20189j &= -33;
                    }
                    j(s1VarG);
                    s1VarG = null;
                } else {
                    i12 = i13;
                }
            }
        } else {
            i13 = 1;
        }
        if (s1VarG == null) {
            int iT2 = recyclerView.f1221f.t(i11, 0);
            if (iT2 >= 0) {
                j12 = 3;
                if (iT2 < recyclerView.f1230n.a()) {
                    int iC = recyclerView.f1230n.c(iT2);
                    u0 u0Var2 = recyclerView.f1230n;
                    j13 = 4;
                    if (u0Var2.f20206b) {
                        long jB2 = u0Var2.b(iT2);
                        int size5 = arrayList2.size() - 1;
                        while (true) {
                            if (size5 < 0) {
                                i14 = iT2;
                                int size6 = arrayList3.size() - 1;
                                while (true) {
                                    if (size6 >= 0) {
                                        s1 s1Var5 = (s1) arrayList3.get(size6);
                                        if (s1Var5.f20184e != jB2 || s1Var5.f()) {
                                            size6--;
                                        } else {
                                            if (iC == s1Var5.f20185f) {
                                                arrayList3.remove(size6);
                                                s1VarG = s1Var5;
                                                break;
                                            }
                                            h(size6);
                                        }
                                    }
                                    s1VarG = null;
                                    break;
                                }
                            }
                            s1 s1Var6 = (s1) arrayList2.get(size5);
                            i14 = iT2;
                            long j14 = s1Var6.f20184e;
                            View view2 = s1Var6.f20180a;
                            if (j14 == jB2 && !s1Var6.r()) {
                                if (iC == s1Var6.f20185f) {
                                    s1Var6.a(32);
                                    if (s1Var6.j() && !o1Var.f20136g) {
                                        s1Var6.f20189j = (s1Var6.f20189j & (-15)) | 2;
                                    }
                                    s1VarG = s1Var6;
                                    break;
                                }
                                arrayList2.remove(size5);
                                recyclerView.removeDetachedView(view2, false);
                                s1 s1VarO3 = RecyclerView.O(view2);
                                s1VarO3.f20192n = null;
                                s1VarO3.f20193o = false;
                                s1VarO3.f20189j &= -33;
                                j(s1VarO3);
                            }
                            size5--;
                            iT2 = i14;
                        }
                        if (s1VarG != null) {
                            s1VarG.f20182c = i14;
                            i12 = i13;
                        }
                    }
                    if (s1VarG == null) {
                        boolean z13 = RecyclerView.f1209b1;
                        i1 i1Var = (i1) c().f20070a.get(iC);
                        if (i1Var == null) {
                            s1Var = null;
                            break;
                        }
                        ArrayList arrayList5 = i1Var.f20057a;
                        if (!arrayList5.isEmpty()) {
                            int size7 = arrayList5.size() - 1;
                            while (true) {
                                if (size7 < 0) {
                                    s1Var = null;
                                    break;
                                }
                                if (!((s1) arrayList5.get(size7)).f()) {
                                    s1Var = (s1) arrayList5.remove(size7);
                                    break;
                                }
                                size7--;
                            }
                        } else {
                            s1Var = null;
                            break;
                        }
                        if (s1Var != null) {
                            s1Var.o();
                            boolean z14 = RecyclerView.f1209b1;
                        }
                        s1VarG = s1Var;
                    }
                    if (s1VarG == null) {
                        long nanoTime = recyclerView.getNanoTime();
                        if (j11 != LongCompanionObject.MAX_VALUE) {
                            long j15 = this.f20098g.a(iC).f20059c;
                            if (((j15 == 0 || j15 + nanoTime < j11) ? i13 : 0) == 0) {
                                return null;
                            }
                        }
                        u0 u0Var3 = recyclerView.f1230n;
                        u0Var3.getClass();
                        try {
                            if (r0.f.a()) {
                                Trace.beginSection(String.format("RV onCreateViewHolder type=0x%X", Integer.valueOf(iC)));
                            }
                            s1VarG = u0Var3.g(recyclerView, iC);
                            View view3 = s1VarG.f20180a;
                            if (view3.getParent() != null) {
                                throw new IllegalStateException("ViewHolder views must not be attached when created. Ensure that you are not passing 'true' to the attachToRoot parameter of LayoutInflater.inflate(..., boolean attachToRoot)");
                            }
                            s1VarG.f20185f = iC;
                            Trace.endSection();
                            if (RecyclerView.f1213g1 && (recyclerViewH = RecyclerView.H(view3)) != null) {
                                s1VarG.f20181b = new WeakReference(recyclerViewH);
                            }
                            long nanoTime2 = recyclerView.getNanoTime() - nanoTime;
                            i1 i1VarA = this.f20098g.a(iC);
                            long j16 = i1VarA.f20059c;
                            if (j16 != 0) {
                                nanoTime2 = (nanoTime2 / 4) + ((j16 / 4) * 3);
                            }
                            i1VarA.f20059c = nanoTime2;
                        } catch (Throwable th2) {
                            Trace.endSection();
                            throw th2;
                        }
                    }
                }
            }
            StringBuilder sbN2 = n2.q.n(i11, iT2, "Inconsistency detected. Invalid item position ", "(offset:", ").state:");
            sbN2.append(o1Var.b());
            sbN2.append(recyclerView.C());
            throw new IndexOutOfBoundsException(sbN2.toString());
        }
        j12 = 3;
        j13 = 4;
        View view4 = s1VarG.f20180a;
        if (i12 != 0 && !o1Var.f20136g) {
            int i22 = s1VarG.f20189j;
            if (((i22 & 8192) != 0 ? i13 : 0) != 0) {
                s1VarG.f20189j = i22 & (-8193);
                if (o1Var.f20139j) {
                    a1.b(s1VarG);
                    a1 a1Var = recyclerView.f1233o0;
                    s1VarG.e();
                    a1Var.getClass();
                    ke keVar = new ke(i13, (byte) 0);
                    keVar.e(s1VarG);
                    recyclerView.b0(s1VarG, keVar);
                }
            }
        }
        if (!o1Var.f20136g || !s1VarG.g()) {
            if (s1VarG.g()) {
                if (((s1VarG.f20189j & 2) != 0) || s1VarG.h()) {
                }
                z11 = true;
                layoutParams = view4.getLayoutParams();
                if (layoutParams == null) {
                    d1Var = (d1) recyclerView.generateDefaultLayoutParams();
                    view4.setLayoutParams(d1Var);
                } else if (recyclerView.checkLayoutParams(layoutParams)) {
                    d1Var = (d1) layoutParams;
                } else {
                    d1Var = (d1) recyclerView.generateLayoutParams(layoutParams);
                    view4.setLayoutParams(d1Var);
                }
                d1Var.f19971b = s1VarG;
                if (i12 != 0 || !z12) {
                    z11 = false;
                }
                d1Var.f19974e = z11;
                return s1VarG;
            }
            if (RecyclerView.f1209b1 && s1VarG.j()) {
                StringBuilder sb4 = new StringBuilder("Removed holder should be bound and it should come here only in pre-layout. Holder: ");
                sb4.append(s1VarG);
                throw new IllegalStateException(df.f.j(recyclerView, sb4));
            }
            int iT3 = recyclerView.f1221f.t(i11, 0);
            s1VarG.f20197s = null;
            s1VarG.f20196r = recyclerView;
            int i23 = s1VarG.f20185f;
            long nanoTime3 = recyclerView.getNanoTime();
            if (j11 != LongCompanionObject.MAX_VALUE) {
                long j17 = this.f20098g.a(i23).f20060d;
                if (j17 != 0 && j17 + nanoTime3 >= j11) {
                    z12 = false;
                    z11 = true;
                }
                layoutParams = view4.getLayoutParams();
                if (layoutParams == null) {
                    d1Var = (d1) recyclerView.generateDefaultLayoutParams();
                    view4.setLayoutParams(d1Var);
                } else if (recyclerView.checkLayoutParams(layoutParams)) {
                    d1Var = (d1) recyclerView.generateLayoutParams(layoutParams);
                    view4.setLayoutParams(d1Var);
                } else {
                    d1Var = (d1) layoutParams;
                }
                d1Var.f19971b = s1VarG;
                if (i12 != 0) {
                    z11 = false;
                } else {
                    z11 = false;
                }
                d1Var.f19974e = z11;
                return s1VarG;
            }
            if (s1VarG.l()) {
                recyclerView.attachViewToParent(view4, recyclerView.getChildCount(), view4.getLayoutParams());
                z5 = true;
            } else {
                z5 = false;
            }
            u0 u0Var4 = recyclerView.f1230n;
            u0Var4.getClass();
            boolean z15 = s1VarG.f20197s == null;
            if (z15) {
                s1VarG.f20182c = iT3;
                if (u0Var4.f20206b) {
                    s1VarG.f20184e = u0Var4.b(iT3);
                }
                s1VarG.f20189j = (s1VarG.f20189j & (-520)) | 1;
                if (r0.f.a()) {
                    Trace.beginSection(String.format("RV onBindViewHolder type=0x%X", Integer.valueOf(s1VarG.f20185f)));
                }
            }
            s1VarG.f20197s = u0Var4;
            if (RecyclerView.f1209b1) {
                if (view4.getParent() == null && view4.isAttachedToWindow() != s1VarG.l()) {
                    throw new IllegalStateException("Temp-detached state out of sync with reality. holder.isTmpDetached(): " + s1VarG.l() + ", attached to window: " + view4.isAttachedToWindow() + ", holder: " + s1VarG);
                }
                if (view4.getParent() == null && view4.isAttachedToWindow()) {
                    throw new IllegalStateException("Attempting to bind attached holder with no parent (AKA temp detached): " + s1VarG);
                }
            }
            u0Var4.f(s1VarG, iT3, s1VarG.e());
            if (z15) {
                ArrayList arrayList6 = s1VarG.k;
                if (arrayList6 != null) {
                    arrayList6.clear();
                }
                s1VarG.f20189j &= -1025;
                ViewGroup.LayoutParams layoutParams2 = view4.getLayoutParams();
                if (layoutParams2 instanceof d1) {
                    ((d1) layoutParams2).f19973d = true;
                }
                Trace.endSection();
            }
            if (z5) {
                recyclerView.detachViewFromParent(view4);
            }
            long nanoTime4 = recyclerView.getNanoTime() - nanoTime3;
            i1 i1VarA2 = this.f20098g.a(s1VarG.f20185f);
            long j18 = i1VarA2.f20060d;
            if (j18 != 0) {
                nanoTime4 = (nanoTime4 / j13) + ((j18 / j13) * j12);
            }
            i1VarA2.f20060d = nanoTime4;
            AccessibilityManager accessibilityManager = recyclerView.C;
            if (accessibilityManager != null && accessibilityManager.isEnabled()) {
                z11 = true;
                if (view4.getImportantForAccessibility() == 0) {
                    view4.setImportantForAccessibility(1);
                }
                u1 u1Var = recyclerView.N0;
                if (u1Var != null) {
                    t1 t1Var = u1Var.f20209e;
                    if (t1Var != null) {
                        View.AccessibilityDelegate accessibilityDelegateC = v0.q0.c(view4);
                        if (accessibilityDelegateC == null) {
                            bVar = null;
                        } else {
                            bVar = accessibilityDelegateC instanceof v0.a ? ((v0.a) accessibilityDelegateC).f41789a : new v0.b(accessibilityDelegateC);
                        }
                        if (bVar != null && bVar != t1Var) {
                            t1Var.f20202e.put(view4, bVar);
                        }
                    }
                    v0.q0.m(view4, t1Var);
                }
            } else {
                z11 = true;
            }
            if (o1Var.f20136g) {
                s1VarG.f20186g = i11;
            }
            z12 = z11;
            layoutParams = view4.getLayoutParams();
            if (layoutParams == null) {
                d1Var = (d1) recyclerView.generateDefaultLayoutParams();
                view4.setLayoutParams(d1Var);
            } else if (recyclerView.checkLayoutParams(layoutParams)) {
                d1Var = (d1) recyclerView.generateLayoutParams(layoutParams);
                view4.setLayoutParams(d1Var);
            } else {
                d1Var = (d1) layoutParams;
            }
            d1Var.f19971b = s1VarG;
            if (i12 != 0) {
                z11 = false;
            } else {
                z11 = false;
            }
            d1Var.f19974e = z11;
            return s1VarG;
        }
        s1VarG.f20186g = i11;
        z12 = false;
        z11 = true;
        layoutParams = view4.getLayoutParams();
        if (layoutParams == null) {
            d1Var = (d1) recyclerView.generateDefaultLayoutParams();
            view4.setLayoutParams(d1Var);
        } else if (recyclerView.checkLayoutParams(layoutParams)) {
            d1Var = (d1) recyclerView.generateLayoutParams(layoutParams);
            view4.setLayoutParams(d1Var);
        } else {
            d1Var = (d1) layoutParams;
        }
        d1Var.f19971b = s1VarG;
        if (i12 != 0) {
            z11 = false;
        } else {
            z11 = false;
        }
        d1Var.f19974e = z11;
        return s1VarG;
    }

    public final void m(s1 s1Var) {
        if (s1Var.f20193o) {
            this.f20093b.remove(s1Var);
        } else {
            this.f20092a.remove(s1Var);
        }
        s1Var.f20192n = null;
        s1Var.f20193o = false;
        s1Var.f20189j &= -33;
    }

    public final void n() {
        androidx.recyclerview.widget.a aVar = this.f20099h.f1232o;
        this.f20097f = this.f20096e + (aVar != null ? aVar.f1275j : 0);
        ArrayList arrayList = this.f20094c;
        for (int size = arrayList.size() - 1; size >= 0 && arrayList.size() > this.f20097f; size--) {
            h(size);
        }
    }
}
