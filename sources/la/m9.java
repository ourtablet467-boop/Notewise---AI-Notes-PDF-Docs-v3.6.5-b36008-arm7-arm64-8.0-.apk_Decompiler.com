package la;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class m9 {
    /* JADX WARN: Unreachable blocks removed: 7, instructions: 7 */
    public static String a(byte[] bArr) throws IOException {
        int iK;
        h4.f fVar = new h4.f(bArr, 1, (byte) 0);
        int i11 = fVar.f21781c;
        boolean z5 = false;
        while (!z5) {
            if (fVar.f21782d == i11) {
                fVar.f21783e = 0;
                iK = 0;
            } else {
                iK = fVar.k();
                fVar.f21783e = iK;
                if ((iK >>> 3) == 0) {
                    throw new IOException("Invalid tag: " + fVar.f21783e);
                }
            }
            if (iK == 0) {
                z5 = true;
            } else {
                if (iK == 18) {
                    int iK2 = fVar.k();
                    if (iK2 > 0) {
                        int i12 = fVar.f21782d;
                        if (iK2 <= i11 - i12) {
                            String str = new String(bArr, i12, iK2, StandardCharsets.UTF_8);
                            fVar.f21782d += iK2;
                            return str;
                        }
                    }
                    if (iK2 == 0) {
                        break;
                    }
                    if (iK2 <= 0) {
                        throw new IOException("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                    }
                    throw new IOException("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                }
                int i13 = iK & 7;
                if (i13 != 0) {
                    if (i13 == 1) {
                        fVar.r(8);
                    } else if (i13 == 2) {
                        fVar.r(fVar.k());
                    } else {
                        if (i13 != 5) {
                            throw new IOException(n2.q.g(iK, "Invalid wire type: "));
                        }
                        fVar.r(4);
                    }
                } else if (i11 - fVar.f21782d >= 10) {
                    int i14 = 0;
                    while (true) {
                        if (i14 >= 10) {
                            throw new IOException("CodedInputStream encountered a malformed varint.");
                        }
                        int i15 = fVar.f21782d;
                        fVar.f21782d = i15 + 1;
                        if (bArr[i15] >= 0) {
                            break;
                        }
                        i14++;
                    }
                } else {
                    int i16 = 0;
                    while (true) {
                        if (i16 >= 10) {
                            throw new IOException("CodedInputStream encountered a malformed varint.");
                        }
                        int i17 = fVar.f21782d;
                        if (i17 == i11) {
                            throw new IOException("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                        }
                        byte[] bArr2 = fVar.f21780b;
                        fVar.f21782d = i17 + 1;
                        if (bArr2[i17] >= 0) {
                            break;
                        }
                        i16++;
                    }
                }
            }
        }
        return "";
    }
}
