package l60;

import com.huawei.hms.network.embedded.c4;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public abstract class p implements k0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k0 f27221b;

    public p(k0 delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.f27221b = delegate;
    }

    @Override // l60.k0
    public long J(h sink, long j11) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        return this.f27221b.J(sink, j11);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f27221b.close();
    }

    @Override // l60.k0
    public final m0 timeout() {
        return this.f27221b.timeout();
    }

    public final String toString() {
        return getClass().getSimpleName() + c4.k + this.f27221b + c4.f11940l;
    }
}
