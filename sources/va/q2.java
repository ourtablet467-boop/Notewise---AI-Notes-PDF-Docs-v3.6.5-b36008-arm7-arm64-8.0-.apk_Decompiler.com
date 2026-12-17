package va;

import android.os.Bundle;
import android.os.SystemClock;
import com.google.android.gms.internal.measurement.h7;
import com.revenuecat.purchases.common.diagnostics.DiagnosticsEntry;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class q2 extends a0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile n2 f42799e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile n2 f42800f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public n2 f42801g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ConcurrentHashMap f42802h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public h7 f42803i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public volatile boolean f42804j;
    public volatile n2 k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public n2 f42805l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f42806m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Object f42807n;

    public q2(h1 h1Var) {
        super(h1Var);
        this.f42807n = new Object();
        this.f42802h = new ConcurrentHashMap();
    }

    @Override // va.a0
    public final boolean I() {
        return false;
    }

    public final n2 J(boolean z5) {
        G();
        F();
        if (!z5) {
            return this.f42801g;
        }
        n2 n2Var = this.f42801g;
        return n2Var != null ? n2Var : this.f42805l;
    }

    public final String K(String str) {
        if (str == null) {
            return "Activity";
        }
        String[] strArrSplit = str.split("\\.");
        int length = strArrSplit.length;
        String strSubstring = length > 0 ? strArrSplit[length - 1] : "";
        h1 h1Var = (h1) this.f21090c;
        int length2 = strSubstring.length();
        h1Var.f42616e.getClass();
        if (length2 > 500) {
            h1Var.f42616e.getClass();
            strSubstring = strSubstring.substring(0, 500);
        }
        return strSubstring;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0035  */
    /* JADX WARN: Code duplicated, block: B:46:0x00b7  */
    public final void L(n2 n2Var, n2 n2Var2, long j11, boolean z5, Bundle bundle) {
        boolean z11;
        long j12;
        long jElapsedRealtime;
        Bundle bundle2;
        boolean z12 = n2Var.f42739e;
        h1 h1Var = (h1) this.f21090c;
        F();
        boolean z13 = false;
        if (n2Var2 != null) {
            if (n2Var2.f42737c == n2Var.f42737c && Objects.equals(n2Var2.f42736b, n2Var.f42736b) && Objects.equals(n2Var2.f42735a, n2Var.f42735a)) {
                z11 = false;
            } else {
                z11 = true;
            }
        } else {
            z11 = true;
        }
        if (z5 && this.f42801g != null) {
            z13 = true;
        }
        if (z11) {
            Bundle bundle3 = bundle != null ? new Bundle(bundle) : new Bundle();
            b4.C0(n2Var, bundle3, true);
            if (n2Var2 != null) {
                String str = n2Var2.f42735a;
                if (str != null) {
                    bundle3.putString("_pn", str);
                }
                String str2 = n2Var2.f42736b;
                if (str2 != null) {
                    bundle3.putString("_pc", str2);
                }
                bundle3.putLong("_pi", n2Var2.f42737c);
            }
            if (z13) {
                g3 g3Var = h1Var.f42620i;
                h1.l(g3Var);
                b3.y0 y0Var = g3Var.f42598h;
                long j13 = j11 - y0Var.f2364c;
                y0Var.f2364c = j11;
                if (j13 > 0) {
                    b4 b4Var = h1Var.f42621j;
                    h1.k(b4Var);
                    b4Var.s0(bundle3, j13);
                }
            }
            g gVar = h1Var.f42616e;
            w9.a aVar = h1Var.f42622l;
            if (!gVar.U()) {
                bundle3.putLong("_mst", 1L);
            }
            String str3 = true != z12 ? "auto" : "app";
            aVar.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (z12) {
                long j14 = n2Var.f42740f;
                if (j14 != 0) {
                    j12 = j14;
                } else {
                    j12 = jCurrentTimeMillis;
                }
            } else {
                j12 = jCurrentTimeMillis;
            }
            if (h1Var.f42616e.Q(null, y.f43010e1)) {
                aVar.getClass();
                jElapsedRealtime = SystemClock.elapsedRealtime();
            } else {
                jElapsedRealtime = 0;
            }
            if (z12) {
                bundle2 = bundle3;
                long j15 = n2Var.f42741g;
                if (j15 != 0) {
                    jElapsedRealtime = j15;
                }
            } else {
                bundle2 = bundle3;
            }
            g2 g2Var = h1Var.f42624n;
            h1.l(g2Var);
            g2Var.N(j12, jElapsedRealtime, bundle2, str3, "_vs");
        }
        if (z13) {
            O(this.f42801g, true, j11);
        }
        this.f42801g = n2Var;
        if (z12) {
            this.f42805l = n2Var;
        }
        z2 z2VarP = h1Var.p();
        z2VarP.F();
        z2VarP.G();
        z2VarP.T(new r70.x(z2VarP, n2Var));
    }

    public final void M(h7 h7Var, Bundle bundle) {
        Bundle bundle2;
        if (((h1) this.f21090c).f42616e.U()) {
            if (bundle != null && (bundle2 = bundle.getBundle("com.google.app_measurement.screen_service")) != null) {
                this.f42802h.put(Integer.valueOf(h7Var.f6143b), new n2(bundle2.getString(DiagnosticsEntry.NAME_KEY), bundle2.getString("referrer_name"), bundle2.getLong(DiagnosticsEntry.ID_KEY)));
            }
        }
    }

    public final void N(String str, n2 n2Var, boolean z5) {
        n2 n2Var2;
        n2 n2Var3 = this.f42799e == null ? this.f42800f : this.f42799e;
        if (n2Var.f42736b == null) {
            n2Var2 = new n2(n2Var.f42735a, str != null ? K(str) : null, n2Var.f42737c, n2Var.f42739e, n2Var.f42740f, n2Var.f42741g);
        } else {
            n2Var2 = n2Var;
        }
        this.f42800f = this.f42799e;
        this.f42799e = n2Var2;
        h1 h1Var = (h1) this.f21090c;
        h1Var.f42622l.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        e1 e1Var = h1Var.f42619h;
        h1.m(e1Var);
        e1Var.O(new o2(this, n2Var2, n2Var3, jElapsedRealtime, z5));
    }

    public final void O(n2 n2Var, boolean z5, long j11) {
        h1 h1Var = (h1) this.f21090c;
        v vVar = h1Var.f42625o;
        h1.j(vVar);
        h1Var.f42622l.getClass();
        vVar.I(SystemClock.elapsedRealtime());
        boolean z11 = n2Var != null && n2Var.f42738d;
        g3 g3Var = h1Var.f42620i;
        h1.l(g3Var);
        if (g3Var.f42598h.a(j11, z11, z5) && n2Var != null) {
            n2Var.f42738d = false;
        }
    }

    public final n2 P(h7 h7Var) {
        p9.e0.g(h7Var);
        Integer numValueOf = Integer.valueOf(h7Var.f6143b);
        ConcurrentHashMap concurrentHashMap = this.f42802h;
        n2 n2Var = (n2) concurrentHashMap.get(numValueOf);
        if (n2Var == null) {
            String strK = K(h7Var.f6144c);
            b4 b4Var = ((h1) this.f21090c).f42621j;
            h1.k(b4Var);
            n2 n2Var2 = new n2(null, strK, b4Var.E0());
            concurrentHashMap.put(numValueOf, n2Var2);
            n2Var = n2Var2;
        }
        return this.k != null ? this.k : n2Var;
    }
}
