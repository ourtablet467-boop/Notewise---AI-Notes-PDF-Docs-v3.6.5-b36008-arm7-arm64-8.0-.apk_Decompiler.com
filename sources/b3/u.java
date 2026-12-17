package b3;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class u extends q {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Object f2297e = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f2298c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f2299d;

    public u(k2.t0 t0Var, Object obj, Object obj2) {
        super(t0Var);
        this.f2298c = obj;
        this.f2299d = obj2;
    }

    @Override // b3.q, k2.t0
    public final int b(Object obj) {
        Object obj2;
        if (f2297e.equals(obj) && (obj2 = this.f2299d) != null) {
            obj = obj2;
        }
        return this.f2263b.b(obj);
    }

    @Override // b3.q, k2.t0
    public final k2.r0 f(int i11, k2.r0 r0Var, boolean z5) {
        this.f2263b.f(i11, r0Var, z5);
        if (Objects.equals(r0Var.f25573b, this.f2299d) && z5) {
            r0Var.f25573b = f2297e;
        }
        return r0Var;
    }

    @Override // b3.q, k2.t0
    public final Object l(int i11) {
        Object objL = this.f2263b.l(i11);
        if (Objects.equals(objL, this.f2299d)) {
            objL = f2297e;
        }
        return objL;
    }

    @Override // b3.q, k2.t0
    public final k2.s0 m(int i11, k2.s0 s0Var, long j11) {
        this.f2263b.m(i11, s0Var, j11);
        if (Objects.equals(s0Var.f25606a, this.f2298c)) {
            s0Var.f25606a = k2.s0.f25604q;
        }
        return s0Var;
    }
}
