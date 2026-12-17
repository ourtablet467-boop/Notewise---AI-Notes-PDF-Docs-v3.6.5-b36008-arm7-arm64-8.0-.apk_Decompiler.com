package m8;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a implements Cloneable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final c70.a f28572i = c70.b.e(a.class);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final a f28573j;
    public static final int k;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f28574b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f28575c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f28576d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f28577e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final byte[] f28578f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final byte[] f28579g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile byte[] f28580h;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    static {
        a aVar = new a(new byte[]{2, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 3, 3, 3, 3, 3, 3, 3, 3, 3}, new byte[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 1, 1, 1, 1, 1, 1, 1, 1, 1}, new byte[]{0, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, com.huawei.hms.network.embedded.b.f11802f, 14, 15, 16, 17, 0, 4, 5, 6, 7, 8, 9, 10, 11, 12, com.huawei.hms.network.embedded.b.f11802f, 14, 15, 16, 17, 18, 0, 4, 5, 6, 7, 8, 9, 10, 11, 12, com.huawei.hms.network.embedded.b.f11802f, 14, 15, 16, 17, 18, 0, 4, 5, 6, 7, 8, 9, 10, 11, 12, com.huawei.hms.network.embedded.b.f11802f, 14, 15, 16, 17, 18, 0, 4, 5, 6, 7, 8, 9, 10, 11, 12, com.huawei.hms.network.embedded.b.f11802f, 14, 15, 16, 17, 18, 0, 4, 5, 6, 7, 8, 9, 10, 11, 12, com.huawei.hms.network.embedded.b.f11802f, 14, 15, 16, 17, 18, 0, 4, 5, 6, 7, 8, 9, 10, 11, 12, com.huawei.hms.network.embedded.b.f11802f, 14, 15, 16, 17, 18, 0, 4, 5, 6, 7, 8, 9, 10, 11, 12, com.huawei.hms.network.embedded.b.f11802f, 14, 15, 16, 17, 18, 0, 4, 5, 6, 7, 8, 9, 10, 11, 12, com.huawei.hms.network.embedded.b.f11802f, 14, 15, 16, 17, 18, 0, 4, 5, 6, 7, 8, 9, 10, 11, 12, com.huawei.hms.network.embedded.b.f11802f, 14, 15, 16, 17, 18, 1, 1, 1, 2, 2, 2, 3, 3, 3, 4, 4, 4, 1, 1, 1, 2, 2, 2, 3, 3, 3, 4, 4, 4, 1, 1, 1, 2, 2, 2, 3, 3, 3, 4, 4, 4, 1, 1, 1, 2, 2, 2, 3, 3, 3, 4, 4, 4, 1, 1, 1, 2, 2, 2, 3, 3, 3, 4, 4, 4, 1, 1, 1, 2, 2, 2, 3, 3, 3, 4, 4, 4, 1, 2, 3, 4, 1, 2, 3, 4, 1, 2, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4}, new byte[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 4, 5, 6, 4, 5, 6, 4, 5, 6, 4, 5, 6, 4, 5, 6, 4, 5, 6, 4, 5, 6, 4, 5, 6, 4, 5, 6, 4, 5, 6, 4, 5, 6, 4, 5, 6, 4, 5, 6, 4, 5, 6, 4, 5, 6, 4, 5, 6, 4, 5, 6, 4, 5, 6, 4, 5, 6, 4, 5, 6, 4, 5, 6, 4, 5, 6, 4, 5, 6, 4, 5, 6, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 1, 1, 1, 1, 1, 1, 1, 1, 1}, new byte[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 2, 3, 4, 5, 6, 7, 8}, new byte[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 7, 7, 7, 7, 8, 8, 8, 8, 0, 0, 0, 0, 0, 0, 0, 0, 0});
        f28573j = aVar;
        k = aVar.c().length;
    }

    public a() {
        this.f28574b = new byte[256];
        this.f28575c = new byte[256];
        this.f28576d = new byte[256];
        this.f28577e = new byte[256];
        this.f28578f = new byte[256];
        this.f28579g = new byte[256];
        this.f28580h = null;
    }

    public static boolean a(int i11, short s4, short s9, short s10, short s11, String str) {
        boolean z5;
        c70.a aVar = f28572i;
        if (s4 > 3 || s4 < 0) {
            aVar.g("VCDiff: Bad code table; opcode {} has invalid {} instruction type {}", Integer.valueOf(i11), str, Short.valueOf(s4));
            z5 = false;
        } else {
            z5 = true;
        }
        if (s10 > s11 || s10 < 0) {
            aVar.g("VCDiff: Bad code table; opcode {} has invalid {} mode {}", Integer.valueOf(i11), str, Short.valueOf(s10));
            z5 = false;
        }
        if (s4 == 0 && s9 != 0) {
            aVar.g("VCDiff: Bad code table; opcode {} has {} instruction NOOP with nonzero size {}", Integer.valueOf(i11), str, Short.valueOf(s9));
            z5 = false;
        }
        if (s9 < 0) {
            aVar.g("VCDiff: Bad code table; opcode {} has {} instruction with size less than zero {}", Integer.valueOf(i11), str, Short.valueOf(s9));
            z5 = false;
        }
        if (s4 == 3 || s10 == 0) {
            return z5;
        }
        aVar.g("VCDiff: Bad code table; opcode {} has non-COPY {} instruction with nonzero mode {}", Integer.valueOf(i11), str, Short.valueOf(s10));
        return false;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final byte[] c() {
        if (this.f28580h == null) {
            synchronized (this) {
                try {
                    if (this.f28580h == null) {
                        this.f28580h = new byte[this.f28574b.length + this.f28575c.length + this.f28576d.length + this.f28577e.length + this.f28578f.length + this.f28579g.length];
                        System.arraycopy(this.f28574b, 0, this.f28580h, 0, this.f28574b.length);
                        int length = this.f28574b.length;
                        System.arraycopy(this.f28575c, 0, this.f28580h, length, this.f28575c.length);
                        int length2 = length + this.f28575c.length;
                        System.arraycopy(this.f28576d, 0, this.f28580h, length2, this.f28576d.length);
                        int length3 = length2 + this.f28576d.length;
                        System.arraycopy(this.f28577e, 0, this.f28580h, length3, this.f28577e.length);
                        int length4 = length3 + this.f28577e.length;
                        System.arraycopy(this.f28578f, 0, this.f28580h, length4, this.f28578f.length);
                        System.arraycopy(this.f28579g, 0, this.f28580h, length4 + this.f28578f.length, this.f28579g.length);
                        int length5 = this.f28579g.length;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return this.f28580h;
    }

    public final Object clone() {
        return new a(this.f28574b, this.f28575c, this.f28576d, this.f28577e, this.f28578f, this.f28579g);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public a(byte[] bArr) {
        byte[] bArr2 = new byte[256];
        this.f28574b = bArr2;
        byte[] bArr3 = new byte[256];
        this.f28575c = bArr3;
        byte[] bArr4 = new byte[256];
        this.f28576d = bArr4;
        byte[] bArr5 = new byte[256];
        this.f28577e = bArr5;
        byte[] bArr6 = new byte[256];
        this.f28578f = bArr6;
        byte[] bArr7 = new byte[256];
        this.f28579g = bArr7;
        this.f28580h = null;
        if (bArr.length != bArr2.length + bArr3.length + bArr4.length + bArr5.length + bArr6.length + bArr7.length) {
            throw new IllegalArgumentException();
        }
        System.arraycopy(bArr, 0, bArr2, 0, bArr2.length);
        int length = bArr2.length;
        System.arraycopy(bArr, length, bArr3, 0, bArr3.length);
        int length2 = length + bArr3.length;
        System.arraycopy(bArr, length2, bArr4, 0, bArr4.length);
        int length3 = length2 + bArr4.length;
        System.arraycopy(bArr, length3, bArr5, 0, bArr5.length);
        int length4 = length3 + bArr5.length;
        System.arraycopy(bArr, length4, bArr6, 0, bArr6.length);
        System.arraycopy(bArr, length4 + bArr6.length, bArr7, 0, bArr7.length);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public a(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5, byte[] bArr6) {
        byte[] bArr7 = new byte[256];
        this.f28574b = bArr7;
        byte[] bArr8 = new byte[256];
        this.f28575c = bArr8;
        byte[] bArr9 = new byte[256];
        this.f28576d = bArr9;
        byte[] bArr10 = new byte[256];
        this.f28577e = bArr10;
        byte[] bArr11 = new byte[256];
        this.f28578f = bArr11;
        byte[] bArr12 = new byte[256];
        this.f28579g = bArr12;
        this.f28580h = null;
        if (bArr.length != 256 || bArr2.length != 256 || bArr3.length != 256 || bArr4.length != 256 || bArr5.length != 256 || bArr6.length != 256) {
            throw new IllegalArgumentException();
        }
        System.arraycopy(bArr, 0, bArr7, 0, 256);
        System.arraycopy(bArr2, 0, bArr8, 0, 256);
        System.arraycopy(bArr3, 0, bArr9, 0, 256);
        System.arraycopy(bArr4, 0, bArr10, 0, 256);
        System.arraycopy(bArr5, 0, bArr11, 0, 256);
        System.arraycopy(bArr6, 0, bArr12, 0, 256);
    }
}
