package p9;

import android.accounts.Account;
import android.content.AttributionSource;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.internal.measurement.j6;
import com.huawei.hms.api.HuaweiApiClientImpl;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import lr.JO.FNWFiOIt;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class f {
    public static final n9.d[] D = new n9.d[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f34457a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f34458b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f34459c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f34460d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f34461e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public g9.a f34463g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Context f34464h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final p0 f34465i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final n9.f f34466j;
    public final g0 k;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public a0 f34469n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public d f34470o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public IInterface f34471p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public i0 f34473r;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final b f34475t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final c f34476u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final int f34477v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final String f34478w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public volatile String f34479x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public volatile rt.a f34480y;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile String f34462f = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Object f34467l = new Object();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Object f34468m = new Object();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final ArrayList f34472q = new ArrayList();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f34474s = 1;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public n9.b f34481z = null;
    public boolean A = false;
    public volatile l0 B = null;
    public final AtomicInteger C = new AtomicInteger(0);

    public abstract int a();

    public boolean b() {
        return false;
    }

    public final void c() {
        int iD = this.f34466j.d(this.f34464h, a());
        if (iD == 0) {
            e(new e(this));
            return;
        }
        v(1, null);
        this.f34470o = new e(this);
        int i11 = this.C.get();
        g0 g0Var = this.k;
        g0Var.sendMessage(g0Var.obtainMessage(3, i11, iD, null));
    }

    public final void d() {
        if (!r()) {
            throw new IllegalStateException("Not connected. Call connect() and wait for onConnected() to be called.");
        }
    }

    public void disconnect() {
        this.C.incrementAndGet();
        ArrayList arrayList = this.f34472q;
        synchronized (arrayList) {
            try {
                int size = arrayList.size();
                for (int i11 = 0; i11 < size; i11++) {
                    z zVar = (z) arrayList.get(i11);
                    synchronized (zVar) {
                        zVar.f34600a = null;
                    }
                }
                arrayList.clear();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        synchronized (this.f34468m) {
            this.f34469n = null;
        }
        v(1, null);
    }

    public final void e(d dVar) {
        e0.h(dVar, "Connection progress callbacks cannot be null.");
        this.f34470o = dVar;
        v(2, null);
    }

    public abstract IInterface f(IBinder iBinder);

    public final void g(String str) {
        this.f34462f = str;
        disconnect();
    }

    public Intent getSignInIntent() {
        throw new UnsupportedOperationException("Not a sign in API");
    }

    public Account h() {
        return null;
    }

    public n9.d[] i() {
        return D;
    }

    public Executor j() {
        return null;
    }

    public Bundle k() {
        return new Bundle();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void l(l lVar, Set set) {
        AttributionSource attributionSource;
        Bundle bundleK = k();
        String attributionTag = (Build.VERSION.SDK_INT < 31 || this.f34480y == null || (attributionSource = (AttributionSource) this.f34480y.f38411c) == null || attributionSource.getAttributionTag() == null) ? this.f34479x : attributionSource.getAttributionTag();
        String str = attributionTag;
        int i11 = this.f34477v;
        int i12 = n9.f.f29949a;
        Scope[] scopeArr = j.f34503p;
        Bundle bundle = new Bundle();
        n9.d[] dVarArr = j.f34504q;
        j jVar = new j(6, i11, i12, null, null, scopeArr, bundle, null, dVarArr, dVarArr, true, 0, false, str);
        jVar.f34508e = this.f34464h.getPackageName();
        jVar.f34511h = bundleK;
        if (set != null) {
            jVar.f34510g = (Scope[]) set.toArray(new Scope[0]);
        }
        if (b()) {
            Account accountH = h();
            if (accountH == null) {
                accountH = new Account(HuaweiApiClientImpl.DEFAULT_ACCOUNT, "com.google");
            }
            jVar.f34512i = accountH;
            if (lVar != 0) {
                jVar.f34509f = ((j6) lVar).f6267b;
            }
        }
        jVar.f34513j = D;
        jVar.k = i();
        if (t()) {
            jVar.f34516n = true;
        }
        try {
            try {
                synchronized (this.f34468m) {
                    try {
                        a0 a0Var = this.f34469n;
                        if (a0Var != null) {
                            a0Var.G(new h0(this, this.C.get()), jVar);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            } catch (RemoteException | RuntimeException unused) {
                int i13 = this.C.get();
                j0 j0Var = new j0(this, 8, null, null);
                g0 g0Var = this.k;
                g0Var.sendMessage(g0Var.obtainMessage(1, i13, -1, j0Var));
            }
        } catch (DeadObjectException unused2) {
            int i14 = this.C.get();
            g0 g0Var2 = this.k;
            g0Var2.sendMessage(g0Var2.obtainMessage(6, i14, 3));
        } catch (SecurityException e10) {
            throw e10;
        }
    }

    public Set m() {
        return Collections.EMPTY_SET;
    }

    public final IInterface n() {
        IInterface iInterface;
        synchronized (this.f34467l) {
            try {
                if (this.f34474s == 5) {
                    throw new DeadObjectException();
                }
                d();
                iInterface = this.f34471p;
                e0.h(iInterface, "Client is connected but service is null");
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return iInterface;
    }

    public abstract String o();

    public abstract String p();

    public boolean q() {
        return a() >= 211700000;
    }

    public final boolean r() {
        boolean z5;
        synchronized (this.f34467l) {
            z5 = this.f34474s == 4;
        }
        return z5;
    }

    public final boolean s() {
        boolean z5;
        synchronized (this.f34467l) {
            int i11 = this.f34474s;
            z5 = true;
            if (i11 != 2 && i11 != 3) {
                z5 = false;
            }
        }
        return z5;
    }

    public boolean t() {
        return this instanceof u9.f;
    }

    public final /* synthetic */ boolean u(int i11, int i12, IInterface iInterface) {
        synchronized (this.f34467l) {
            try {
                if (this.f34474s != i11) {
                    return false;
                }
                v(i12, iInterface);
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void v(int i11, IInterface iInterface) {
        g9.a aVar;
        e0.b((i11 == 4) == (iInterface != null));
        synchronized (this.f34467l) {
            try {
                this.f34474s = i11;
                this.f34471p = iInterface;
                Bundle bundle = null;
                if (i11 == 1) {
                    i0 i0Var = this.f34473r;
                    if (i0Var != null) {
                        p0 p0Var = this.f34465i;
                        String str = this.f34463g.f20402c;
                        e0.g(str);
                        this.f34463g.getClass();
                        if (this.f34478w == null) {
                            this.f34464h.getClass();
                        }
                        p0Var.d(new m0(str, this.f34463g.f20401b), i0Var);
                        this.f34473r = null;
                    }
                } else if (i11 == 2 || i11 == 3) {
                    i0 i0Var2 = this.f34473r;
                    if (i0Var2 != null && (aVar = this.f34463g) != null) {
                        new StringBuilder(String.valueOf(aVar.f20402c).length() + 70 + "com.google.android.gms".length());
                        p0 p0Var2 = this.f34465i;
                        String str2 = this.f34463g.f20402c;
                        e0.g(str2);
                        this.f34463g.getClass();
                        if (this.f34478w == null) {
                            this.f34464h.getClass();
                        }
                        boolean z5 = this.f34463g.f20401b;
                        p0Var2.getClass();
                        p0Var2.d(new m0(str2, z5), i0Var2);
                        this.C.incrementAndGet();
                    }
                    i0 i0Var3 = new i0(this, this.C.get());
                    this.f34473r = i0Var3;
                    String strP = p();
                    boolean zQ = q();
                    this.f34463g = new g9.a(strP, zQ, 3);
                    if (zQ && a() < 17895000) {
                        throw new IllegalStateException("Internal Error, the minimum apk version of this BaseGmsClient is too low to support dynamic lookup. Start service action: ".concat(String.valueOf(this.f34463g.f20402c)));
                    }
                    p0 p0Var3 = this.f34465i;
                    String str3 = this.f34463g.f20402c;
                    e0.g(str3);
                    this.f34463g.getClass();
                    String name = this.f34478w;
                    if (name == null) {
                        name = this.f34464h.getClass().getName();
                    }
                    n9.b bVarC = p0Var3.c(new m0(str3, this.f34463g.f20401b), i0Var3, name, j());
                    if (!bVarC.h()) {
                        new StringBuilder(String.valueOf(this.f34463g.f20402c).length() + 34 + "com.google.android.gms".length());
                        int i12 = bVarC.f29935c;
                        if (i12 == -1) {
                            i12 = 16;
                        }
                        if (bVarC.f29936d != null) {
                            bundle = new Bundle();
                            bundle.putParcelable("pendingIntent", bVarC.f29936d);
                        }
                        int i13 = this.C.get();
                        k0 k0Var = new k0(this, i12, bundle);
                        g0 g0Var = this.k;
                        g0Var.sendMessage(g0Var.obtainMessage(7, i13, -1, k0Var));
                    }
                } else if (i11 == 4) {
                    e0.g(iInterface);
                    this.f34459c = System.currentTimeMillis();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public f(Context context, Looper looper, p0 p0Var, n9.f fVar, int i11, b bVar, c cVar, String str) {
        e0.h(context, "Context must not be null");
        this.f34464h = context;
        e0.h(looper, FNWFiOIt.FAcnBIqBZZS);
        e0.h(p0Var, "Supervisor must not be null");
        this.f34465i = p0Var;
        e0.h(fVar, "API availability must not be null");
        this.f34466j = fVar;
        this.k = new g0(this, looper);
        this.f34477v = i11;
        this.f34475t = bVar;
        this.f34476u = cVar;
        this.f34478w = str;
    }
}
