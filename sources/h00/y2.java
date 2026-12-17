package h00;

import io.grpc.StatusRuntimeException;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class y2 extends FilterInputStream {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f21486b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a5 f21487c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f21488d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f21489e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f21490f;

    public y2(InputStream inputStream, int i11, a5 a5Var) {
        super(inputStream);
        this.f21490f = -1L;
        this.f21486b = i11;
        this.f21487c = a5Var;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized void mark(int i11) {
        ((FilterInputStream) this).in.mark(i11);
        this.f21490f = this.f21489e;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() throws IOException {
        int i11 = ((FilterInputStream) this).in.read();
        if (i11 != -1) {
            this.f21489e++;
        }
        t();
        s();
        return i11;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized void reset() {
        if (!((FilterInputStream) this).in.markSupported()) {
            throw new IOException("Mark not supported");
        }
        if (this.f21490f == -1) {
            throw new IOException("Mark not set");
        }
        ((FilterInputStream) this).in.reset();
        this.f21489e = this.f21490f;
    }

    public final void s() {
        long j11 = this.f21489e;
        long j12 = this.f21488d;
        if (j11 > j12) {
            long j13 = j11 - j12;
            for (f00.h hVar : this.f21487c.f20932a) {
                hVar.f(j13);
            }
            this.f21488d = this.f21489e;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final long skip(long j11) throws IOException {
        long jSkip = ((FilterInputStream) this).in.skip(j11);
        this.f21489e += jSkip;
        t();
        s();
        return jSkip;
    }

    public final void t() {
        long j11 = this.f21489e;
        int i11 = this.f21486b;
        if (j11 <= i11) {
            return;
        }
        throw new StatusRuntimeException(f00.k1.k.g("Decompressed gRPC message exceeds maximum size " + i11));
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i11, int i12) throws IOException {
        int i13 = ((FilterInputStream) this).in.read(bArr, i11, i12);
        if (i13 != -1) {
            this.f21489e += (long) i13;
        }
        t();
        s();
        return i13;
    }
}
