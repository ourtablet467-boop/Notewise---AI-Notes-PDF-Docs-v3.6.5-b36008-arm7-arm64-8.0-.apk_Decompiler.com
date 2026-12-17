package j3;

import android.util.Base64;
import androidx.media3.common.ParserException;
import com.huawei.hms.feature.dynamic.ModuleCopy;
import com.huawei.hms.network.embedded.p9;
import com.huawei.hms.network.embedded.ra;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import jr.DA.SBbC;
import org.msgpack.core.MessagePack;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f24528a = {96000, 88200, 64000, 48000, 44100, 32000, 24000, 22050, 16000, 12000, 11025, 8000, 7350};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f24529b = {0, 1, 2, 3, 4, 5, 6, 8, -1, -1, -1, 7, 8, -1, 8, -1};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int[] f24530c = {1, 2, 3, 6};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int[] f24531d = {48000, 44100, 32000};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int[] f24532e = {24000, 22050, 16000};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int[] f24533f = {2, 1, 2, 3, 3, 4, 4, 5};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int[] f24534g = {32, 40, 48, 56, 64, 80, 96, 112, 128, 160, 192, 224, 256, 320, 384, 448, 512, 576, 640};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int[] f24535h = {69, 87, 104, 121, 139, 174, 208, 243, 278, 348, 417, 487, 557, 696, 835, 975, 1114, 1253, 1393};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int[] f24536i = {2002, 2000, 1920, 1601, 1600, 1001, 1000, 960, 800, 800, 480, 400, 400, ModuleCopy.f10510b};

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int[] f24537j = {1, 2, 2, 2, 2, 3, 3, 4, 4, 5, 6, 6, 6, 7, 8, 8};
    public static final int[] k = {-1, 8000, 16000, 32000, -1, -1, 11025, 22050, 44100, -1, -1, 12000, 24000, 48000, -1, -1};

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int[] f24538l = {64, 112, 128, 192, 224, 256, 384, 448, 512, 640, 768, 896, 1024, 1152, 1280, 1536, 1920, ModuleCopy.f10510b, 2304, 2560, 2688, 2816, 2823, 2944, 3072, 3840, p9.b.k, 6144, 7680};

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int[] f24539m = {8000, 16000, 32000, 64000, 128000, 22050, 44100, 88200, 176400, 352800, 12000, 24000, 48000, 96000, 192000, 384000};

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int[] f24540n = {5, 8, 10, 12};

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int[] f24541o = {6, 9, 12, 15};

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int[] f24542p = {2, 4, 6, 8};

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int[] f24543q = {9, 11, 13, 16};

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int[] f24544r = {5, 8, 10, 12};

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final String[] f24545s = {"audio/mpeg-L1", "audio/mpeg-L2", "audio/mpeg"};

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final int[] f24546t = {44100, 48000, 32000};

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int[] f24547u = {32000, 64000, 96000, 128000, 160000, 192000, 224000, 256000, 288000, 320000, 352000, 384000, 416000, 448000};

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final int[] f24548v = {32000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000, 176000, 192000, 224000, 256000};

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final int[] f24549w = {32000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000, 384000};

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final int[] f24550x = {32000, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000};

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int[] f24551y = {8000, 16000, 24000, 32000, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000};

    public static boolean a(n2.r rVar, s sVar, int i11, q qVar) {
        long jB = rVar.B();
        long j11 = jB >>> 16;
        if (j11 != i11) {
            return false;
        }
        boolean z5 = (j11 & 1) == 1;
        int i12 = (int) ((jB >> 12) & 15);
        int i13 = (int) ((jB >> 8) & 15);
        int i14 = (int) ((jB >> 4) & 15);
        int i15 = (int) ((jB >> 1) & 7);
        boolean z11 = (jB & 1) == 1;
        if (i14 <= 7) {
            if (i14 != sVar.f24647g - 1) {
                return false;
            }
        } else if (i14 > 10 || sVar.f24647g != 2) {
            return false;
        }
        if (!(i15 == 0 || i15 == sVar.f24649i) || z11) {
            return false;
        }
        try {
            long jH = rVar.H();
            if (!z5) {
                jH *= (long) sVar.f24642b;
            }
            long j12 = sVar.f24650j;
            if (j12 != 0 && jH > j12) {
                return false;
            }
            qVar.f24637a = jH;
            int iS = s(i12, rVar);
            long j13 = sVar.f24650j;
            boolean z12 = j13 == 0 || jH + ((long) iS) >= j13;
            if (iS == -1) {
                return false;
            }
            if ((!z12 && iS < sVar.f24641a) || iS > sVar.f24642b) {
                return false;
            }
            int i16 = sVar.f24645e;
            if (i13 != 0) {
                if (i13 <= 11) {
                    if (i13 != sVar.f24646f) {
                        return false;
                    }
                } else if (i13 != 12) {
                    if (i13 > 14) {
                        return false;
                    }
                    int iG = rVar.G();
                    if (i13 == 14) {
                        iG *= 10;
                    }
                    if (iG != i16) {
                        return false;
                    }
                } else if (rVar.z() * 1000 != i16) {
                    return false;
                }
            }
            int iZ = rVar.z();
            int i17 = rVar.f29711b;
            byte[] bArr = rVar.f29710a;
            int i18 = i17 - 1;
            int i19 = 0;
            for (int i21 = rVar.f29711b; i21 < i18; i21++) {
                i19 = n2.d0.f29658l[i19 ^ (bArr[i21] & MessagePack.Code.EXT_TIMESTAMP)];
            }
            String str = n2.d0.f29648a;
            if (iZ != i19) {
                return false;
            }
            if (rVar.a() != 0) {
                int iJ = rVar.j();
                if ((iJ & 128) != 0) {
                    return false;
                }
                int i22 = (iJ & ra.f13630r) >> 1;
                if ((i22 >= 2 && i22 <= 7) || (i22 >= 13 && i22 <= 31)) {
                    n2.a.l("Ignoring frame where first subframe has a reserved type: " + i22);
                    return false;
                }
            }
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    public static void b(String str, boolean z5) throws ParserException {
        if (!z5) {
            throw ParserException.a(str, null);
        }
    }

    public static void c(long j11, n2.r rVar, g0[] g0VarArr) {
        int i11;
        int iZ;
        while (true) {
            if (rVar.a() <= 1) {
                return;
            }
            int i12 = 0;
            while (true) {
                if (rVar.a() == 0) {
                    i11 = -1;
                    break;
                }
                int iZ2 = rVar.z();
                i12 += iZ2;
                if (iZ2 != 255) {
                    i11 = i12;
                    break;
                }
            }
            int i13 = 0;
            do {
                if (rVar.a() == 0) {
                    i13 = -1;
                    break;
                } else {
                    iZ = rVar.z();
                    i13 += iZ;
                }
            } while (iZ == 255);
            int i14 = rVar.f29711b + i13;
            if (i13 == -1 || i13 > rVar.a()) {
                n2.a.u("Skipping remainder of malformed SEI NAL unit.");
                i14 = rVar.f29712c;
            } else if (i11 == 4 && i13 >= 8) {
                int iZ3 = rVar.z();
                int iG = rVar.G();
                int iM = iG == 49 ? rVar.m() : 0;
                int iZ4 = rVar.z();
                if (iG == 47) {
                    rVar.N(1);
                }
                boolean z5 = iZ3 == 181 && (iG == 49 || iG == 47) && iZ4 == 3;
                if (iG == 49) {
                    z5 &= iM == 1195456820;
                }
                if (z5) {
                    d(j11, rVar, g0VarArr);
                }
            }
            rVar.M(i14);
        }
    }

    public static void d(long j11, n2.r rVar, g0[] g0VarArr) {
        int iZ = rVar.z();
        if ((iZ & 64) != 0) {
            rVar.N(1);
            int i11 = (iZ & 31) * 3;
            int i12 = rVar.f29711b;
            for (g0 g0Var : g0VarArr) {
                rVar.M(i12);
                g0Var.b(i11, rVar);
                tc.b.q(j11 != -9223372036854775807L);
                g0Var.a(j11, 1, i11, 0, null);
            }
        }
    }

    public static int e(int i11, int i12) {
        int i13 = i12 / 2;
        if (i11 < 0 || i11 >= 3 || i12 < 0 || i13 >= 19) {
            return -1;
        }
        int i14 = f24531d[i11];
        if (i14 == 44100) {
            return ((i12 % 2) + f24535h[i13]) * 2;
        }
        int i15 = f24534g[i13];
        return i14 == 32000 ? i15 * 6 : i15 * 4;
    }

    public static void f(int i11, n2.r rVar) {
        rVar.J(7);
        byte[] bArr = rVar.f29710a;
        bArr[0] = -84;
        bArr[1] = 64;
        bArr[2] = -1;
        bArr[3] = -1;
        bArr[4] = (byte) ((i11 >> 16) & 255);
        bArr[5] = (byte) ((i11 >> 8) & 255);
        bArr[6] = (byte) (i11 & 255);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0060  */
    /* JADX WARN: Code duplicated, block: B:17:? A[RETURN, SYNTHETIC] */
    public static int g(byte[] bArr) {
        int i11;
        byte b11;
        int i12;
        int i13;
        byte b12;
        boolean z5 = false;
        byte b13 = bArr[0];
        if (b13 != -2) {
            if (b13 == -1) {
                i13 = ((bArr[7] & 3) << 12) | ((bArr[6] & MessagePack.Code.EXT_TIMESTAMP) << 4);
                b12 = bArr[9];
            } else if (b13 != 31) {
                i11 = ((bArr[5] & 3) << 12) | ((bArr[6] & MessagePack.Code.EXT_TIMESTAMP) << 4);
                b11 = bArr[7];
            } else {
                i13 = ((bArr[6] & 3) << 12) | ((bArr[7] & MessagePack.Code.EXT_TIMESTAMP) << 4);
                b12 = bArr[8];
            }
            i12 = (((b12 & 60) >> 2) | i13) + 1;
            z5 = true;
            if (z5) {
                return (i12 * 16) / 14;
            }
            return i12;
        }
        i11 = ((bArr[4] & 3) << 12) | ((bArr[7] & MessagePack.Code.EXT_TIMESTAMP) << 4);
        b11 = bArr[6];
        i12 = (((b11 & 240) >> 4) | i11) + 1;
        if (z5) {
            return (i12 * 16) / 14;
        }
        return i12;
    }

    public static int h(int i11) {
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        if ((i11 & (-2097152)) != -2097152 || (i12 = (i11 >>> 19) & 3) == 1 || (i13 = (i11 >>> 17) & 3) == 0 || (i14 = (i11 >>> 12) & 15) == 0 || i14 == 15 || (i15 = (i11 >>> 10) & 3) == 3) {
            return -1;
        }
        int i17 = f24546t[i15];
        if (i12 == 2) {
            i17 /= 2;
        } else if (i12 == 0) {
            i17 /= 4;
        }
        int i18 = (i11 >>> 9) & 1;
        if (i13 == 3) {
            return ((((i12 == 3 ? f24547u[i14 - 1] : f24548v[i14 - 1]) * 12) / i17) + i18) * 4;
        }
        if (i12 == 3) {
            i16 = i13 == 2 ? f24549w[i14 - 1] : f24550x[i14 - 1];
        } else {
            i16 = f24551y[i14 - 1];
        }
        if (i12 == 3) {
            return ((i16 * 144) / i17) + i18;
        }
        return (((i13 == 1 ? 72 : 144) * i16) / i17) + i18;
    }

    public static int i(int i11) {
        if (i11 == 2147385345 || i11 == -25230976 || i11 == 536864768 || i11 == -14745368) {
            return 1;
        }
        if (i11 == 1683496997 || i11 == 622876772) {
            return 2;
        }
        if (i11 == 1078008818 || i11 == -233094848) {
            return 3;
        }
        return (i11 == 1908687592 || i11 == -398277519) ? 4 : 0;
    }

    public static int j(int i11) {
        if (i11 == 20) {
            return 63750;
        }
        if (i11 == 30) {
            return 2250000;
        }
        switch (i11) {
            case 5:
                return 80000;
            case 6:
                return 768000;
            case 7:
                return 192000;
            case 8:
                return 2250000;
            case 9:
                return 40000;
            case 10:
                return 100000;
            case 11:
                return 16000;
            case 12:
                return 7000;
            default:
                switch (i11) {
                    case 14:
                        return 3062500;
                    case 15:
                        return 8000;
                    case 16:
                        return 256000;
                    case 17:
                        return 336000;
                    case 18:
                        return 768000;
                    default:
                        return -2147483647;
                }
        }
    }

    public static h4.f k(byte[] bArr) {
        byte b11 = bArr[0];
        if (b11 == 127 || b11 == 100 || b11 == 64 || b11 == 113) {
            return new h4.f(bArr.length, bArr);
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        byte b12 = bArrCopyOf[0];
        if (b12 == -2 || b12 == -1 || b12 == 37 || b12 == -14 || b12 == -24) {
            for (int i11 = 0; i11 < bArrCopyOf.length - 1; i11 += 2) {
                byte b13 = bArrCopyOf[i11];
                int i12 = i11 + 1;
                bArrCopyOf[i11] = bArrCopyOf[i12];
                bArrCopyOf[i12] = b13;
            }
        }
        h4.f fVar = new h4.f(bArrCopyOf.length, bArrCopyOf);
        if (bArrCopyOf[0] == 31) {
            h4.f fVar2 = new h4.f(bArrCopyOf.length, bArrCopyOf);
            while (fVar2.b() >= 16) {
                fVar2.p(2);
                int iG = fVar2.g(14) & 16383;
                int iMin = Math.min(8 - fVar.f21782d, 14);
                int i13 = fVar.f21782d;
                int i14 = (8 - i13) - iMin;
                byte[] bArr2 = fVar.f21780b;
                int i15 = fVar.f21781c;
                byte b14 = (byte) (((65280 >> i13) | ((1 << i14) - 1)) & bArr2[i15]);
                bArr2[i15] = b14;
                int i16 = 14 - iMin;
                bArr2[i15] = (byte) (b14 | ((iG >>> i16) << i14));
                int i17 = i15 + 1;
                while (i16 > 8) {
                    fVar.f21780b[i17] = (byte) (iG >>> (i16 - 8));
                    i16 -= 8;
                    i17++;
                }
                int i18 = 8 - i16;
                byte[] bArr3 = fVar.f21780b;
                byte b15 = (byte) (bArr3[i17] & ((1 << i18) - 1));
                bArr3[i17] = b15;
                bArr3[i17] = (byte) (((iG & ((1 << i16) - 1)) << i18) | b15);
                fVar.p(14);
                fVar.a();
            }
        }
        fVar.l(bArrCopyOf.length, bArrCopyOf);
        return fVar;
    }

    public static int l(h4.f fVar) throws ParserException {
        int iG = fVar.g(4);
        if (iG == 15) {
            if (fVar.b() >= 24) {
                return fVar.g(24);
            }
            throw ParserException.a("AAC header insufficient data", null);
        }
        if (iG < 13) {
            return f24528a[iG];
        }
        throw ParserException.a("AAC header wrong Sampling Frequency Index", null);
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0083  */
    /* JADX WARN: Code duplicated, block: B:44:0x008b  */
    /* JADX WARN: Code duplicated, block: B:47:0x0090  */
    public static aa.c m(h4.f fVar) {
        int i11;
        int i12;
        int iG = fVar.g(16);
        int iG2 = fVar.g(16);
        if (iG2 == 65535) {
            iG2 = fVar.g(24);
            i11 = 7;
        } else {
            i11 = 4;
        }
        int i13 = iG2 + i11;
        if (iG == 44097) {
            i13 += 2;
        }
        if (fVar.g(2) == 3) {
            do {
                fVar.g(2);
            } while (fVar.f());
        }
        int iG3 = fVar.g(10);
        if (fVar.f() && fVar.g(3) > 0) {
            fVar.p(2);
        }
        int i14 = fVar.f() ? 48000 : 44100;
        int iG4 = fVar.g(4);
        int[] iArr = f24536i;
        if (i14 == 44100 && iG4 == 13) {
            i12 = iArr[iG4];
        } else if (i14 != 48000 || iG4 >= 14) {
            i12 = 0;
        } else {
            int i15 = iArr[iG4];
            int i16 = iG3 % 5;
            if (i16 == 1) {
                if (iG4 != 3 || iG4 == 8) {
                    i12 = i15 + 1;
                } else {
                    i12 = i15;
                }
            } else if (i16 != 2) {
                if (i16 == 3) {
                    if (iG4 != 3) {
                    }
                    i12 = i15 + 1;
                } else if (i16 == 4 && (iG4 == 3 || iG4 == 8 || iG4 == 11)) {
                    i12 = i15 + 1;
                } else {
                    i12 = i15;
                }
            } else if (iG4 == 8 || iG4 == 11) {
                i12 = i15 + 1;
            } else {
                i12 = i15;
            }
        }
        return new aa.c(i14, i13, i12);
    }

    public static gs.a n(h4.f fVar, boolean z5) throws ParserException {
        int iG = fVar.g(5);
        if (iG == 31) {
            iG = fVar.g(6) + 32;
        }
        int iL = l(fVar);
        int iG2 = fVar.g(4);
        String strG = n2.q.g(iG, "mp4a.40.");
        if (iG == 5 || iG == 29) {
            iL = l(fVar);
            int iG3 = fVar.g(5);
            if (iG3 == 31) {
                iG3 = fVar.g(6) + 32;
            }
            iG = iG3;
            if (iG == 22) {
                iG2 = fVar.g(4);
            }
        }
        if (z5) {
            if (iG != 1 && iG != 2 && iG != 3 && iG != 4 && iG != 6 && iG != 7 && iG != 17) {
                switch (iG) {
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                        break;
                    default:
                        throw ParserException.c("Unsupported audio object type: " + iG);
                }
            }
            if (fVar.f()) {
                n2.a.u("Unexpected frameLengthFlag = 1");
            }
            if (fVar.f()) {
                fVar.p(14);
            }
            boolean zF = fVar.f();
            if (iG2 == 0) {
                throw new UnsupportedOperationException();
            }
            if (iG == 6 || iG == 20) {
                fVar.p(3);
            }
            if (zF) {
                if (iG == 22) {
                    fVar.p(16);
                }
                if (iG == 17 || iG == 19 || iG == 20 || iG == 23) {
                    fVar.p(3);
                }
                fVar.p(1);
            }
            switch (iG) {
                case 17:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                    int iG4 = fVar.g(2);
                    if (iG4 == 2 || iG4 == 3) {
                        throw ParserException.c("Unsupported epConfig: " + iG4);
                    }
                    break;
            }
        }
        int i11 = f24529b[iG2];
        if (i11 != -1) {
            return new gs.a(iL, i11, strG);
        }
        throw ParserException.a(null, null);
    }

    public static void o(h4.f fVar, b bVar) throws ParserException {
        int iG = fVar.g(5);
        fVar.p(2);
        if (fVar.f()) {
            fVar.p(5);
        }
        if (iG >= 7 && iG <= 10) {
            fVar.o();
        }
        if (fVar.f()) {
            int iG2 = fVar.g(3);
            if (bVar.f24556b == -1 && iG >= 0 && iG <= 15 && (iG2 == 0 || iG2 == 1)) {
                bVar.f24556b = iG;
            }
            if (fVar.f()) {
                v(fVar);
            }
        }
    }

    public static void p(h4.f fVar, b bVar) throws ParserException {
        fVar.p(2);
        boolean zF = fVar.f();
        int iG = fVar.g(8);
        for (int i11 = 0; i11 < iG; i11++) {
            fVar.p(2);
            if (fVar.f()) {
                fVar.p(5);
            }
            if (zF) {
                fVar.p(24);
            } else {
                if (fVar.f()) {
                    if (!fVar.f()) {
                        fVar.p(4);
                    }
                    bVar.f24557c = fVar.g(6) + 1;
                }
                fVar.p(4);
            }
        }
        if (fVar.f()) {
            fVar.p(3);
            if (fVar.f()) {
                v(fVar);
            }
        }
    }

    public static int q(h4.f fVar, int[] iArr) {
        int i11 = 0;
        for (int i12 = 0; i12 < 3 && fVar.f(); i12++) {
            i11++;
        }
        int i13 = 0;
        for (int i14 = 0; i14 < i11; i14++) {
            i13 += 1 << iArr[i14];
        }
        return fVar.g(iArr[i11]) + i13;
    }

    public static k2.h0 r(List list) {
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < list.size(); i11++) {
            String str = (String) list.get(i11);
            String str2 = n2.d0.f29648a;
            String[] strArrSplit = str.split("=", 2);
            if (strArrSplit.length != 2) {
                n2.a.u("Failed to parse Vorbis comment: ".concat(str));
            } else if (strArrSplit[0].equals("METADATA_BLOCK_PICTURE")) {
                try {
                    arrayList.add(v3.a.d(new n2.r(Base64.decode(strArrSplit[1], 0))));
                } catch (RuntimeException e10) {
                    n2.a.v("Failed to parse vorbis picture", e10);
                }
            } else {
                arrayList.add(new a4.a(strArrSplit[0], strArrSplit[1]));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new k2.h0(arrayList);
    }

    public static int s(int i11, n2.r rVar) {
        switch (i11) {
            case 1:
                return 192;
            case 2:
            case 3:
            case 4:
            case 5:
                return 576 << (i11 - 2);
            case 6:
                return rVar.z() + 1;
            case 7:
                return rVar.G() + 1;
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                return 256 << (i11 - 8);
            default:
                return -1;
        }
    }

    public static gf.h t(n2.r rVar) {
        rVar.N(1);
        int iC = rVar.C();
        long j11 = ((long) rVar.f29711b) + ((long) iC);
        int i11 = iC / 18;
        long[] jArrCopyOf = new long[i11];
        long[] jArrCopyOf2 = new long[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            long jT = rVar.t();
            if (jT == -1) {
                jArrCopyOf = Arrays.copyOf(jArrCopyOf, i12);
                jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i12);
                break;
            }
            jArrCopyOf[i12] = jT;
            jArrCopyOf2[i12] = rVar.t();
            rVar.N(2);
        }
        rVar.N((int) (j11 - ((long) rVar.f29711b)));
        return new gf.h(19, jArrCopyOf, jArrCopyOf2);
    }

    public static i0 u(n2.r rVar, boolean z5, boolean z11) throws ParserException {
        if (z5) {
            w(3, rVar, false);
        }
        rVar.x((int) rVar.q(), StandardCharsets.UTF_8);
        long jQ = rVar.q();
        String[] strArr = new String[(int) jQ];
        for (int i11 = 0; i11 < jQ; i11++) {
            strArr[i11] = rVar.x((int) rVar.q(), StandardCharsets.UTF_8);
        }
        if (z11 && (rVar.z() & 1) == 0) {
            throw ParserException.a("framing bit expected to be set", null);
        }
        return new i0(strArr, 0);
    }

    public static void v(h4.f fVar) throws ParserException {
        int iG = fVar.g(6);
        if (iG < 2 || iG > 42) {
            throw ParserException.c(String.format("Invalid language tag bytes number: %d. Must be between 2 and 42.", Integer.valueOf(iG)));
        }
        fVar.p(iG * 8);
    }

    public static boolean w(int i11, n2.r rVar, boolean z5) throws ParserException {
        if (rVar.a() < 7) {
            if (!z5) {
                throw ParserException.a("too short header: " + rVar.a(), null);
            }
            return false;
        }
        if (rVar.z() != i11) {
            if (!z5) {
                throw ParserException.a("expected header type " + Integer.toHexString(i11), null);
            }
            return false;
        }
        if (rVar.z() == 118 && rVar.z() == 111 && rVar.z() == 114 && rVar.z() == 98 && rVar.z() == 105 && rVar.z() == 115) {
            return true;
        }
        if (z5) {
            return false;
        }
        throw ParserException.a(SBbC.RWHn, null);
    }
}
