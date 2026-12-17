package v0;

import oa.t9;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class k1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s1 f41857a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public m0.b[] f41858b;

    public k1() {
        this(new s1());
    }

    public final void a() {
        m0.b[] bVarArr = this.f41858b;
        if (bVarArr != null) {
            m0.b bVarF = bVarArr[0];
            m0.b bVarF2 = bVarArr[1];
            s1 s1Var = this.f41857a;
            if (bVarF2 == null) {
                bVarF2 = s1Var.f41902a.f(2);
            }
            if (bVarF == null) {
                bVarF = s1Var.f41902a.f(1);
            }
            g(m0.b.a(bVarF, bVarF2));
            m0.b bVar = this.f41858b[t9.a(16)];
            if (bVar != null) {
                f(bVar);
            }
            m0.b bVar2 = this.f41858b[t9.a(32)];
            if (bVar2 != null) {
                d(bVar2);
            }
            m0.b bVar3 = this.f41858b[t9.a(64)];
            if (bVar3 != null) {
                h(bVar3);
            }
        }
    }

    public abstract s1 b();

    public void c(int i11, m0.b bVar) {
        if (this.f41858b == null) {
            this.f41858b = new m0.b[9];
        }
        for (int i12 = 1; i12 <= 256; i12 <<= 1) {
            if ((i11 & i12) != 0) {
                this.f41858b[t9.a(i12)] = bVar;
            }
        }
    }

    public void d(m0.b bVar) {
    }

    public abstract void e(m0.b bVar);

    public void f(m0.b bVar) {
    }

    public abstract void g(m0.b bVar);

    public void h(m0.b bVar) {
    }

    public k1(s1 s1Var) {
        this.f41857a = s1Var;
    }
}
