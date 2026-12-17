package e60;

import kotlin.jvm.internal.Intrinsics;
import na.jb;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class r1 implements a60.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final r1 f17880a = new r1();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final w0 f17881b = new w0("kotlin.uuid.Uuid", c60.d.f4116j);

    @Override // a60.a
    public final Object deserialize(d60.c decoder) {
        String string;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        String hexString = decoder.n();
        Intrinsics.checkNotNullParameter(hexString, "uuidString");
        int length = hexString.length();
        int i11 = 0;
        if (length == 32) {
            Intrinsics.checkNotNullParameter(hexString, "hexString");
            Intrinsics.checkNotNullParameter(hexString, "hexString");
            long j11 = 0;
            while (i11 < 16) {
                long j12 = j11 << 4;
                char cCharAt = hexString.charAt(i11);
                if ((cCharAt >>> '\b') == 0) {
                    long j13 = k50.d.f25834b[cCharAt];
                    if (j13 >= 0) {
                        j11 = j12 | j13;
                        i11++;
                    }
                }
                jb.b(i11, hexString, "a hexadecimal digit");
                throw null;
            }
            long j14 = 0;
            for (int i12 = 16; i12 < 32; i12++) {
                long j15 = j14 << 4;
                char cCharAt2 = hexString.charAt(i12);
                if ((cCharAt2 >>> '\b') == 0) {
                    long j16 = k50.d.f25834b[cCharAt2];
                    if (j16 >= 0) {
                        j14 = j15 | j16;
                    }
                }
                jb.b(i12, hexString, "a hexadecimal digit");
                throw null;
            }
            if (j11 != 0 || j14 != 0) {
                return new m50.a(j11, j14);
            }
        } else {
            if (length != 36) {
                StringBuilder sb2 = new StringBuilder("Expected either a 36-char string in the standard hex-and-dash UUID format or a 32-char hexadecimal string, but was \"");
                if (hexString.length() <= 64) {
                    string = hexString;
                } else {
                    StringBuilder sb3 = new StringBuilder();
                    Intrinsics.checkNotNull(hexString, "null cannot be cast to non-null type java.lang.String");
                    String strSubstring = hexString.substring(0, 64);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    sb3.append(strSubstring);
                    sb3.append("...");
                    string = sb3.toString();
                }
                sb2.append(string);
                sb2.append("\" of length ");
                sb2.append(hexString.length());
                throw new IllegalArgumentException(sb2.toString());
            }
            Intrinsics.checkNotNullParameter(hexString, "hexDashString");
            Intrinsics.checkNotNullParameter(hexString, "hexDashString");
            long j17 = 0;
            while (i11 < 8) {
                long j18 = j17 << 4;
                char cCharAt3 = hexString.charAt(i11);
                if ((cCharAt3 >>> '\b') == 0) {
                    long j19 = k50.d.f25834b[cCharAt3];
                    if (j19 >= 0) {
                        j17 = j18 | j19;
                        i11++;
                    }
                }
                jb.b(i11, hexString, "a hexadecimal digit");
                throw null;
            }
            if (hexString.charAt(8) != '-') {
                jb.b(8, hexString, "'-' (hyphen)");
                throw null;
            }
            long j21 = 0;
            for (int i13 = 9; i13 < 13; i13++) {
                long j22 = j21 << 4;
                char cCharAt4 = hexString.charAt(i13);
                if ((cCharAt4 >>> '\b') == 0) {
                    long j23 = k50.d.f25834b[cCharAt4];
                    if (j23 >= 0) {
                        j21 = j22 | j23;
                    }
                }
                jb.b(i13, hexString, "a hexadecimal digit");
                throw null;
            }
            if (hexString.charAt(13) != '-') {
                jb.b(13, hexString, "'-' (hyphen)");
                throw null;
            }
            long j24 = 0;
            for (int i14 = 14; i14 < 18; i14++) {
                long j25 = j24 << 4;
                char cCharAt5 = hexString.charAt(i14);
                if ((cCharAt5 >>> '\b') == 0) {
                    long j26 = k50.d.f25834b[cCharAt5];
                    if (j26 >= 0) {
                        j24 = j25 | j26;
                    }
                }
                jb.b(i14, hexString, "a hexadecimal digit");
                throw null;
            }
            if (hexString.charAt(18) != '-') {
                jb.b(18, hexString, "'-' (hyphen)");
                throw null;
            }
            long j27 = 0;
            for (int i15 = 19; i15 < 23; i15++) {
                long j28 = j27 << 4;
                char cCharAt6 = hexString.charAt(i15);
                if ((cCharAt6 >>> '\b') == 0) {
                    long j29 = k50.d.f25834b[cCharAt6];
                    if (j29 >= 0) {
                        j27 = j28 | j29;
                    }
                }
                jb.b(i15, hexString, "a hexadecimal digit");
                throw null;
            }
            if (hexString.charAt(23) != '-') {
                jb.b(23, hexString, "'-' (hyphen)");
                throw null;
            }
            long j31 = 0;
            for (int i16 = 24; i16 < 36; i16++) {
                long j32 = j31 << 4;
                char cCharAt7 = hexString.charAt(i16);
                if ((cCharAt7 >>> '\b') == 0) {
                    long j33 = k50.d.f25834b[cCharAt7];
                    if (j33 >= 0) {
                        j31 = j32 | j33;
                    }
                }
                jb.b(i16, hexString, "a hexadecimal digit");
                throw null;
            }
            long j34 = (j17 << 32) | (j21 << 16) | j24;
            long j35 = (j27 << 48) | j31;
            if (j34 != 0 || j35 != 0) {
                return new m50.a(j34, j35);
            }
        }
        return m50.a.f28494e;
    }

    @Override // a60.a
    public final c60.f getDescriptor() {
        return f17881b;
    }

    @Override // a60.a
    public final void serialize(d60.d encoder, Object obj) {
        m50.a value = (m50.a) obj;
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        encoder.D(value.toString());
    }
}
