package w5;

import android.view.ViewGroup;
import oa.wa;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class c extends v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f43859a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ViewGroup f43860b;

    public c(ViewGroup viewGroup) {
        this.f43860b = viewGroup;
    }

    @Override // w5.v, w5.s
    public final void a() {
        wa.a(this.f43860b, false);
    }

    @Override // w5.v, w5.s
    public final void d(u uVar) {
        if (!this.f43859a) {
            wa.a(this.f43860b, false);
        }
        uVar.E(this);
    }

    @Override // w5.v, w5.s
    public final void e() {
        wa.a(this.f43860b, true);
    }

    @Override // w5.v, w5.s
    public final void f(u uVar) {
        wa.a(this.f43860b, false);
        this.f43859a = true;
    }
}
