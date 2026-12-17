package w50;

import java.util.concurrent.Executor;
import n50.y0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public abstract class h extends y0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public c f43979d;

    @Override // n50.z
    public final void j(t40.i iVar, Runnable runnable) {
        c.u(this.f43979d, runnable, 6);
    }

    @Override // n50.z
    public final void k(t40.i iVar, Runnable runnable) {
        c.u(this.f43979d, runnable, 2);
    }

    @Override // n50.y0
    public final Executor w() {
        return this.f43979d;
    }
}
