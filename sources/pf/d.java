package pf;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class d extends FilterInputStream {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f35363b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f35364c;

    public d(InputStream inputStream) {
        super(inputStream);
        this.f35364c = -1L;
        this.f35363b = 1048577L;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int available() {
        return (int) Math.min(((FilterInputStream) this).in.available(), this.f35363b);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized void mark(int i11) {
        try {
            ((FilterInputStream) this).in.mark(i11);
            this.f35364c = this.f35363b;
        } finally {
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() throws IOException {
        if (this.f35363b == 0) {
            return -1;
        }
        int i11 = ((FilterInputStream) this).in.read();
        if (i11 != -1) {
            this.f35363b--;
        }
        return i11;
    }

    /* JADX WARN: Unreachable blocks removed: 3, instructions: 3 */
    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized void reset() {
        if (!((FilterInputStream) this).in.markSupported()) {
            throw new IOException("Mark not supported");
        }
        if (this.f35364c == -1) {
            throw new IOException("Mark not set");
        }
        ((FilterInputStream) this).in.reset();
        this.f35363b = this.f35364c;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final long skip(long j11) throws IOException {
        long jSkip = ((FilterInputStream) this).in.skip(Math.min(j11, this.f35363b));
        this.f35363b -= jSkip;
        return jSkip;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i11, int i12) throws IOException {
        long j11 = this.f35363b;
        if (j11 == 0) {
            return -1;
        }
        int i13 = ((FilterInputStream) this).in.read(bArr, i11, (int) Math.min(i12, j11));
        if (i13 != -1) {
            this.f35363b -= (long) i13;
        }
        return i13;
    }
}
