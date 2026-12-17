package am;

import android.view.View;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import g5.x1;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f490a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f491b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f492c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f493d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Serializable f494e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f495f;

    public void a() {
        View view = (View) n2.q.f(1, (ArrayList) this.f494e);
        x1 x1Var = (x1) view.getLayoutParams();
        this.f491b = ((StaggeredGridLayoutManager) this.f495f).f1257r.d(view);
        x1Var.getClass();
    }

    public void b() {
        ((ArrayList) this.f494e).clear();
        this.f490a = IntCompanionObject.MIN_VALUE;
        this.f491b = IntCompanionObject.MIN_VALUE;
        this.f492c = 0;
    }

    public int c() {
        ArrayList arrayList = (ArrayList) this.f494e;
        return ((StaggeredGridLayoutManager) this.f495f).f1262w ? e(arrayList.size() - 1, -1) : e(0, arrayList.size());
    }

    public int d() {
        ArrayList arrayList = (ArrayList) this.f494e;
        return ((StaggeredGridLayoutManager) this.f495f).f1262w ? e(0, arrayList.size()) : e(arrayList.size() - 1, -1);
    }

    public int e(int i11, int i12) {
        StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) this.f495f;
        int iM = staggeredGridLayoutManager.f1257r.m();
        int i13 = staggeredGridLayoutManager.f1257r.i();
        int i14 = i12 > i11 ? 1 : -1;
        while (i11 != i12) {
            View view = (View) ((ArrayList) this.f494e).get(i11);
            int iG = staggeredGridLayoutManager.f1257r.g(view);
            int iD = staggeredGridLayoutManager.f1257r.d(view);
            boolean z5 = false;
            boolean z11 = iG <= i13;
            if (iD >= iM) {
                z5 = true;
            }
            if (!z11 || !z5 || (iG >= iM && iD <= i13)) {
                i11 += i14;
            }
            return androidx.recyclerview.widget.a.L(view);
        }
        return -1;
    }

    public int f(int i11) {
        int i12 = this.f491b;
        if (i12 != Integer.MIN_VALUE) {
            return i12;
        }
        if (((ArrayList) this.f494e).size() == 0) {
            return i11;
        }
        a();
        return this.f491b;
    }

    public View g(int i11, int i12) {
        StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) this.f495f;
        ArrayList arrayList = (ArrayList) this.f494e;
        View view = null;
        if (i12 != -1) {
            int size = arrayList.size() - 1;
            while (size >= 0) {
                View view2 = (View) arrayList.get(size);
                if (staggeredGridLayoutManager.f1262w && androidx.recyclerview.widget.a.L(view2) >= i11) {
                    break;
                }
                if (staggeredGridLayoutManager.f1262w || androidx.recyclerview.widget.a.L(view2) > i11) {
                    if (!view2.hasFocusable()) {
                        break;
                    }
                    size--;
                    view = view2;
                }
                return view;
            }
            return view;
        }
        int size2 = arrayList.size();
        int i13 = 0;
        while (i13 < size2) {
            View view3 = (View) arrayList.get(i13);
            if (staggeredGridLayoutManager.f1262w && androidx.recyclerview.widget.a.L(view3) <= i11) {
                break;
            }
            if (staggeredGridLayoutManager.f1262w || androidx.recyclerview.widget.a.L(view3) < i11) {
                if (!view3.hasFocusable()) {
                    break;
                }
                i13++;
                view = view3;
            }
            return view;
        }
        return view;
    }

    public int h(int i11) {
        ArrayList arrayList = (ArrayList) this.f494e;
        int i12 = this.f490a;
        if (i12 != Integer.MIN_VALUE) {
            return i12;
        }
        if (arrayList.size() == 0) {
            return i11;
        }
        View view = (View) arrayList.get(0);
        x1 x1Var = (x1) view.getLayoutParams();
        this.f490a = ((StaggeredGridLayoutManager) this.f495f).f1257r.g(view);
        x1Var.getClass();
        return this.f490a;
    }
}
