package w5;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowId;
import android.widget.ListView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import kotlin.jvm.internal.LongCompanionObject;
import oa.ta;
import oa.ua;
import v0.q0;
import v0.u0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class u implements Cloneable {
    public static final Animator[] B = new Animator[0];
    public static final int[] C = {2, 1, 3, 4};
    public static final n D = new n();
    public static final ThreadLocal E = new ThreadLocal();
    public long A;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ArrayList f43927m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public ArrayList f43928n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public s[] f43929o;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public long f43939y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public r f43940z;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f43917b = getClass().getName();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f43918c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f43919d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public TimeInterpolator f43920e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f43921f = new ArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f43922g = new ArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ArrayList f43923h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public lo.h0 f43924i = new lo.h0(18);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public lo.h0 f43925j = new lo.h0(18);
    public a0 k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int[] f43926l = C;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final ArrayList f43930p = new ArrayList();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Animator[] f43931q = B;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f43932r = 0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f43933s = false;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f43934t = false;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public u f43935u = null;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public ArrayList f43936v = null;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public ArrayList f43937w = new ArrayList();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public ta f43938x = D;

    public static boolean A(d0 d0Var, d0 d0Var2, String str) {
        Object obj = d0Var.f43869a.get(str);
        Object obj2 = d0Var2.f43869a.get(str);
        if (obj == null && obj2 == null) {
            return false;
        }
        if (obj == null || obj2 == null) {
            return true;
        }
        return !obj.equals(obj2);
    }

    public static void e(lo.h0 h0Var, View view, d0 d0Var) {
        w.e eVar = (w.e) h0Var.f27938d;
        w.e eVar2 = (w.e) h0Var.f27940f;
        SparseArray sparseArray = (SparseArray) h0Var.f27937c;
        w.h hVar = (w.h) h0Var.f27939e;
        eVar.put(view, d0Var);
        int id2 = view.getId();
        if (id2 >= 0) {
            if (sparseArray.indexOfKey(id2) >= 0) {
                sparseArray.put(id2, null);
            } else {
                sparseArray.put(id2, view);
            }
        }
        WeakHashMap weakHashMap = q0.f41885a;
        String strF = v0.h0.f(view);
        if (strF != null) {
            if (eVar2.containsKey(strF)) {
                eVar2.put(strF, null);
            } else {
                eVar2.put(strF, view);
            }
        }
        if (view.getParent() instanceof ListView) {
            ListView listView = (ListView) view.getParent();
            if (listView.getAdapter().hasStableIds()) {
                long itemIdAtPosition = listView.getItemIdAtPosition(listView.getPositionForView(view));
                if (hVar.d(itemIdAtPosition) >= 0) {
                    View view2 = (View) hVar.c(itemIdAtPosition);
                    if (view2 != null) {
                        view2.setHasTransientState(false);
                        hVar.f(itemIdAtPosition, null);
                    }
                } else {
                    view.setHasTransientState(true);
                    hVar.f(itemIdAtPosition, view);
                }
            }
        }
    }

    public static w.e t() {
        ThreadLocal threadLocal = E;
        w.e eVar = (w.e) threadLocal.get();
        if (eVar == null) {
            eVar = new w.e(0);
            threadLocal.set(eVar);
        }
        return eVar;
    }

    public final void B(u uVar, t tVar, boolean z5) {
        u uVar2 = this.f43935u;
        if (uVar2 != null) {
            uVar2.B(uVar, tVar, z5);
        }
        ArrayList arrayList = this.f43936v;
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = this.f43936v.size();
            s[] sVarArr = this.f43929o;
            if (sVarArr == null) {
                sVarArr = new s[size];
            }
            this.f43929o = null;
            s[] sVarArr2 = (s[]) this.f43936v.toArray(sVarArr);
            for (int i11 = 0; i11 < size; i11++) {
                tVar.a(sVarArr2[i11], uVar, z5);
                sVarArr2[i11] = null;
            }
            this.f43929o = sVarArr2;
        }
    }

    public void C(View view) {
        if (!this.f43934t) {
            ArrayList arrayList = this.f43930p;
            int size = arrayList.size();
            Animator[] animatorArr = (Animator[]) arrayList.toArray(this.f43931q);
            this.f43931q = B;
            for (int i11 = size - 1; i11 >= 0; i11--) {
                Animator animator = animatorArr[i11];
                animatorArr[i11] = null;
                animator.pause();
            }
            this.f43931q = animatorArr;
            B(this, t.f43916j0, false);
            this.f43933s = true;
        }
    }

    public void D() {
        w.e eVarT = t();
        this.f43939y = 0L;
        for (int i11 = 0; i11 < this.f43937w.size(); i11++) {
            Animator animator = (Animator) this.f43937w.get(i11);
            o oVar = (o) eVarT.get(animator);
            if (animator != null && oVar != null) {
                Animator animator2 = oVar.f43904f;
                long j11 = this.f43919d;
                if (j11 >= 0) {
                    animator2.setDuration(j11);
                }
                long j12 = this.f43918c;
                if (j12 >= 0) {
                    animator2.setStartDelay(animator2.getStartDelay() + j12);
                }
                TimeInterpolator timeInterpolator = this.f43920e;
                if (timeInterpolator != null) {
                    animator2.setInterpolator(timeInterpolator);
                }
                this.f43930p.add(animator);
                this.f43939y = Math.max(this.f43939y, p.a(animator));
            }
        }
        this.f43937w.clear();
    }

    public u E(s sVar) {
        u uVar;
        ArrayList arrayList = this.f43936v;
        if (arrayList != null) {
            if (!arrayList.remove(sVar) && (uVar = this.f43935u) != null) {
                uVar.E(sVar);
            }
            if (this.f43936v.size() == 0) {
                this.f43936v = null;
            }
        }
        return this;
    }

    public void F(View view) {
        this.f43922g.remove(view);
    }

    public void G(View view) {
        if (this.f43933s) {
            if (!this.f43934t) {
                ArrayList arrayList = this.f43930p;
                int size = arrayList.size();
                Animator[] animatorArr = (Animator[]) arrayList.toArray(this.f43931q);
                this.f43931q = B;
                for (int i11 = size - 1; i11 >= 0; i11--) {
                    Animator animator = animatorArr[i11];
                    animatorArr[i11] = null;
                    animator.resume();
                }
                this.f43931q = animatorArr;
                B(this, t.k0, false);
            }
            this.f43933s = false;
        }
    }

    public void H() {
        P();
        w.e eVarT = t();
        ArrayList arrayList = this.f43937w;
        int size = arrayList.size();
        int i11 = 0;
        while (true) {
            while (true) {
                if (i11 >= size) {
                    this.f43937w.clear();
                    p();
                    return;
                }
                Object obj = arrayList.get(i11);
                i11++;
                Animator animator = (Animator) obj;
                if (!eVarT.containsKey(animator)) {
                    break;
                }
                P();
                if (animator == null) {
                    break;
                }
                animator.addListener(new u0(this, eVarT));
                long j11 = this.f43919d;
                if (j11 >= 0) {
                    animator.setDuration(j11);
                }
                long j12 = this.f43918c;
                if (j12 >= 0) {
                    animator.setStartDelay(animator.getStartDelay() + j12);
                }
                TimeInterpolator timeInterpolator = this.f43920e;
                if (timeInterpolator != null) {
                    animator.setInterpolator(timeInterpolator);
                }
                animator.addListener(new am.m(this, 16));
                animator.start();
            }
        }
    }

    public void I(long j11, long j12) {
        long j13 = this.f43939y;
        int i11 = 0;
        boolean z5 = j11 < j12;
        if ((j12 < 0 && j11 >= 0) || (j12 > j13 && j11 <= j13)) {
            this.f43934t = false;
            B(this, t.f43913g0, z5);
        }
        ArrayList arrayList = this.f43930p;
        int size = arrayList.size();
        Animator[] animatorArr = (Animator[]) arrayList.toArray(this.f43931q);
        this.f43931q = B;
        while (i11 < size) {
            Animator animator = animatorArr[i11];
            animatorArr[i11] = null;
            p.b(animator, Math.min(Math.max(0L, j11), p.a(animator)));
            i11++;
            j13 = j13;
        }
        long j14 = j13;
        this.f43931q = animatorArr;
        if ((j11 <= j14 || j12 > j14) && (j11 >= 0 || j12 < 0)) {
            return;
        }
        if (j11 > j14) {
            this.f43934t = true;
        }
        B(this, t.f43914h0, z5);
    }

    public void J(long j11) {
        this.f43919d = j11;
    }

    public void K(ua uaVar) {
    }

    public void L(TimeInterpolator timeInterpolator) {
        this.f43920e = timeInterpolator;
    }

    public void M(ta taVar) {
        if (taVar == null) {
            this.f43938x = D;
        } else {
            this.f43938x = taVar;
        }
    }

    public void N() {
    }

    public void O(long j11) {
        this.f43918c = j11;
    }

    public final void P() {
        if (this.f43932r == 0) {
            B(this, t.f43913g0, false);
            this.f43934t = false;
        }
        this.f43932r++;
    }

    public String Q(String str) {
        StringBuilder sb2 = new StringBuilder(str);
        sb2.append(getClass().getSimpleName());
        sb2.append("@");
        sb2.append(Integer.toHexString(hashCode()));
        sb2.append(": ");
        if (this.f43919d != -1) {
            sb2.append("dur(");
            sb2.append(this.f43919d);
            sb2.append(") ");
        }
        if (this.f43918c != -1) {
            sb2.append("dly(");
            sb2.append(this.f43918c);
            sb2.append(") ");
        }
        if (this.f43920e != null) {
            sb2.append("interp(");
            sb2.append(this.f43920e);
            sb2.append(") ");
        }
        ArrayList arrayList = this.f43921f;
        int size = arrayList.size();
        ArrayList arrayList2 = this.f43922g;
        if (size > 0 || arrayList2.size() > 0) {
            sb2.append("tgts(");
            if (arrayList.size() > 0) {
                for (int i11 = 0; i11 < arrayList.size(); i11++) {
                    if (i11 > 0) {
                        sb2.append(", ");
                    }
                    sb2.append(arrayList.get(i11));
                }
            }
            if (arrayList2.size() > 0) {
                for (int i12 = 0; i12 < arrayList2.size(); i12++) {
                    if (i12 > 0) {
                        sb2.append(", ");
                    }
                    sb2.append(arrayList2.get(i12));
                }
            }
            sb2.append(")");
        }
        return sb2.toString();
    }

    public void a(s sVar) {
        if (this.f43936v == null) {
            this.f43936v = new ArrayList();
        }
        this.f43936v.add(sVar);
    }

    public u c(int i11) {
        if (i11 != 0) {
            this.f43921f.add(Integer.valueOf(i11));
        }
        return this;
    }

    public void cancel() {
        ArrayList arrayList = this.f43930p;
        int size = arrayList.size();
        Animator[] animatorArr = (Animator[]) arrayList.toArray(this.f43931q);
        this.f43931q = B;
        for (int i11 = size - 1; i11 >= 0; i11--) {
            Animator animator = animatorArr[i11];
            animatorArr[i11] = null;
            animator.cancel();
        }
        this.f43931q = animatorArr;
        B(this, t.f43915i0, false);
    }

    public void d(View view) {
        this.f43922g.add(view);
    }

    public abstract void f(d0 d0Var);

    public final void g(View view, boolean z5) {
        if (view == null) {
            return;
        }
        view.getId();
        ArrayList arrayList = this.f43923h;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i11 = 0; i11 < size; i11++) {
                if (((Class) this.f43923h.get(i11)).isInstance(view)) {
                    return;
                }
            }
        }
        if (view.getParent() instanceof ViewGroup) {
            d0 d0Var = new d0(view);
            if (z5) {
                i(d0Var);
            } else {
                f(d0Var);
            }
            d0Var.f43871c.add(this);
            h(d0Var);
            if (z5) {
                e(this.f43924i, view, d0Var);
            } else {
                e(this.f43925j, view, d0Var);
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i12 = 0; i12 < viewGroup.getChildCount(); i12++) {
                g(viewGroup.getChildAt(i12), z5);
            }
        }
    }

    public void h(d0 d0Var) {
    }

    public abstract void i(d0 d0Var);

    public final void j(ViewGroup viewGroup, boolean z5) {
        l(z5);
        ArrayList arrayList = this.f43921f;
        int size = arrayList.size();
        ArrayList arrayList2 = this.f43922g;
        if (size <= 0 && arrayList2.size() <= 0) {
            g(viewGroup, z5);
            return;
        }
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            View viewFindViewById = viewGroup.findViewById(((Integer) arrayList.get(i11)).intValue());
            if (viewFindViewById != null) {
                d0 d0Var = new d0(viewFindViewById);
                if (z5) {
                    i(d0Var);
                } else {
                    f(d0Var);
                }
                d0Var.f43871c.add(this);
                h(d0Var);
                if (z5) {
                    e(this.f43924i, viewFindViewById, d0Var);
                } else {
                    e(this.f43925j, viewFindViewById, d0Var);
                }
            }
        }
        for (int i12 = 0; i12 < arrayList2.size(); i12++) {
            View view = (View) arrayList2.get(i12);
            d0 d0Var2 = new d0(view);
            if (z5) {
                i(d0Var2);
            } else {
                f(d0Var2);
            }
            d0Var2.f43871c.add(this);
            h(d0Var2);
            if (z5) {
                e(this.f43924i, view, d0Var2);
            } else {
                e(this.f43925j, view, d0Var2);
            }
        }
    }

    public final void l(boolean z5) {
        if (z5) {
            ((w.e) this.f43924i.f27938d).clear();
            ((SparseArray) this.f43924i.f27937c).clear();
            ((w.h) this.f43924i.f27939e).a();
        } else {
            ((w.e) this.f43925j.f27938d).clear();
            ((SparseArray) this.f43925j.f27937c).clear();
            ((w.h) this.f43925j.f27939e).a();
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // 
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public u clone() {
        try {
            u uVar = (u) super.clone();
            uVar.f43937w = new ArrayList();
            uVar.f43924i = new lo.h0(18);
            uVar.f43925j = new lo.h0(18);
            uVar.f43927m = null;
            uVar.f43928n = null;
            uVar.f43940z = null;
            uVar.f43935u = this;
            uVar.f43936v = null;
            return uVar;
        } catch (CloneNotSupportedException e10) {
            throw new RuntimeException(e10);
        }
    }

    public Animator n(ViewGroup viewGroup, d0 d0Var, d0 d0Var2) {
        return null;
    }

    public void o(ViewGroup viewGroup, lo.h0 h0Var, lo.h0 h0Var2, ArrayList arrayList, ArrayList arrayList2) {
        int i11;
        boolean z5;
        View view;
        d0 d0Var;
        Animator animator;
        Object obj;
        Animator animator2;
        d0 d0Var2;
        w.e eVarT = t();
        SparseIntArray sparseIntArray = new SparseIntArray();
        int size = arrayList.size();
        boolean z11 = s().f43940z != null;
        int i12 = 0;
        while (i12 < size) {
            d0 d0Var3 = (d0) arrayList.get(i12);
            d0 d0Var4 = (d0) arrayList2.get(i12);
            if (d0Var3 != null && !d0Var3.f43871c.contains(this)) {
                d0Var3 = null;
            }
            if (d0Var4 != null && !d0Var4.f43871c.contains(this)) {
                d0Var4 = null;
            }
            if ((d0Var3 != null || d0Var4 != null) && (d0Var3 == null || d0Var4 == null || y(d0Var3, d0Var4))) {
                Animator animatorN = n(viewGroup, d0Var3, d0Var4);
                if (animatorN != null) {
                    String str = this.f43917b;
                    if (d0Var4 != null) {
                        view = d0Var4.f43870b;
                        String[] strArrU = u();
                        if (strArrU != null && strArrU.length > 0) {
                            d0Var2 = new d0(view);
                            d0 d0Var5 = (d0) ((w.e) h0Var2.f27938d).get(view);
                            i11 = size;
                            z5 = z11;
                            if (d0Var5 != null) {
                                for (String str2 : strArrU) {
                                    d0Var2.f43869a.put(str2, d0Var5.f43869a.get(str2));
                                }
                            }
                            int i13 = eVarT.f43706d;
                            int i14 = 0;
                            while (true) {
                                if (i14 >= i13) {
                                    animator2 = animatorN;
                                    break;
                                }
                                o oVar = (o) eVarT.get((Animator) eVarT.g(i14));
                                if (oVar.f43901c != null && oVar.f43899a == view && oVar.f43900b.equals(str) && oVar.f43901c.equals(d0Var2)) {
                                    animator2 = null;
                                    break;
                                }
                                i14++;
                            }
                        } else {
                            i11 = size;
                            z5 = z11;
                            animator2 = animatorN;
                            d0Var2 = null;
                        }
                        animator = animator2;
                        d0Var = d0Var2;
                    } else {
                        i11 = size;
                        z5 = z11;
                        view = d0Var3.f43870b;
                        d0Var = null;
                    }
                    if (animator != null) {
                        animator = animatorN;
                        WindowId windowId = viewGroup.getWindowId();
                        o oVar2 = new o();
                        oVar2.f43899a = view;
                        oVar2.f43900b = str;
                        oVar2.f43901c = d0Var;
                        oVar2.f43902d = windowId;
                        oVar2.f43903e = this;
                        oVar2.f43904f = animator;
                        if (z5) {
                            obj = animator;
                            AnimatorSet animatorSet = new AnimatorSet();
                            animatorSet.play(animator);
                            obj = animatorSet;
                        }
                        obj = animator;
                        eVarT.put(obj, oVar2);
                        this.f43937w.add(obj);
                    } else {
                        animator = animatorN;
                    }
                }
                i12++;
                size = i11;
                z11 = z5;
            }
            i11 = size;
            z5 = z11;
            i12++;
            size = i11;
            z11 = z5;
        }
        if (sparseIntArray.size() != 0) {
            for (int i15 = 0; i15 < sparseIntArray.size(); i15++) {
                o oVar3 = (o) eVarT.get((Animator) this.f43937w.get(sparseIntArray.keyAt(i15)));
                oVar3.f43904f.setStartDelay(oVar3.f43904f.getStartDelay() + (((long) sparseIntArray.valueAt(i15)) - LongCompanionObject.MAX_VALUE));
            }
        }
    }

    public final void p() {
        int i11 = this.f43932r - 1;
        this.f43932r = i11;
        if (i11 == 0) {
            B(this, t.f43914h0, false);
            for (int i12 = 0; i12 < ((w.h) this.f43924i.f27939e).h(); i12++) {
                View view = (View) ((w.h) this.f43924i.f27939e).i(i12);
                if (view != null) {
                    view.setHasTransientState(false);
                }
            }
            for (int i13 = 0; i13 < ((w.h) this.f43925j.f27939e).h(); i13++) {
                View view2 = (View) ((w.h) this.f43925j.f27939e).i(i13);
                if (view2 != null) {
                    view2.setHasTransientState(false);
                }
            }
            this.f43934t = true;
        }
    }

    public void q() {
        ArrayList arrayList = this.f43923h;
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        if (!arrayList.contains(TextView.class)) {
            arrayList.add(TextView.class);
        }
        this.f43923h = arrayList;
    }

    public final d0 r(View view, boolean z5) {
        a0 a0Var = this.k;
        if (a0Var != null) {
            return a0Var.r(view, z5);
        }
        ArrayList arrayList = z5 ? this.f43927m : this.f43928n;
        if (arrayList != null) {
            int size = arrayList.size();
            int i11 = 0;
            while (true) {
                if (i11 >= size) {
                    i11 = -1;
                    break;
                }
                d0 d0Var = (d0) arrayList.get(i11);
                if (d0Var != null) {
                    if (d0Var.f43870b == view) {
                        break;
                    }
                    i11++;
                }
            }
            if (i11 >= 0) {
                return (d0) (z5 ? this.f43928n : this.f43927m).get(i11);
            }
        }
        return null;
    }

    public final u s() {
        a0 a0Var = this.k;
        return a0Var != null ? a0Var.s() : this;
    }

    public final String toString() {
        return Q("");
    }

    public String[] u() {
        return null;
    }

    public final d0 v(View view, boolean z5) {
        a0 a0Var = this.k;
        if (a0Var != null) {
            return a0Var.v(view, z5);
        }
        return (d0) ((w.e) (z5 ? this.f43924i : this.f43925j).f27938d).get(view);
    }

    public boolean w() {
        return !this.f43930p.isEmpty();
    }

    public boolean x() {
        return this instanceof e;
    }

    public boolean y(d0 d0Var, d0 d0Var2) {
        if (d0Var != null && d0Var2 != null) {
            String[] strArrU = u();
            if (strArrU != null) {
                for (String str : strArrU) {
                    if (A(d0Var, d0Var2, str)) {
                        return true;
                    }
                }
            } else {
                Iterator it = d0Var.f43869a.keySet().iterator();
                while (it.hasNext()) {
                    if (A(d0Var, d0Var2, (String) it.next())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final boolean z(View view) {
        int id2 = view.getId();
        ArrayList arrayList = this.f43923h;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i11 = 0; i11 < size; i11++) {
                if (((Class) this.f43923h.get(i11)).isInstance(view)) {
                    return false;
                }
            }
        }
        ArrayList arrayList2 = this.f43921f;
        int size2 = arrayList2.size();
        ArrayList arrayList3 = this.f43922g;
        if ((size2 != 0 || arrayList3.size() != 0) && !arrayList2.contains(Integer.valueOf(id2)) && !arrayList3.contains(view)) {
            return false;
        }
        return true;
    }
}
