package s;

import android.os.Looper;
import androidx.lifecycle.g1;
import androidx.lifecycle.i0;
import lo.h0;
import na.vg;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public class v extends g1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public vg f38464b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public p00.e f38465c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public h0 f38466d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ko.t f38467e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public oc.d f38468f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public u f38469g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f38470h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f38472j;
    public boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f38473l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f38474m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f38475n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public i0 f38476o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public i0 f38477p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public i0 f38478q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public i0 f38479r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public i0 f38480s;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public i0 f38482u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public i0 f38484w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public i0 f38485x;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f38471i = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f38481t = true;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f38483v = 0;

    public static void M(i0 i0Var, Object obj) {
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            i0Var.l(obj);
        } else {
            i0Var.i(obj);
        }
    }

    public final int H() {
        return this.f38465c != null ? 32783 : 0;
    }

    public final void I(e eVar) {
        if (this.f38477p == null) {
            this.f38477p = new i0();
        }
        M(this.f38477p, eVar);
    }

    public final void J(CharSequence charSequence) {
        if (this.f38485x == null) {
            this.f38485x = new i0();
        }
        M(this.f38485x, charSequence);
    }

    public final void K(int i11) {
        if (this.f38484w == null) {
            this.f38484w = new i0();
        }
        M(this.f38484w, Integer.valueOf(i11));
    }

    public final void L(boolean z5) {
        if (this.f38480s == null) {
            this.f38480s = new i0();
        }
        M(this.f38480s, Boolean.valueOf(z5));
    }
}
