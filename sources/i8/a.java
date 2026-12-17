package i8;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import org.msgpack.core.MessagePack;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a extends InputStream {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ByteBuffer f23161b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f23162c = -1;

    public a(ByteBuffer byteBuffer) {
        this.f23161b = byteBuffer;
    }

    @Override // java.io.InputStream
    public final int available() {
        return this.f23161b.remaining();
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.io.InputStream
    public final synchronized void mark(int i11) {
        try {
            this.f23162c = this.f23161b.position();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // java.io.InputStream
    public final boolean markSupported() {
        return true;
    }

    @Override // java.io.InputStream
    public final int read() {
        ByteBuffer byteBuffer = this.f23161b;
        if (byteBuffer.hasRemaining()) {
            return byteBuffer.get() & MessagePack.Code.EXT_TIMESTAMP;
        }
        return -1;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // java.io.InputStream
    public final synchronized void reset() {
        int i11 = this.f23162c;
        if (i11 == -1) {
            throw new IOException("Cannot reset to unset mark position");
        }
        this.f23161b.position(i11);
    }

    @Override // java.io.InputStream
    public final long skip(long j11) {
        ByteBuffer byteBuffer = this.f23161b;
        if (!byteBuffer.hasRemaining()) {
            return -1L;
        }
        long jMin = Math.min(j11, byteBuffer.remaining());
        byteBuffer.position((int) (((long) byteBuffer.position()) + jMin));
        return jMin;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i11, int i12) {
        ByteBuffer byteBuffer = this.f23161b;
        if (!byteBuffer.hasRemaining()) {
            return -1;
        }
        int iMin = Math.min(i12, byteBuffer.remaining());
        byteBuffer.get(bArr, i11, iMin);
        return iMin;
    }
}
