package l60;

import com.huawei.hms.network.embedded.c4;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import na.fe;
import org.msgpack.core.MessagePack;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public class k implements Serializable, Comparable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final k f27200e = new k(new byte[0]);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f27201b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public transient int f27202c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public transient String f27203d;

    public k(byte[] data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.f27201b = data;
    }

    public static int g(k kVar, k other) {
        kVar.getClass();
        Intrinsics.checkNotNullParameter(other, "other");
        return kVar.f(other.h(), 0);
    }

    public static int k(k kVar, k other) {
        kVar.getClass();
        Intrinsics.checkNotNullParameter(other, "other");
        return kVar.j(other.h());
    }

    public static /* synthetic */ k q(k kVar, int i11, int i12, int i13) {
        if ((i13 & 1) != 0) {
            i11 = 0;
        }
        if ((i13 & 2) != 0) {
            i12 = -1234567890;
        }
        return kVar.p(i11, i12);
    }

    public String a() {
        byte[] map = a.f27143a;
        byte[] bArr = this.f27201b;
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        Intrinsics.checkNotNullParameter(map, "map");
        byte[] bArr2 = new byte[((bArr.length + 2) / 3) * 4];
        int length = bArr.length - (bArr.length % 3);
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            byte b11 = bArr[i11];
            int i13 = i11 + 2;
            byte b12 = bArr[i11 + 1];
            i11 += 3;
            byte b13 = bArr[i13];
            bArr2[i12] = map[(b11 & MessagePack.Code.EXT_TIMESTAMP) >> 2];
            bArr2[i12 + 1] = map[((b11 & 3) << 4) | ((b12 & MessagePack.Code.EXT_TIMESTAMP) >> 4)];
            int i14 = i12 + 3;
            bArr2[i12 + 2] = map[((b12 & 15) << 2) | ((b13 & MessagePack.Code.EXT_TIMESTAMP) >> 6)];
            i12 += 4;
            bArr2[i14] = map[b13 & 63];
        }
        int length2 = bArr.length - length;
        if (length2 == 1) {
            byte b14 = bArr[i11];
            bArr2[i12] = map[(b14 & MessagePack.Code.EXT_TIMESTAMP) >> 2];
            bArr2[i12 + 1] = map[(b14 & 3) << 4];
            bArr2[i12 + 2] = 61;
            bArr2[i12 + 3] = 61;
        } else if (length2 == 2) {
            int i15 = i11 + 1;
            byte b15 = bArr[i11];
            byte b16 = bArr[i15];
            bArr2[i12] = map[(b15 & MessagePack.Code.EXT_TIMESTAMP) >> 2];
            bArr2[i12 + 1] = map[((b15 & 3) << 4) | ((b16 & MessagePack.Code.EXT_TIMESTAMP) >> 4)];
            bArr2[i12 + 2] = map[(b16 & 15) << 2];
            bArr2[i12 + 3] = 61;
        }
        Intrinsics.checkNotNullParameter(bArr2, "<this>");
        return new String(bArr2, k50.a.f25818a);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final int compareTo(k other) {
        Intrinsics.checkNotNullParameter(other, "other");
        int iD = d();
        int iD2 = other.d();
        int iMin = Math.min(iD, iD2);
        for (int i11 = 0; i11 < iMin; i11++) {
            int i12 = i(i11) & MessagePack.Code.EXT_TIMESTAMP;
            int i13 = other.i(i11) & MessagePack.Code.EXT_TIMESTAMP;
            if (i12 != i13) {
                return i12 < i13 ? -1 : 1;
            }
        }
        if (iD == iD2) {
            return 0;
        }
        return iD < iD2 ? -1 : 1;
    }

    public k c(String algorithm) throws NoSuchAlgorithmException {
        Intrinsics.checkNotNullParameter(algorithm, "algorithm");
        MessageDigest messageDigest = MessageDigest.getInstance(algorithm);
        messageDigest.update(this.f27201b, 0, d());
        byte[] bArrDigest = messageDigest.digest();
        Intrinsics.checkNotNull(bArrDigest);
        return new k(bArrDigest);
    }

    public int d() {
        return this.f27201b.length;
    }

    public String e() {
        byte[] bArr = this.f27201b;
        char[] cArr = new char[bArr.length * 2];
        int i11 = 0;
        for (byte b11 : bArr) {
            int i12 = i11 + 1;
            char[] cArr2 = m60.b.f28506a;
            cArr[i11] = cArr2[(b11 >> 4) & 15];
            i11 += 2;
            cArr[i12] = cArr2[b11 & 15];
        }
        Intrinsics.checkNotNullParameter(cArr, "<this>");
        return new String(cArr);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof k) {
            k kVar = (k) obj;
            int iD = kVar.d();
            byte[] bArr = this.f27201b;
            if (iD == bArr.length && kVar.m(0, bArr, 0, bArr.length)) {
                return true;
            }
        }
        return false;
    }

    public int f(byte[] other, int i11) {
        Intrinsics.checkNotNullParameter(other, "other");
        byte[] bArr = this.f27201b;
        int length = bArr.length - other.length;
        int iMax = Math.max(i11, 0);
        if (iMax > length) {
            return -1;
        }
        while (!b.a(bArr, iMax, other, 0, other.length)) {
            if (iMax == length) {
                return -1;
            }
            iMax++;
        }
        return iMax;
    }

    public byte[] h() {
        return this.f27201b;
    }

    public int hashCode() {
        int i11 = this.f27202c;
        if (i11 != 0) {
            return i11;
        }
        int iHashCode = Arrays.hashCode(this.f27201b);
        this.f27202c = iHashCode;
        return iHashCode;
    }

    public byte i(int i11) {
        return this.f27201b[i11];
    }

    public int j(byte[] other) {
        Intrinsics.checkNotNullParameter(other, "other");
        Intrinsics.checkNotNullParameter(this, "<this>");
        int iD = d();
        byte[] bArr = this.f27201b;
        for (int iMin = Math.min(iD, bArr.length - other.length); -1 < iMin; iMin--) {
            if (b.a(bArr, iMin, other, 0, other.length)) {
                return iMin;
            }
        }
        return -1;
    }

    public boolean l(int i11, k other, int i12) {
        Intrinsics.checkNotNullParameter(other, "other");
        return other.m(0, this.f27201b, i11, i12);
    }

    public boolean m(int i11, byte[] other, int i12, int i13) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (i11 < 0) {
            return false;
        }
        byte[] bArr = this.f27201b;
        return i11 <= bArr.length - i13 && i12 >= 0 && i12 <= other.length - i13 && b.a(bArr, i11, other, i12, i13);
    }

    public final boolean n(k prefix) {
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        return l(0, prefix, prefix.d());
    }

    public String o(Charset charset) {
        Intrinsics.checkNotNullParameter(charset, "charset");
        return new String(this.f27201b, charset);
    }

    public k p(int i11, int i12) {
        Intrinsics.checkNotNullParameter(this, "<this>");
        if (i12 == -1234567890) {
            i12 = d();
        }
        if (i11 < 0) {
            throw new IllegalArgumentException("beginIndex < 0");
        }
        byte[] bArr = this.f27201b;
        if (i12 > bArr.length) {
            throw new IllegalArgumentException(k2.a.X(new StringBuilder("endIndex > length("), bArr.length, c4.f11940l).toString());
        }
        if (i12 - i11 >= 0) {
            return (i11 == 0 && i12 == bArr.length) ? this : new k(fe.g(bArr, i11, i12));
        }
        throw new IllegalArgumentException("endIndex < beginIndex");
    }

    public k r() {
        int i11 = 0;
        while (true) {
            byte[] bArr = this.f27201b;
            if (i11 >= bArr.length) {
                return this;
            }
            byte b11 = bArr[i11];
            if (b11 >= 65 && b11 <= 90) {
                byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
                Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
                bArrCopyOf[i11] = (byte) (b11 + 32);
                for (int i12 = i11 + 1; i12 < bArrCopyOf.length; i12++) {
                    byte b12 = bArrCopyOf[i12];
                    if (b12 >= 65 && b12 <= 90) {
                        bArrCopyOf[i12] = (byte) (b12 + 32);
                    }
                }
                return new k(bArrCopyOf);
            }
            i11++;
        }
    }

    public byte[] s() {
        byte[] bArr = this.f27201b;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
        return bArrCopyOf;
    }

    public final String t() {
        String str = this.f27203d;
        if (str != null) {
            return str;
        }
        byte[] bArrH = h();
        Intrinsics.checkNotNullParameter(bArrH, "<this>");
        String str2 = new String(bArrH, k50.a.f25818a);
        this.f27203d = str2;
        return str2;
    }

    /* JADX WARN: Code duplicated, block: B:179:0x01b6 A[EDGE_INSN: B:179:0x01b6->B:180:0x01b7 BREAK  A[LOOP:0: B:7:0x000e->B:241:0x000e]] */
    public String toString() {
        byte b11;
        int i11;
        byte[] bArr = this.f27201b;
        if (bArr.length == 0) {
            return "[size=0]";
        }
        int length = bArr.length;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        loop0: while (i12 < length) {
            byte b12 = bArr[i12];
            if (b12 < 0) {
                if ((b12 >> 5) != -2) {
                    if ((b12 >> 4) != -2) {
                        if ((b12 >> 3) != -2) {
                            if (i14 == 64) {
                                break;
                            }
                            i13 = -1;
                            break;
                        }
                        int i15 = i12 + 3;
                        if (length > i15) {
                            byte b13 = bArr[i12 + 1];
                            if ((b13 & MessagePack.Code.NIL) != 128) {
                                if (i14 == 64) {
                                    break;
                                }
                                i13 = -1;
                                break;
                            }
                            byte b14 = bArr[i12 + 2];
                            if ((b14 & MessagePack.Code.NIL) != 128) {
                                if (i14 == 64) {
                                    break;
                                }
                                i13 = -1;
                                break;
                            }
                            byte b15 = bArr[i15];
                            if ((b15 & MessagePack.Code.NIL) != 128) {
                                if (i14 == 64) {
                                    break;
                                }
                                i13 = -1;
                                break;
                            }
                            int i16 = (((b15 ^ 3678080) ^ (b14 << 6)) ^ (b13 << 12)) ^ (b12 << 18);
                            if (i16 <= 1114111) {
                                if (55296 <= i16 && i16 < 57344) {
                                    if (i14 == 64) {
                                        break;
                                    }
                                    i13 = -1;
                                    break;
                                }
                                if (i16 >= 65536) {
                                    i11 = i14 + 1;
                                    if (i14 == 64) {
                                        break;
                                    }
                                    if ((i16 != 10 && i16 != 13 && ((i16 >= 0 && i16 < 32) || (127 <= i16 && i16 < 160))) || i16 == 65533) {
                                        i13 = -1;
                                        break;
                                    }
                                    i13 += i16 < 65536 ? 1 : 2;
                                    i12 += 4;
                                    i14 = i11;
                                } else {
                                    if (i14 == 64) {
                                        break;
                                    }
                                    i13 = -1;
                                    break;
                                }
                            } else {
                                if (i14 == 64) {
                                    break;
                                }
                                i13 = -1;
                                break;
                            }
                        } else {
                            if (i14 == 64) {
                                break;
                            }
                            i13 = -1;
                            break;
                        }
                    } else {
                        int i17 = i12 + 2;
                        if (length > i17) {
                            byte b16 = bArr[i12 + 1];
                            if ((b16 & MessagePack.Code.NIL) != 128) {
                                if (i14 == 64) {
                                    break;
                                }
                                i13 = -1;
                                break;
                            }
                            byte b17 = bArr[i17];
                            if ((b17 & MessagePack.Code.NIL) != 128) {
                                if (i14 == 64) {
                                    break;
                                }
                                i13 = -1;
                                break;
                            }
                            int i18 = ((b17 ^ (-123008)) ^ (b16 << 6)) ^ (b12 << 12);
                            if (i18 >= 2048) {
                                if (55296 <= i18 && i18 < 57344) {
                                    if (i14 == 64) {
                                        break;
                                    }
                                    i13 = -1;
                                    break;
                                }
                                i11 = i14 + 1;
                                if (i14 == 64) {
                                    break;
                                }
                                if ((i18 != 10 && i18 != 13 && ((i18 >= 0 && i18 < 32) || (127 <= i18 && i18 < 160))) || i18 == 65533) {
                                    i13 = -1;
                                    break;
                                }
                                i13 += i18 < 65536 ? 1 : 2;
                                i12 += 3;
                                i14 = i11;
                            } else {
                                if (i14 == 64) {
                                    break;
                                }
                                i13 = -1;
                                break;
                            }
                        } else {
                            if (i14 == 64) {
                                break;
                            }
                            i13 = -1;
                            break;
                        }
                    }
                } else {
                    int i19 = i12 + 1;
                    if (length > i19) {
                        byte b18 = bArr[i19];
                        if ((b18 & MessagePack.Code.NIL) != 128) {
                            if (i14 == 64) {
                                break;
                            }
                            i13 = -1;
                            break;
                        }
                        int i21 = (b18 ^ 3968) ^ (b12 << 6);
                        if (i21 >= 128) {
                            i11 = i14 + 1;
                            if (i14 == 64) {
                                break;
                            }
                            if ((i21 != 10 && i21 != 13 && ((i21 >= 0 && i21 < 32) || (127 <= i21 && i21 < 160))) || i21 == 65533) {
                                i13 = -1;
                                break;
                            }
                            i13 += i21 < 65536 ? 1 : 2;
                            i12 += 2;
                            i14 = i11;
                        } else {
                            if (i14 == 64) {
                                break;
                            }
                            i13 = -1;
                            break;
                        }
                    } else {
                        if (i14 == 64) {
                            break;
                        }
                        i13 = -1;
                        break;
                    }
                }
            } else {
                int i22 = i14 + 1;
                if (i14 == 64) {
                    break;
                }
                if ((b12 == 10 || b12 == 13 || ((b12 < 0 || b12 >= 32) && (127 > b12 || b12 >= 160))) && b12 != 65533) {
                    i13 += b12 < 65536 ? 1 : 2;
                    i12++;
                    while (true) {
                        i14 = i22;
                        if (i12 < length && (b11 = bArr[i12]) >= 0) {
                            i12++;
                            i22 = i14 + 1;
                            if (i14 == 64) {
                                break loop0;
                            }
                            if ((b11 == 10 || b11 == 13 || ((b11 < 0 || b11 >= 32) && (127 > b11 || b11 >= 160))) && b11 != 65533) {
                                i13 += b11 < 65536 ? 1 : 2;
                            }
                        }
                    }
                }
                i13 = -1;
                break;
            }
        }
        if (i13 != -1) {
            String strT = t();
            String strSubstring = strT.substring(0, i13);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            String strD = k50.r.D(k50.r.D(k50.r.D(strSubstring, "\\", "\\\\"), "\n", "\\n"), "\r", "\\r");
            if (i13 >= strT.length()) {
                return df.f.g(']', "[text=", strD);
            }
            return "[size=" + bArr.length + " text=" + strD + "…]";
        }
        if (bArr.length <= 64) {
            return "[hex=" + e() + ']';
        }
        StringBuilder sb2 = new StringBuilder("[size=");
        sb2.append(bArr.length);
        sb2.append(" hex=");
        Intrinsics.checkNotNullParameter(this, "<this>");
        if (64 > bArr.length) {
            throw new IllegalArgumentException(k2.a.X(new StringBuilder("endIndex > length("), bArr.length, c4.f11940l).toString());
        }
        sb2.append((64 == bArr.length ? this : new k(fe.g(bArr, 0, 64))).e());
        sb2.append("…]");
        return sb2.toString();
    }

    public void u(h buffer, int i11) {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        Intrinsics.checkNotNullParameter(this, "<this>");
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        buffer.m277write(this.f27201b, 0, i11);
    }
}
