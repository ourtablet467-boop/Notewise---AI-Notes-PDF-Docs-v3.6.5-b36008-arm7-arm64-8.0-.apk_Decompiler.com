package n70;

import java.io.InputStream;
import java.nio.ByteBuffer;
import na.fc;
import org.msgpack.core.MessagePack;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class a extends InputStream {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ByteBuffer f29921b = ByteBuffer.allocate(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f29922c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f29923d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b f29924e;

    public a(b bVar, long j11, long j12) {
        fc.a(String.format("Invalid length of stream at offset=%d, length=%d", Long.valueOf(j11), Long.valueOf(j12)), j12 >= 0 && j11 >= 0);
        this.f29922c = j12 + j11;
        this.f29924e = bVar;
        this.f29923d = j11;
    }

    @Override // java.io.InputStream
    public final int available() {
        return (int) (Math.min(this.f29922c, this.f29924e.f29925b.limit()) - this.f29923d);
    }

    public final int b(ByteBuffer byteBuffer, long j11) {
        int i11;
        synchronized (this.f29924e) {
            this.f29924e.j(j11);
            i11 = this.f29924e.read(byteBuffer);
        }
        byteBuffer.flip();
        return i11;
    }

    @Override // java.io.InputStream
    public final int read() {
        if (this.f29923d >= this.f29922c) {
            return -1;
        }
        ByteBuffer byteBuffer = this.f29921b;
        byteBuffer.rewind();
        int iB = b(byteBuffer, this.f29923d);
        if (iB < 0) {
            return iB;
        }
        this.f29923d++;
        return byteBuffer.get() & MessagePack.Code.EXT_TIMESTAMP;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i11, int i12) {
        if (bArr != null) {
            fc.b(i11, bArr.length, "The start offset");
            fc.b(i12, (bArr.length - i11) + 1, "The maximumn number of bytes to read");
            if (i12 == 0) {
                return 0;
            }
            long j11 = i12;
            long j12 = this.f29923d;
            long j13 = this.f29922c;
            long j14 = j13 - j12;
            if (j11 > j14) {
                if (j12 >= j13) {
                    return -1;
                }
                i12 = (int) j14;
            }
            int iB = b(ByteBuffer.wrap(bArr, i11, i12), this.f29923d);
            if (iB > 0) {
                this.f29923d += (long) iB;
            }
            return iB;
        }
        throw new NullPointerException("The object reference is null.");
    }
}
