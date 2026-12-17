package n50;

import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class t0 extends u0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b2 f29876d;

    public t0(long j11, b2 b2Var) {
        super(j11);
        this.f29876d = b2Var;
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalAccessException, InvocationTargetException {
        this.f29876d.run();
    }

    @Override // n50.u0
    public final String toString() {
        return super.toString() + this.f29876d;
    }
}
