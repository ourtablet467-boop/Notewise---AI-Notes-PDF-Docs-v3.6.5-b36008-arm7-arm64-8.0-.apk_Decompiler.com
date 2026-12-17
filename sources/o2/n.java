package o2;

import com.google.android.gms.internal.mlkit_vision_digital_ink.lw;
import com.google.android.gms.internal.mlkit_vision_digital_ink.nw;
import java.lang.reflect.Array;
import java.math.RoundingMode;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Objects;
import kotlin.jvm.internal.ByteCompanionObject;
import lo.e0;
import na.wh;
import org.msgpack.core.MessagePack;
import uc.c1;
import uc.d1;
import uc.f1;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f31400a = {0, 0, 0, 1};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float[] f31401b = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 2.1818182f, 1.8181819f, 2.909091f, 2.4242425f, 1.6363636f, 1.3636364f, 1.939394f, 1.6161616f, 1.3333334f, 1.5f, 2.0f};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f31402c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static int[] f31403d = new int[10];

    public static ArrayList a(byte[] bArr) {
        long j11 = (((long) (((bArr[11] & MessagePack.Code.EXT_TIMESTAMP) << 8) | (bArr[10] & MessagePack.Code.EXT_TIMESTAMP))) * 1000000000) / 48000;
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(bArr);
        arrayList.add(ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong(j11).array());
        arrayList.add(ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong(80000000L).array());
        return arrayList;
    }

    public static void b(boolean[] zArr) {
        zArr[0] = false;
        zArr[1] = false;
        zArr[2] = false;
    }

    /* JADX WARN: Code duplicated, block: B:57:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:80:0x00f4  */
    public static int c(byte[] bArr, int i11, int i12, boolean[] zArr) {
        boolean z5;
        boolean z11;
        int i13 = i12 - i11;
        boolean z12 = false;
        tc.b.q(i13 >= 0);
        if (i13 == 0) {
            return i12;
        }
        if (zArr[0]) {
            b(zArr);
            return i11 - 3;
        }
        if (i13 > 1 && zArr[1] && bArr[i11] == 1) {
            b(zArr);
            return i11 - 2;
        }
        if (i13 > 2 && zArr[2] && bArr[i11] == 0 && bArr[i11 + 1] == 1) {
            b(zArr);
            return i11 - 1;
        }
        int i14 = i12 - 1;
        int i15 = i11 + 2;
        while (i15 < i14) {
            byte b11 = bArr[i15];
            if ((b11 & 254) == 0) {
                int i16 = i15 - 2;
                if (bArr[i16] == 0 && bArr[i15 - 1] == 0 && b11 == 1) {
                    b(zArr);
                    return i16;
                }
                i15 -= 2;
            }
            i15 += 3;
        }
        if (i13 > 2) {
            if (bArr[i12 - 3] == 0 && bArr[i12 - 2] == 0 && bArr[i14] == 1) {
                z5 = true;
            } else {
                z5 = false;
            }
        } else if (i13 == 2) {
            if (zArr[2] && bArr[i12 - 2] == 0 && bArr[i14] == 1) {
                z5 = true;
            } else {
                z5 = false;
            }
        } else if (zArr[1] && bArr[i14] == 1) {
            z5 = true;
        } else {
            z5 = false;
        }
        zArr[0] = z5;
        if (i13 > 1) {
            if (bArr[i12 - 2] == 0 && bArr[i14] == 0) {
                z11 = true;
            } else {
                z11 = false;
            }
        } else if (zArr[2] && bArr[i14] == 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        zArr[1] = z11;
        if (bArr[i14] == 0) {
            z12 = true;
        }
        zArr[2] = z12;
        return i12;
    }

    public static String d(k2.t tVar) {
        String str = tVar.f25634o;
        String str2 = tVar.k;
        if (Objects.equals(str, "video/dolby-vision") && str2 != null) {
            if (str2.startsWith("dva1") || str2.startsWith("dvav")) {
                return "video/avc";
            }
            if (!str2.startsWith("dvh1")) {
                if (str2.startsWith("dvhe")) {
                }
            }
            return "video/hevc";
        }
        return tVar.f25634o;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0026  */
    /* JADX WARN: Code duplicated, block: B:14:0x002d  */
    /* JADX WARN: Code duplicated, block: B:16:0x0036  */
    /* JADX WARN: Code duplicated, block: B:17:0x003d  */
    /* JADX WARN: Code duplicated, block: B:19:0x0040  */
    /* JADX WARN: Code duplicated, block: B:20:0x0046  */
    public static long e(byte b11, byte b12) {
        int i11;
        int i12;
        int i13;
        int i14;
        int i15 = b11 & MessagePack.Code.EXT_TIMESTAMP;
        int i16 = b11 & 3;
        if (i16 != 0) {
            i11 = 2;
            if (i16 != 1 && i16 != 2) {
                i11 = b12 & 63;
            }
            i12 = i15 >> 3;
            i13 = i12 & 3;
            if (i12 >= 16) {
                i14 = 2500 << i13;
            } else if (i12 >= 12) {
                i14 = 10000 << (i12 & 1);
            } else if (i13 == 3) {
                i14 = 60000;
            } else {
                i14 = 10000 << i13;
            }
            return ((long) i11) * ((long) i14);
        }
        i11 = 1;
        i12 = i15 >> 3;
        i13 = i12 & 3;
        if (i12 >= 16) {
            i14 = 2500 << i13;
        } else if (i12 >= 12) {
            i14 = 10000 << (i12 & 1);
        } else if (i13 == 3) {
            i14 = 60000;
        } else {
            i14 = 10000 << i13;
        }
        return ((long) i11) * ((long) i14);
    }

    public static boolean f(byte[] bArr, int i11, k2.t tVar) {
        aa.c cVarH;
        int i12;
        int i13;
        if (Objects.equals(tVar.f25634o, "video/avc")) {
            byte b11 = bArr[4];
            if (((b11 & 96) >> 5) == 0 && ((i13 = b11 & 31) == 1 || i13 == 9 || i13 == 14)) {
                return false;
            }
        } else if (Objects.equals(tVar.f25634o, "video/hevc") && ((i12 = (cVarH = h(new r(bArr, 4, i11 + 4))).f243a) == 35 || (i12 <= 14 && i12 % 2 == 0 && cVarH.f245c == tVar.F - 1))) {
            return false;
        }
        return true;
    }

    public static int g(k2.t tVar) {
        String strD = d(tVar);
        if (Objects.equals(strD, "video/avc")) {
            return 1;
        }
        return (Objects.equals(strD, "video/hevc") || Objects.equals(strD, "video/vvc")) ? 2 : 0;
    }

    public static aa.c h(r rVar) {
        rVar.i();
        return new aa.c(rVar.e(6), rVar.e(6), rVar.e(3) - 1);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0067  */
    /* JADX WARN: Code duplicated, block: B:23:0x006d  */
    /* JADX WARN: Code duplicated, block: B:26:0x0075  */
    /* JADX WARN: Code duplicated, block: B:30:0x007f  */
    /* JADX WARN: Code duplicated, block: B:39:0x0077 A[SYNTHETIC] */
    public static h i(r rVar, boolean z5, int i11, h hVar) {
        int[] iArr;
        int i12;
        boolean z11;
        int i13;
        int i14;
        boolean zD;
        int iE;
        int i15;
        int i16;
        int[] iArr2 = new int[6];
        if (!z5) {
            if (hVar != null) {
                int i17 = hVar.f31354a;
                zD = hVar.f31355b;
                iE = hVar.f31356c;
                i15 = hVar.f31357d;
                iArr2 = hVar.f31358e;
                i12 = i17;
            } else {
                iArr = iArr2;
                i12 = 0;
                z11 = false;
                i13 = 0;
                i14 = 0;
            }
            int iE2 = rVar.e(8);
            i16 = 0;
            for (int i18 = 0; i18 < i11; i18++) {
                if (rVar.d()) {
                    i16 += 88;
                }
                if (rVar.d()) {
                    i16 += 8;
                }
            }
            rVar.j(i16);
            if (i11 > 0) {
                rVar.j((8 - i11) * 2);
            }
            return new h(i12, z11, i13, i14, iArr, iE2);
        }
        int iE3 = rVar.e(2);
        zD = rVar.d();
        iE = rVar.e(5);
        i15 = 0;
        for (int i19 = 0; i19 < 32; i19++) {
            if (rVar.d()) {
                i15 |= 1 << i19;
            }
        }
        for (int i21 = 0; i21 < 6; i21++) {
            iArr2[i21] = rVar.e(8);
        }
        i12 = iE3;
        iArr = iArr2;
        z11 = zD;
        i13 = iE;
        i14 = i15;
        int iE4 = rVar.e(8);
        i16 = 0;
        while (i18 < i11) {
            if (rVar.d()) {
                i16 += 88;
            }
            if (rVar.d()) {
                i16 += 8;
            }
        }
        rVar.j(i16);
        if (i11 > 0) {
            rVar.j((8 - i11) * 2);
        }
        return new h(i12, z11, i13, i14, iArr, iE4);
    }

    public static aa.k j(byte[] bArr, int i11, int i12) {
        byte b11;
        int i13 = i11 + 2;
        int i14 = i12 - 1;
        while (true) {
            b11 = bArr[i14];
            if (b11 != 0 || i14 <= i13) {
                break;
            }
            i14--;
        }
        if (b11 != 0 && i14 > i13) {
            r rVar = new r(bArr, i13, i14 + 1);
            while (true) {
                if (!rVar.b(16)) {
                    break;
                }
                int iE = rVar.e(8);
                int i15 = 0;
                while (iE == 255) {
                    i15 += 255;
                    iE = rVar.e(8);
                }
                int i16 = i15 + iE;
                int iE2 = rVar.e(8);
                int i17 = 0;
                while (iE2 == 255) {
                    i17 += 255;
                    iE2 = rVar.e(8);
                }
                int i18 = i17 + iE2;
                if (i18 == 0) {
                    break;
                }
                if (rVar.b(i18)) {
                    if (i16 == 176) {
                        int iF = rVar.f();
                        boolean zD = rVar.d();
                        int iF2 = zD ? rVar.f() : 0;
                        int iF3 = rVar.f();
                        int iF4 = -1;
                        for (int i19 = 0; i19 <= iF3; i19++) {
                            iF4 = rVar.f();
                            rVar.f();
                            int iE3 = rVar.e(6);
                            if (iE3 != 63) {
                                rVar.e(iE3 == 0 ? Math.max(0, iF - 30) : Math.max(0, (iE3 + iF) - 31));
                                if (zD) {
                                    int iE4 = rVar.e(6);
                                    if (iE4 != 63) {
                                        rVar.e(iE4 == 0 ? Math.max(0, iF2 - 30) : Math.max(0, (iE4 + iF2) - 31));
                                    }
                                }
                                if (rVar.d()) {
                                    rVar.j(10);
                                }
                            }
                        }
                        return new aa.k(iF4, 9, (byte) 0);
                    }
                    rVar.j(i18 * 8);
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0050  */
    /* JADX WARN: Code duplicated, block: B:202:0x03f5  */
    /* JADX WARN: Code duplicated, block: B:36:0x00c4  */
    public static j k(byte[] bArr, int i11, int i12, e0 e0Var) {
        int i13;
        int i14;
        int i15;
        int i16;
        int iF;
        int i17;
        int iF2;
        int i18;
        int i19;
        int iMax;
        int i21;
        int i22;
        int i23;
        int iF3;
        int iG;
        int i24;
        nw nwVar;
        lw lwVar;
        aa.c cVarH = h(new r(bArr, i11, i12));
        r rVar = new r(bArr, i11 + 2, i12);
        int i25 = 4;
        rVar.j(4);
        int iE = rVar.e(3);
        int i26 = cVarH.f244b;
        boolean z5 = i26 != 0 && iE == 7;
        if (e0Var != null) {
            f1 f1Var = (f1) e0Var.f27895e;
            if (f1Var.isEmpty()) {
                i13 = 0;
            } else {
                i13 = ((g) f1Var.get(Math.min(i26, f1Var.size() - 1))).f31352a;
            }
        } else {
            i13 = 0;
        }
        h hVarI = null;
        if (!z5) {
            rVar.i();
            hVarI = i(rVar, true, iE, null);
        } else if (e0Var != null) {
            wh whVar = (wh) e0Var.f27894d;
            int[] iArr = (int[]) whVar.f30605d;
            f1 f1Var2 = (f1) whVar.f30604c;
            int i27 = iArr[i13];
            if (f1Var2.size() > i27) {
                hVarI = (h) f1Var2.get(i27);
            }
        }
        rVar.f();
        if (z5) {
            int iE2 = rVar.d() ? rVar.e(8) : -1;
            if (e0Var == null || (lwVar = (lw) e0Var.f27896f) == null) {
                iF = 0;
                iF2 = 0;
                i17 = 0;
                i19 = 0;
                i16 = 0;
                i18 = 0;
            } else {
                f1 f1Var3 = (f1) lwVar.f7618c;
                if (iE2 == -1) {
                    iE2 = ((int[]) lwVar.f7619d)[i13];
                }
                if (iE2 == -1 || f1Var3.size() <= iE2) {
                    iF = 0;
                    iF2 = 0;
                    i17 = 0;
                    i19 = 0;
                    i16 = 0;
                    i18 = 0;
                } else {
                    i iVar = (i) f1Var3.get(iE2);
                    int i28 = iVar.f31360a;
                    i17 = iVar.f31363d;
                    int i29 = iVar.f31364e;
                    iF = iVar.f31361b;
                    iF2 = iVar.f31362c;
                    i16 = i29;
                    i18 = i16;
                    i19 = i17;
                }
            }
        } else {
            int iF4 = rVar.f();
            if (iF4 == 3) {
                rVar.i();
            }
            int iF5 = rVar.f();
            int iF6 = rVar.f();
            if (rVar.d()) {
                int iF7 = rVar.f();
                int iF8 = rVar.f();
                int iF9 = rVar.f();
                int iF10 = rVar.f();
                i14 = iF5 - ((iF7 + iF8) * ((iF4 == 1 || iF4 == 2) ? 2 : 1));
                i15 = iF6 - ((iF9 + iF10) * (iF4 == 1 ? 2 : 1));
            } else {
                i14 = iF5;
                i15 = iF6;
            }
            i16 = i15;
            iF = rVar.f();
            i17 = i14;
            iF2 = rVar.f();
            i18 = iF6;
            i19 = iF5;
        }
        int iF11 = rVar.f();
        if (z5) {
            iMax = -1;
        } else {
            iMax = -1;
            for (int i31 = rVar.d() ? 0 : iE; i31 <= iE; i31++) {
                rVar.f();
                iMax = Math.max(rVar.f(), iMax);
                rVar.f();
            }
        }
        rVar.f();
        rVar.f();
        rVar.f();
        rVar.f();
        rVar.f();
        rVar.f();
        if (rVar.d()) {
            int i32 = 6;
            if (z5 ? rVar.d() : false) {
                rVar.j(6);
            } else if (rVar.d()) {
                int i33 = 0;
                while (i33 < i25) {
                    int i34 = 0;
                    while (i34 < i32) {
                        if (rVar.d()) {
                            int iMin = Math.min(64, 1 << ((i33 << 1) + 4));
                            if (i33 > 1) {
                                rVar.g();
                            }
                            for (int i35 = 0; i35 < iMin; i35++) {
                                rVar.g();
                            }
                        } else {
                            rVar.f();
                        }
                        i34 += i33 == 3 ? 3 : 1;
                        i32 = 6;
                    }
                    i33++;
                    i25 = 4;
                    i32 = 6;
                }
            }
        }
        rVar.j(2);
        if (rVar.d()) {
            rVar.j(8);
            rVar.f();
            rVar.f();
            rVar.i();
        }
        int iF12 = rVar.f();
        int[] iArr2 = new int[0];
        int[] iArrCopyOf = new int[0];
        int i36 = 0;
        int iF13 = -1;
        int i37 = -1;
        while (i36 < iF12) {
            if (i36 == 0 || !rVar.d()) {
                int iF14 = rVar.f();
                iF13 = rVar.f();
                int[] iArr3 = new int[iF14];
                int i38 = 0;
                while (i38 < iF14) {
                    iArr3[i38] = (i38 > 0 ? iArr3[i38 - 1] : 0) - (rVar.f() + 1);
                    rVar.i();
                    i38++;
                }
                int[] iArr4 = new int[iF13];
                int i39 = 0;
                while (i39 < iF13) {
                    iArr4[i39] = rVar.f() + 1 + (i39 > 0 ? iArr4[i39 - 1] : 0);
                    rVar.i();
                    i39++;
                }
                i37 = iF14;
                iArr2 = iArr3;
                iArrCopyOf = iArr4;
            } else {
                int i41 = i37 + iF13;
                int iF15 = (1 - ((rVar.d() ? 1 : 0) * 2)) * (rVar.f() + 1);
                int i42 = i41 + 1;
                boolean[] zArr = new boolean[i42];
                for (int i43 = 0; i43 <= i41; i43++) {
                    if (rVar.d()) {
                        zArr[i43] = true;
                    } else {
                        zArr[i43] = rVar.d();
                    }
                }
                int[] iArr5 = new int[i42];
                int[] iArr6 = new int[i42];
                int i44 = 0;
                for (int i45 = iF13 - 1; i45 >= 0; i45--) {
                    int i46 = iArrCopyOf[i45] + iF15;
                    if (i46 < 0 && zArr[i37 + i45]) {
                        iArr5[i44] = i46;
                        i44++;
                    }
                }
                if (iF15 < 0 && zArr[i41]) {
                    iArr5[i44] = iF15;
                    i44++;
                }
                int i47 = i44;
                int[] iArr7 = iArr2;
                for (int i48 = 0; i48 < i37; i48++) {
                    int i49 = iArr7[i48] + iF15;
                    if (i49 < 0 && zArr[i48]) {
                        iArr5[i47] = i49;
                        i47++;
                    }
                }
                int[] iArrCopyOf2 = Arrays.copyOf(iArr5, i47);
                int i51 = 0;
                for (int i52 = i37 - 1; i52 >= 0; i52--) {
                    int i53 = iArr7[i52] + iF15;
                    if (i53 > 0 && zArr[i52]) {
                        iArr6[i51] = i53;
                        i51++;
                    }
                }
                if (iF15 > 0 && zArr[i41]) {
                    iArr6[i51] = iF15;
                    i51++;
                }
                int i54 = i47;
                int i55 = i51;
                for (int i56 = 0; i56 < iF13; i56++) {
                    int i57 = iArrCopyOf[i56] + iF15;
                    if (i57 > 0 && zArr[i37 + i56]) {
                        iArr6[i55] = i57;
                        i55++;
                    }
                }
                iArrCopyOf = Arrays.copyOf(iArr6, i55);
                iF13 = i55;
                i37 = i54;
                iArr2 = iArrCopyOf2;
            }
            i36++;
            iF12 = iF12;
            i13 = i13;
        }
        int i58 = i13;
        if (rVar.d()) {
            int iF16 = rVar.f();
            for (int i59 = 0; i59 < iF16; i59++) {
                rVar.j(iF11 + 5);
            }
        }
        rVar.j(2);
        float f10 = 1.0f;
        if (rVar.d()) {
            if (rVar.d()) {
                int iE3 = rVar.e(8);
                if (iE3 == 255) {
                    int iE4 = rVar.e(16);
                    int iE5 = rVar.e(16);
                    if (iE4 != 0 && iE5 != 0) {
                        f10 = iE4 / iE5;
                    }
                } else if (iE3 < 17) {
                    f10 = f31401b[iE3];
                } else {
                    k2.a.c0(iE3, "Unexpected aspect_ratio_idc value: ");
                }
            }
            if (rVar.d()) {
                rVar.i();
            }
            if (rVar.d()) {
                rVar.j(3);
                i24 = rVar.d() ? 1 : 2;
                if (rVar.d()) {
                    int iE6 = rVar.e(8);
                    int iE7 = rVar.e(8);
                    rVar.j(8);
                    iF3 = k2.j.f(iE6);
                    iG = k2.j.g(iE7);
                } else {
                    iF3 = -1;
                    iG = -1;
                }
            } else if (e0Var == null || (nwVar = (nw) e0Var.f27893c) == null) {
                iF3 = -1;
                iG = -1;
                i24 = -1;
            } else {
                f1 f1Var4 = (f1) nwVar.f7724c;
                int i61 = ((int[]) nwVar.f7725d)[i58];
                if (f1Var4.size() > i61) {
                    k kVar = (k) f1Var4.get(i61);
                    int i62 = kVar.f31377a;
                    int i63 = kVar.f31378b;
                    iG = kVar.f31379c;
                    iF3 = i62;
                    i24 = i63;
                } else {
                    iF3 = -1;
                    iG = -1;
                    i24 = -1;
                }
            }
            if (rVar.d()) {
                rVar.f();
                rVar.f();
            }
            rVar.i();
            if (rVar.d()) {
                i16 *= 2;
            }
            i21 = iF3;
            i23 = iG;
            i22 = i24;
        } else {
            i21 = -1;
            i22 = -1;
            i23 = -1;
        }
        return new j(iE, hVarI, iF, iF2, i17, i16, i19, i18, f10, iMax, i21, i22, i23);
    }

    /* JADX WARN: Code duplicated, block: B:475:0x017f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:0x0137  */
    /* JADX WARN: Code duplicated, block: B:62:0x013d  */
    /* JADX WARN: Code duplicated, block: B:64:0x0143  */
    /* JADX WARN: Code duplicated, block: B:65:0x014b  */
    /* JADX WARN: Code duplicated, block: B:67:0x0151  */
    /* JADX WARN: Code duplicated, block: B:69:0x015e  */
    /* JADX WARN: Code duplicated, block: B:72:0x016b  */
    /* JADX WARN: Code duplicated, block: B:74:0x0171  */
    /* JADX WARN: Code duplicated, block: B:76:0x0179  */
    /* JADX WARN: Multi-variable type inference failed */
    public static e0 l(byte[] bArr, int i11, int i12) {
        int[] iArr;
        nw nwVar;
        int iE;
        int iE2;
        int iE3;
        int i13;
        f1 f1Var;
        boolean[][] zArr;
        int i14;
        boolean[][] zArr2;
        int[] iArr2;
        int[] iArr3;
        boolean z5;
        int i15;
        boolean zD;
        int i16;
        int i17;
        int i18;
        boolean zD2;
        boolean zD3;
        int iF;
        int i19;
        int i21;
        int i22;
        boolean z11;
        boolean z12;
        r rVar = new r(bArr, i11, i12);
        h(rVar);
        rVar.j(4);
        boolean zD4 = rVar.d();
        boolean zD5 = rVar.d();
        int iE4 = rVar.e(6);
        int i23 = iE4 + 1;
        int iE5 = rVar.e(3);
        rVar.j(17);
        h hVarI = i(rVar, true, iE5, null);
        for (int i24 = rVar.d() ? 0 : iE5; i24 <= iE5; i24++) {
            rVar.f();
            rVar.f();
            rVar.f();
        }
        int iE6 = rVar.e(6);
        int iF2 = rVar.f() + 1;
        int i25 = f1.f41183c;
        int i26 = 6;
        wh whVar = new wh(new d1(hVarI), new int[1]);
        boolean z13 = i23 >= 2 && iF2 >= 2;
        boolean z14 = zD4 && zD5;
        int i27 = iE6 + 1;
        boolean z15 = i27 >= i23;
        if (!z13 || !z14 || !z15) {
            return new e0((f1) null, whVar, (lw) null, (nw) null);
        }
        Class cls = Integer.TYPE;
        int[][] iArr4 = (int[][]) Array.newInstance((Class<?>) cls, iF2, i27);
        int i28 = 1;
        int[] iArr5 = new int[iF2];
        int[] iArr6 = new int[iF2];
        iArr4[0][0] = 0;
        iArr5[0] = 1;
        iArr6[0] = 0;
        for (int i29 = 1; i29 < iF2; i29++) {
            int i31 = 0;
            for (int i32 = 0; i32 <= iE6; i32++) {
                if (rVar.d()) {
                    iArr4[i29][i31] = i32;
                    iArr6[i29] = i32;
                    i31++;
                }
                iArr5[i29] = i31;
            }
        }
        if (rVar.d()) {
            rVar.j(64);
            if (rVar.d()) {
                rVar.f();
            }
            int iF3 = rVar.f();
            int i33 = 0;
            while (i33 < iF3) {
                rVar.f();
                if (i33 == 0 || rVar.d()) {
                    boolean zD6 = rVar.d();
                    boolean zD7 = rVar.d();
                    z12 = zD6;
                    z11 = zD7;
                    if (zD6 || zD7) {
                        zD = rVar.d();
                        if (zD) {
                            rVar.j(19);
                        }
                        rVar.j(8);
                        if (zD) {
                            rVar.j(4);
                        }
                        rVar.j(15);
                        i17 = zD6;
                        i16 = zD7;
                    }
                    i18 = 0;
                    while (i18 <= iE5) {
                        zD2 = rVar.d();
                        if (!zD2) {
                            zD2 = rVar.d();
                        }
                        if (zD2) {
                            rVar.f();
                            zD3 = false;
                        } else {
                            zD3 = rVar.d();
                        }
                        if (zD3) {
                            iF = 0;
                        } else {
                            iF = rVar.f();
                        }
                        int[][] iArr7 = iArr4;
                        i19 = i17 + i16;
                        int[] iArr8 = iArr6;
                        i21 = 0;
                        while (i21 < i19) {
                            int i34 = i19;
                            for (i22 = 0; i22 <= iF; i22++) {
                                rVar.f();
                                rVar.f();
                                if (zD) {
                                    rVar.f();
                                    rVar.f();
                                }
                                rVar.i();
                            }
                            i21++;
                            i19 = i34;
                        }
                        i18++;
                        i33 = i33;
                        iArr4 = iArr7;
                        iArr6 = iArr8;
                    }
                    i33++;
                } else {
                    z12 = false;
                    z11 = false;
                }
                zD = false;
                i17 = z12;
                i16 = z11;
                i18 = 0;
                while (i18 <= iE5) {
                    zD2 = rVar.d();
                    if (!zD2) {
                        zD2 = rVar.d();
                    }
                    if (zD2) {
                        rVar.f();
                        zD3 = false;
                    } else {
                        zD3 = rVar.d();
                    }
                    if (zD3) {
                        iF = rVar.f();
                    } else {
                        iF = 0;
                    }
                    int[][] iArr9 = iArr4;
                    i19 = i17 + i16;
                    int[] iArr10 = iArr6;
                    i21 = 0;
                    while (i21 < i19) {
                        int i35 = i19;
                        while (i22 <= iF) {
                            rVar.f();
                            rVar.f();
                            if (zD) {
                                rVar.f();
                                rVar.f();
                            }
                            rVar.i();
                        }
                        i21++;
                        i19 = i35;
                    }
                    i18++;
                    i33 = i33;
                    iArr4 = iArr9;
                    iArr6 = iArr10;
                }
                i33++;
            }
        }
        int[][] iArr11 = iArr4;
        int[] iArr12 = iArr6;
        if (!rVar.d()) {
            return new e0((f1) null, whVar, (lw) null, (nw) null);
        }
        int i36 = rVar.f31423d;
        if (i36 > 0) {
            rVar.j(8 - i36);
        }
        h hVarI2 = i(rVar, false, iE5, hVarI);
        boolean zD8 = rVar.d();
        boolean[] zArr3 = new boolean[16];
        int i37 = 0;
        for (int i38 = 0; i38 < 16; i38++) {
            boolean zD9 = rVar.d();
            zArr3[i38] = zD9;
            if (zD9) {
                i37++;
            }
        }
        if (i37 == 0 || !zArr3[1]) {
            return new e0((f1) null, whVar, (lw) null, (nw) null);
        }
        int[] iArr13 = new int[i37];
        for (int i39 = 0; i39 < i37 - (zD8 ? 1 : 0); i39++) {
            iArr13[i39] = rVar.e(3);
        }
        int[] iArr14 = new int[i37 + 1];
        if (zD8) {
            int i41 = 1;
            while (i41 < i37) {
                int[] iArr15 = iArr14;
                for (int i42 = 0; i42 < i41; i42++) {
                    iArr15[i41] = iArr13[i42] + 1 + iArr15[i41];
                }
                i41++;
                iArr14 = iArr15;
            }
            iArr = iArr14;
            iArr[i37] = 6;
        } else {
            iArr = iArr14;
        }
        int[][] iArr16 = (int[][]) Array.newInstance((Class<?>) cls, i23, i37);
        int[] iArr17 = new int[i23];
        iArr17[0] = 0;
        boolean zD10 = rVar.d();
        int i43 = 1;
        while (i43 < i23) {
            if (zD10) {
                i15 = i43;
                iArr17[i15] = rVar.e(i26);
            } else {
                i15 = i43;
                iArr17[i15] = i15;
            }
            if (zD8) {
                int i44 = 0;
                while (i44 < i37) {
                    int i45 = i44 + 1;
                    iArr16[i15][i44] = (iArr17[i15] & ((1 << iArr[i45]) - 1)) >> iArr[i44];
                    i44 = i45;
                }
            } else {
                int i46 = 0;
                while (i46 < i37) {
                    int i47 = i46;
                    iArr16[i15][i47] = rVar.e(iArr13[i46] + 1);
                    i46 = i47 + 1;
                }
            }
            i43 = i15 + 1;
            i26 = 6;
        }
        int[] iArr18 = new int[i27];
        int i48 = 1;
        int i49 = 0;
        while (i49 < i23) {
            iArr18[iArr17[i49]] = -1;
            int[] iArr19 = iArr18;
            int i51 = 0;
            int i52 = 0;
            while (i51 < 16) {
                if (zArr3[i51]) {
                    if (i51 == i28) {
                        iArr19[iArr17[i49]] = iArr16[i49][i52];
                    }
                    i52++;
                }
                i51++;
                i28 = 1;
            }
            if (i49 > 0) {
                int i53 = 0;
                while (true) {
                    if (i53 >= i49) {
                        z5 = true;
                        break;
                    }
                    int i54 = i53;
                    if (iArr19[iArr17[i49]] == iArr19[iArr17[i53]]) {
                        z5 = false;
                        break;
                    }
                    i53 = i54 + 1;
                }
                if (z5) {
                    i48++;
                }
            }
            i49++;
            iArr18 = iArr19;
            i28 = 1;
        }
        int[] iArr20 = iArr18;
        int iE7 = rVar.e(4);
        if (i48 < 2 || iE7 == 0) {
            return new e0((f1) null, whVar, (lw) null, (nw) null);
        }
        int[] iArr21 = new int[i48];
        for (int i55 = 0; i55 < i48; i55++) {
            iArr21[i55] = rVar.e(iE7);
        }
        int[] iArr22 = new int[i27];
        for (int i56 = 0; i56 < i23; i56++) {
            iArr22[Math.min(iArr17[i56], iE6)] = i56;
        }
        c1 c1VarK = f1.k();
        int i57 = 0;
        while (i57 <= iE6) {
            int[] iArr23 = iArr22;
            int i58 = i48;
            int iMin = Math.min(iArr20[i57], i58 - 1);
            c1VarK.d(new g(iArr23[i57], iMin >= 0 ? iArr21[iMin] : -1));
            i57++;
            iArr22 = iArr23;
            iArr17 = iArr17;
            i48 = i58;
        }
        int[] iArr24 = iArr17;
        f1 f1VarG = c1VarK.g();
        if (((g) f1VarG.get(0)).f31353b == -1) {
            return new e0((f1) null, whVar, (lw) null, (nw) null);
        }
        int i59 = 1;
        while (true) {
            if (i59 > iE6) {
                i59 = -1;
                break;
            }
            if (((g) f1VarG.get(i59)).f31353b != -1) {
                break;
            }
            i59++;
        }
        if (i59 == -1) {
            return new e0((f1) null, whVar, (lw) null, (nw) null);
        }
        Class cls2 = Boolean.TYPE;
        boolean[][] zArr4 = (boolean[][]) Array.newInstance((Class<?>) cls2, i23, i23);
        boolean[][] zArr5 = (boolean[][]) Array.newInstance((Class<?>) cls2, i23, i23);
        for (int i61 = 1; i61 < i23; i61++) {
            for (int i62 = 0; i62 < i61; i62++) {
                boolean[] zArr6 = zArr4[i61];
                boolean[] zArr7 = zArr5[i61];
                boolean zD11 = rVar.d();
                zArr7[i62] = zD11;
                zArr6[i62] = zD11;
            }
        }
        for (int i63 = 1; i63 < i23; i63++) {
            int i64 = 0;
            while (i64 < iE4) {
                boolean[][] zArr8 = zArr4;
                for (int i65 = 0; i65 < i63; i65++) {
                    boolean[] zArr9 = zArr5[i63];
                    if (zArr9[i65] && zArr5[i65][i64]) {
                        zArr9[i64] = true;
                        break;
                    }
                }
                i64++;
                zArr4 = zArr8;
            }
        }
        boolean[][] zArr10 = zArr4;
        int[] iArr25 = new int[i27];
        for (int i66 = 0; i66 < i23; i66++) {
            int i67 = 0;
            for (int i68 = 0; i68 < i66; i68++) {
                i67 += zArr10[i66][i68] ? 1 : 0;
            }
            iArr25[iArr24[i66]] = i67;
        }
        int i69 = 0;
        for (int i71 = 0; i71 < i23; i71++) {
            if (iArr25[iArr24[i71]] == 0) {
                i69++;
            }
        }
        if (i69 > 1) {
            return new e0((f1) null, whVar, (lw) null, (nw) null);
        }
        int[] iArr26 = new int[i23];
        int[] iArr27 = new int[iF2];
        if (rVar.d()) {
            int i72 = 0;
            while (i72 < i23) {
                int i73 = i72;
                iArr26[i73] = rVar.e(3);
                i72 = i73 + 1;
            }
        } else {
            Arrays.fill(iArr26, 0, i23, iE5);
        }
        int i74 = 0;
        while (i74 < iF2) {
            int i75 = i74;
            boolean[][] zArr11 = zArr5;
            int[] iArr28 = iArr26;
            int iMax = 0;
            for (int i76 = 0; i76 < iArr5[i75]; i76++) {
                iMax = Math.max(iMax, iArr28[((g) f1VarG.get(iArr11[i75][i76])).f31352a]);
            }
            iArr27[i75] = iMax + 1;
            i74 = i75 + 1;
            zArr5 = zArr11;
            iArr26 = iArr28;
        }
        boolean[][] zArr12 = zArr5;
        if (rVar.d()) {
            int i77 = 0;
            while (i77 < iE4) {
                int i78 = i77 + 1;
                int i79 = i78;
                while (i79 < i23) {
                    if (zArr10[i79][i77]) {
                        rVar.j(3);
                    }
                    i79++;
                    iE4 = iE4;
                }
                i77 = i78;
            }
        }
        rVar.i();
        int iF4 = rVar.f() + 1;
        c1 c1VarK2 = f1.k();
        c1VarK2.d(hVarI);
        if (iF4 > 1) {
            c1VarK2.d(hVarI2);
            for (int i80 = 2; i80 < iF4; i80++) {
                hVarI2 = i(rVar, rVar.d(), iE5, hVarI2);
                c1VarK2.d(hVarI2);
            }
        }
        f1 f1VarG2 = c1VarK2.g();
        int iF5 = rVar.f() + iF2;
        if (iF5 > iF2) {
            return new e0((f1) null, whVar, (lw) null, (nw) null);
        }
        int iE8 = rVar.e(2);
        boolean[][] zArr13 = (boolean[][]) Array.newInstance((Class<?>) cls2, iF5, i27);
        int[] iArr29 = new int[iF5];
        int i81 = 0;
        int[] iArr30 = new int[iF5];
        int i82 = 0;
        while (i82 < iF2) {
            iArr29[i82] = i81;
            iArr30[i82] = iArr12[i82];
            if (iE8 == 0) {
                i14 = i82;
                zArr2 = zArr13;
                iArr2 = iArr29;
                iArr3 = iArr27;
                Arrays.fill(zArr13[i14], i81, iArr5[i14], true);
                iArr2[i14] = iArr5[i14];
            } else {
                i14 = i82;
                zArr2 = zArr13;
                iArr2 = iArr29;
                iArr3 = iArr27;
                if (iE8 == 1) {
                    int i83 = iArr12[i14];
                    for (int i84 = 0; i84 < iArr5[i14]; i84++) {
                        zArr2[i14][i84] = iArr11[i14][i84] == i83;
                    }
                    iArr2[i14] = 1;
                } else {
                    i81 = 0;
                    zArr2[0][0] = true;
                    iArr2[0] = 1;
                }
                i82 = i14 + 1;
                zArr13 = zArr2;
                iArr29 = iArr2;
                iArr27 = iArr3;
            }
            i81 = 0;
            i82 = i14 + 1;
            zArr13 = zArr2;
            iArr29 = iArr2;
            iArr27 = iArr3;
        }
        boolean[][] zArr14 = zArr13;
        int[] iArr31 = iArr29;
        int[] iArr32 = iArr27;
        int[] iArr33 = new int[i27];
        int i85 = 2;
        int[] iArr34 = new int[2];
        iArr34[1] = i27;
        iArr34[i81] = iF5;
        boolean[][] zArr15 = (boolean[][]) Array.newInstance((Class<?>) cls2, iArr34);
        int i86 = 1;
        int i87 = 0;
        while (i86 < iF5) {
            if (iE8 == i85) {
                for (int i88 = 0; i88 < iArr5[i86]; i88++) {
                    zArr14[i86][i88] = rVar.d();
                    int i89 = iArr31[i86];
                    boolean z16 = zArr14[i86][i88];
                    iArr31[i86] = i89 + (z16 ? 1 : 0);
                    if (z16) {
                        iArr30[i86] = iArr11[i86][i88];
                    }
                }
            }
            if (i87 == 0) {
                i13 = 0;
                if (iArr11[i86][0] == 0 && zArr14[i86][0]) {
                    for (int i90 = 1; i90 < iArr5[i86]; i90++) {
                        if (iArr11[i86][i90] == i59 && zArr14[i86][i59]) {
                            i87 = i86;
                        }
                    }
                }
            } else {
                i13 = 0;
            }
            int i91 = i13;
            while (i91 < iArr5[i86]) {
                if (iF4 > 1) {
                    zArr15[i86][i91] = zArr14[i86][i91];
                    f1Var = f1VarG2;
                    zArr = zArr15;
                    RoundingMode roundingMode = RoundingMode.CEILING;
                    int iC = xc.c.c(iF4);
                    if (!zArr[i86][i91]) {
                        int i92 = ((g) f1VarG.get(iArr11[i86][i91])).f31352a;
                        int i93 = i13;
                        while (i93 < i91) {
                            int i94 = i93;
                            if (zArr12[i92][((g) f1VarG.get(iArr11[i86][i94])).f31352a]) {
                                zArr[i86][i91] = true;
                                break;
                            }
                            i93 = i94 + 1;
                        }
                    }
                    if (zArr[i86][i91]) {
                        if (i87 <= 0 || i86 != i87) {
                            rVar.j(iC);
                        } else {
                            iArr33[i91] = rVar.e(iC);
                        }
                    }
                } else {
                    f1Var = f1VarG2;
                    zArr = zArr15;
                }
                i91++;
                f1VarG2 = f1Var;
                zArr15 = zArr;
            }
            f1 f1Var2 = f1VarG2;
            boolean[][] zArr16 = zArr15;
            if (iArr31[i86] == 1 && iArr25[iArr30[i86]] > 0) {
                rVar.i();
            }
            i86++;
            f1VarG2 = f1Var2;
            zArr15 = zArr16;
            i85 = 2;
        }
        f1 f1Var3 = f1VarG2;
        boolean[][] zArr17 = zArr15;
        if (i87 == 0) {
            return new e0((f1) null, whVar, (lw) null, (nw) null);
        }
        int iF6 = rVar.f();
        int i95 = iF6 + 1;
        c1 c1VarL = f1.l(i95);
        int[] iArr35 = new int[i23];
        for (int i96 = 0; i96 < i95; i96++) {
            int iE9 = rVar.e(16);
            int iE10 = rVar.e(16);
            if (rVar.d()) {
                iE = rVar.e(2);
                if (iE == 3) {
                    rVar.i();
                }
                iE2 = rVar.e(4);
                iE3 = rVar.e(4);
            } else {
                iE = 0;
                iE2 = 0;
                iE3 = 0;
            }
            if (rVar.d()) {
                int iF7 = rVar.f();
                int iF8 = rVar.f();
                int iF9 = rVar.f();
                int iF10 = rVar.f();
                iE9 -= (iF7 + iF8) * ((iE == 1 || iE == 2) ? 2 : 1);
                iE10 -= (iF9 + iF10) * (iE == 1 ? 2 : 1);
            }
            c1VarL.d(new i(iE, iE2, iE3, iE9, iE10));
        }
        if (i95 <= 1 || !rVar.d()) {
            for (int i97 = 1; i97 < i23; i97++) {
                iArr35[i97] = Math.min(i97, iF6);
            }
        } else {
            RoundingMode roundingMode2 = RoundingMode.CEILING;
            int iC2 = xc.c.c(i95);
            for (int i98 = 1; i98 < i23; i98++) {
                iArr35[i98] = rVar.e(iC2);
            }
        }
        lw lwVar = new lw(c1VarL.g(), iArr35);
        rVar.j(2);
        for (int i99 = 1; i99 < i23; i99++) {
            if (iArr25[iArr24[i99]] == 0) {
                rVar.i();
            }
        }
        for (int i100 = 1; i100 < iF5; i100++) {
            boolean zD12 = rVar.d();
            int i101 = 0;
            while (i101 < iArr32[i100]) {
                if ((i101 <= 0 || !zD12) ? i101 == 0 : rVar.d()) {
                    for (int i102 = 0; i102 < iArr5[i100]; i102++) {
                        if (zArr17[i100][i102]) {
                            rVar.f();
                        }
                    }
                    rVar.f();
                    rVar.f();
                }
                i101++;
            }
        }
        int iF11 = rVar.f() + 2;
        if (rVar.d()) {
            rVar.j(iF11);
        } else {
            for (int i103 = 1; i103 < i23; i103++) {
                for (int i104 = 0; i104 < i103; i104++) {
                    if (zArr10[i103][i104]) {
                        rVar.j(iF11);
                    }
                }
            }
        }
        int iF12 = rVar.f();
        for (int i105 = 1; i105 <= iF12; i105++) {
            rVar.j(8);
        }
        if (rVar.d()) {
            int i106 = rVar.f31423d;
            if (i106 > 0) {
                rVar.j(8 - i106);
            }
            if (!rVar.d() ? rVar.d() : true) {
                rVar.i();
            }
            boolean zD13 = rVar.d();
            boolean zD14 = rVar.d();
            if (zD13 || zD14) {
                for (int i107 = 0; i107 < iF2; i107++) {
                    for (int i108 = 0; i108 < iArr32[i107]; i108++) {
                        boolean zD15 = zD13 ? rVar.d() : false;
                        boolean zD16 = zD14 ? rVar.d() : false;
                        if (zD15) {
                            rVar.j(32);
                        }
                        if (zD16) {
                            rVar.j(18);
                        }
                    }
                }
            }
            boolean zD17 = rVar.d();
            int iE11 = zD17 ? rVar.e(4) + 1 : i23;
            c1 c1VarL2 = f1.l(iE11);
            int[] iArr36 = new int[i23];
            for (int i109 = 0; i109 < iE11; i109++) {
                rVar.j(3);
                int i110 = rVar.d() ? 1 : 2;
                int iF13 = k2.j.f(rVar.e(8));
                int iG = k2.j.g(rVar.e(8));
                rVar.j(8);
                c1VarL2.d(new k(iF13, i110, iG));
            }
            if (zD17 && iE11 > 1) {
                for (int i111 = 0; i111 < i23; i111++) {
                    iArr36[i111] = rVar.e(4);
                }
            }
            nwVar = new nw(c1VarL2.g(), iArr36);
        } else {
            nwVar = null;
        }
        return new e0(f1VarG, new wh(f1Var3, iArr33), lwVar, nwVar);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0200  */
    /* JADX WARN: Code duplicated, block: B:103:0x0206  */
    /* JADX WARN: Code duplicated, block: B:104:0x020b  */
    /* JADX WARN: Code duplicated, block: B:107:0x0216  */
    /* JADX WARN: Code duplicated, block: B:110:0x021f  */
    /* JADX WARN: Code duplicated, block: B:112:0x022a  */
    /* JADX WARN: Code duplicated, block: B:113:0x022d  */
    /* JADX WARN: Code duplicated, block: B:116:0x0235  */
    /* JADX WARN: Code duplicated, block: B:117:0x0253  */
    /* JADX WARN: Code duplicated, block: B:118:0x0256  */
    /* JADX WARN: Code duplicated, block: B:121:0x025f  */
    /* JADX WARN: Code duplicated, block: B:124:0x026d  */
    /* JADX WARN: Code duplicated, block: B:127:0x027a  */
    /* JADX WARN: Code duplicated, block: B:130:0x0283  */
    /* JADX WARN: Code duplicated, block: B:133:0x028a  */
    /* JADX WARN: Code duplicated, block: B:136:0x0296  */
    /* JADX WARN: Code duplicated, block: B:138:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:61:0x0158  */
    /* JADX WARN: Code duplicated, block: B:64:0x016c  */
    /* JADX WARN: Code duplicated, block: B:66:0x017e  */
    /* JADX WARN: Code duplicated, block: B:67:0x0181 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:68:0x0183  */
    /* JADX WARN: Code duplicated, block: B:69:0x0186  */
    /* JADX WARN: Code duplicated, block: B:71:0x018a  */
    /* JADX WARN: Code duplicated, block: B:72:0x018d  */
    /* JADX WARN: Code duplicated, block: B:93:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:95:0x01df  */
    /* JADX WARN: Code duplicated, block: B:97:0x01ed  */
    public static m m(byte[] bArr, int i11, int i12) {
        int iF;
        int iF2;
        int i13;
        boolean z5;
        int i14;
        int iF3;
        boolean z11;
        boolean zD;
        int i15;
        int i16;
        int i17;
        int iF4;
        int i18;
        float f10;
        int i19;
        int i21;
        int i22;
        float f11;
        int i23;
        int i24;
        int i25;
        boolean zD2;
        boolean zD3;
        int iE;
        int iE2;
        int iE3;
        int i26;
        int i27;
        r rVar = new r(bArr, i11 + 1, i12);
        int iE4 = rVar.e(8);
        int iE5 = rVar.e(8);
        int iE6 = rVar.e(8);
        int iF5 = rVar.f();
        if (iE4 == 100 || iE4 == 110 || iE4 == 122 || iE4 == 244 || iE4 == 44 || iE4 == 83 || iE4 == 86 || iE4 == 118 || iE4 == 128 || iE4 == 138) {
            iF = rVar.f();
            boolean zD4 = iF == 3 ? rVar.d() : false;
            int iF6 = rVar.f();
            iF2 = rVar.f();
            rVar.i();
            if (rVar.d()) {
                int i28 = iF != 3 ? 8 : 12;
                i13 = 16;
                int i29 = 0;
                while (i29 < i28) {
                    if (rVar.d()) {
                        int i31 = i29 < 6 ? 16 : 64;
                        int iG = 8;
                        int i32 = 8;
                        for (int i33 = 0; i33 < i31; i33++) {
                            if (iG != 0) {
                                iG = ((rVar.g() + i32) + 256) % 256;
                            }
                            if (iG != 0) {
                                i32 = iG;
                            }
                        }
                    }
                    i29++;
                }
            } else {
                i13 = 16;
            }
            z5 = zD4;
            i14 = iF6;
        } else {
            iF = 1;
            i13 = 16;
            i14 = 0;
            z5 = false;
            iF2 = 0;
        }
        int iF7 = rVar.f() + 4;
        int iF8 = rVar.f();
        if (iF8 != 0) {
            if (iF8 == 1) {
                boolean zD5 = rVar.d();
                rVar.g();
                rVar.g();
                iE4 = iE4;
                long jF = rVar.f();
                iF8 = iF8;
                for (int i34 = 0; i34 < jF; i34++) {
                    rVar.f();
                }
                iF2 = iF2;
                z11 = zD5;
                iF3 = 0;
            } else {
                iF3 = 0;
            }
            rVar.f();
            rVar.i();
            int iF9 = rVar.f() + 1;
            int iF10 = rVar.f() + 1;
            zD = rVar.d();
            i15 = 2 - (zD ? 1 : 0);
            int i35 = iF10 * i15;
            if (!zD) {
                rVar.i();
            }
            rVar.i();
            i16 = iF9 * 16;
            i17 = i35 * 16;
            if (rVar.d()) {
                int iF11 = rVar.f();
                int iF12 = rVar.f();
                int iF13 = rVar.f();
                int iF14 = rVar.f();
                if (iF == 0) {
                    i26 = 1;
                } else {
                    if (iF == 3) {
                        i26 = 1;
                    } else {
                        i26 = 2;
                    }
                    if (iF == 1) {
                        i27 = 2;
                    } else {
                        i27 = 1;
                    }
                    i15 *= i27;
                }
                i16 -= (iF11 + iF12) * i26;
                i17 -= (iF13 + iF14) * i15;
            }
            int i36 = i17;
            int i37 = i16;
            int i38 = iE4;
            iF4 = ((i38 != 44 || i38 == 86 || i38 == 100 || i38 == 110 || i38 == 122 || i38 == 244) && (iE5 & 16) != 0) ? 0 : i13;
            i18 = -1;
            f10 = 1.0f;
            if (rVar.d()) {
                if (rVar.d()) {
                    iE = rVar.e(8);
                    if (iE == 255) {
                        int i39 = i13;
                        iE2 = rVar.e(i39);
                        iE3 = rVar.e(i39);
                        if (iE2 != 0 && iE3 != 0) {
                            f10 = iE2 / iE3;
                        }
                    } else if (iE < 17) {
                        f10 = f31401b[iE];
                    } else {
                        k2.a.c0(iE, "Unexpected aspect_ratio_idc value: ");
                    }
                }
                if (rVar.d()) {
                    rVar.i();
                }
                if (rVar.d()) {
                    rVar.j(3);
                    if (rVar.d()) {
                        i24 = 1;
                    } else {
                        i24 = 2;
                    }
                    if (rVar.d()) {
                        int iE7 = rVar.e(8);
                        int iE8 = rVar.e(8);
                        rVar.j(8);
                        int iF15 = k2.j.f(iE7);
                        int iG2 = k2.j.g(iE8);
                        i18 = iF15;
                        i25 = iG2;
                    } else {
                        i25 = -1;
                    }
                } else {
                    i24 = -1;
                    i25 = -1;
                }
                if (rVar.d()) {
                    rVar.f();
                    rVar.f();
                }
                int i41 = i24;
                if (rVar.d()) {
                    rVar.j(65);
                }
                zD2 = rVar.d();
                if (zD2) {
                    n(rVar);
                }
                zD3 = rVar.d();
                if (zD3) {
                    n(rVar);
                }
                if (zD2 || zD3) {
                    rVar.i();
                }
                rVar.i();
                if (rVar.d()) {
                    rVar.i();
                    rVar.f();
                    rVar.f();
                    rVar.f();
                    rVar.f();
                    iF4 = rVar.f();
                    rVar.f();
                }
                f11 = f10;
                i23 = i18;
                i21 = i41;
                i22 = i25;
                i19 = iF4;
            } else {
                i19 = iF4;
                i21 = -1;
                i22 = -1;
                f11 = 1.0f;
                i23 = -1;
            }
            return new m(i38, iE5, iE6, iF5, i37, i36, f11, i14, iF2, z5, zD, iF7, iF8, iF3, z11, i23, i21, i22, i19);
        }
        iF3 = rVar.f() + 4;
        z11 = false;
        rVar.f();
        rVar.i();
        int iF16 = rVar.f() + 1;
        int iF17 = rVar.f() + 1;
        zD = rVar.d();
        i15 = 2 - (zD ? 1 : 0);
        int i310 = iF17 * i15;
        if (!zD) {
            rVar.i();
        }
        rVar.i();
        i16 = iF16 * 16;
        i17 = i310 * 16;
        if (rVar.d()) {
            int iF18 = rVar.f();
            int iF19 = rVar.f();
            int iF110 = rVar.f();
            int iF111 = rVar.f();
            if (iF == 0) {
                i26 = 1;
            } else {
                if (iF == 3) {
                    i26 = 1;
                } else {
                    i26 = 2;
                }
                if (iF == 1) {
                    i27 = 2;
                } else {
                    i27 = 1;
                }
                i15 *= i27;
            }
            i16 -= (iF18 + iF19) * i26;
            i17 -= (iF110 + iF111) * i15;
        }
        int i311 = i17;
        int i312 = i16;
        int i313 = iE4;
        if (i313 != 44) {
        }
        i18 = -1;
        f10 = 1.0f;
        if (rVar.d()) {
            if (rVar.d()) {
                iE = rVar.e(8);
                if (iE == 255) {
                    int i314 = i13;
                    iE2 = rVar.e(i314);
                    iE3 = rVar.e(i314);
                    if (iE2 != 0) {
                        f10 = iE2 / iE3;
                    }
                } else if (iE < 17) {
                    f10 = f31401b[iE];
                } else {
                    k2.a.c0(iE, "Unexpected aspect_ratio_idc value: ");
                }
            }
            if (rVar.d()) {
                rVar.i();
            }
            if (rVar.d()) {
                rVar.j(3);
                if (rVar.d()) {
                    i24 = 1;
                } else {
                    i24 = 2;
                }
                if (rVar.d()) {
                    int iE9 = rVar.e(8);
                    int iE10 = rVar.e(8);
                    rVar.j(8);
                    int iF112 = k2.j.f(iE9);
                    int iG3 = k2.j.g(iE10);
                    i18 = iF112;
                    i25 = iG3;
                } else {
                    i25 = -1;
                }
            } else {
                i24 = -1;
                i25 = -1;
            }
            if (rVar.d()) {
                rVar.f();
                rVar.f();
            }
            int i42 = i24;
            if (rVar.d()) {
                rVar.j(65);
            }
            zD2 = rVar.d();
            if (zD2) {
                n(rVar);
            }
            zD3 = rVar.d();
            if (zD3) {
                n(rVar);
            }
            if (zD2) {
                rVar.i();
            } else {
                rVar.i();
            }
            rVar.i();
            if (rVar.d()) {
                rVar.i();
                rVar.f();
                rVar.f();
                rVar.f();
                rVar.f();
                iF4 = rVar.f();
                rVar.f();
            }
            f11 = f10;
            i23 = i18;
            i21 = i42;
            i22 = i25;
            i19 = iF4;
        } else {
            i19 = iF4;
            i21 = -1;
            i22 = -1;
            f11 = 1.0f;
            i23 = -1;
        }
        return new m(i313, iE5, iE6, iF5, i312, i311, f11, i14, iF2, z5, zD, iF7, iF8, iF3, z11, i23, i21, i22, i19);
    }

    public static void n(r rVar) {
        int iF = rVar.f() + 1;
        rVar.j(8);
        for (int i11 = 0; i11 < iF; i11++) {
            rVar.f();
            rVar.f();
            rVar.i();
        }
        rVar.j(20);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0072 A[LOOP:0: B:3:0x000d->B:23:0x0072, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:30:0x0070 A[SYNTHETIC] */
    public static ArrayList o(ByteBuffer byteBuffer) {
        int iRemaining;
        ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
        ArrayList arrayList = new ArrayList();
        while (byteBufferAsReadOnlyBuffer.hasRemaining()) {
            try {
                byte b11 = byteBufferAsReadOnlyBuffer.get();
                int i11 = (b11 >> 3) & 15;
                if (((b11 >> 2) & 1) != 0) {
                    byteBufferAsReadOnlyBuffer.get();
                }
                if (((b11 >> 1) & 1) != 0) {
                    int i12 = 0;
                    iRemaining = 0;
                    while (true) {
                        if (i12 < 8) {
                            byte b12 = byteBufferAsReadOnlyBuffer.get();
                            iRemaining |= (b12 & ByteCompanionObject.MAX_VALUE) << (i12 * 7);
                            if ((b12 & 128) == 0) {
                                break;
                            }
                            i12++;
                        }
                    }
                    if (byteBufferAsReadOnlyBuffer.position() + iRemaining > byteBufferAsReadOnlyBuffer.limit()) {
                        return arrayList;
                    }
                    ByteBuffer byteBufferDuplicate = byteBufferAsReadOnlyBuffer.duplicate();
                    byteBufferDuplicate.limit(byteBufferAsReadOnlyBuffer.position() + iRemaining);
                    arrayList.add(new p(i11, byteBufferDuplicate));
                    byteBufferAsReadOnlyBuffer.position(byteBufferAsReadOnlyBuffer.position() + iRemaining);
                } else {
                    iRemaining = byteBufferAsReadOnlyBuffer.remaining();
                }
                if (byteBufferAsReadOnlyBuffer.position() + iRemaining > byteBufferAsReadOnlyBuffer.limit()) {
                    return arrayList;
                }
                ByteBuffer byteBufferDuplicate2 = byteBufferAsReadOnlyBuffer.duplicate();
                byteBufferDuplicate2.limit(byteBufferAsReadOnlyBuffer.position() + iRemaining);
                arrayList.add(new p(i11, byteBufferDuplicate2));
                byteBufferAsReadOnlyBuffer.position(byteBufferAsReadOnlyBuffer.position() + iRemaining);
            } catch (BufferUnderflowException unused) {
            }
        }
        return arrayList;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static int p(int i11, byte[] bArr) {
        int i12;
        synchronized (f31402c) {
            int i13 = 0;
            int i14 = 0;
            loop0: while (true) {
                while (true) {
                    if (i13 >= i11) {
                        break loop0;
                    }
                    while (true) {
                        if (i13 >= i11 - 2) {
                            i13 = i11;
                            break;
                        }
                        try {
                            if (bArr[i13] == 0 && bArr[i13 + 1] == 0 && bArr[i13 + 2] == 3) {
                                break;
                            }
                            i13++;
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    if (i13 < i11) {
                        int[] iArr = f31403d;
                        if (iArr.length <= i14) {
                            f31403d = Arrays.copyOf(iArr, iArr.length * 2);
                        }
                        f31403d[i14] = i13;
                        i13 += 3;
                        i14++;
                    }
                    throw th2;
                }
            }
            i12 = i11 - i14;
            int i15 = 0;
            int i16 = 0;
            for (int i17 = 0; i17 < i14; i17++) {
                int i18 = f31403d[i17] - i16;
                System.arraycopy(bArr, i16, bArr, i15, i18);
                int i19 = i15 + i18;
                int i21 = i19 + 1;
                bArr[i19] = 0;
                i15 = i19 + 2;
                bArr[i21] = 0;
                i16 += i18 + 3;
            }
            System.arraycopy(bArr, i16, bArr, i15, i12 - i15);
        }
        return i12;
    }
}
