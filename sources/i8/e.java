package i8;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayDeque;
import v7.y;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class e extends InputStream {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ArrayDeque f23167d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public y f23168b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public IOException f23169c;

    static {
        char[] cArr = l.f23179a;
        f23167d = new ArrayDeque(0);
    }

    @Override // java.io.InputStream
    public final int available() {
        return this.f23168b.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f23168b.close();
    }

    @Override // java.io.InputStream
    public final void mark(int i11) {
        this.f23168b.mark(i11);
    }

    @Override // java.io.InputStream
    public final boolean markSupported() {
        this.f23168b.getClass();
        return true;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.io.InputStream
    public final int read() throws IOException {
        try {
            return this.f23168b.read();
        } catch (IOException e10) {
            this.f23169c = e10;
            throw e10;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.io.InputStream
    public final synchronized void reset() {
        try {
            this.f23168b.reset();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.io.InputStream
    public final long skip(long j11) throws IOException {
        try {
            return this.f23168b.skip(j11);
        } catch (IOException e10) {
            this.f23169c = e10;
            throw e10;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.io.InputStream
    public final int read(byte[] bArr) throws IOException {
        try {
            return this.f23168b.read(bArr);
        } catch (IOException e10) {
            this.f23169c = e10;
            throw e10;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i11, int i12) throws IOException {
        try {
            return this.f23168b.read(bArr, i11, i12);
        } catch (IOException e10) {
            this.f23169c = e10;
            throw e10;
        }
    }
}
