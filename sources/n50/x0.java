package n50;

import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public abstract class x0 extends z {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ int f29892g = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f29893d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f29894e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public p40.h f29895f;

    public abstract Thread B();

    public final boolean C0() throws IllegalAccessException, InvocationTargetException {
        p40.h hVar = this.f29895f;
        if (hVar == null) {
            return false;
        }
        l0 l0Var = (l0) (hVar.isEmpty() ? null : hVar.removeFirst());
        if (l0Var == null) {
            return false;
        }
        l0Var.run();
        return true;
    }

    public final void D(boolean z5) {
        this.f29893d = (z5 ? 4294967296L : 1L) + this.f29893d;
        if (z5) {
            return;
        }
        this.f29894e = true;
    }

    public void K0(long j11, u0 u0Var) {
        f0.k.W0(j11, u0Var);
    }

    public abstract void shutdown();

    public final void w(boolean z5) {
        long j11 = this.f29893d - (z5 ? 4294967296L : 1L);
        this.f29893d = j11;
        if (j11 <= 0 && this.f29894e) {
            shutdown();
        }
    }

    public abstract long w0();

    public final void z(l0 l0Var) {
        p40.h hVar = this.f29895f;
        if (hVar == null) {
            hVar = new p40.h();
            this.f29895f = hVar;
        }
        hVar.addLast(l0Var);
    }
}
