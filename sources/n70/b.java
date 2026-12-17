package n70;

import java.nio.ByteBuffer;
import java.nio.channels.Channel;
import na.fc;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class b implements Channel {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ByteBuffer f29925b;

    public b(ByteBuffer byteBuffer) {
        if (byteBuffer == null) {
            throw new NullPointerException("The ByteBuffer cannot be null.");
        }
        this.f29925b = byteBuffer;
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return true;
    }

    public final synchronized void j(long j11) {
        fc.a("The new position should be non-negative and be less than Integer.MAX_VALUE.", j11 >= 0 && j11 <= 2147483647L);
        this.f29925b.position((int) j11);
    }

    public final synchronized int read(ByteBuffer byteBuffer) {
        if (this.f29925b.remaining() == 0) {
            return -1;
        }
        int iMin = Math.min(byteBuffer.remaining(), this.f29925b.remaining());
        if (iMin > 0) {
            ByteBuffer byteBufferSlice = this.f29925b.slice();
            byteBufferSlice.order(this.f29925b.order()).limit(iMin);
            byteBuffer.put(byteBufferSlice);
            ByteBuffer byteBuffer2 = this.f29925b;
            byteBuffer2.position(byteBuffer2.position() + iMin);
        }
        return iMin;
    }

    @Override // java.nio.channels.Channel, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
