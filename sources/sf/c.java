package sf;

import android.app.Activity;
import android.app.Application;
import android.os.Build;
import android.os.Bundle;
import android.util.SparseIntArray;
import cg.h;
import cg.j;
import com.google.firebase.perf.metrics.Trace;
import com.google.firebase.perf.session.SessionManager;
import dg.b0;
import dg.e0;
import dg.i;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import ka.u;
import m9.m;
import s1.f0;
import s1.p0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class c implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final vf.a f39299s = vf.a.d();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static volatile c f39300t;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final WeakHashMap f39301b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final WeakHashMap f39302c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final WeakHashMap f39303d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final WeakHashMap f39304e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HashMap f39305f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final HashSet f39306g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final HashSet f39307h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final AtomicInteger f39308i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final bg.f f39309j;
    public final tf.a k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final u f39310l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f39311m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public j f39312n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public j f39313o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public i f39314p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f39315q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f39316r;

    public c(bg.f fVar, u uVar) {
        tf.a aVarE = tf.a.e();
        vf.a aVar = f.f39323e;
        this.f39301b = new WeakHashMap();
        this.f39302c = new WeakHashMap();
        this.f39303d = new WeakHashMap();
        this.f39304e = new WeakHashMap();
        this.f39305f = new HashMap();
        this.f39306g = new HashSet();
        this.f39307h = new HashSet();
        this.f39308i = new AtomicInteger(0);
        this.f39314p = i.BACKGROUND;
        this.f39315q = false;
        this.f39316r = true;
        this.f39309j = fVar;
        this.f39310l = uVar;
        this.k = aVarE;
        this.f39311m = true;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static c a() {
        if (f39300t == null) {
            synchronized (c.class) {
                try {
                    if (f39300t == null) {
                        f39300t = new c(bg.f.f3200t, new u(6, false));
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f39300t;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void b(String str) {
        synchronized (this.f39305f) {
            try {
                Long l11 = (Long) this.f39305f.get(str);
                if (l11 == null) {
                    this.f39305f.put(str, 1L);
                } else {
                    this.f39305f.put(str, Long.valueOf(l11.longValue() + 1));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void c() {
        synchronized (this.f39307h) {
            try {
                Iterator it = this.f39307h.iterator();
                while (true) {
                    while (true) {
                        if (it.hasNext()) {
                            if (((a) it.next()) != null) {
                                try {
                                    rf.b.a();
                                } catch (IllegalStateException e10) {
                                    rf.c.f38166a.g("FirebaseApp is not initialized. Firebase Performance will not be collecting any performance metrics until initialized. %s", e10);
                                }
                            }
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void d(Activity activity) {
        cg.d dVar;
        WeakHashMap weakHashMap = this.f39304e;
        Trace trace = (Trace) weakHashMap.get(activity);
        if (trace == null) {
            return;
        }
        weakHashMap.remove(activity);
        f fVar = (f) this.f39302c.get(activity);
        i0.j jVar = fVar.f39325b;
        HashMap map = fVar.f39326c;
        vf.a aVar = f.f39323e;
        if (fVar.f39327d) {
            if (!map.isEmpty()) {
                aVar.a();
                map.clear();
            }
            cg.d dVarA = fVar.a();
            try {
                jVar.i(fVar.f39324a);
            } catch (IllegalArgumentException | NullPointerException e10) {
                if ((e10 instanceof NullPointerException) && Build.VERSION.SDK_INT > 28) {
                    throw e10;
                }
                aVar.g("View not hardware accelerated. Unable to collect FrameMetrics. %s", e10.toString());
                dVarA = new cg.d();
            }
            m mVar = (m) jVar.f22690c;
            Object obj = mVar.f28670d;
            mVar.f28670d = new SparseIntArray[9];
            fVar.f39327d = false;
            dVar = dVarA;
        } else {
            aVar.a();
            dVar = new cg.d();
        }
        if (dVar.b()) {
            h.a(trace, (wf.d) dVar.a());
            trace.stop();
        } else {
            f39299s.g("Failed to record frame data for %s.", activity.getClass().getSimpleName());
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void e(String str, j jVar, j jVar2) {
        if (this.k.n()) {
            b0 b0VarD = e0.D();
            b0VarD.u(str);
            b0VarD.s(jVar.f4276b);
            b0VarD.t(jVar.c(jVar2));
            b0VarD.m(SessionManager.getInstance().perfSession().a());
            int andSet = this.f39308i.getAndSet(0);
            synchronized (this.f39305f) {
                try {
                    b0VarD.o(this.f39305f);
                    if (andSet != 0) {
                        b0VarD.q(andSet, "_tsns");
                    }
                    this.f39305f.clear();
                } finally {
                }
            }
            this.f39309j.c((e0) b0VarD.m19build(), i.FOREGROUND_BACKGROUND);
        }
    }

    public final void f(Activity activity) {
        if (this.f39311m && this.k.n()) {
            f fVar = new f(activity);
            this.f39302c.put(activity, fVar);
            if (activity instanceof f0) {
                e eVar = new e(this.f39310l, this.f39309j, this, fVar);
                this.f39303d.put(activity, eVar);
                ((f0) activity).k().V(eVar, true);
            }
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void g(i iVar) {
        this.f39314p = iVar;
        synchronized (this.f39306g) {
            try {
                Iterator it = this.f39306g.iterator();
                while (it.hasNext()) {
                    b bVar = (b) ((WeakReference) it.next()).get();
                    if (bVar != null) {
                        bVar.onUpdateAppState(this.f39314p);
                    } else {
                        it.remove();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        f(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        this.f39302c.remove(activity);
        WeakHashMap weakHashMap = this.f39303d;
        if (weakHashMap.containsKey(activity)) {
            ((f0) activity).k().j0((p0) weakHashMap.remove(activity));
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final synchronized void onActivityResumed(Activity activity) {
        try {
            if (this.f39301b.isEmpty()) {
                this.f39310l.getClass();
                this.f39312n = new j();
                this.f39301b.put(activity, Boolean.TRUE);
                if (this.f39316r) {
                    g(i.FOREGROUND);
                    c();
                    this.f39316r = false;
                } else {
                    e("_bs", this.f39313o, this.f39312n);
                    g(i.FOREGROUND);
                }
            } else {
                this.f39301b.put(activity, Boolean.TRUE);
            }
        } finally {
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final synchronized void onActivityStarted(Activity activity) {
        try {
            if (this.f39311m && this.k.n()) {
                if (!this.f39302c.containsKey(activity)) {
                    f(activity);
                }
                ((f) this.f39302c.get(activity)).b();
                Trace trace = new Trace("_st_".concat(activity.getClass().getSimpleName()), this.f39309j, this.f39310l, this);
                trace.start();
                this.f39304e.put(activity, trace);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final synchronized void onActivityStopped(Activity activity) {
        try {
            if (this.f39311m) {
                d(activity);
            }
            if (this.f39301b.containsKey(activity)) {
                this.f39301b.remove(activity);
                if (this.f39301b.isEmpty()) {
                    this.f39310l.getClass();
                    j jVar = new j();
                    this.f39313o = jVar;
                    e("_fs", this.f39312n, jVar);
                    g(i.BACKGROUND);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
