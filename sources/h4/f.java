package h4;

import java.io.IOException;
import kotlin.jvm.internal.ByteCompanionObject;
import n2.d0;
import n2.r;
import org.msgpack.core.MessagePack;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21779a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte[] f21780b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f21781c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f21782d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f21783e;

    public f() {
        this.f21779a = 3;
        this.f21780b = d0.f29649b;
    }

    public void a() {
        int i11;
        int i12 = this.f21781c;
        tc.b.q(i12 >= 0 && (i12 < (i11 = this.f21783e) || (i12 == i11 && this.f21782d == 0)));
    }

    public int b() {
        return ((this.f21783e - this.f21781c) * 8) - this.f21782d;
    }

    public void c() {
        if (this.f21782d == 0) {
            return;
        }
        this.f21782d = 0;
        this.f21781c++;
        a();
    }

    public int d() {
        tc.b.q(this.f21782d == 0);
        return this.f21781c;
    }

    public int e() {
        return (this.f21781c * 8) + this.f21782d;
    }

    public boolean f() {
        switch (this.f21779a) {
            case 2:
                boolean z5 = (((this.f21780b[this.f21782d] & MessagePack.Code.EXT_TIMESTAMP) >> this.f21783e) & 1) == 1;
                p(1);
                return z5;
            default:
                boolean z11 = (this.f21780b[this.f21781c] & (128 >> this.f21782d)) != 0;
                o();
                return z11;
        }
    }

    public int g(int i11) {
        int i12;
        switch (this.f21779a) {
            case 2:
                int i13 = this.f21782d;
                int iMin = Math.min(i11, 8 - this.f21783e);
                byte[] bArr = this.f21780b;
                int i14 = i13 + 1;
                int i15 = ((bArr[i13] & MessagePack.Code.EXT_TIMESTAMP) >> this.f21783e) & (255 >> (8 - iMin));
                while (iMin < i11) {
                    i15 |= (bArr[i14] & MessagePack.Code.EXT_TIMESTAMP) << iMin;
                    iMin += 8;
                    i14++;
                }
                int i16 = i15 & ((-1) >>> (32 - i11));
                p(i11);
                return i16;
            default:
                if (i11 == 0) {
                    return 0;
                }
                this.f21782d += i11;
                int i17 = 0;
                while (true) {
                    i12 = this.f21782d;
                    if (i12 <= 8) {
                        break;
                    }
                    int i18 = i12 - 8;
                    this.f21782d = i18;
                    byte[] bArr2 = this.f21780b;
                    int i19 = this.f21781c;
                    this.f21781c = i19 + 1;
                    i17 |= (bArr2[i19] & MessagePack.Code.EXT_TIMESTAMP) << i18;
                }
                byte[] bArr3 = this.f21780b;
                int i21 = this.f21781c;
                int i22 = ((-1) >>> (32 - i11)) & (i17 | ((bArr3[i21] & MessagePack.Code.EXT_TIMESTAMP) >> (8 - i12)));
                if (i12 == 8) {
                    this.f21782d = 0;
                    this.f21781c = i21 + 1;
                }
                a();
                return i22;
        }
    }

    public void h(int i11, byte[] bArr) {
        int i12 = i11 >> 3;
        for (int i13 = 0; i13 < i12; i13++) {
            byte[] bArr2 = this.f21780b;
            int i14 = this.f21781c;
            int i15 = i14 + 1;
            this.f21781c = i15;
            byte b11 = bArr2[i14];
            int i16 = this.f21782d;
            byte b12 = (byte) (b11 << i16);
            bArr[i13] = b12;
            bArr[i13] = (byte) (((255 & bArr2[i15]) >> (8 - i16)) | b12);
        }
        int i17 = i11 & 7;
        if (i17 == 0) {
            return;
        }
        byte b13 = (byte) (bArr[i12] & (255 >> i17));
        bArr[i12] = b13;
        int i18 = this.f21782d;
        if (i18 + i17 > 8) {
            byte[] bArr3 = this.f21780b;
            int i19 = this.f21781c;
            this.f21781c = i19 + 1;
            bArr[i12] = (byte) (b13 | ((bArr3[i19] & MessagePack.Code.EXT_TIMESTAMP) << i18));
            this.f21782d = i18 - 8;
        }
        int i21 = this.f21782d + i17;
        this.f21782d = i21;
        byte[] bArr4 = this.f21780b;
        int i22 = this.f21781c;
        bArr[i12] = (byte) (((byte) (((255 & bArr4[i22]) >> (8 - i21)) << (8 - i17))) | bArr[i12]);
        if (i21 == 8) {
            this.f21782d = 0;
            this.f21781c = i22 + 1;
        }
        a();
    }

    public long i(int i11) {
        if (i11 <= 32) {
            int iG = g(i11);
            String str = d0.f29648a;
            return 4294967295L & ((long) iG);
        }
        int iG2 = g(i11 - 32);
        int iG3 = g(32);
        String str2 = d0.f29648a;
        return (4294967295L & ((long) iG3)) | ((((long) iG2) & 4294967295L) << 32);
    }

    public void j(int i11, byte[] bArr) {
        tc.b.q(this.f21782d == 0);
        System.arraycopy(this.f21780b, this.f21781c, bArr, 0, i11);
        this.f21781c += i11;
        a();
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public int k() throws IOException {
        int i11;
        byte[] bArr = this.f21780b;
        int i12 = this.f21782d;
        int i13 = this.f21781c;
        if (i13 != i12) {
            int i14 = i12 + 1;
            byte b11 = bArr[i12];
            if (b11 >= 0) {
                this.f21782d = i14;
                return b11;
            }
            if (i13 - i14 >= 9) {
                int i15 = i12 + 2;
                int i16 = (bArr[i14] << 7) ^ b11;
                if (i16 < 0) {
                    i11 = i16 ^ (-128);
                } else {
                    int i17 = i12 + 3;
                    int i18 = i16 ^ (bArr[i15] << 14);
                    if (i18 >= 0) {
                        i11 = i18 ^ 16256;
                    } else {
                        i15 = i12 + 4;
                        int i19 = i18 ^ (bArr[i17] << 21);
                        if (i19 < 0) {
                            i11 = (-2080896) ^ i19;
                        } else {
                            i17 = i12 + 5;
                            byte b12 = bArr[i15];
                            int i21 = (i19 ^ (b12 << 28)) ^ 266354560;
                            if (b12 < 0) {
                                i15 = i12 + 6;
                                if (bArr[i17] < 0) {
                                    i17 = i12 + 7;
                                    if (bArr[i15] < 0) {
                                        i15 = i12 + 8;
                                        if (bArr[i17] < 0) {
                                            i17 = i12 + 9;
                                            if (bArr[i15] < 0) {
                                                i15 = i12 + 10;
                                                if (bArr[i17] < 0) {
                                                }
                                            }
                                        }
                                    }
                                }
                                i11 = i21;
                            }
                            i11 = i21;
                        }
                    }
                    i15 = i17;
                }
                this.f21782d = i15;
                return i11;
            }
        }
        long j11 = 0;
        for (int i22 = 0; i22 < 64; i22 += 7) {
            int i23 = this.f21782d;
            if (i23 == i13) {
                throw new IOException("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            }
            this.f21782d = i23 + 1;
            byte b13 = bArr[i23];
            j11 |= ((long) (b13 & ByteCompanionObject.MAX_VALUE)) << i22;
            if ((b13 & 128) == 0) {
                return (int) j11;
            }
        }
        throw new IOException("CodedInputStream encountered a malformed varint.");
    }

    public void l(int i11, byte[] bArr) {
        this.f21780b = bArr;
        this.f21781c = 0;
        this.f21782d = 0;
        this.f21783e = i11;
    }

    public void m(r rVar) {
        l(rVar.f29712c, rVar.f29710a);
        n(rVar.f29711b * 8);
    }

    public void n(int i11) {
        int i12 = i11 / 8;
        this.f21781c = i12;
        this.f21782d = i11 - (i12 * 8);
        a();
    }

    public void o() {
        int i11 = this.f21782d + 1;
        this.f21782d = i11;
        if (i11 == 8) {
            this.f21782d = 0;
            this.f21781c++;
        }
        a();
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public void p(int i11) {
        int i12;
        switch (this.f21779a) {
            case 2:
                int i13 = i11 / 8;
                int i14 = this.f21782d + i13;
                this.f21782d = i14;
                int i15 = (i11 - (i13 * 8)) + this.f21783e;
                this.f21783e = i15;
                boolean z5 = true;
                if (i15 > 7) {
                    this.f21782d = i14 + 1;
                    this.f21783e = i15 - 8;
                }
                int i16 = this.f21782d;
                if (i16 < 0 || (i16 >= (i12 = this.f21781c) && (i16 != i12 || this.f21783e != 0))) {
                    z5 = false;
                }
                tc.b.q(z5);
                break;
            default:
                int i17 = i11 / 8;
                int i18 = this.f21781c + i17;
                this.f21781c = i18;
                int i19 = (i11 - (i17 * 8)) + this.f21782d;
                this.f21782d = i19;
                if (i19 > 7) {
                    this.f21781c = i18 + 1;
                    this.f21782d = i19 - 8;
                }
                a();
                break;
        }
    }

    public void q(int i11) {
        tc.b.q(this.f21782d == 0);
        this.f21781c += i11;
        a();
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public void r(int i11) throws IOException {
        if (i11 >= 0) {
            int i12 = this.f21781c;
            int i13 = this.f21782d;
            if (i11 <= i12 - i13) {
                this.f21782d = i13 + i11;
                return;
            }
        }
        if (i11 >= 0) {
            throw new IOException("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        throw new IOException("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public f(int i11, byte[] bArr) {
        this.f21779a = 3;
        this.f21780b = bArr;
        this.f21783e = i11;
    }

    public f(byte[] bArr, int i11, byte b11) {
        this.f21779a = i11;
        switch (i11) {
            case 2:
                this.f21780b = bArr;
                this.f21781c = bArr.length;
                break;
            default:
                this.f21780b = bArr;
                this.f21781c = bArr.length;
                this.f21782d = 0;
                break;
        }
    }

    public f(int i11, int i12) {
        this.f21779a = 0;
        this.f21781c = i11;
        this.f21782d = i12;
        this.f21780b = new byte[(i12 * 2) - 1];
        this.f21783e = 0;
    }
}
