package l60;

import com.huawei.hms.network.embedded.c4;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public abstract class o implements i0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i0 f27220b;

    public o(i0 delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.f27220b = delegate;
    }

    @Override // l60.i0
    public void B0(h source, long j11) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.f27220b.B0(source, j11);
    }

    @Override // l60.i0, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f27220b.close();
    }

    @Override // l60.i0, java.io.Flushable
    public void flush() {
        this.f27220b.flush();
    }

    @Override // l60.i0
    public final m0 timeout() {
        return this.f27220b.timeout();
    }

    public final String toString() {
        return getClass().getSimpleName() + c4.k + this.f27220b + c4.f11940l;
    }
}
