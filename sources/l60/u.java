package l60;

import java.io.Closeable;
import java.io.RandomAccessFile;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class u implements Closeable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f27237b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f27238c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ReentrantLock f27239d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final RandomAccessFile f27240e;

    public u(RandomAccessFile randomAccessFile) {
        Intrinsics.checkNotNullParameter(randomAccessFile, "randomAccessFile");
        this.f27239d = new ReentrantLock();
        this.f27240e = randomAccessFile;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        ReentrantLock reentrantLock = this.f27239d;
        reentrantLock.lock();
        try {
            if (this.f27237b) {
                reentrantLock.unlock();
                return;
            }
            this.f27237b = true;
            if (this.f27238c != 0) {
                reentrantLock.unlock();
                return;
            }
            reentrantLock.unlock();
            synchronized (this) {
                this.f27240e.close();
            }
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    public final m j(long j11) {
        ReentrantLock reentrantLock = this.f27239d;
        reentrantLock.lock();
        try {
            if (this.f27237b) {
                throw new IllegalStateException("closed");
            }
            this.f27238c++;
            reentrantLock.unlock();
            return new m(this, j11);
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    public final long size() {
        long length;
        ReentrantLock reentrantLock = this.f27239d;
        reentrantLock.lock();
        try {
            if (this.f27237b) {
                throw new IllegalStateException("closed");
            }
            reentrantLock.unlock();
            synchronized (this) {
                length = this.f27240e.length();
            }
            return length;
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }
}
