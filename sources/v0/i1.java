package v0;

import android.view.WindowInsets;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public class i1 extends k1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final WindowInsets.Builder f41838c;

    public i1() {
        this.f41838c = h1.c();
    }

    @Override // v0.k1
    public s1 b() {
        a();
        s1 s1VarG = s1.g(null, this.f41838c.build());
        s1VarG.f41902a.q(this.f41858b);
        return s1VarG;
    }

    @Override // v0.k1
    public void d(m0.b bVar) {
        this.f41838c.setMandatorySystemGestureInsets(bVar.d());
    }

    @Override // v0.k1
    public void e(m0.b bVar) {
        this.f41838c.setStableInsets(bVar.d());
    }

    @Override // v0.k1
    public void f(m0.b bVar) {
        this.f41838c.setSystemGestureInsets(bVar.d());
    }

    @Override // v0.k1
    public void g(m0.b bVar) {
        this.f41838c.setSystemWindowInsets(bVar.d());
    }

    @Override // v0.k1
    public void h(m0.b bVar) {
        this.f41838c.setTappableElementInsets(bVar.d());
    }

    public i1(s1 s1Var) {
        super(s1Var);
        WindowInsets windowInsetsF = s1Var.f();
        this.f41838c = windowInsetsF != null ? h1.d(windowInsetsF) : h1.c();
    }
}
