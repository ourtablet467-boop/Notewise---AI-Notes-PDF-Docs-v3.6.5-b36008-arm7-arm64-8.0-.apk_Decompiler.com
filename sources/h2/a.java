package h2;

import androidx.lifecycle.i0;
import androidx.lifecycle.j0;
import androidx.lifecycle.w;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a extends i0 {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final k9.d f21538l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public w f21539m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public b f21540n;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public a(k9.d dVar) {
        this.f21538l = dVar;
        if (dVar.f26170a != null) {
            throw new IllegalStateException("There is already a listener registered");
        }
        dVar.f26170a = this;
    }

    @Override // androidx.lifecycle.f0
    public final void g() {
        k9.d dVar = this.f21538l;
        dVar.f26171b = true;
        dVar.f26173d = false;
        dVar.f26172c = false;
        dVar.f26178i.drainPermits();
        dVar.c();
    }

    @Override // androidx.lifecycle.f0
    public final void h() {
        this.f21538l.f26171b = false;
    }

    @Override // androidx.lifecycle.f0
    public final void j(j0 j0Var) {
        super.j(j0Var);
        this.f21539m = null;
        this.f21540n = null;
    }

    public final void m() {
        w wVar = this.f21539m;
        b bVar = this.f21540n;
        if (wVar != null && bVar != null) {
            super.j(bVar);
            e(wVar, bVar);
        }
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(64);
        sb2.append("LoaderInfo{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append(" #0 : ");
        Class<?> cls = this.f21538l.getClass();
        sb2.append(cls.getSimpleName());
        sb2.append("{");
        sb2.append(Integer.toHexString(System.identityHashCode(cls)));
        sb2.append("}}");
        return sb2.toString();
    }
}
