package l60;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import na.ee;
import na.eg;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f27150a = new g();

    public static final boolean a(byte[] a3, int i11, byte[] b11, int i12, int i13) {
        Intrinsics.checkNotNullParameter(a3, "a");
        Intrinsics.checkNotNullParameter(b11, "b");
        for (int i14 = 0; i14 < i13; i14++) {
            if (a3[i14 + i11] != b11[i14 + i12]) {
                return false;
            }
        }
        return true;
    }

    public static final d0 b(i0 i0Var) {
        Intrinsics.checkNotNullParameter(i0Var, "<this>");
        return new d0(i0Var);
    }

    public static final e0 c(k0 k0Var) {
        Intrinsics.checkNotNullParameter(k0Var, "<this>");
        return new e0(k0Var);
    }

    public static void d(long j11, h hVar, int i11, ArrayList arrayList, int i12, int i13, ArrayList arrayList2) {
        int i14;
        int i15;
        ArrayList arrayList3;
        long j12;
        int i16;
        int i17 = i11;
        ArrayList arrayList4 = arrayList;
        ArrayList arrayList5 = arrayList2;
        if (i12 >= i13) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        for (int i18 = i12; i18 < i13; i18++) {
            if (((k) arrayList4.get(i18)).d() < i17) {
                throw new IllegalArgumentException("Failed requirement.");
            }
        }
        k kVar = (k) arrayList.get(i12);
        k kVar2 = (k) arrayList4.get(i13 - 1);
        if (i17 == kVar.d()) {
            int iIntValue = ((Number) arrayList5.get(i12)).intValue();
            int i19 = i12 + 1;
            k kVar3 = (k) arrayList4.get(i19);
            i14 = i19;
            i15 = iIntValue;
            kVar = kVar3;
        } else {
            i14 = i12;
            i15 = -1;
        }
        if (kVar.i(i17) == kVar2.i(i17)) {
            int iMin = Math.min(kVar.d(), kVar2.d());
            int i21 = 0;
            for (int i22 = i17; i22 < iMin && kVar.i(i22) == kVar2.i(i22); i22++) {
                i21++;
            }
            long j13 = 4;
            long j14 = (hVar.f27197c / j13) + j11 + ((long) 2) + ((long) i21) + 1;
            hVar.Y0(-i21);
            hVar.Y0(i15);
            int i23 = i17 + i21;
            while (i17 < i23) {
                hVar.Y0(kVar.i(i17) & 255);
                i17++;
            }
            if (i14 + 1 == i13) {
                if (i23 != ((k) arrayList4.get(i14)).d()) {
                    throw new IllegalStateException("Check failed.");
                }
                hVar.Y0(((Number) arrayList5.get(i14)).intValue());
                return;
            } else {
                h hVar2 = new h();
                hVar.Y0(((int) ((hVar2.f27197c / j13) + j14)) * (-1));
                d(j14, hVar2, i23, arrayList4, i14, i13, arrayList5);
                hVar.U0(hVar2);
                return;
            }
        }
        int i24 = 1;
        for (int i25 = i14 + 1; i25 < i13; i25++) {
            if (((k) arrayList4.get(i25 - 1)).i(i17) != ((k) arrayList4.get(i25)).i(i17)) {
                i24++;
            }
        }
        long j15 = 4;
        long j16 = (hVar.f27197c / j15) + j11 + ((long) 2) + ((long) (i24 * 2));
        hVar.Y0(i24);
        hVar.Y0(i15);
        for (int i26 = i14; i26 < i13; i26++) {
            int i27 = ((k) arrayList4.get(i26)).i(i17);
            if (i26 == i14 || i27 != ((k) arrayList4.get(i26 - 1)).i(i17)) {
                hVar.Y0(i27 & 255);
            }
        }
        h hVar3 = new h();
        int i28 = i14;
        while (i28 < i13) {
            byte bI = ((k) arrayList4.get(i28)).i(i17);
            int i29 = i28 + 1;
            int i31 = i29;
            while (true) {
                if (i31 >= i13) {
                    i31 = i13;
                    break;
                } else if (bI != ((k) arrayList4.get(i31)).i(i17)) {
                    break;
                } else {
                    i31++;
                }
            }
            if (i29 == i31 && i17 + 1 == ((k) arrayList4.get(i28)).d()) {
                hVar.Y0(((Number) arrayList5.get(i28)).intValue());
                arrayList3 = arrayList5;
                j12 = j16;
                i16 = i31;
            } else {
                hVar.Y0(((int) ((hVar3.f27197c / j15) + j16)) * (-1));
                arrayList3 = arrayList5;
                j12 = j16;
                i16 = i31;
                d(j12, hVar3, i17 + 1, arrayList, i28, i16, arrayList3);
                arrayList4 = arrayList;
            }
            j16 = j12;
            i28 = i16;
            arrayList5 = arrayList3;
        }
        hVar.U0(hVar3);
    }

    public static final void e(long j11, long j12, long j13) {
        if ((j12 | j13) < 0 || j12 > j11 || j11 - j12 < j13) {
            StringBuilder sbG = xt.c.g(j11, "size=", " offset=");
            sbG.append(j12);
            sbG.append(" byteCount=");
            sbG.append(j13);
            throw new ArrayIndexOutOfBoundsException(sbG.toString());
        }
    }

    public static x f(k... byteStrings) {
        int i11;
        Intrinsics.checkNotNullParameter(byteStrings, "byteStrings");
        if (byteStrings.length == 0) {
            return new x(new k[0], new int[]{0, -1});
        }
        Intrinsics.checkNotNullParameter(byteStrings, "<this>");
        Intrinsics.checkNotNullParameter(byteStrings, "<this>");
        ArrayList arrayList = new ArrayList(new p40.g(byteStrings, false));
        p40.m.j(arrayList);
        int size = arrayList.size();
        ArrayList arrayList2 = new ArrayList(size);
        for (int i12 = 0; i12 < size; i12++) {
            arrayList2.add(-1);
        }
        int length = byteStrings.length;
        int i13 = 0;
        int i14 = 0;
        while (i13 < length) {
            k kVar = byteStrings[i13];
            int i15 = i14 + 1;
            int size2 = arrayList.size();
            Intrinsics.checkNotNullParameter(arrayList, "<this>");
            int size3 = arrayList.size();
            if (size2 < 0) {
                throw new IllegalArgumentException(a2.b.f(size2, "fromIndex (0) is greater than toIndex (", ")."));
            }
            if (size2 > size3) {
                throw new IndexOutOfBoundsException("toIndex (" + size2 + ") is greater than size (" + size3 + ").");
            }
            int i16 = size2 - 1;
            int i17 = 0;
            while (true) {
                if (i17 > i16) {
                    i11 = -(i17 + 1);
                    break;
                }
                i11 = (i17 + i16) >>> 1;
                int iA = eg.a((Comparable) arrayList.get(i11), kVar);
                if (iA >= 0) {
                    if (iA <= 0) {
                        break;
                    }
                    i16 = i11 - 1;
                } else {
                    i17 = i11 + 1;
                }
            }
            arrayList2.set(i11, Integer.valueOf(i14));
            i13++;
            i14 = i15;
        }
        if (((k) arrayList.get(0)).d() <= 0) {
            throw new IllegalArgumentException("the empty byte string is not a supported option");
        }
        int i18 = 0;
        while (i18 < arrayList.size()) {
            k kVar2 = (k) arrayList.get(i18);
            int i19 = i18 + 1;
            int i21 = i19;
            while (i21 < arrayList.size()) {
                k kVar3 = (k) arrayList.get(i21);
                if (!kVar3.n(kVar2)) {
                    break;
                }
                if (kVar3.d() == kVar2.d()) {
                    throw new IllegalArgumentException(("duplicate option: " + kVar3).toString());
                }
                if (((Number) arrayList2.get(i21)).intValue() > ((Number) arrayList2.get(i18)).intValue()) {
                    arrayList.remove(i21);
                    ((Number) arrayList2.remove(i21)).intValue();
                } else {
                    i21++;
                }
            }
            i18 = i19;
        }
        h hVar = new h();
        d(0L, hVar, 0, arrayList, 0, arrayList.size(), arrayList2);
        int i22 = (int) (hVar.f27197c / ((long) 4));
        int[] iArr = new int[i22];
        for (int i23 = 0; i23 < i22; i23++) {
            iArr[i23] = hVar.readInt();
        }
        Object[] objArrCopyOf = Arrays.copyOf(byteStrings, byteStrings.length);
        Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(...)");
        return new x((k[]) objArrCopyOf, iArr);
    }

    public static final int g(int i11) {
        return ((i11 & 255) << 24) | (((-16777216) & i11) >>> 24) | ((16711680 & i11) >>> 8) | ((65280 & i11) << 8);
    }

    public static final long h(long j11) {
        return ((j11 & 255) << 56) | (((-72057594037927936L) & j11) >>> 56) | ((71776119061217280L & j11) >>> 40) | ((280375465082880L & j11) >>> 24) | ((1095216660480L & j11) >>> 8) | ((4278190080L & j11) << 8) | ((16711680 & j11) << 24) | ((65280 & j11) << 40);
    }

    public static final d i(Socket socket) throws IOException {
        Intrinsics.checkNotNullParameter(socket, "<this>");
        m60.i iVar = new m60.i(socket);
        OutputStream outputStream = socket.getOutputStream();
        Intrinsics.checkNotNullExpressionValue(outputStream, "getOutputStream(...)");
        y sink = new y(outputStream, iVar);
        Intrinsics.checkNotNullParameter(sink, "sink");
        return new d(iVar, sink);
    }

    public static long j(String str) {
        int i11;
        int length = str.length();
        Intrinsics.checkNotNullParameter(str, "<this>");
        if (length < 0) {
            throw new IllegalArgumentException(a2.b.e(length, "endIndex < beginIndex: ", 0, " < ").toString());
        }
        if (length > str.length()) {
            StringBuilder sbM = a2.b.m(length, "endIndex > string.length: ", " > ");
            sbM.append(str.length());
            throw new IllegalArgumentException(sbM.toString().toString());
        }
        long j11 = 0;
        int i12 = 0;
        while (i12 < length) {
            char cCharAt = str.charAt(i12);
            if (cCharAt < 128) {
                j11++;
            } else {
                if (cCharAt < 2048) {
                    i11 = 2;
                } else if (cCharAt < 55296 || cCharAt > 57343) {
                    i11 = 3;
                } else {
                    int i13 = i12 + 1;
                    char cCharAt2 = i13 < length ? str.charAt(i13) : (char) 0;
                    if (cCharAt > 56319 || cCharAt2 < 56320 || cCharAt2 > 57343) {
                        j11++;
                        i12 = i13;
                    } else {
                        j11 += (long) 4;
                        i12 += 2;
                    }
                }
                j11 += (long) i11;
            }
            i12++;
        }
        return j11;
    }

    public static final e k(InputStream inputStream) {
        Intrinsics.checkNotNullParameter(inputStream, "<this>");
        return new e(inputStream, new m0());
    }

    public static final e l(Socket socket) throws IOException {
        Intrinsics.checkNotNullParameter(socket, "<this>");
        m60.i iVar = new m60.i(socket);
        InputStream inputStream = socket.getInputStream();
        Intrinsics.checkNotNullExpressionValue(inputStream, "getInputStream(...)");
        e source = new e(inputStream, iVar);
        Intrinsics.checkNotNullParameter(source, "source");
        return new e(iVar, source);
    }

    public static final String m(byte b11) {
        char[] cArr = m60.b.f28506a;
        char[] cArr2 = {cArr[(b11 >> 4) & 15], cArr[b11 & 15]};
        Intrinsics.checkNotNullParameter(cArr2, "<this>");
        return new String(cArr2);
    }

    public static final String n(int i11) {
        if (i11 == 0) {
            return "0";
        }
        char[] cArr = m60.b.f28506a;
        int i12 = 0;
        char[] cArr2 = {cArr[(i11 >> 28) & 15], cArr[(i11 >> 24) & 15], cArr[(i11 >> 20) & 15], cArr[(i11 >> 16) & 15], cArr[(i11 >> 12) & 15], cArr[(i11 >> 8) & 15], cArr[(i11 >> 4) & 15], cArr[i11 & 15]};
        while (i12 < 8 && cArr2[i12] == '0') {
            i12++;
        }
        Intrinsics.checkNotNullParameter(cArr2, "<this>");
        ee.a(i12, 8, 8);
        return new String(cArr2, i12, 8 - i12);
    }
}
