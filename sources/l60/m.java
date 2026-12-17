package l60;

import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class m implements k0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final u f27207b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f27208c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f27209d;

    public m(u fileHandle, long j11) {
        Intrinsics.checkNotNullParameter(fileHandle, "fileHandle");
        this.f27207b = fileHandle;
        this.f27208c = j11;
    }

    @Override // l60.k0
    public final long J(h sink, long j11) {
        long j12;
        long j13;
        int i11;
        Intrinsics.checkNotNullParameter(sink, "sink");
        if (this.f27209d) {
            throw new IllegalStateException("closed");
        }
        u uVar = this.f27207b;
        long j14 = this.f27208c;
        if (j11 < 0) {
            throw new IllegalArgumentException(n2.q.i(j11, "byteCount < 0: ").toString());
        }
        long j15 = j11 + j14;
        long j16 = j14;
        while (true) {
            if (j16 < j15) {
                f0 f0VarS0 = sink.S0(1);
                byte[] array = f0VarS0.f27179a;
                int i12 = f0VarS0.f27181c;
                j12 = -1;
                int iMin = (int) Math.min(j15 - j16, 8192 - i12);
                synchronized (uVar) {
                    Intrinsics.checkNotNullParameter(array, "array");
                    uVar.f27240e.seek(j16);
                    i11 = 0;
                    while (true) {
                        if (i11 < iMin) {
                            int i13 = uVar.f27240e.read(array, i12, iMin - i11);
                            if (i13 != -1) {
                                i11 += i13;
                            } else if (i11 == 0) {
                                i11 = -1;
                                break;
                            }
                        }
                        break;
                    }
                }
                if (i11 == -1) {
                    if (f0VarS0.f27180b == f0VarS0.f27181c) {
                        sink.f27196b = f0VarS0.a();
                        g0.a(f0VarS0);
                    }
                    if (j14 == j16) {
                        j13 = -1;
                        break;
                    }
                } else {
                    f0VarS0.f27181c += i11;
                    long j17 = i11;
                    j16 += j17;
                    sink.f27197c += j17;
                }
            } else {
                j12 = -1;
            }
            j13 = j16 - j14;
            break;
        }
        if (j13 != j12) {
            this.f27208c += j13;
        }
        return j13;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        u uVar = this.f27207b;
        if (this.f27209d) {
            return;
        }
        this.f27209d = true;
        ReentrantLock reentrantLock = uVar.f27239d;
        reentrantLock.lock();
        try {
            int i11 = uVar.f27238c - 1;
            uVar.f27238c = i11;
            if (i11 == 0 && uVar.f27237b) {
                reentrantLock.unlock();
                synchronized (uVar) {
                    uVar.f27240e.close();
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // l60.k0
    public final m0 timeout() {
        return m0.f27210d;
    }
}
