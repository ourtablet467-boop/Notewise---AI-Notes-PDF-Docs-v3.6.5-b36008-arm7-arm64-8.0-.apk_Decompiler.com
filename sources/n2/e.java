package n2;

import android.os.SystemClock;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final y f29659a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f29660b;

    public e() {
        this(y.f29746a);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final synchronized void a() {
        boolean z5 = false;
        while (!this.f29660b) {
            try {
                try {
                    this.f29659a.getClass();
                    wait();
                } catch (InterruptedException unused) {
                    z5 = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (z5) {
            Thread.currentThread().interrupt();
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final synchronized boolean b(long j11) {
        try {
            if (j11 <= 0) {
                return this.f29660b;
            }
            this.f29659a.getClass();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long j12 = j11 + jElapsedRealtime;
            if (j12 < jElapsedRealtime) {
                a();
            } else {
                boolean z5 = false;
                while (!this.f29660b && jElapsedRealtime < j12) {
                    try {
                        this.f29659a.getClass();
                        wait(j12 - jElapsedRealtime);
                    } catch (InterruptedException unused) {
                        z5 = true;
                    }
                    this.f29659a.getClass();
                    jElapsedRealtime = SystemClock.elapsedRealtime();
                }
                if (z5) {
                    Thread.currentThread().interrupt();
                }
            }
            return this.f29660b;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final synchronized boolean c() {
        try {
            if (this.f29660b) {
                return false;
            }
            this.f29660b = true;
            notifyAll();
            return true;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public e(y yVar) {
        this.f29659a = yVar;
    }
}
