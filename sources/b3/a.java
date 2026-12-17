package b3;

import android.os.Looper;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f2090a = new ArrayList(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashSet f2091b = new HashSet(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final h0 f2092c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final h0 f2093d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Looper f2094e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public k2.t0 f2095f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public s2.j f2096g;

    public a() {
        int i11 = 0;
        b0 b0Var = null;
        this.f2092c = new h0(new CopyOnWriteArrayList(), i11, b0Var);
        this.f2093d = new h0(new CopyOnWriteArrayList(), i11, b0Var);
    }

    public abstract z a(b0 b0Var, ko.k0 k0Var, long j11);

    public final void b(c0 c0Var) {
        HashSet hashSet = this.f2091b;
        boolean zIsEmpty = hashSet.isEmpty();
        hashSet.remove(c0Var);
        if (!zIsEmpty && hashSet.isEmpty()) {
            c();
        }
    }

    public void c() {
    }

    public final void d(c0 c0Var) {
        this.f2094e.getClass();
        HashSet hashSet = this.f2091b;
        boolean zIsEmpty = hashSet.isEmpty();
        hashSet.add(c0Var);
        if (zIsEmpty) {
            e();
        }
    }

    public void e() {
    }

    public k2.t0 f() {
        return null;
    }

    public abstract k2.c0 g();

    public boolean h() {
        return true;
    }

    public abstract void i();

    public final void j(c0 c0Var, p2.p pVar, s2.j jVar) {
        Looper looperMyLooper = Looper.myLooper();
        Looper looper = this.f2094e;
        tc.b.e(looper == null || looper == looperMyLooper);
        this.f2096g = jVar;
        k2.t0 t0Var = this.f2095f;
        this.f2090a.add(c0Var);
        if (this.f2094e == null) {
            this.f2094e = looperMyLooper;
            this.f2091b.add(c0Var);
            k(pVar);
        } else {
            if (t0Var != null) {
                d(c0Var);
                c0Var.a(this, t0Var);
            }
        }
    }

    public abstract void k(p2.p pVar);

    public final void l(k2.t0 t0Var) {
        this.f2095f = t0Var;
        ArrayList arrayList = this.f2090a;
        int size = arrayList.size();
        int i11 = 0;
        while (i11 < size) {
            Object obj = arrayList.get(i11);
            i11++;
            ((c0) obj).a(this, t0Var);
        }
    }

    public abstract void m(z zVar);

    public final void n(c0 c0Var) {
        ArrayList arrayList = this.f2090a;
        arrayList.remove(c0Var);
        if (!arrayList.isEmpty()) {
            b(c0Var);
            return;
        }
        this.f2094e = null;
        this.f2095f = null;
        this.f2096g = null;
        this.f2091b.clear();
        o();
    }

    public abstract void o();

    public final void p(w2.c cVar) {
        CopyOnWriteArrayList<w2.b> copyOnWriteArrayList = this.f2093d.f2185c;
        while (true) {
            for (w2.b bVar : copyOnWriteArrayList) {
                if (bVar.f43775a == cVar) {
                    copyOnWriteArrayList.remove(bVar);
                }
            }
            return;
        }
    }

    public final void q(i0 i0Var) {
        CopyOnWriteArrayList<g0> copyOnWriteArrayList = this.f2092c.f2185c;
        while (true) {
            for (g0 g0Var : copyOnWriteArrayList) {
                if (g0Var.f2175b == i0Var) {
                    copyOnWriteArrayList.remove(g0Var);
                }
            }
            return;
        }
    }

    public abstract void r(k2.c0 c0Var);
}
