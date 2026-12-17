package n50;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class m0 implements Executor {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final z f29847b;

    public m0(z zVar) {
        this.f29847b = zVar;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        z zVar = this.f29847b;
        t40.j jVar = t40.j.f39952b;
        if (zVar.s(jVar)) {
            zVar.j(jVar, runnable);
        } else {
            runnable.run();
        }
    }

    public final String toString() {
        return this.f29847b.toString();
    }
}
