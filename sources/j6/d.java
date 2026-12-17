package j6;

import ae.s;
import android.content.SharedPreferences;
import android.os.Handler;
import android.util.Log;
import com.google.android.gms.internal.measurement.p9;
import com.google.android.gms.internal.measurement.x9;
import i0.j;
import i6.h;
import j.p;
import j3.q;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import kv.zBv.URuwyANFoMYWXf;
import la.y;
import m7.e;
import m7.i;
import oa.aa;
import oa.ce;
import va.h1;
import va.v3;
import va.w0;
import ve.e0;
import ve.n0;
import ve.v;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes2.dex */
public final class d implements q7.a, v {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f24880b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f24881c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f24882d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f24883e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f24884f;

    public /* synthetic */ d(v3 v3Var) {
        this.f24884f = v3Var;
    }

    public void a(h token) {
        Runnable runnable;
        Intrinsics.checkNotNullParameter(token, "token");
        synchronized (this.f24883e) {
            runnable = (Runnable) ((LinkedHashMap) this.f24884f).remove(token);
        }
        if (runnable != null) {
            ((Handler) ((j) this.f24881c).f22690c).removeCallbacks(runnable);
        }
    }

    @Override // ve.v
    public void b(we.h hVar) {
        m(hVar);
    }

    @Override // ve.v
    public void c() {
        y.b(this.f24880b == -1, "Starting a transaction without committing the previous one", new Object[0]);
        q qVar = (q) this.f24882d;
        long j11 = qVar.f24637a + 1;
        qVar.f24637a = j11;
        this.f24880b = j11;
    }

