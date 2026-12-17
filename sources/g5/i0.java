package g5;

import android.view.View;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f20046a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f20047b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f20048c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f20049d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f20050e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f20051f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f20052g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f20053h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f20054i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f20055j;
    public List k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f20056l;

    public final void a(View view) {
        int iD;
        int size = this.k.size();
        View view2 = null;
        int i11 = Integer.MAX_VALUE;
        for (int i12 = 0; i12 < size; i12++) {
            View view3 = ((s1) this.k.get(i12)).f20180a;
            d1 d1Var = (d1) view3.getLayoutParams();
            if (view3 != view) {
                if (!d1Var.f19971b.j() && (iD = (d1Var.f19971b.d() - this.f20049d) * this.f20050e) >= 0) {
                    if (iD < i11) {
                        view2 = view3;
                        if (iD == 0) {
                            break;
                        } else {
                            i11 = iD;
                        }
                    }
                }
            }
        }
        if (view2 == null) {
            this.f20049d = -1;
        } else {
            this.f20049d = ((d1) view2.getLayoutParams()).f19971b.d();
        }
    }

    public final View b(k1 k1Var) {
        List list = this.k;
        if (list == null) {
            View viewD = k1Var.d(this.f20049d);
            this.f20049d += this.f20050e;
            return viewD;
        }
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            View view = ((s1) this.k.get(i11)).f20180a;
            d1 d1Var = (d1) view.getLayoutParams();
            if (!d1Var.f19971b.j() && this.f20049d == d1Var.f19971b.d()) {
                a(view);
                return view;
            }
        }
        return null;
    }
}
