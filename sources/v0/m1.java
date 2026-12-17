package v0;

import android.view.WindowInsets;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public class m1 extends l1 {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public m0.b f41871m;

    public m1(s1 s1Var, WindowInsets windowInsets) {
        super(s1Var, windowInsets);
        this.f41871m = null;
    }

    @Override // v0.q1
    public s1 b() {
        return s1.g(null, this.f41863c.consumeStableInsets());
    }

    @Override // v0.q1
    public s1 c() {
        return s1.g(null, this.f41863c.consumeSystemWindowInsets());
    }

    @Override // v0.q1
    public final m0.b i() {
        if (this.f41871m == null) {
            WindowInsets windowInsets = this.f41863c;
            this.f41871m = m0.b.b(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
        }
        return this.f41871m;
    }

    @Override // v0.q1
    public boolean n() {
        return this.f41863c.isConsumed();
    }

    @Override // v0.q1
    public void s(m0.b bVar) {
        this.f41871m = bVar;
    }
}
