package b3;

import java.io.IOException;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class h implements i0, w2.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f2179b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public h0 f2180c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public h0 f2181d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j f2182e;

    public h(j jVar, Object obj) {
        this.f2182e = jVar;
        int i11 = 0;
        b0 b0Var = null;
        this.f2180c = new h0(jVar.f2092c.f2185c, i11, b0Var);
        this.f2181d = new h0(jVar.f2093d.f2185c, i11, b0Var);
        this.f2179b = obj;
    }

    public final boolean a(int i11, b0 b0Var) {
        b0 b0VarS;
        Object obj = this.f2179b;
        j jVar = this.f2182e;
        if (b0Var != null) {
            b0VarS = jVar.s(obj, b0Var);
            if (b0VarS == null) {
                return false;
            }
        } else {
            b0VarS = null;
        }
        int iU = jVar.u(i11, obj);
        h0 h0Var = this.f2180c;
        if (h0Var.f2183a != iU || !Objects.equals(h0Var.f2184b, b0VarS)) {
            this.f2180c = new h0(jVar.f2092c.f2185c, iU, b0VarS);
        }
        h0 h0Var2 = this.f2181d;
        if (h0Var2.f2183a != iU || !Objects.equals(h0Var2.f2184b, b0VarS)) {
            this.f2181d = new h0(jVar.f2093d.f2185c, iU, b0VarS);
        }
        return true;
    }

    public final x b(x xVar, b0 b0Var) {
        long j11 = xVar.f2349f;
        j jVar = this.f2182e;
        Object obj = this.f2179b;
        long jT = jVar.t(j11, obj);
        long j12 = xVar.f2350g;
        long jT2 = jVar.t(j12, obj);
        return (jT == j11 && jT2 == j12) ? xVar : new x(xVar.f2344a, xVar.f2345b, xVar.f2346c, xVar.f2347d, xVar.f2348e, jT, jT2);
    }

    @Override // b3.i0
    public final void d(int i11, b0 b0Var, x xVar) {
        if (a(i11, b0Var)) {
            h0 h0Var = this.f2180c;
            x xVarB = b(xVar, b0Var);
            b0 b0Var2 = h0Var.f2184b;
            b0Var2.getClass();
            h0Var.a(new a9.f(h0Var, b0Var2, xVarB, 3));
        }
    }

    @Override // b3.i0
    public final void f(int i11, b0 b0Var, x xVar) {
        if (a(i11, b0Var)) {
            h0 h0Var = this.f2180c;
            x xVarB = b(xVar, b0Var);
            h0Var.getClass();
            h0Var.a(new a9.g(2, h0Var, xVarB));
        }
    }

    @Override // b3.i0
    public final void i(int i11, b0 b0Var, s sVar, x xVar) {
        if (a(i11, b0Var)) {
            h0 h0Var = this.f2180c;
            x xVarB = b(xVar, b0Var);
            h0Var.getClass();
            h0Var.a(new e0(h0Var, sVar, xVarB, 1));
        }
    }

    @Override // b3.i0
    public final void q(int i11, b0 b0Var, s sVar, x xVar, IOException iOException, boolean z5) {
        if (a(i11, b0Var)) {
            h0 h0Var = this.f2180c;
            x xVarB = b(xVar, b0Var);
            h0Var.getClass();
            h0Var.a(new f0(h0Var, sVar, xVarB, iOException, z5));
        }
    }

    @Override // b3.i0
    public final void s(int i11, b0 b0Var, s sVar, x xVar) {
        if (a(i11, b0Var)) {
            h0 h0Var = this.f2180c;
            x xVarB = b(xVar, b0Var);
            h0Var.getClass();
            h0Var.a(new e0(h0Var, sVar, xVarB, 0));
        }
    }

    @Override // b3.i0
    public final void z(int i11, b0 b0Var, s sVar, x xVar, int i12) {
        if (a(i11, b0Var)) {
            h0 h0Var = this.f2180c;
            x xVarB = b(xVar, b0Var);
            h0Var.getClass();
            h0Var.a(new d0(h0Var, sVar, xVarB, i12));
        }
    }
}
