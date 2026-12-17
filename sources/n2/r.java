package n2;

import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;
import oa.uc;
import oa.wc;
import org.msgpack.core.MessagePack;
import uc.h2;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final char[] f29706d = {'\r', '\n'};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final char[] f29707e = {'\n'};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final h2 f29708f = h2.p(StandardCharsets.US_ASCII, StandardCharsets.UTF_8, StandardCharsets.UTF_16, StandardCharsets.UTF_16BE, StandardCharsets.UTF_16LE);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final AtomicBoolean f29709g = new AtomicBoolean();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f29710a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f29711b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f29712c;

    public r() {
        this.f29710a = d0.f29649b;
    }

    public static int b(int i11, int i12, int i13, int i14) {
        byte b11 = (byte) i13;
        return uc.c((byte) 0, wc.a(((i11 & 7) << 2) | ((i12 & 48) >> 4)), wc.a(((((byte) i12) & 15) << 4) | ((b11 & 60) >> 2)), wc.a(((b11 & 3) << 6) | (((byte) i14) & 63)));
    }

    public static int d(Charset charset) {
        tc.b.d(charset, "Unsupported charset: %s", f29708f.contains(charset));
        return (charset.equals(StandardCharsets.UTF_8) || charset.equals(StandardCharsets.US_ASCII)) ? 1 : 2;
    }

    public static boolean e(byte b11) {
        return (b11 & MessagePack.Code.NIL) == 128;
    }

    public final int A() {
        f(4);
        byte[] bArr = this.f29710a;
        int i11 = this.f29711b;
        int i12 = i11 + 1;
        this.f29711b = i12;
        int i13 = (bArr[i11] & MessagePack.Code.EXT_TIMESTAMP) << 8;
        this.f29711b = i11 + 2;
        int i14 = (bArr[i12] & MessagePack.Code.EXT_TIMESTAMP) | i13;
        this.f29711b = i11 + 4;
        return i14;
    }

    public final long B() {
        f(4);
        byte[] bArr = this.f29710a;
        int i11 = this.f29711b;
        int i12 = i11 + 1;
        this.f29711b = i12;
        long j11 = (((long) bArr[i11]) & 255) << 24;
        int i13 = i11 + 2;
        this.f29711b = i13;
        long j12 = j11 | ((((long) bArr[i12]) & 255) << 16);
        int i14 = i11 + 3;
        this.f29711b = i14;
        long j13 = j12 | ((((long) bArr[i13]) & 255) << 8);
        this.f29711b = i11 + 4;
        return (((long) bArr[i14]) & 255) | j13;
    }

    public final int C() {
        f(3);
        byte[] bArr = this.f29710a;
        int i11 = this.f29711b;
        int i12 = i11 + 1;
        this.f29711b = i12;
        int i13 = (bArr[i11] & MessagePack.Code.EXT_TIMESTAMP) << 16;
        int i14 = i11 + 2;
        this.f29711b = i14;
        int i15 = ((bArr[i12] & MessagePack.Code.EXT_TIMESTAMP) << 8) | i13;
        this.f29711b = i11 + 3;
        return (bArr[i14] & MessagePack.Code.EXT_TIMESTAMP) | i15;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final int D() {
        int iM = m();
        if (iM >= 0) {
            return iM;
        }
        throw new IllegalStateException(q.g(iM, "Top bit not zero: "));
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final int E() {
        long j11 = 0;
        for (int i11 = 0; i11 < 9; i11++) {
            if (this.f29711b == this.f29712c) {
                throw new IllegalStateException("Attempting to read a byte over the limit.");
            }
            long jZ = z();
            j11 |= (127 & jZ) << (i11 * 7);
            if ((jZ & 128) == 0) {
                break;
            }
        }
        return uc.b(j11);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final long F() {
        long jT = t();
        if (jT >= 0) {
            return jT;
        }
        throw new IllegalStateException(q.i(jT, "Top bit not zero: "));
    }

    public final int G() {
        f(2);
        byte[] bArr = this.f29710a;
        int i11 = this.f29711b;
        int i12 = i11 + 1;
        this.f29711b = i12;
        int i13 = (bArr[i11] & MessagePack.Code.EXT_TIMESTAMP) << 8;
        this.f29711b = i11 + 2;
        return (bArr[i12] & MessagePack.Code.EXT_TIMESTAMP) | i13;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public final long H() {
        int i11;
        f(1);
        long j11 = this.f29710a[this.f29711b];
        int i12 = 7;
        while (true) {
            if (i12 >= 0) {
                int i13 = 1 << i12;
                if ((((long) i13) & j11) == 0) {
                    if (i12 < 6) {
                        j11 &= (long) (i13 - 1);
                        i11 = 7 - i12;
                        break;
                    }
                    if (i12 == 7) {
                        i11 = 1;
                        break;
                    }
                } else {
                    i12--;
                }
            }
            i11 = 0;
            break;
        }
        if (i11 == 0) {
            throw new NumberFormatException(q.i(j11, "Invalid UTF-8 sequence first byte: "));
        }
        f(i11);
        for (int i14 = 1; i14 < i11; i14++) {
            byte b11 = this.f29710a[this.f29711b + i14];
            if ((b11 & MessagePack.Code.NIL) != 128) {
                throw new NumberFormatException(q.i(j11, "Invalid UTF-8 sequence continuation byte: "));
            }
            j11 = (j11 << 6) | ((long) (b11 & 63));
        }
        this.f29711b += i11;
        return j11;
    }

    public final Charset I() {
        if (a() >= 3) {
            byte[] bArr = this.f29710a;
            int i11 = this.f29711b;
            if (bArr[i11] == -17 && bArr[i11 + 1] == -69 && bArr[i11 + 2] == -65) {
                this.f29711b = i11 + 3;
                return StandardCharsets.UTF_8;
            }
        }
        if (a() >= 2) {
            byte[] bArr2 = this.f29710a;
            int i12 = this.f29711b;
            byte b11 = bArr2[i12];
            if (b11 == -2 && bArr2[i12 + 1] == -1) {
                this.f29711b = i12 + 2;
                return StandardCharsets.UTF_16BE;
            }
            if (b11 == -1 && bArr2[i12 + 1] == -2) {
                this.f29711b = i12 + 2;
                return StandardCharsets.UTF_16LE;
            }
        }
        return null;
    }

    public final void J(int i11) {
        byte[] bArr = this.f29710a;
        if (bArr.length < i11) {
            bArr = new byte[i11];
        }
        K(i11, bArr);
    }

    public final void K(int i11, byte[] bArr) {
        this.f29710a = bArr;
        this.f29712c = i11;
        this.f29711b = 0;
    }

    public final void L(int i11) {
        tc.b.e(i11 >= 0 && i11 <= this.f29710a.length);
        this.f29712c = i11;
    }

    public final void M(int i11) {
        tc.b.e(i11 >= 0 && i11 <= this.f29712c);
        this.f29711b = i11;
    }

    public final void N(int i11) {
        M(this.f29711b + i11);
    }

    public final int a() {
        return Math.max(this.f29712c - this.f29711b, 0);
    }

    public final void c(int i11) {
        byte[] bArr = this.f29710a;
        if (i11 > bArr.length) {
            this.f29710a = Arrays.copyOf(bArr, i11);
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void f(int i11) {
        if (f29709g.get() && a() < i11) {
            StringBuilder sbM = a2.b.m(i11, "bytesNeeded= ", ", bytesLeft=");
            sbM.append(a());
            throw new IndexOutOfBoundsException(sbM.toString());
        }
    }

    public final char g(int i11, ByteOrder byteOrder) {
        byte b11;
        byte b12;
        f(2);
        if (byteOrder == ByteOrder.BIG_ENDIAN) {
            byte[] bArr = this.f29710a;
            int i12 = this.f29711b + i11;
            b11 = bArr[i12];
            b12 = bArr[i12 + 1];
        } else {
            byte[] bArr2 = this.f29710a;
            int i13 = this.f29711b + i11;
            b11 = bArr2[i13 + 1];
            b12 = bArr2[i13];
        }
        return (char) ((b11 << 8) | (b12 & MessagePack.Code.EXT_TIMESTAMP));
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final int h(Charset charset) {
        int codePoint;
        int i11;
        int iB;
        tc.b.d(charset, "Unsupported charset: %s", f29708f.contains(charset));
        if (a() < d(charset)) {
            throw new IndexOutOfBoundsException("position=" + this.f29711b + ", limit=" + this.f29712c);
        }
        int i12 = 1;
        if (charset.equals(StandardCharsets.US_ASCII)) {
            byte b11 = this.f29710a[this.f29711b];
            if ((b11 & 128) != 0) {
                return 0;
            }
            codePoint = b11 & MessagePack.Code.EXT_TIMESTAMP;
            return (codePoint << 8) | i12;
        }
        if (charset.equals(StandardCharsets.UTF_8)) {
            byte b12 = this.f29710a[this.f29711b];
            if ((b12 & 128) == 0) {
                i11 = 1;
            } else if ((b12 & MessagePack.Code.NEGFIXINT_PREFIX) == 192 && a() >= 2 && e(this.f29710a[this.f29711b + 1])) {
                i11 = 2;
            } else if ((this.f29710a[this.f29711b] & 240) == 224 && a() >= 3 && e(this.f29710a[this.f29711b + 1]) && e(this.f29710a[this.f29711b + 2])) {
                i11 = 3;
            } else {
                i11 = ((this.f29710a[this.f29711b] & 248) == 240 && a() >= 4 && e(this.f29710a[this.f29711b + 1]) && e(this.f29710a[this.f29711b + 2]) && e(this.f29710a[this.f29711b + 3])) ? 4 : 0;
            }
            if (i11 == 1) {
                iB = this.f29710a[this.f29711b] & MessagePack.Code.EXT_TIMESTAMP;
            } else if (i11 == 2) {
                byte[] bArr = this.f29710a;
                int i13 = this.f29711b;
                iB = b(0, 0, bArr[i13], bArr[i13 + 1]);
            } else if (i11 == 3) {
                byte[] bArr2 = this.f29710a;
                int i14 = this.f29711b;
                iB = b(0, bArr2[i14] & 15, bArr2[i14 + 1], bArr2[i14 + 2]);
            } else {
                if (i11 != 4) {
                    return 0;
                }
                byte[] bArr3 = this.f29710a;
                int i15 = this.f29711b;
                iB = b(bArr3[i15], bArr3[i15 + 1], bArr3[i15 + 2], bArr3[i15 + 3]);
            }
            i12 = i11;
            codePoint = iB;
        } else {
            ByteOrder byteOrder = charset.equals(StandardCharsets.UTF_16LE) ? ByteOrder.LITTLE_ENDIAN : ByteOrder.BIG_ENDIAN;
            char cG = g(0, byteOrder);
            if (!Character.isHighSurrogate(cG) || a() < 4) {
                codePoint = cG;
                i12 = 2;
            } else {
                codePoint = Character.toCodePoint(cG, g(2, byteOrder));
                i12 = 4;
            }
        }
        return (codePoint << 8) | i12;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final int i() {
        if (a() >= 4) {
            int iM = m();
            this.f29711b -= 4;
            return iM;
        }
        throw new IndexOutOfBoundsException("position=" + this.f29711b + ", limit=" + this.f29712c);
    }

    public final int j() {
        f(1);
        return this.f29710a[this.f29711b] & MessagePack.Code.EXT_TIMESTAMP;
    }

    public final void k(byte[] bArr, int i11, int i12) {
        f(i12);
        System.arraycopy(this.f29710a, this.f29711b, bArr, i11, i12);
        this.f29711b += i12;
    }

    public final char l(Charset charset, char[] cArr) {
        int iH;
        if (a() >= d(charset) && (iH = h(charset)) != 0) {
            long j11 = iH >>> 8;
            boolean z5 = true;
            tc.b.c(j11, "out of range: %s", (j11 >> 32) == 0);
            int i11 = (int) j11;
            if (!Character.isSupplementaryCodePoint(i11)) {
                long j12 = i11;
                char c8 = (char) j12;
                if (c8 != j12) {
                    z5 = false;
                }
                tc.b.c(j12, "Out of range: %s", z5);
                for (char c11 : cArr) {
                    if (c11 == c8) {
                        this.f29711b = uc.b(iH & 255) + this.f29711b;
                        return c8;
                    }
                }
            }
        }
        return (char) 0;
    }

    public final int m() {
        f(4);
        byte[] bArr = this.f29710a;
        int i11 = this.f29711b;
        int i12 = i11 + 1;
        this.f29711b = i12;
        int i13 = (bArr[i11] & MessagePack.Code.EXT_TIMESTAMP) << 24;
        int i14 = i11 + 2;
        this.f29711b = i14;
        int i15 = ((bArr[i12] & MessagePack.Code.EXT_TIMESTAMP) << 16) | i13;
        int i16 = i11 + 3;
        this.f29711b = i16;
        int i17 = i15 | ((bArr[i14] & MessagePack.Code.EXT_TIMESTAMP) << 8);
        this.f29711b = i11 + 4;
        return (bArr[i16] & MessagePack.Code.EXT_TIMESTAMP) | i17;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:46:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:48:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:50:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:53:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:55:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:57:0x0109  */
    /* JADX WARN: Code duplicated, block: B:59:0x0112  */
    /* JADX WARN: Code duplicated, block: B:76:0x011e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:0x00f0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:0x011e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:0x0115 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:80:0x0117 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:81:0x0117 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:82:0x0117 A[SYNTHETIC] */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final String n(Charset charset) {
        int i11;
        byte[] bArr;
        byte b11;
        byte[] bArr2;
        byte b12;
        tc.b.d(charset, "Unsupported charset: %s", f29708f.contains(charset));
        if (a() == 0) {
            return null;
        }
        Charset charset2 = StandardCharsets.US_ASCII;
        if (!charset.equals(charset2)) {
            I();
        }
        if (charset.equals(StandardCharsets.UTF_8) || charset.equals(charset2)) {
            i11 = 1;
        } else {
            if (!charset.equals(StandardCharsets.UTF_16) && !charset.equals(StandardCharsets.UTF_16LE) && !charset.equals(StandardCharsets.UTF_16BE)) {
                throw new IllegalArgumentException("Unsupported charset: " + charset);
            }
            i11 = 2;
        }
        int i12 = this.f29711b;
        while (true) {
            int i13 = this.f29712c;
            if (i12 >= i13 - (i11 - 1)) {
                i12 = i13;
            } else if (charset.equals(StandardCharsets.UTF_8) || charset.equals(StandardCharsets.US_ASCII)) {
                byte b13 = this.f29710a[i12];
                String str = d0.f29648a;
                if (b13 != 10) {
                    if (b13 == 13) {
                        break;
                    }
                    if (!charset.equals(StandardCharsets.UTF_16) || charset.equals(StandardCharsets.UTF_16BE)) {
                        bArr = this.f29710a;
                        if (bArr[i12] == 0) {
                            b11 = bArr[i12 + 1];
                            String str2 = d0.f29648a;
                            if (b11 != 10) {
                                if (b11 == 13) {
                                    break;
                                }
                                if (charset.equals(StandardCharsets.UTF_16LE)) {
                                    bArr2 = this.f29710a;
                                    if (bArr2[i12 + 1] == 0) {
                                        b12 = bArr2[i12];
                                        String str3 = d0.f29648a;
                                        if (b12 != 10) {
                                            if (b12 == 13) {
                                                break;
                                            }
                                        }
                                    } else {
                                        continue;
                                    }
                                }
                                i12 += i11;
                            }
                        } else {
                            if (charset.equals(StandardCharsets.UTF_16LE)) {
                                bArr2 = this.f29710a;
                                if (bArr2[i12 + 1] == 0) {
                                    b12 = bArr2[i12];
                                    String str4 = d0.f29648a;
                                    if (b12 != 10) {
                                        if (b12 == 13) {
                                            break;
                                            break;
                                        }
                                    }
                                } else {
                                    continue;
                                }
                            }
                            i12 += i11;
                        }
                    } else {
                        if (charset.equals(StandardCharsets.UTF_16LE)) {
                            bArr2 = this.f29710a;
                            if (bArr2[i12 + 1] == 0) {
                                b12 = bArr2[i12];
                                String str5 = d0.f29648a;
                                if (b12 != 10) {
                                    if (b12 == 13) {
                                        break;
                                        break;
                                    }
                                }
                            } else {
                                continue;
                            }
                        }
                        i12 += i11;
                    }
                }
            } else if (charset.equals(StandardCharsets.UTF_16)) {
                bArr = this.f29710a;
                if (bArr[i12] == 0) {
                    b11 = bArr[i12 + 1];
                    String str6 = d0.f29648a;
                    if (b11 != 10) {
                        if (b11 == 13) {
                            break;
                            break;
                        }
                        if (charset.equals(StandardCharsets.UTF_16LE)) {
                            bArr2 = this.f29710a;
                            if (bArr2[i12 + 1] == 0) {
                                b12 = bArr2[i12];
                                String str7 = d0.f29648a;
                                if (b12 != 10) {
                                    if (b12 == 13) {
                                        break;
                                        break;
                                    }
                                }
                            } else {
                                continue;
                            }
                        }
                        i12 += i11;
                    }
                } else {
                    if (charset.equals(StandardCharsets.UTF_16LE)) {
                        bArr2 = this.f29710a;
                        if (bArr2[i12 + 1] == 0) {
                            b12 = bArr2[i12];
                            String str8 = d0.f29648a;
                            if (b12 != 10) {
                                if (b12 == 13) {
                                    break;
                                    break;
                                }
                            }
                        } else {
                            continue;
                        }
                    }
                    i12 += i11;
                }
            } else {
                bArr = this.f29710a;
                if (bArr[i12] == 0) {
                    b11 = bArr[i12 + 1];
                    String str9 = d0.f29648a;
                    if (b11 != 10) {
                        if (b11 == 13) {
                            break;
                            break;
                        }
                        if (charset.equals(StandardCharsets.UTF_16LE)) {
                            bArr2 = this.f29710a;
                            if (bArr2[i12 + 1] == 0) {
                                b12 = bArr2[i12];
                                String str10 = d0.f29648a;
                                if (b12 != 10) {
                                    if (b12 == 13) {
                                        break;
                                        break;
                                    }
                                }
                            } else {
                                continue;
                            }
                        }
                        i12 += i11;
                    }
                } else {
                    if (charset.equals(StandardCharsets.UTF_16LE)) {
                        bArr2 = this.f29710a;
                        if (bArr2[i12 + 1] == 0) {
                            b12 = bArr2[i12];
                            String str11 = d0.f29648a;
                            if (b12 != 10) {
                                if (b12 == 13) {
                                    break;
                                    break;
                                }
                            }
                        } else {
                            continue;
                        }
                    }
                    i12 += i11;
                }
            }
            break;
        }
        String strX = x(i12 - this.f29711b, charset);
        if (this.f29711b != this.f29712c && l(charset, f29706d) == '\r') {
            l(charset, f29707e);
        }
        return strX;
    }

    public final int o() {
        f(4);
        byte[] bArr = this.f29710a;
        int i11 = this.f29711b;
        int i12 = i11 + 1;
        this.f29711b = i12;
        int i13 = bArr[i11] & MessagePack.Code.EXT_TIMESTAMP;
        int i14 = i11 + 2;
        this.f29711b = i14;
        int i15 = ((bArr[i12] & MessagePack.Code.EXT_TIMESTAMP) << 8) | i13;
        int i16 = i11 + 3;
        this.f29711b = i16;
        int i17 = i15 | ((bArr[i14] & MessagePack.Code.EXT_TIMESTAMP) << 16);
        this.f29711b = i11 + 4;
        return ((bArr[i16] & MessagePack.Code.EXT_TIMESTAMP) << 24) | i17;
    }

    public final long p() {
        f(8);
        byte[] bArr = this.f29710a;
        int i11 = this.f29711b;
        int i12 = i11 + 1;
        this.f29711b = i12;
        long j11 = ((long) bArr[i11]) & 255;
        int i13 = i11 + 2;
        this.f29711b = i13;
        long j12 = j11 | ((((long) bArr[i12]) & 255) << 8);
        int i14 = i11 + 3;
        this.f29711b = i14;
        long j13 = j12 | ((((long) bArr[i13]) & 255) << 16);
        int i15 = i11 + 4;
        this.f29711b = i15;
        long j14 = j13 | ((((long) bArr[i14]) & 255) << 24);
        int i16 = i11 + 5;
        this.f29711b = i16;
        long j15 = j14 | ((((long) bArr[i15]) & 255) << 32);
        int i17 = i11 + 6;
        this.f29711b = i17;
        long j16 = j15 | ((((long) bArr[i16]) & 255) << 40);
        int i18 = i11 + 7;
        this.f29711b = i18;
        long j17 = j16 | ((((long) bArr[i17]) & 255) << 48);
        this.f29711b = i11 + 8;
        return ((((long) bArr[i18]) & 255) << 56) | j17;
    }

    public final long q() {
        f(4);
        byte[] bArr = this.f29710a;
        int i11 = this.f29711b;
        int i12 = i11 + 1;
        this.f29711b = i12;
        long j11 = ((long) bArr[i11]) & 255;
        int i13 = i11 + 2;
        this.f29711b = i13;
        long j12 = j11 | ((((long) bArr[i12]) & 255) << 8);
        int i14 = i11 + 3;
        this.f29711b = i14;
        long j13 = j12 | ((((long) bArr[i13]) & 255) << 16);
        this.f29711b = i11 + 4;
        return ((((long) bArr[i14]) & 255) << 24) | j13;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final int r() {
        int iO = o();
        if (iO >= 0) {
            return iO;
        }
        throw new IllegalStateException(q.g(iO, "Top bit not zero: "));
    }

    public final int s() {
        f(2);
        byte[] bArr = this.f29710a;
        int i11 = this.f29711b;
        int i12 = i11 + 1;
        this.f29711b = i12;
        int i13 = bArr[i11] & MessagePack.Code.EXT_TIMESTAMP;
        this.f29711b = i11 + 2;
        return ((bArr[i12] & MessagePack.Code.EXT_TIMESTAMP) << 8) | i13;
    }

    public final long t() {
        f(8);
        byte[] bArr = this.f29710a;
        int i11 = this.f29711b;
        int i12 = i11 + 1;
        this.f29711b = i12;
        long j11 = (((long) bArr[i11]) & 255) << 56;
        int i13 = i11 + 2;
        this.f29711b = i13;
        long j12 = j11 | ((((long) bArr[i12]) & 255) << 48);
        int i14 = i11 + 3;
        this.f29711b = i14;
        long j13 = j12 | ((((long) bArr[i13]) & 255) << 40);
        int i15 = i11 + 4;
        this.f29711b = i15;
        long j14 = j13 | ((((long) bArr[i14]) & 255) << 32);
        int i16 = i11 + 5;
        this.f29711b = i16;
        long j15 = j14 | ((((long) bArr[i15]) & 255) << 24);
        int i17 = i11 + 6;
        this.f29711b = i17;
        long j16 = j15 | ((((long) bArr[i16]) & 255) << 16);
        int i18 = i11 + 7;
        this.f29711b = i18;
        long j17 = j16 | ((((long) bArr[i17]) & 255) << 8);
        this.f29711b = i11 + 8;
        return (((long) bArr[i18]) & 255) | j17;
    }

    public final String u() {
        if (a() == 0) {
            return null;
        }
        int i11 = this.f29711b;
        while (i11 < this.f29712c && this.f29710a[i11] != 0) {
            i11++;
        }
        byte[] bArr = this.f29710a;
        int i12 = this.f29711b;
        String str = d0.f29648a;
        String str2 = new String(bArr, i12, i11 - i12, StandardCharsets.UTF_8);
        this.f29711b = i11;
        if (i11 < this.f29712c) {
            this.f29711b = i11 + 1;
        }
        return str2;
    }

    public final String v(int i11) {
        f(i11);
        if (i11 == 0) {
            return "";
        }
        int i12 = this.f29711b;
        int i13 = (i12 + i11) - 1;
        int i14 = (i13 >= this.f29712c || this.f29710a[i13] != 0) ? i11 : i11 - 1;
        byte[] bArr = this.f29710a;
        String str = d0.f29648a;
        String str2 = new String(bArr, i12, i14, StandardCharsets.UTF_8);
        this.f29711b += i11;
        return str2;
    }

    public final short w() {
        f(2);
        byte[] bArr = this.f29710a;
        int i11 = this.f29711b;
        int i12 = i11 + 1;
        this.f29711b = i12;
        int i13 = (bArr[i11] & MessagePack.Code.EXT_TIMESTAMP) << 8;
        this.f29711b = i11 + 2;
        return (short) ((bArr[i12] & MessagePack.Code.EXT_TIMESTAMP) | i13);
    }

    public final String x(int i11, Charset charset) {
        f(i11);
        String str = new String(this.f29710a, this.f29711b, i11, charset);
        this.f29711b += i11;
        return str;
    }

    public final int y() {
        return (z() << 21) | (z() << 14) | (z() << 7) | z();
    }

    public final int z() {
        f(1);
        byte[] bArr = this.f29710a;
        int i11 = this.f29711b;
        this.f29711b = i11 + 1;
        return bArr[i11] & MessagePack.Code.EXT_TIMESTAMP;
    }

    public r(int i11) {
        this.f29710a = new byte[i11];
        this.f29712c = i11;
    }

    public r(byte[] bArr) {
        this.f29710a = bArr;
        this.f29712c = bArr.length;
    }

    public r(int i11, byte[] bArr) {
        this.f29710a = bArr;
        this.f29712c = i11;
    }
}
