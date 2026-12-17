package i8;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class d extends FilterInputStream {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f23165b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f23166c;

    public d(InputStream inputStream, long j11) {
        super(inputStream);
        this.f23165b = j11;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized int available() {
        try {
        } catch (Throwable th2) {
            throw th2;
        }
        return (int) Math.max(this.f23165b - ((long) this.f23166c), ((FilterInputStream) this).in.available());
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void i(int i11) throws IOException {
        if (i11 >= 0) {
            this.f23166c += i11;
            return;
        }
        long j11 = this.f23166c;
        long j12 = this.f23165b;
        if (j12 - j11 <= 0) {
            return;
        }
        StringBuilder sbG = xt.c.g(j12, "Failed to read all expected data, expected: ", ", but read: ");
        sbG.append(this.f23166c);
        throw new IOException(sbG.toString());
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized int read() {
        int i11;
        try {
            i11 = super.read();
            i(i11 >= 0 ? 1 : -1);
        } catch (Throwable th2) {
            throw th2;
        }
        return i11;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized int read(byte[] bArr, int i11, int i12) {
        int i13;
        try {
            i13 = super.read(bArr, i11, i12);
            i(i13);
        } catch (Throwable th2) {
            throw th2;
        }
        return i13;
    }
}
