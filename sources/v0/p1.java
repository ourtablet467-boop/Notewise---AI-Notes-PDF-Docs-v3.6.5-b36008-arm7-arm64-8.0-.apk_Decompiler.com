package v0;

import android.view.View;
import android.view.WindowInsets;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class p1 extends o1 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final s1 f41884q = s1.g(null, WindowInsets.CONSUMED);

    public p1(s1 s1Var, WindowInsets windowInsets) {
        super(s1Var, windowInsets);
    }

    @Override // v0.l1, v0.q1
    public final void d(View view) {
    }

    @Override // v0.l1, v0.q1
    public m0.b f(int i11) {
        return m0.b.c(this.f41863c.getInsets(r1.a(i11)));
    }

    @Override // v0.l1, v0.q1
    public m0.b g(int i11) {
        return m0.b.c(this.f41863c.getInsetsIgnoringVisibility(r1.a(i11)));
    }

    @Override // v0.l1, v0.q1
    public boolean p(int i11) {
        return this.f41863c.isVisible(r1.a(i11));
    }
}
