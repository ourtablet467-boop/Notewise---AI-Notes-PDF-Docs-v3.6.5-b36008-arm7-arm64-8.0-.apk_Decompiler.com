package h00;

import android.content.Context;
import android.view.View;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public abstract class h1 implements k2.o0, s7.s, va.o1, z6.e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f21089b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f21090c;

    public /* synthetic */ h1(Object obj, int i11) {
        this.f21089b = i11;
        this.f21090c = obj;
    }

    @Override // s7.s
    public s7.r A(s7.x xVar) {
        return new s7.c((s7.a0) this.f21090c, 2);
    }

    public void B() {
        int iE;
        int iE2;
        r2.y yVar = (r2.y) this;
        if (yVar.S().p() || yVar.b0()) {
            o();
            return;
        }
        k2.t0 t0VarS = yVar.S();
        if (t0VarS.p()) {
            iE = -1;
        } else {
            int iO = yVar.O();
            yVar.w0();
            int i11 = yVar.J;
            if (i11 == 1) {
                i11 = 0;
            }
            yVar.w0();
            iE = t0VarS.e(iO, i11, yVar.X);
        }
        if (!(iE != -1)) {
            if (r() && q()) {
                y(-9223372036854775807L, false, yVar.O());
                return;
            } else {
                o();
                return;
            }
        }
        k2.t0 t0VarS2 = yVar.S();
        if (t0VarS2.p()) {
            iE2 = -1;
        } else {
            int iO2 = yVar.O();
            yVar.w0();
            int i12 = yVar.J;
            if (i12 == 1) {
                i12 = 0;
            }
            yVar.w0();
            iE2 = t0VarS2.e(iO2, i12, yVar.X);
        }
        if (iE2 == -1) {
            o();
        } else if (iE2 == yVar.O()) {
            y(-9223372036854775807L, true, yVar.O());
        } else {
            y(-9223372036854775807L, false, iE2);
        }
    }

    public void C(int i11, long j11) {
        r2.y yVar = (r2.y) this;
        long jQ = yVar.Q() + j11;
        long jV = yVar.V();
        if (jV != -9223372036854775807L) {
            jQ = Math.min(jQ, jV);
        }
        z(i11, Math.max(jQ, 0L));
    }

    public void D() {
        int iK;
        int iK2;
        int iK3;
        r2.y yVar = (r2.y) this;
        if (yVar.S().p() || yVar.b0()) {
            o();
            return;
        }
        k2.t0 t0VarS = yVar.S();
        if (t0VarS.p()) {
            iK = -1;
        } else {
            int iO = yVar.O();
            yVar.w0();
            int i11 = yVar.J;
            if (i11 == 1) {
                i11 = 0;
            }
            yVar.w0();
            iK = t0VarS.k(iO, i11, yVar.X);
        }
        boolean z5 = iK != -1;
        if (r() && !s()) {
            if (!z5) {
                o();
                return;
            }
            k2.t0 t0VarS2 = yVar.S();
            if (t0VarS2.p()) {
                iK3 = -1;
            } else {
                int iO2 = yVar.O();
                yVar.w0();
                int i12 = yVar.J;
                if (i12 == 1) {
                    i12 = 0;
                }
                yVar.w0();
                iK3 = t0VarS2.k(iO2, i12, yVar.X);
            }
            if (iK3 == -1) {
                o();
                return;
            } else if (iK3 == yVar.O()) {
                y(-9223372036854775807L, true, yVar.O());
                return;
            } else {
                y(-9223372036854775807L, false, iK3);
                return;
            }
        }
        if (z5) {
            long jQ = yVar.Q();
            yVar.w0();
            if (jQ <= yVar.N0) {
                k2.t0 t0VarS3 = yVar.S();
                if (t0VarS3.p()) {
                    iK2 = -1;
                } else {
                    int iO3 = yVar.O();
                    yVar.w0();
                    int i13 = yVar.J;
                    if (i13 == 1) {
                        i13 = 0;
                    }
                    yVar.w0();
                    iK2 = t0VarS3.k(iO3, i13, yVar.X);
                }
                if (iK2 == -1) {
                    o();
                    return;
                } else if (iK2 == yVar.O()) {
                    y(-9223372036854775807L, true, yVar.O());
                    return;
                } else {
                    y(-9223372036854775807L, false, iK2);
                    return;
                }
            }
        }
        z(7, 0L);
    }

    public void E(Object obj, boolean z5) {
        Set set = (Set) this.f21090c;
        int size = set.size();
        if (z5) {
            set.add(obj);
            if (size == 0) {
                m();
                return;
            }
            return;
        }
        if (set.remove(obj) && size == 1) {
            n();
        }
    }

    public void F() {
        va.e1 e1Var = ((va.h1) this.f21090c).f42619h;
        va.h1.m(e1Var);
        e1Var.F();
    }

    @Override // va.o1
    public v1.b a() {
        throw null;
    }

    @Override // va.o1
    public va.o0 b() {
        throw null;
    }

    @Override // va.o1
    public w9.a c() {
        throw null;
    }

    @Override // va.o1
    public va.e1 e() {
        throw null;
    }

    @Override // va.o1
    public Context f() {
        throw null;
    }

    @Override // z6.e
    public List h() {
        return (List) this.f21090c;
    }

    @Override // z6.e
    public boolean i() {
        List list = (List) this.f21090c;
        return list.isEmpty() || (list.size() == 1 && ((g7.a) list.get(0)).c());
    }

    public abstract Object j(Object obj);

    public Object k(Object obj) {
        synchronized (((HashMap) this.f21090c)) {
            try {
                if (((HashMap) this.f21090c).containsKey(obj)) {
                    return ((HashMap) this.f21090c).get(obj);
                }
                Object objJ = j(obj);
                ((HashMap) this.f21090c).put(obj, objJ);
                return objJ;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public long l() {
        r2.y yVar = (r2.y) this;
        k2.t0 t0VarS = yVar.S();
        if (t0VarS.p()) {
            return -9223372036854775807L;
        }
        return n2.d0.W(t0VarS.m(yVar.O(), (k2.s0) this.f21090c, 0L).f25617m);
    }

    public abstract void m();

    public abstract void n();

    public void o() {
        ((r2.y) this).w0();
    }

    public boolean p(int i11) {
        r2.y yVar = (r2.y) this;
        yVar.w0();
        return yVar.f37567t0.f25543a.f25570a.get(i11);
    }

    public boolean q() {
        r2.y yVar = (r2.y) this;
        k2.t0 t0VarS = yVar.S();
        return !t0VarS.p() && t0VarS.m(yVar.O(), (k2.s0) this.f21090c, 0L).f25614i;
    }

    public boolean r() {
        r2.y yVar = (r2.y) this;
        k2.t0 t0VarS = yVar.S();
        return !t0VarS.p() && t0VarS.m(yVar.O(), (k2.s0) this.f21090c, 0L).a();
    }

    public boolean s() {
        r2.y yVar = (r2.y) this;
        k2.t0 t0VarS = yVar.S();
        return !t0VarS.p() && t0VarS.m(yVar.O(), (k2.s0) this.f21090c, 0L).f25613h;
    }

    public boolean t() {
        r2.y yVar = (r2.y) this;
        return yVar.X() == 3 && yVar.W() && yVar.Y() == 0;
    }

    public String toString() {
        switch (this.f21089b) {
            case 9:
                StringBuilder sb2 = new StringBuilder();
                List list = (List) this.f21090c;
                if (!list.isEmpty()) {
                    sb2.append("values=");
                    sb2.append(Arrays.toString(list.toArray()));
                }
                return sb2.toString();
            default:
                return super.toString();
        }
    }

    public boolean u() {
        s1.s1 s1Var;
        s1.q1 q1Var = (s1.q1) this.f21090c;
        View view = q1Var.f38743c.I;
        s1.s1 s1Var2 = s1.s1.f38763c;
        if (view != null) {
            Intrinsics.checkNotNullParameter(view, "<this>");
            float alpha = view.getAlpha();
            s1Var = s1.s1.f38765e;
            if (alpha != 0.0f || view.getVisibility() != 0) {
                int visibility = view.getVisibility();
                if (visibility == 0) {
                    s1Var = s1Var2;
                } else if (visibility != 4) {
                    if (visibility != 8) {
                        throw new IllegalArgumentException(n2.q.g(visibility, "Unknown visibility "));
                    }
                    s1Var = s1.s1.f38764d;
                }
            }
        } else {
            s1Var = null;
        }
        s1.s1 s1Var3 = q1Var.f38741a;
        if (s1Var != s1Var3) {
            return (s1Var == s1Var2 || s1Var3 == s1Var2) ? false : true;
        }
        return true;
    }

    public void v(p7.h hVar) {
        ArrayDeque arrayDeque = (ArrayDeque) this.f21090c;
        if (arrayDeque.size() < 20) {
            arrayDeque.offer(hVar);
        }
    }

    public void w() {
        r2.y yVar = (r2.y) this;
        yVar.w0();
        yVar.t0(1, false);
    }

    public void x() {
        r2.y yVar = (r2.y) this;
        yVar.w0();
        yVar.t0(1, true);
    }

    public abstract void y(long j11, boolean z5, int i11);

    public void z(int i11, long j11) {
        y(j11, false, ((r2.y) this).O());
    }

    public h1(va.h1 h1Var) {
        this.f21089b = 7;
        p9.e0.g(h1Var);
        this.f21090c = h1Var;
    }

    public h1(int i11) {
        this.f21089b = i11;
        switch (i11) {
            case 2:
                this.f21090c = new k2.s0();
                break;
            case 4:
                char[] cArr = i8.l.f23179a;
                this.f21090c = new ArrayDeque(20);
                break;
            case 8:
                this.f21090c = new HashMap();
                break;
            default:
                this.f21090c = Collections.newSetFromMap(new IdentityHashMap());
                break;
        }
    }

    public h1(com.google.android.gms.internal.p000firebaseauthapi.n nVar) {
        this.f21089b = 1;
        this.f21090c = (ArrayList) nVar.f5422b;
        Collections.unmodifiableMap((HashMap) nVar.f5423c);
    }

    public h1(s1.q1 operation) {
        this.f21089b = 5;
        Intrinsics.checkNotNullParameter(operation, "operation");
        this.f21090c = operation;
    }
}
