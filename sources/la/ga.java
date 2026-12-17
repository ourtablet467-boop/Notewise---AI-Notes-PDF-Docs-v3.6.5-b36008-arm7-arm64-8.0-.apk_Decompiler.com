package la;

import android.os.SystemClock;
import java.io.Closeable;
import java.util.HashMap;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public class ga implements Closeable {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final HashMap f27354g = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f27355b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f27356c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f27357d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f27358e = 2147483647L;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f27359f = -2147483648L;

    public ga(String str) {
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        long j11 = this.f27356c;
        if (j11 == 0) {
            throw new IllegalStateException("Did you forget to call start()?");
        }
        u(j11);
    }

    public void s() {
        this.f27356c = SystemClock.elapsedRealtimeNanos() / 1000;
    }

    public void t(long j11) {
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos() / 1000;
        long j12 = this.f27357d;
        if (j12 != 0 && jElapsedRealtimeNanos - j12 >= 1000000) {
            this.f27355b = 0;
            this.f27356c = 0L;
            this.f27358e = 2147483647L;
            this.f27359f = -2147483648L;
        }
        this.f27357d = jElapsedRealtimeNanos;
        this.f27355b++;
        this.f27358e = Math.min(this.f27358e, j11);
        this.f27359f = Math.max(this.f27359f, j11);
        if (this.f27355b % 50 == 0) {
            Locale locale = Locale.US;
            oa.b();
        }
        if (this.f27355b % 500 == 0) {
            this.f27355b = 0;
            this.f27356c = 0L;
            this.f27358e = 2147483647L;
            this.f27359f = -2147483648L;
        }
    }

    public void u(long j11) {
        t((SystemClock.elapsedRealtimeNanos() / 1000) - j11);
    }
}
