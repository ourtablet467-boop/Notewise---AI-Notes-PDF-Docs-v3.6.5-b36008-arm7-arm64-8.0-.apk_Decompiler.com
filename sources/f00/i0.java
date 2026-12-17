package f00;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class i0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final i0 f18784e = new i0(null, null, k1.f18814e, false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x f18785a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g f18786b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k1 f18787c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f18788d;

    public i0(x xVar, g gVar, k1 k1Var, boolean z5) {
        this.f18785a = xVar;
        this.f18786b = gVar;
        tc.b.k(k1Var, "status");
        this.f18787c = k1Var;
        this.f18788d = z5;
    }

    public static i0 a(k1 k1Var) {
        tc.b.f(!k1Var.e(), "error status shouldn't be OK");
        return new i0(null, null, k1Var, false);
    }

    public static i0 b(x xVar, o00.s sVar) {
        tc.b.k(xVar, "subchannel");
        return new i0(xVar, sVar, k1.f18814e, false);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof i0)) {
            return false;
        }
        i0 i0Var = (i0) obj;
        return tc.b.r(this.f18785a, i0Var.f18785a) && tc.b.r(this.f18787c, i0Var.f18787c) && tc.b.r(this.f18786b, i0Var.f18786b) && this.f18788d == i0Var.f18788d;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f18785a, this.f18787c, this.f18786b, Boolean.valueOf(this.f18788d)});
    }

    public final String toString() {
        ae.s sVarX = tc.b.x(this);
        sVarX.d(this.f18785a, "subchannel");
        sVarX.d(this.f18786b, "streamTracerFactory");
        sVarX.d(this.f18787c, "status");
        sVarX.e("drop", this.f18788d);
        return sVarX.toString();
    }
}
