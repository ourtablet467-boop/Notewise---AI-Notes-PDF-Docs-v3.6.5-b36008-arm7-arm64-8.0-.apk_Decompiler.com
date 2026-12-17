package h00;

import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class y1 implements Runnable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Logger f21484c = Logger.getLogger(y1.class.getName());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Runnable f21485b;

    public y1(Runnable runnable) {
        this.f21485b = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Runnable runnable = this.f21485b;
        try {
            runnable.run();
        } catch (Throwable th2) {
            f21484c.log(Level.SEVERE, "Exception while executing runnable " + runnable, th2);
            Object obj = tc.f0.f40209a;
            if (th2 instanceof RuntimeException) {
                throw ((RuntimeException) th2);
            }
            if (!(th2 instanceof Error)) {
                throw new AssertionError(th2);
            }
            throw ((Error) th2);
        }
    }

    public final String toString() {
        return "LogExceptionRunnable(" + this.f21485b + ")";
    }
}
