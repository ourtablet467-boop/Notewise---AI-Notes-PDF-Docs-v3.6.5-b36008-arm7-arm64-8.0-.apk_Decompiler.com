package o00;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public abstract class b extends f00.x {
    @Override // f00.x
    public final List b() {
        return q().b();
    }

    @Override // f00.x
    public final f00.e d() {
        return q().d();
    }

    @Override // f00.x
    public final Object e() {
        return q().e();
    }

    @Override // f00.x
    public final void m() {
        q().m();
    }

    @Override // f00.x
    public void n() {
        q().n();
    }

    @Override // f00.x
    public void p(List list) {
        q().p(list);
    }

    public abstract f00.x q();

    public String toString() {
        ae.s sVarX = tc.b.x(this);
        sVarX.d(q(), "delegate");
        return sVarX.toString();
    }
}
