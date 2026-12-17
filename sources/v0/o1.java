package v0;

import android.view.WindowInsets;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public class o1 extends n1 {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public m0.b f41877n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public m0.b f41878o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public m0.b f41879p;

    public o1(s1 s1Var, WindowInsets windowInsets) {
        super(s1Var, windowInsets);
        this.f41877n = null;
        this.f41878o = null;
        this.f41879p = null;
    }

    @Override // v0.q1
    public m0.b h() {
        if (this.f41878o == null) {
            this.f41878o = m0.b.c(this.f41863c.getMandatorySystemGestureInsets());
        }
        return this.f41878o;
    }

    @Override // v0.q1
    public m0.b j() {
        if (this.f41877n == null) {
            this.f41877n = m0.b.c(this.f41863c.getSystemGestureInsets());
        }
        return this.f41877n;
    }

    @Override // v0.q1
    public m0.b l() {
        if (this.f41879p == null) {
            this.f41879p = m0.b.c(this.f41863c.getTappableElementInsets());
        }
        return this.f41879p;
    }

    @Override // v0.l1, v0.q1
    public s1 m(int i11, int i12, int i13, int i14) {
        return s1.g(null, this.f41863c.inset(i11, i12, i13, i14));
    }

    @Override // v0.m1, v0.q1
    public void s(m0.b bVar) {
    }
}
