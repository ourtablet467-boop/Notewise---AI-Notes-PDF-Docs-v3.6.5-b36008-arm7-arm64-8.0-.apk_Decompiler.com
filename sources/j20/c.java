package j20;

import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f24478e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final ThreadLocal f24479f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f24480a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f24481b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f24482c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public OutputStream f24483d;

    static {
        int i11 = 51200;
        try {
            String strB = g10.c.b("otel.experimental.otlp.buffer-size", "");
            if (!strB.isEmpty()) {
                i11 = Integer.parseInt(strB);
            }
        } catch (Throwable unused) {
        }
        f24478e = i11;
        f24479f = new ThreadLocal();
    }

    public c(OutputStream outputStream) {
        int i11 = f24478e;
        this.f24480a = new byte[i11];
        this.f24481b = i11;
        this.f24483d = outputStream;
    }

    public static int a(long j11) {
        int i11;
        if (((-128) & j11) == 0) {
            return 1;
        }
        if (j11 < 0) {
            return 10;
        }
        if (((-34359738368L) & j11) != 0) {
            j11 >>>= 28;
            i11 = 6;
        } else {
            i11 = 2;
        }
        if (((-2097152) & j11) != 0) {
            i11 += 2;
            j11 >>>= 14;
        }
        return (j11 & (-16384)) != 0 ? i11 + 1 : i11;
    }

    public static int b(int i11) {
        if ((i11 & (-128)) == 0) {
            return 1;
        }
        if ((i11 & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i11) == 0) {
            return 3;
        }
        return (i11 & (-268435456)) == 0 ? 4 : 5;
    }

    public final void c() {
        this.f24483d.write(this.f24480a, 0, this.f24482c);
        this.f24482c = 0;
    }

    public final void d(int i11) {
        if (this.f24481b - this.f24482c < i11) {
            c();
        }
    }

    public final void e(byte b11) {
        if (this.f24482c == this.f24481b) {
            c();
        }
        int i11 = this.f24482c;
        this.f24482c = i11 + 1;
        this.f24480a[i11] = b11;
    }

    public final void f(int i11, byte[] bArr) {
        int i12 = this.f24482c;
        int i13 = this.f24481b;
        int i14 = i13 - i12;
        byte[] bArr2 = this.f24480a;
        if (i14 >= i11) {
            System.arraycopy(bArr, 0, bArr2, i12, i11);
            this.f24482c += i11;
            return;
        }
        System.arraycopy(bArr, 0, bArr2, i12, i14);
        int i15 = i11 - i14;
        this.f24482c = i13;
        c();
        if (i15 > i13) {
            this.f24483d.write(bArr, i14, i15);
        } else {
            System.arraycopy(bArr, i14, bArr2, 0, i15);
            this.f24482c = i15;
        }
    }

    public final void g(long j11) {
        d(8);
        int i11 = this.f24482c;
        int i12 = i11 + 1;
        this.f24482c = i12;
        byte[] bArr = this.f24480a;
        bArr[i11] = (byte) (j11 & 255);
        int i13 = i11 + 2;
        this.f24482c = i13;
        bArr[i12] = (byte) ((j11 >> 8) & 255);
        int i14 = i11 + 3;
        this.f24482c = i14;
        bArr[i13] = (byte) ((j11 >> 16) & 255);
        int i15 = i11 + 4;
        this.f24482c = i15;
        bArr[i14] = (byte) (255 & (j11 >> 24));
        int i16 = i11 + 5;
        this.f24482c = i16;
        bArr[i15] = (byte) (((int) (j11 >> 32)) & 255);
        int i17 = i11 + 6;
        this.f24482c = i17;
        bArr[i16] = (byte) (((int) (j11 >> 40)) & 255);
        int i18 = i11 + 7;
        this.f24482c = i18;
        bArr[i17] = (byte) (((int) (j11 >> 48)) & 255);
        this.f24482c = i11 + 8;
        bArr[i18] = (byte) (((int) (j11 >> 56)) & 255);
    }

    public final void h(int i11) {
        d(5);
        while (true) {
            int i12 = i11 & (-128);
            byte[] bArr = this.f24480a;
            if (i12 == 0) {
                int i13 = this.f24482c;
                this.f24482c = i13 + 1;
                bArr[i13] = (byte) i11;
                return;
            } else {
                int i14 = this.f24482c;
                this.f24482c = i14 + 1;
                bArr[i14] = (byte) ((i11 & 127) | 128);
                i11 >>>= 7;
            }
        }
    }

    public final void i(long j11) {
        d(10);
        while (true) {
            long j12 = (-128) & j11;
            byte[] bArr = this.f24480a;
            if (j12 == 0) {
                int i11 = this.f24482c;
                this.f24482c = i11 + 1;
                bArr[i11] = (byte) j11;
                return;
            } else {
                int i12 = this.f24482c;
                this.f24482c = i12 + 1;
                bArr[i12] = (byte) ((((int) j11) & 127) | 128);
                j11 >>>= 7;
            }
        }
    }
}
