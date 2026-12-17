package v7;

import com.huawei.hms.network.embedded.va;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import org.msgpack.core.MessagePack;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class y extends FilterInputStream {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile byte[] f42388b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f42389c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f42390d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f42391e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f42392f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p7.f f42393g;

    public y(InputStream inputStream, p7.f fVar) {
        super(inputStream);
        this.f42391e = -1;
        this.f42393g = fVar;
        this.f42388b = (byte[]) fVar.d(va.f14034h, byte[].class);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static void t() throws IOException {
        throw new IOException("BufferedInputStream is closed");
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized int available() {
        InputStream inputStream;
        inputStream = ((FilterInputStream) this).in;
        if (this.f42388b == null || inputStream == null) {
            t();
            throw null;
        }
        return (this.f42389c - this.f42392f) + inputStream.available();
    }

    public final int b(InputStream inputStream, byte[] bArr) throws IOException {
        int i11 = this.f42391e;
        if (i11 != -1) {
            int i12 = this.f42392f - i11;
            int i13 = this.f42390d;
            if (i12 < i13) {
                if (i11 == 0 && i13 > bArr.length && this.f42389c == bArr.length) {
                    int length = bArr.length * 2;
                    if (length <= i13) {
                        i13 = length;
                    }
                    byte[] bArr2 = (byte[]) this.f42393g.d(i13, byte[].class);
                    System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                    this.f42388b = bArr2;
                    this.f42393g.h(bArr);
                    bArr = bArr2;
                } else if (i11 > 0) {
                    System.arraycopy(bArr, i11, bArr, 0, bArr.length - i11);
                }
                int i14 = this.f42392f - this.f42391e;
                this.f42392f = i14;
                this.f42391e = 0;
                this.f42389c = 0;
                int i15 = inputStream.read(bArr, i14, bArr.length - i14);
                int i16 = this.f42392f;
                if (i15 > 0) {
                    i16 += i15;
                }
                this.f42389c = i16;
                return i15;
            }
        }
        int i17 = inputStream.read(bArr);
        if (i17 > 0) {
            this.f42391e = -1;
            this.f42392f = 0;
            this.f42389c = i17;
        }
        return i17;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (this.f42388b != null) {
            this.f42393g.h(this.f42388b);
            this.f42388b = null;
        }
        InputStream inputStream = ((FilterInputStream) this).in;
        ((FilterInputStream) this).in = null;
        if (inputStream != null) {
            inputStream.close();
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized void mark(int i11) {
        try {
            this.f42390d = Math.max(this.f42390d, i11);
            this.f42391e = this.f42392f;
        } finally {
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final boolean markSupported() {
        return true;
    }

    /* JADX WARN: Unreachable blocks removed: 3, instructions: 3 */
    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized int read() {
        byte[] bArr = this.f42388b;
        InputStream inputStream = ((FilterInputStream) this).in;
        if (bArr == null || inputStream == null) {
            t();
            throw null;
        }
        if (this.f42392f >= this.f42389c && b(inputStream, bArr) == -1) {
            return -1;
        }
        if (bArr != this.f42388b && (bArr = this.f42388b) == null) {
            t();
            throw null;
        }
        int i11 = this.f42389c;
        int i12 = this.f42392f;
        if (i11 - i12 <= 0) {
            return -1;
        }
        this.f42392f = i12 + 1;
        return bArr[i12] & MessagePack.Code.EXT_TIMESTAMP;
    }

    /* JADX WARN: Unreachable blocks removed: 3, instructions: 3 */
    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized void reset() {
        if (this.f42388b == null) {
            throw new IOException("Stream is closed");
        }
        int i11 = this.f42391e;
        if (-1 == i11) {
            throw new e7.b("Mark has been invalidated, pos: " + this.f42392f + " markLimit: " + this.f42390d);
        }
        this.f42392f = i11;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final synchronized void s() {
        try {
            if (this.f42388b != null) {
                this.f42393g.h(this.f42388b);
                this.f42388b = null;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 3, instructions: 3 */
    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized long skip(long j11) {
        if (j11 < 1) {
            return 0L;
        }
        byte[] bArr = this.f42388b;
        if (bArr == null) {
            t();
            throw null;
        }
        InputStream inputStream = ((FilterInputStream) this).in;
        if (inputStream == null) {
            t();
            throw null;
        }
        int i11 = this.f42389c;
        int i12 = this.f42392f;
        if (i11 - i12 >= j11) {
            this.f42392f = (int) (((long) i12) + j11);
            return j11;
        }
        long j12 = ((long) i11) - ((long) i12);
        this.f42392f = i11;
        if (this.f42391e == -1 || j11 > this.f42390d) {
            long jSkip = inputStream.skip(j11 - j12);
            if (jSkip > 0) {
                this.f42391e = -1;
            }
            return j12 + jSkip;
        }
        if (b(inputStream, bArr) == -1) {
            return j12;
        }
        int i13 = this.f42389c;
        int i14 = this.f42392f;
        if (i13 - i14 >= j11 - j12) {
            this.f42392f = (int) ((((long) i14) + j11) - j12);
            return j11;
        }
        long j13 = (j12 + ((long) i13)) - ((long) i14);
        this.f42392f = i13;
        return j13;
    }

    /* JADX WARN: Unreachable blocks removed: 4, instructions: 4 */
    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized int read(byte[] bArr, int i11, int i12) {
        int i13;
        int i14;
        byte[] bArr2 = this.f42388b;
        if (bArr2 == null) {
            t();
            throw null;
        }
        if (i12 == 0) {
            return 0;
        }
        InputStream inputStream = ((FilterInputStream) this).in;
        if (inputStream == null) {
            t();
            throw null;
        }
        int i15 = this.f42392f;
        int i16 = this.f42389c;
        if (i15 < i16) {
            int i17 = i16 - i15;
            if (i17 >= i12) {
                i17 = i12;
            }
            System.arraycopy(bArr2, i15, bArr, i11, i17);
            this.f42392f += i17;
            if (i17 == i12 || inputStream.available() == 0) {
                return i17;
            }
            i11 += i17;
            i13 = i12 - i17;
        } else {
            i13 = i12;
        }
        while (true) {
            int i18 = -1;
            if (this.f42391e == -1 && i13 >= bArr2.length) {
                i14 = inputStream.read(bArr, i11, i13);
                if (i14 == -1) {
                    if (i13 != i12) {
                        i18 = i12 - i13;
                    }
                    return i18;
                }
            } else {
                if (b(inputStream, bArr2) == -1) {
                    if (i13 != i12) {
                        i18 = i12 - i13;
                    }
                    return i18;
                }
                if (bArr2 != this.f42388b && (bArr2 = this.f42388b) == null) {
                    t();
                    throw null;
                }
                int i19 = this.f42389c;
                int i21 = this.f42392f;
                i14 = i19 - i21;
                if (i14 >= i13) {
                    i14 = i13;
                }
                System.arraycopy(bArr2, i21, bArr, i11, i14);
                this.f42392f += i14;
            }
            i13 -= i14;
            if (i13 == 0) {
                return i12;
            }
            if (inputStream.available() == 0) {
                return i12 - i13;
            }
            i11 += i14;
        }
    }
}
