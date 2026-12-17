package l60;

import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public class m0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final l0 f27210d = new l0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f27211a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f27212b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f27213c;

    public void a(Condition condition) throws InterruptedIOException {
        Intrinsics.checkNotNullParameter(condition, "condition");
        try {
            boolean zF = f();
            long jI = i();
            if (!zF && jI == 0) {
                condition.await();
                return;
            }
            if (zF && jI != 0) {
                jI = Math.min(jI, d() - System.nanoTime());
            } else if (zF) {
                jI = d() - System.nanoTime();
            }
            if (jI <= 0) {
                throw new InterruptedIOException("timeout");
            }
            if (condition.awaitNanos(jI) <= 0) {
                throw new InterruptedIOException("timeout");
            }
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException("interrupted");
        }
    }

    public m0 b() {
        this.f27211a = false;
        return this;
    }

    public m0 c() {
        this.f27213c = 0L;
        return this;
    }

    public long d() {
        if (this.f27211a) {
            return this.f27212b;
        }
        throw new IllegalStateException("No deadline");
    }

    public m0 e(long j11) {
        this.f27211a = true;
        this.f27212b = j11;
        return this;
    }

    public boolean f() {
        return this.f27211a;
    }

    public void g() throws InterruptedIOException {
        if (Thread.currentThread().isInterrupted()) {
            throw new InterruptedIOException("interrupted");
        }
        if (this.f27211a && this.f27212b - System.nanoTime() <= 0) {
            throw new InterruptedIOException("deadline reached");
        }
    }

    public m0 h(long j11, TimeUnit unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        if (j11 < 0) {
            throw new IllegalArgumentException(n2.q.i(j11, "timeout < 0: ").toString());
        }
        this.f27213c = unit.toNanos(j11);
        return this;
    }

    public long i() {
        return this.f27213c;
    }
}
