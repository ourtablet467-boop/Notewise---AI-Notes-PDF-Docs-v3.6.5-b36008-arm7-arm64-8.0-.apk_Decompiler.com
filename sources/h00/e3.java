package h00;

import java.util.logging.Level;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class e3 implements f00.l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public f00.m f21034a = f00.m.a(f00.l.f18831e);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public h3 f21035b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ i3 f21036c;

    public e3(i3 i3Var) {
        this.f21036c = i3Var;
    }

    @Override // f00.l0
    public final void a(f00.m mVar) {
        i3.f21114o.log(Level.FINE, "Received health status {0} for subchannel {1}", new Object[]{mVar, this.f21035b.f21093a});
        this.f21034a = mVar;
        i3 i3Var = this.f21036c;
        if (i3Var.f21117h.c() && ((h3) i3Var.f21116g.get(i3Var.f21117h.a())).f21095c == this) {
            i3Var.j(this.f21035b);
        }
    }
}
