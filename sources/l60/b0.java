package l60;

import java.io.IOException;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class b0 implements i0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final m0 f27151b = new m0();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c0 f27152c;

    public b0(c0 c0Var) {
        this.f27152c = c0Var;
    }

    @Override // l60.i0
    public final void B0(h source, long j11) {
        Intrinsics.checkNotNullParameter(source, "source");
        c0 c0Var = this.f27152c;
        ReentrantLock reentrantLock = c0Var.f27156d;
        reentrantLock.lock();
        try {
            boolean z5 = c0Var.f27154b;
            Condition condition = c0Var.f27157e;
            h hVar = c0Var.f27153a;
            if (z5) {
                throw new IllegalStateException("closed");
            }
            while (j11 > 0) {
                if (c0Var.f27155c) {
                    throw new IOException("source is closed");
                }
                long j12 = 8192 - hVar.f27197c;
                if (j12 == 0) {
                    this.f27151b.a(condition);
                } else {
                    long jMin = Math.min(j12, j11);
                    hVar.B0(source, jMin);
                    j11 -= jMin;
                    condition.signalAll();
                }
            }
            reentrantLock.unlock();
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    @Override // l60.i0, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        c0 c0Var = this.f27152c;
        ReentrantLock reentrantLock = c0Var.f27156d;
        reentrantLock.lock();
        try {
            if (c0Var.f27154b) {
                reentrantLock.unlock();
                return;
            }
            if (c0Var.f27155c && c0Var.f27153a.f27197c > 0) {
                throw new IOException("source is closed");
            }
            c0Var.f27154b = true;
            c0Var.f27157e.signalAll();
            reentrantLock.unlock();
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    @Override // l60.i0, java.io.Flushable
    public final void flush() {
        c0 c0Var = this.f27152c;
        ReentrantLock reentrantLock = c0Var.f27156d;
        reentrantLock.lock();
        try {
            if (c0Var.f27154b) {
                throw new IllegalStateException("closed");
            }
            if (c0Var.f27155c && c0Var.f27153a.f27197c > 0) {
                throw new IOException("source is closed");
            }
            reentrantLock.unlock();
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    @Override // l60.i0
    public final m0 timeout() {
        return this.f27151b;
    }
}
