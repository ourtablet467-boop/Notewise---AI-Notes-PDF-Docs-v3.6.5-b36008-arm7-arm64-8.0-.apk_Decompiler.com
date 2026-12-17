package r2;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b3.b0 f37446a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f37447b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f37448c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f37449d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f37450e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f37451f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f37452g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f37453h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f37454i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f37455j;
    public final boolean k;

    public m0(b3.b0 b0Var, long j11, long j12, long j13, long j14, long j15, boolean z5, boolean z11, boolean z12, boolean z13, boolean z14) {
        boolean z15 = true;
        tc.b.e(!z14 || z12);
        tc.b.e(!z13 || z12);
        if (z11 && (z12 || z13 || z14)) {
            z15 = false;
        }
        tc.b.e(z15);
        this.f37446a = b0Var;
        this.f37447b = j11;
        this.f37448c = j12;
        this.f37449d = j13;
        this.f37450e = j14;
        this.f37451f = j15;
        this.f37452g = z5;
        this.f37453h = z11;
        this.f37454i = z12;
        this.f37455j = z13;
        this.k = z14;
    }

    public final m0 a(long j11) {
        if (j11 == this.f37449d) {
            return this;
        }
        return new m0(this.f37446a, this.f37447b, this.f37448c, j11, this.f37450e, this.f37451f, this.f37452g, this.f37453h, this.f37454i, this.f37455j, this.k);
    }

    public final m0 b(long j11, long j12) {
        if (j11 == this.f37447b && j12 == this.f37448c) {
            return this;
        }
        return new m0(this.f37446a, j11, j12, this.f37449d, this.f37450e, this.f37451f, this.f37452g, this.f37453h, this.f37454i, this.f37455j, this.k);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && m0.class == obj.getClass()) {
            m0 m0Var = (m0) obj;
            if (this.f37447b == m0Var.f37447b && this.f37449d == m0Var.f37449d && this.f37450e == m0Var.f37450e && this.f37451f == m0Var.f37451f && this.f37452g == m0Var.f37452g && this.f37453h == m0Var.f37453h && this.f37454i == m0Var.f37454i && this.f37455j == m0Var.f37455j && this.k == m0Var.k && Objects.equals(this.f37446a, m0Var.f37446a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((((((((((((((this.f37446a.hashCode() + 527) * 31) + ((int) this.f37447b)) * 31) + ((int) this.f37449d)) * 31) + ((int) this.f37450e)) * 31) + ((int) this.f37451f)) * 31) + (this.f37452g ? 1 : 0)) * 31) + (this.f37453h ? 1 : 0)) * 31) + (this.f37454i ? 1 : 0)) * 31) + (this.f37455j ? 1 : 0)) * 31) + (this.k ? 1 : 0);
    }
}
