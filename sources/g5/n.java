package g5;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import com.google.android.gms.internal.measurement.ke;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class n extends a1 {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static TimeInterpolator f20114s;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f20115g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ArrayList f20116h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ArrayList f20117i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ArrayList f20118j;
    public ArrayList k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ArrayList f20119l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ArrayList f20120m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public ArrayList f20121n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public ArrayList f20122o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ArrayList f20123p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public ArrayList f20124q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public ArrayList f20125r;

    public static void h(ArrayList arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((s1) arrayList.get(size)).f20180a.animate().cancel();
        }
    }

    @Override // g5.a1
    public final boolean a(s1 s1Var, s1 s1Var2, ke keVar, ke keVar2) {
        int i11;
        int i12;
        int i13 = keVar.f6318b;
        int i14 = keVar.f6319c;
        if (s1Var2.q()) {
            int i15 = keVar.f6318b;
            i12 = keVar.f6319c;
            i11 = i15;
        } else {
            i11 = keVar2.f6318b;
            i12 = keVar2.f6319c;
        }
        if (s1Var == s1Var2) {
            return g(s1Var, i13, i14, i11, i12);
        }
        View view = s1Var.f20180a;
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        float alpha = view.getAlpha();
        l(s1Var);
        view.setTranslationX(translationX);
        view.setTranslationY(translationY);
        view.setAlpha(alpha);
        View view2 = s1Var2.f20180a;
        l(s1Var2);
        view2.setTranslationX(-((int) ((i11 - i13) - translationX)));
        view2.setTranslationY(-((int) ((i12 - i14) - translationY)));
        view2.setAlpha(0.0f);
        ArrayList arrayList = this.k;
        l lVar = new l();
        lVar.f20100a = s1Var;
        lVar.f20101b = s1Var2;
        lVar.f20102c = i13;
        lVar.f20103d = i14;
        lVar.f20104e = i11;
        lVar.f20105f = i12;
        arrayList.add(lVar);
        return true;
    }

    @Override // g5.a1
    public final void d(s1 s1Var) {
        ArrayList arrayList = this.f20119l;
        ArrayList arrayList2 = this.f20120m;
        ArrayList arrayList3 = this.f20121n;
        View view = s1Var.f20180a;
        view.animate().cancel();
        ArrayList arrayList4 = this.f20118j;
        for (int size = arrayList4.size() - 1; size >= 0; size--) {
            if (((m) arrayList4.get(size)).f20107a == s1Var) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                c(s1Var);
                arrayList4.remove(size);
            }
        }
        j(this.k, s1Var);
        if (this.f20116h.remove(s1Var)) {
            view.setAlpha(1.0f);
            c(s1Var);
        }
        if (this.f20117i.remove(s1Var)) {
            view.setAlpha(1.0f);
            c(s1Var);
        }
        for (int size2 = arrayList3.size() - 1; size2 >= 0; size2--) {
            ArrayList arrayList5 = (ArrayList) arrayList3.get(size2);
            j(arrayList5, s1Var);
            if (arrayList5.isEmpty()) {
                arrayList3.remove(size2);
            }
        }
        for (int size3 = arrayList2.size() - 1; size3 >= 0; size3--) {
            ArrayList arrayList6 = (ArrayList) arrayList2.get(size3);
            int size4 = arrayList6.size() - 1;
            while (true) {
                if (size4 >= 0) {
                    if (((m) arrayList6.get(size4)).f20107a == s1Var) {
                        view.setTranslationY(0.0f);
                        view.setTranslationX(0.0f);
                        c(s1Var);
                        arrayList6.remove(size4);
                        if (arrayList6.isEmpty()) {
                            arrayList2.remove(size3);
                            break;
                        }
                    } else {
                        size4--;
                    }
                }
                break;
            }
        }
        for (int size5 = arrayList.size() - 1; size5 >= 0; size5--) {
            ArrayList arrayList7 = (ArrayList) arrayList.get(size5);
            if (arrayList7.remove(s1Var)) {
                view.setAlpha(1.0f);
                c(s1Var);
                if (arrayList7.isEmpty()) {
                    arrayList.remove(size5);
                }
            }
        }
        this.f20124q.remove(s1Var);
        this.f20122o.remove(s1Var);
        this.f20125r.remove(s1Var);
        this.f20123p.remove(s1Var);
        i();
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // g5.a1
    public final void e() {
        ArrayList arrayList = this.f20121n;
        ArrayList arrayList2 = this.f20119l;
        ArrayList arrayList3 = this.f20120m;
        ArrayList arrayList4 = this.k;
        ArrayList arrayList5 = this.f20117i;
        ArrayList arrayList6 = this.f20116h;
        ArrayList arrayList7 = this.f20118j;
        for (int size = arrayList7.size() - 1; size >= 0; size--) {
            m mVar = (m) arrayList7.get(size);
            View view = mVar.f20107a.f20180a;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            c(mVar.f20107a);
            arrayList7.remove(size);
        }
        for (int size2 = arrayList6.size() - 1; size2 >= 0; size2--) {
            c((s1) arrayList6.get(size2));
            arrayList6.remove(size2);
        }
        for (int size3 = arrayList5.size() - 1; size3 >= 0; size3--) {
            s1 s1Var = (s1) arrayList5.get(size3);
            s1Var.f20180a.setAlpha(1.0f);
            c(s1Var);
            arrayList5.remove(size3);
        }
        for (int size4 = arrayList4.size() - 1; size4 >= 0; size4--) {
            l lVar = (l) arrayList4.get(size4);
            s1 s1Var2 = lVar.f20100a;
            if (s1Var2 != null) {
                k(lVar, s1Var2);
            }
            s1 s1Var3 = lVar.f20101b;
            if (s1Var3 != null) {
                k(lVar, s1Var3);
            }
        }
        arrayList4.clear();
        if (f()) {
            for (int size5 = arrayList3.size() - 1; size5 >= 0; size5--) {
                ArrayList arrayList8 = (ArrayList) arrayList3.get(size5);
                for (int size6 = arrayList8.size() - 1; size6 >= 0; size6--) {
                    m mVar2 = (m) arrayList8.get(size6);
                    View view2 = mVar2.f20107a.f20180a;
                    view2.setTranslationY(0.0f);
                    view2.setTranslationX(0.0f);
                    c(mVar2.f20107a);
                    arrayList8.remove(size6);
                    if (arrayList8.isEmpty()) {
                        arrayList3.remove(arrayList8);
                    }
                }
            }
            for (int size7 = arrayList2.size() - 1; size7 >= 0; size7--) {
                ArrayList arrayList9 = (ArrayList) arrayList2.get(size7);
                for (int size8 = arrayList9.size() - 1; size8 >= 0; size8--) {
                    s1 s1Var4 = (s1) arrayList9.get(size8);
                    s1Var4.f20180a.setAlpha(1.0f);
                    c(s1Var4);
                    arrayList9.remove(size8);
                    if (arrayList9.isEmpty()) {
                        arrayList2.remove(arrayList9);
                    }
                }
            }
            for (int size9 = arrayList.size() - 1; size9 >= 0; size9--) {
                ArrayList arrayList10 = (ArrayList) arrayList.get(size9);
                for (int size10 = arrayList10.size() - 1; size10 >= 0; size10--) {
                    l lVar2 = (l) arrayList10.get(size10);
                    s1 s1Var5 = lVar2.f20100a;
                    if (s1Var5 != null) {
                        k(lVar2, s1Var5);
                    }
                    s1 s1Var6 = lVar2.f20101b;
                    if (s1Var6 != null) {
                        k(lVar2, s1Var6);
                    }
                    if (arrayList10.isEmpty()) {
                        arrayList.remove(arrayList10);
                    }
                }
            }
            h(this.f20124q);
            h(this.f20123p);
            h(this.f20122o);
            h(this.f20125r);
            ArrayList arrayList11 = this.f19923b;
            if (arrayList11.size() > 0) {
                arrayList11.get(0).getClass();
                throw new ClassCastException();
            }
            arrayList11.clear();
        }
    }

    @Override // g5.a1
    public final boolean f() {
        return (this.f20117i.isEmpty() && this.k.isEmpty() && this.f20118j.isEmpty() && this.f20116h.isEmpty() && this.f20123p.isEmpty() && this.f20124q.isEmpty() && this.f20122o.isEmpty() && this.f20125r.isEmpty() && this.f20120m.isEmpty() && this.f20119l.isEmpty() && this.f20121n.isEmpty()) ? false : true;
    }

    public final boolean g(s1 s1Var, int i11, int i12, int i13, int i14) {
        View view = s1Var.f20180a;
        int translationX = i11 + ((int) view.getTranslationX());
        int translationY = i12 + ((int) s1Var.f20180a.getTranslationY());
        l(s1Var);
        int i15 = i13 - translationX;
        int i16 = i14 - translationY;
        if (i15 == 0 && i16 == 0) {
            c(s1Var);
            return false;
        }
        if (i15 != 0) {
            view.setTranslationX(-i15);
        }
        if (i16 != 0) {
            view.setTranslationY(-i16);
        }
        ArrayList arrayList = this.f20118j;
        m mVar = new m();
        mVar.f20107a = s1Var;
        mVar.f20108b = translationX;
        mVar.f20109c = translationY;
        mVar.f20110d = i13;
        mVar.f20111e = i14;
        arrayList.add(mVar);
        return true;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void i() {
        if (f()) {
            return;
        }
        ArrayList arrayList = this.f19923b;
        if (arrayList.size() <= 0) {
            arrayList.clear();
        } else {
            arrayList.get(0).getClass();
            throw new ClassCastException();
        }
    }

    public final void j(ArrayList arrayList, s1 s1Var) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            l lVar = (l) arrayList.get(size);
            if (k(lVar, s1Var) && lVar.f20100a == null && lVar.f20101b == null) {
                arrayList.remove(lVar);
            }
        }
    }

    public final boolean k(l lVar, s1 s1Var) {
        if (lVar.f20101b == s1Var) {
            lVar.f20101b = null;
        } else {
            if (lVar.f20100a != s1Var) {
                return false;
            }
            lVar.f20100a = null;
        }
        View view = s1Var.f20180a;
        View view2 = s1Var.f20180a;
        view.setAlpha(1.0f);
        view2.setTranslationX(0.0f);
        view2.setTranslationY(0.0f);
        c(s1Var);
        return true;
    }

    public final void l(s1 s1Var) {
        if (f20114s == null) {
            f20114s = new ValueAnimator().getInterpolator();
        }
        s1Var.f20180a.animate().setInterpolator(f20114s);
        d(s1Var);
    }
}
