package r2;

import android.util.Pair;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class u0 implements b3.i0, w2.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w0 f37508b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ dc.q f37509c;

    public u0(dc.q qVar, w0 w0Var) {
        this.f37509c = qVar;
        this.f37508b = w0Var;
    }

    public final Pair a(int i11, b3.b0 b0Var) {
        b3.b0 b0VarA;
        w0 w0Var = this.f37508b;
        b3.b0 b0Var2 = null;
        if (b0Var != null) {
            int i12 = 0;
            while (true) {
                if (i12 >= w0Var.f37518c.size()) {
                    b0VarA = null;
                    break;
                }
                if (((b3.b0) w0Var.f37518c.get(i12)).f2106d == b0Var.f2106d) {
                    Object obj = b0Var.f2103a;
                    Object obj2 = w0Var.f37517b;
                    int i13 = c1.k;
                    b0VarA = b0Var.a(Pair.create(obj2, obj));
                    break;
                }
                i12++;
            }
            if (b0VarA == null) {
                return null;
            }
            b0Var2 = b0VarA;
        }
        return Pair.create(Integer.valueOf(i11 + w0Var.f37519d), b0Var2);
    }

    @Override // b3.i0
    public final void d(int i11, b3.b0 b0Var, b3.x xVar) {
        Pair pairA = a(i11, b0Var);
        if (pairA != null) {
            ((n2.a0) this.f37509c.f16818j).e(new r0(this, pairA, xVar, 1));
        }
    }

    @Override // b3.i0
    public final void f(int i11, b3.b0 b0Var, b3.x xVar) {
        Pair pairA = a(i11, b0Var);
        if (pairA != null) {
            ((n2.a0) this.f37509c.f16818j).e(new r0(this, pairA, xVar, 0));
        }
    }

    @Override // b3.i0
    public final void i(int i11, b3.b0 b0Var, b3.s sVar, b3.x xVar) {
        Pair pairA = a(i11, b0Var);
        if (pairA != null) {
            ((n2.a0) this.f37509c.f16818j).e(new q0(this, pairA, sVar, xVar, 0));
        }
    }

    @Override // b3.i0
    public final void q(int i11, b3.b0 b0Var, final b3.s sVar, final b3.x xVar, final IOException iOException, final boolean z5) {
        final Pair pairA = a(i11, b0Var);
        if (pairA != null) {
            ((n2.a0) this.f37509c.f16818j).e(new Runnable() { // from class: r2.t0
                @Override // java.lang.Runnable
                public final void run() {
                    s2.f fVar = (s2.f) this.f37500b.f37509c.f16817i;
                    Pair pair = pairA;
                    fVar.q(((Integer) pair.first).intValue(), (b3.b0) pair.second, sVar, xVar, iOException, z5);
                }
            });
        }
    }

    @Override // b3.i0
    public final void s(int i11, b3.b0 b0Var, b3.s sVar, b3.x xVar) {
        Pair pairA = a(i11, b0Var);
        if (pairA != null) {
            ((n2.a0) this.f37509c.f16818j).e(new q0(this, pairA, sVar, xVar, 1));
        }
    }

    @Override // b3.i0
    public final void z(int i11, b3.b0 b0Var, final b3.s sVar, final b3.x xVar, final int i12) {
        final Pair pairA = a(i11, b0Var);
        if (pairA != null) {
            ((n2.a0) this.f37509c.f16818j).e(new Runnable() { // from class: r2.s0
                @Override // java.lang.Runnable
                public final void run() {
                    s2.f fVar = (s2.f) this.f37491b.f37509c.f16817i;
                    Pair pair = pairA;
                    fVar.z(((Integer) pair.first).intValue(), (b3.b0) pair.second, sVar, xVar, i12);
                }
            });
        }
    }
}
