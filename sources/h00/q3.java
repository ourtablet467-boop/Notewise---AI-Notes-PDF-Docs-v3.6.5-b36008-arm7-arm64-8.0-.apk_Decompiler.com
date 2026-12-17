package h00;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class q3 extends InputStream implements f00.h0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public c f21364b;

    @Override // java.io.InputStream
    public final int available() {
        return this.f21364b.D();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f21364b.close();
    }

    @Override // java.io.InputStream
    public final void mark(int i11) {
        this.f21364b.s();
    }

    @Override // java.io.InputStream
    public final boolean markSupported() {
        return this.f21364b.t();
    }

    @Override // java.io.InputStream
    public final int read() {
        c cVar = this.f21364b;
        if (cVar.D() == 0) {
            return -1;
        }
        return cVar.B();
    }

    @Override // java.io.InputStream
    public final void reset() {
        this.f21364b.reset();
    }

    @Override // java.io.InputStream
    public final long skip(long j11) {
        c cVar = this.f21364b;
        int iMin = (int) Math.min(cVar.D(), j11);
        cVar.I(iMin);
        return iMin;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i11, int i12) {
        c cVar = this.f21364b;
        if (cVar.D() == 0) {
            return -1;
        }
        int iMin = Math.min(cVar.D(), i12);
        cVar.A(bArr, i11, iMin);
        return iMin;
    }
}
