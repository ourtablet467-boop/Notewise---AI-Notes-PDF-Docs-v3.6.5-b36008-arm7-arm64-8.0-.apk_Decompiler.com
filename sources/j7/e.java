package j7;

import java.io.Closeable;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class e implements Closeable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final FileInputStream f24909b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Charset f24910c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public byte[] f24911d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f24912e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f24913f;

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public e(FileInputStream fileInputStream, Charset charset) {
        if (charset == null) {
            throw null;
        }
        if (!charset.equals(f.f24914a)) {
            throw new IllegalArgumentException("Unsupported encoding");
        }
        this.f24909b = fileInputStream;
        this.f24910c = charset;
        this.f24911d = new byte[8192];
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        synchronized (this.f24909b) {
            try {
                if (this.f24911d != null) {
                    this.f24911d = null;
                    this.f24909b.close();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0063  */
    /* JADX WARN: Unreachable blocks removed: 4, instructions: 4 */
    public final String s() {
        int i11;
        synchronized (this.f24909b) {
            try {
                byte[] bArr = this.f24911d;
                if (bArr == null) {
                    throw new IOException("LineReader is closed");
                }
                if (this.f24912e >= this.f24913f) {
                    int i12 = this.f24909b.read(bArr, 0, bArr.length);
                    if (i12 == -1) {
                        throw new EOFException();
                    }
                    this.f24912e = 0;
                    this.f24913f = i12;
                }
                int i13 = this.f24912e;
                while (true) {
                    if (i13 != this.f24913f) {
                        byte[] bArr2 = this.f24911d;
                        if (bArr2[i13] == 10) {
                            int i14 = this.f24912e;
                            if (i13 != i14) {
                                i11 = i13 - 1;
                                if (bArr2[i11] != 13) {
                                    i11 = i13;
                                }
                            } else {
                                i11 = i13;
                            }
                            String str = new String(bArr2, i14, i11 - i14, this.f24910c.name());
                            this.f24912e = i13 + 1;
                            return str;
                        }
                        i13++;
                    } else {
                        d dVar = new d(this, (this.f24913f - this.f24912e) + 80);
                        while (true) {
                            byte[] bArr3 = this.f24911d;
                            int i15 = this.f24912e;
                            dVar.write(bArr3, i15, this.f24913f - i15);
                            this.f24913f = -1;
                            FileInputStream fileInputStream = this.f24909b;
                            byte[] bArr4 = this.f24911d;
                            int i16 = fileInputStream.read(bArr4, 0, bArr4.length);
                            if (i16 == -1) {
                                throw new EOFException();
                            }
                            this.f24912e = 0;
                            this.f24913f = i16;
                            for (int i17 = 0; i17 != this.f24913f; i17++) {
                                byte[] bArr5 = this.f24911d;
                                if (bArr5[i17] == 10) {
                                    int i18 = this.f24912e;
                                    if (i17 != i18) {
                                        dVar.write(bArr5, i18, i17 - i18);
                                    }
                                    this.f24912e = i17 + 1;
                                    return dVar.toString();
                                }
                            }
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