    @Override // q7.a
    public File d(e eVar) {
        String strD = ((p00.e) this.f24881c).d(eVar);
        if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
            Objects.toString(eVar);
        }
        try {
            p pVarT = e().t(strD);
            if (pVarT != null) {
                return ((File[]) pVarT.f24323c)[0];
            }
            return null;
        } catch (IOException unused) {
            Log.isLoggable("DiskLruCacheWrapper", 5);
            return null;
        }
    }

    public synchronized j7.c e() {
        try {
            if (((j7.c) this.f24884f) == null) {
                this.f24884f = j7.c.w((File) this.f24882d, this.f24880b);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return (j7.c) this.f24884f;
    }

    @Override // ve.v
    public void f(we.h hVar) {
        m(hVar);
    }

    @Override // ve.v
    public long g() {
        y.b(this.f24880b != -1, "Attempting to get a sequence number outside of a transaction", new Object[0]);
        return this.f24880b;
    }

    @Override // ve.v
    public void h(we.h hVar) {
        m(hVar);
    }

    @Override // ve.v
    public void i(n0 n0Var) {
        ((e0) this.f24881c).f43140d.i(n0Var.b(g()));
    }

    @Override // q7.a
    public void j(e eVar, ko.h hVar) {
        q7.b bVar;
        String strD = ((p00.e) this.f24881c).d(eVar);
        ce ceVar = (ce) this.f24883e;
        synchronized (ceVar) {
            bVar = (q7.b) ((HashMap) ceVar.f31846c).get(strD);
            if (bVar == null) {
                q7.c cVar = (q7.c) ceVar.f31847d;
                synchronized (cVar.f36663a) {
                    bVar = (q7.b) cVar.f36663a.poll();
                }
                if (bVar == null) {
                    bVar = new q7.b();
                }
                ((HashMap) ceVar.f31846c).put(strD, bVar);
            }
            bVar.f36662b++;
        }
        bVar.f36661a.lock();
        try {
            if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
                Objects.toString(eVar);
            }
            try {
                j7.c cVarE = e();
                if (cVarE.t(strD) == null) {
                    s sVarK = cVarE.k(strD);
                    if (sVarK == null) {
                        throw new IllegalStateException("Had two simultaneous puts for: ".concat(strD));
                    }
                    try {
                        if (((m7.b) hVar.f26573c).b(hVar.f26574d, sVarK.j(), (i) hVar.f26575e)) {
                            j7.c.b((j7.c) sVarK.f356f, sVarK, true);
                            sVarK.f353c = true;
                        }
                        if (!sVarK.f353c) {
                            try {
                                sVarK.a();
                            } catch (IOException unused) {
                            }
                        }
                    } catch (Throwable th2) {
                        if (!sVarK.f353c) {
                            try {
                                sVarK.a();
                            } catch (IOException unused2) {
                            }
                        }
                        throw th2;
                    }
                }
            } catch (IOException unused3) {
                Log.isLoggable("DiskLruCacheWrapper", 5);
            }
            ((ce) this.f24883e).z(strD);
        } catch (Throwable th3) {
            ((ce) this.f24883e).z(strD);
            throw th3;
        }
    }

    public void k(h token) {
        Intrinsics.checkNotNullParameter(token, "token");
        ey.h hVar = new ey.h(17, this, token);
        synchronized (this.f24883e) {
        }
        j jVar = (j) this.f24881c;
        ((Handler) jVar.f22690c).postDelayed(hVar, this.f24880b);
    }

    @Override // ve.v
    public void l(oc.d dVar) {
        this.f24884f = dVar;
    }

    @Override // ve.v
    public void n(we.h hVar) {
        m(hVar);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x009c  */
    /* JADX WARN: Code duplicated, block: B:26:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:30:0x00d5 A[RETURN] */
    public boolean o(long j11, p9 p9Var) {
        x9 x9Var;
        if (((ArrayList) this.f24883e) == null) {
            this.f24883e = new ArrayList();
        }
        if (((ArrayList) this.f24882d) == null) {
            this.f24882d = new ArrayList();
        }
        if (((ArrayList) this.f24883e).isEmpty() || ((((p9) ((ArrayList) this.f24883e).get(0)).B() / 1000) / 60) / 60 == ((p9Var.B() / 1000) / 60) / 60) {
            long jN = this.f24880b + ((long) p9Var.n());
            v3 v3Var = (v3) this.f24884f;
            if (!v3Var.f0().Q(null, va.y.Y0)) {
                v3Var.f0();
                if (jN < Math.max(0, ((Integer) va.y.f43021j.a(null)).intValue())) {
                    this.f24880b = jN;
                    ((ArrayList) this.f24883e).add(p9Var);
                    ((ArrayList) this.f24882d).add(Long.valueOf(j11));
                    x9Var = (x9) this.f24881c;
                    if (((ArrayList) this.f24883e).size() < Math.max(1, v3Var.f0().O(x9Var != null ? x9Var.u() : null, va.y.k))) {
                        return true;
                    }
                }
            } else if (((ArrayList) this.f24883e).isEmpty()) {
                this.f24880b = jN;
                ((ArrayList) this.f24883e).add(p9Var);
                ((ArrayList) this.f24882d).add(Long.valueOf(j11));
                x9Var = (x9) this.f24881c;
                if (((ArrayList) this.f24883e).size() < Math.max(1, v3Var.f0().O(x9Var != null ? x9Var.u() : null, va.y.k))) {
                    return true;
                }
            } else {
                v3Var.f0();
                if (jN < Math.max(0, ((Integer) va.y.f43021j.a(null)).intValue())) {
                    this.f24880b = jN;
                    ((ArrayList) this.f24883e).add(p9Var);
                    ((ArrayList) this.f24882d).add(Long.valueOf(j11));
                    x9Var = (x9) this.f24881c;
                    if (((ArrayList) this.f24883e).size() < Math.max(1, v3Var.f0().O(x9Var != null ? x9Var.u() : null, va.y.k))) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // ve.v
    public void onTransactionCommitted() {
        y.b(this.f24880b != -1, "Committing a transaction without having started one", new Object[0]);
        this.f24880b = -1L;
    }

    public void p() {
        w0 w0Var = (w0) this.f24884f;
        w0Var.F();
        ((h1) w0Var.f21090c).f42622l.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        SharedPreferences.Editor editorEdit = w0Var.J().edit();
        editorEdit.remove((String) this.f24882d);
        editorEdit.remove((String) this.f24883e);
        editorEdit.putLong((String) this.f24881c, jCurrentTimeMillis);
        editorEdit.apply();
    }

    public void m(we.h hVar) {
        String strB = aa.b(hVar.f44207b);
        ((e0) this.f24881c).m(URuwyANFoMYWXf.sgaatYEVxuRA, strB, Long.valueOf(g()));
    }
}
