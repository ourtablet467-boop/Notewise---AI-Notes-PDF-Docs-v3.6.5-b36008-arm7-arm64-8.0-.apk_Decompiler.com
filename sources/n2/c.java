package n2;

import android.util.Pair;
import com.huawei.hms.feature.dynamic.ModuleCopy;
import com.huawei.hms.network.embedded.b2;
import com.huawei.hms.network.embedded.l9;
import com.huawei.hms.network.embedded.p9;
import com.huawei.hms.network.embedded.q0;
import com.huawei.hms.network.embedded.va;
import io.ably.lib.transport.Defaults;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import k2.i0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f29640a = {0, 0, 0, 1};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String[] f29641b = {"", "A", "B", "C"};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Pattern f29642c = Pattern.compile("^\\D?(\\d+)$");

    public static String a(int i11, boolean z5, int i12, int i13, int[] iArr, int i14) {
        Object[] objArr = {f29641b[i11], Integer.valueOf(i12), Integer.valueOf(i13), Character.valueOf(z5 ? 'H' : 'L'), Integer.valueOf(i14)};
        String str = d0.f29648a;
        StringBuilder sb2 = new StringBuilder(String.format(Locale.US, "hvc1.%s%d.%X.%c%d", objArr));
        int length = iArr.length;
        while (length > 0 && iArr[length - 1] == 0) {
            length--;
        }
        for (int i15 = 0; i15 < length; i15++) {
            sb2.append(String.format(".%02X", Integer.valueOf(iArr[i15])));
        }
        return sb2.toString();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:160:0x0266  */
    /* JADX WARN: Code duplicated, block: B:17:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:20:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:237:0x037e  */
    /* JADX WARN: Code duplicated, block: B:240:0x0389  */
    /* JADX WARN: Code duplicated, block: B:464:0x06ea A[PHI: r2
      0x06ea: PHI (r2v66 int) = (r2v65 int), (r2v69 int), (r2v71 int), (r2v73 int), (r2v75 int) binds: [B:445:0x06a8, B:448:0x06b0, B:450:0x06b6, B:452:0x06bc, B:454:0x06c2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:480:0x072c  */
    /* JADX WARN: Code duplicated, block: B:680:0x0a98  */
    /* JADX WARN: Code duplicated, block: B:701:0x0adf  */
    /* JADX WARN: Code duplicated, block: B:703:0x0ae5  */
    /* JADX WARN: Code duplicated, block: B:83:0x017b  */
    /* JADX WARN: Code duplicated, block: B:86:0x0186  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static Pair b(k2.t tVar) {
        byte b11;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        byte b12;
        Integer num;
        Integer numValueOf = 1024;
        Integer numValueOf2 = Integer.valueOf(ModuleCopy.f10510b);
        Integer numValueOf3 = Integer.valueOf(p9.b.k);
        String str = tVar.k;
        k2.j jVar = tVar.E;
        if (str != null) {
            String[] strArrSplit = str.split("\\.");
            if ("video/dolby-vision".equals(tVar.f25634o)) {
                if (strArrSplit.length < 3) {
                    k2.a.e0("Ignoring malformed Dolby Vision codec string: ", str);
                    return null;
                }
                Matcher matcher = f29642c.matcher(strArrSplit[1]);
                if (!matcher.matches()) {
                    k2.a.e0("Ignoring malformed Dolby Vision codec string: ", str);
                    return null;
                }
                String strGroup = matcher.group(1);
                if (strGroup != null) {
                    switch (strGroup) {
                        case "00":
                            num = 1;
                            break;
                        case "01":
                            num = 2;
                            break;
                        case "02":
                            num = 4;
                            break;
                        case "03":
                            num = 8;
                            break;
                        case "04":
                            num = 16;
                            break;
                        case "05":
                            num = 32;
                            break;
                        case "06":
                            num = 64;
                            break;
                        case "07":
                            num = 128;
                            break;
                        case "08":
                            num = 256;
                            break;
                        case "09":
                            num = 512;
                            break;
                        case "10":
                            num = numValueOf;
                            break;
                        default:
                            num = null;
                            break;
                    }
                } else {
                    num = null;
                }
                if (num == null) {
                    k2.a.e0("Unknown Dolby Vision profile string: ", strGroup);
                    return null;
                }
                String str2 = strArrSplit[2];
                if (str2 != null) {
                    switch (str2) {
                        case "01":
                            numValueOf = 1;
                            break;
                        case "02":
                            numValueOf = 2;
                            break;
                        case "03":
                            numValueOf = 4;
                            break;
                        case "04":
                            numValueOf = 8;
                            break;
                        case "05":
                            numValueOf = 16;
                            break;
                        case "06":
                            numValueOf = 32;
                            break;
                        case "07":
                            numValueOf = 64;
                            break;
                        case "08":
                            numValueOf = 128;
                            break;
                        case "09":
                            numValueOf = 256;
                            break;
                        case "10":
                            numValueOf = 512;
                            break;
                        case "11":
                            break;
                        case "12":
                            numValueOf = numValueOf2;
                            break;
                        case "13":
                            numValueOf = numValueOf3;
                            break;
                        default:
                            numValueOf = null;
                            break;
                    }
                } else {
                    numValueOf = null;
                }
                if (numValueOf != null) {
                    return new Pair(num, numValueOf);
                }
                k2.a.e0("Unknown Dolby Vision level string: ", str2);
                return null;
            }
            String str3 = strArrSplit[0];
            str3.getClass();
            switch (str3) {
                case "ac-4":
                    b11 = 0;
                    break;
                case "apv1":
                    b11 = 1;
                    break;
                case "av01":
                    b11 = 2;
                    break;
                case "avc1":
                    b11 = 3;
                    break;
                case "avc2":
                    b11 = 4;
                    break;
                case "hev1":
                    b11 = 5;
                    break;
                case "hvc1":
                    b11 = 6;
                    break;
                case "iamf":
                    b11 = 7;
                    break;
                case "mp4a":
                    b11 = 8;
                    break;
                case "s263":
                    b11 = 9;
                    break;
                case "vp09":
                    b11 = 10;
                    break;
                case "vvc1":
                    b11 = 11;
                    break;
                case "vvi1":
                    b11 = 12;
                    break;
                default:
                    b11 = -1;
                    break;
            }
            int i28 = 8192;
            switch (b11) {
                case 0:
                    if (strArrSplit.length != 4) {
                        k2.a.e0("Ignoring malformed AC-4 codec string: ", str);
                        return null;
                    }
                    try {
                        int i29 = Integer.parseInt(strArrSplit[1]);
                        int i31 = Integer.parseInt(strArrSplit[2]);
                        int i32 = Integer.parseInt(strArrSplit[3]);
                        if (i29 != 0) {
                            if (i29 != 1) {
                                if (i29 != 2) {
                                    i11 = -1;
                                } else if (i31 == 1) {
                                    i11 = 1026;
                                } else if (i31 == 2) {
                                    i11 = 1028;
                                } else {
                                    i11 = -1;
                                }
                            } else if (i31 == 0) {
                                i11 = 513;
                            } else if (i31 == 1) {
                                i11 = 514;
                            } else {
                                i11 = -1;
                            }
                        } else if (i31 == 0) {
                            i11 = 257;
                        } else {
                            i11 = -1;
                        }
                        if (i11 == -1) {
                            a.u("Unknown AC-4 profile: " + i29 + "." + i31);
                            return null;
                        }
                        if (i32 == 0) {
                            i12 = 1;
                        } else if (i32 == 1) {
                            i12 = 2;
                        } else if (i32 == 2) {
                            i12 = 4;
                        } else {
                            if (i32 != 3) {
                                if (i32 != 4) {
                                    i13 = -1;
                                    i12 = -1;
                                } else {
                                    i12 = 16;
                                }
                                if (i12 == i13) {
                                    return new Pair(Integer.valueOf(i11), Integer.valueOf(i12));
                                }
                                k2.a.c0(i32, "Unknown AC-4 level: ");
                                return null;
                            }
                            i12 = 8;
                        }
                        i13 = -1;
                        if (i12 == i13) {
                            return new Pair(Integer.valueOf(i11), Integer.valueOf(i12));
                        }
                        k2.a.c0(i32, "Unknown AC-4 level: ");
                        return null;
                    } catch (NumberFormatException unused) {
                        k2.a.e0("Ignoring malformed AC-4 codec string: ", str);
                        return null;
                    }
                case 1:
                    if (strArrSplit.length < 4) {
                        k2.a.e0("Ignoring malformed APV codec string: ", str);
                        return null;
                    }
                    try {
                        int i33 = Integer.parseInt(strArrSplit[1].substring(4));
                        int i34 = Integer.parseInt(strArrSplit[2].substring(4));
                        int i35 = Integer.parseInt(strArrSplit[3].substring(4));
                        if (i33 == 33) {
                            i28 = 1;
                        } else if (i33 != 44) {
                            k2.a.c0(i33, "Ignoring invalid APV profile: ");
                            return null;
                        }
                        int i36 = (i34 / 30) * 2;
                        if (i34 % 30 == 0) {
                            i36--;
                        }
                        return new Pair(Integer.valueOf(i28), Integer.valueOf((256 << (i36 - 1)) | (1 << i35)));
                    } catch (NumberFormatException e10) {
                        a.v("Ignoring malformed APV codec string: " + str, e10);
                        return null;
                    }
                case 2:
                    if (strArrSplit.length < 4) {
                        k2.a.e0("Ignoring malformed AV1 codec string: ", str);
                        return null;
                    }
                    try {
                        int i37 = Integer.parseInt(strArrSplit[1]);
                        int i38 = Integer.parseInt(strArrSplit[2].substring(0, 2));
                        int i39 = Integer.parseInt(strArrSplit[3]);
                        if (i37 != 0) {
                            k2.a.c0(i37, "Unknown AV1 profile: ");
                            return null;
                        }
                        int i41 = 8;
                        if (i39 != 8 && i39 != 10) {
                            k2.a.c0(i39, "Unknown AV1 bit depth: ");
                            return null;
                        }
                        int i42 = i39 == 8 ? 1 : (jVar == null || !(jVar.f25535d != null || (i14 = jVar.f25534c) == 7 || i14 == 6)) ? 2 : p9.b.k;
                        switch (i38) {
                            case 0:
                                i41 = 1;
                                break;
                            case 1:
                                i41 = 2;
                                break;
                            case 2:
                                i41 = 4;
                                break;
                            case 3:
                                break;
                            case 4:
                                i41 = 16;
                                break;
                            case 5:
                                i41 = 32;
                                break;
                            case 6:
                                i41 = 64;
                                break;
                            case 7:
                                i41 = 128;
                                break;
                            case 8:
                                i41 = 256;
                                break;
                            case 9:
                                i41 = 512;
                                break;
                            case 10:
                                i41 = 1024;
                                break;
                            case 11:
                                i41 = ModuleCopy.f10510b;
                                break;
                            case 12:
                                i41 = p9.b.k;
                                break;
                            case 13:
                                i41 = 8192;
                                break;
                            case 14:
                                i41 = 16384;
                                break;
                            case 15:
                                i41 = 32768;
                                break;
                            case 16:
                                i41 = 65536;
                                break;
                            case 17:
                                i41 = 131072;
                                break;
                            case 18:
                                i41 = 262144;
                                break;
                            case 19:
                                i41 = 524288;
                                break;
                            case 20:
                                i41 = 1048576;
                                break;
                            case 21:
                                i41 = 2097152;
                                break;
                            case 22:
                                i41 = 4194304;
                                break;
                            case 23:
                                i41 = 8388608;
                                break;
                            default:
                                i41 = -1;
                                break;
                        }
                        if (i41 != -1) {
                            return new Pair(Integer.valueOf(i42), Integer.valueOf(i41));
                        }
                        k2.a.c0(i38, "Unknown AV1 level: ");
                        return null;
                    } catch (NumberFormatException unused2) {
                        k2.a.e0("Ignoring malformed AV1 codec string: ", str);
                        return null;
                    }
                case 3:
                case 4:
                    if (strArrSplit.length < 2) {
                        k2.a.e0("Ignoring malformed AVC codec string: ", str);
                        return null;
                    }
                    try {
                        if (strArrSplit[1].length() == 6) {
                            i15 = 16;
                            i16 = Integer.parseInt(strArrSplit[1].substring(0, 2), 16);
                            i17 = Integer.parseInt(strArrSplit[1].substring(4), 16);
                        } else {
                            i15 = 16;
                            if (strArrSplit.length < 3) {
                                a.u("Ignoring malformed AVC codec string: " + str);
                                return null;
                            }
                            i16 = Integer.parseInt(strArrSplit[1]);
                            i17 = Integer.parseInt(strArrSplit[2]);
                        }
                        if (i16 == 66) {
                            i18 = -1;
                            i19 = 1;
                        } else if (i16 == 77) {
                            i18 = -1;
                            i19 = 2;
                        } else if (i16 == 88) {
                            i18 = -1;
                            i19 = 4;
                        } else if (i16 == 100) {
                            i18 = -1;
                            i19 = 8;
                        } else if (i16 == 110) {
                            i19 = i15;
                            i18 = -1;
                        } else if (i16 == 122) {
                            i18 = -1;
                            i19 = 32;
                        } else if (i16 != 244) {
                            i18 = -1;
                            i19 = -1;
                        } else {
                            i18 = -1;
                            i19 = 64;
                        }
                        if (i19 == i18) {
                            k2.a.c0(i16, "Unknown AVC profile: ");
                            return null;
                        }
                        switch (i17) {
                            case 10:
                                i15 = 1;
                                break;
                            case 11:
                                i15 = 4;
                                break;
                            case 12:
                                i15 = 8;
                                break;
                            case 13:
                                break;
                            default:
                                switch (i17) {
                                    case 20:
                                        i15 = 32;
                                        break;
                                    case 21:
                                        i15 = 64;
                                        break;
                                    case 22:
                                        i15 = 128;
                                        break;
                                    default:
                                        switch (i17) {
                                            case 30:
                                                i15 = 256;
                                                break;
                                            case 31:
                                                i15 = 512;
                                                break;
                                            case 32:
                                                i15 = 1024;
                                                break;
                                            default:
                                                switch (i17) {
                                                    case 40:
                                                        i15 = ModuleCopy.f10510b;
                                                        break;
                                                    case WIRE_AI_ERROR_NOTE_NOT_FOUND_VALUE:
                                                        i15 = p9.b.k;
                                                        break;
                                                    case WIRE_AI_ERROR_SESSION_NOT_FOUND_VALUE:
                                                        i15 = 8192;
                                                        break;
                                                    default:
                                                        switch (i17) {
                                                            case 50:
                                                                i15 = 16384;
                                                                break;
                                                            case 51:
                                                                i15 = 32768;
                                                                break;
                                                            case 52:
                                                                i15 = 65536;
                                                                break;
                                                            default:
                                                                i15 = -1;
                                                                break;
                                                        }
                                                        break;
                                                }
                                                break;
                                        }
                                        break;
                                }
                                break;
                        }
                        if (i15 != -1) {
                            return new Pair(Integer.valueOf(i19), Integer.valueOf(i15));
                        }
                        k2.a.c0(i17, "Unknown AVC level: ");
                        return null;
                    } catch (NumberFormatException unused3) {
                        k2.a.e0("Ignoring malformed AVC codec string: ", str);
                        return null;
                    }
                case 5:
                case 6:
                    return c(str, strArrSplit, jVar);
                case 7:
                    if (strArrSplit.length < 4) {
                        k2.a.e0("Ignoring malformed IAMF codec string: ", str);
                        return null;
                    }
                    try {
                        int i43 = 1 << (Integer.parseInt(strArrSplit[1]) + 16);
                        String str4 = strArrSplit[3];
                        str4.getClass();
                        switch (str4) {
                            case "Opus":
                                i21 = 1;
                                break;
                            case "fLaC":
                                i21 = 4;
                                break;
                            case "ipcm":
                                i21 = 8;
                                break;
                            case "mp4a":
                                i21 = 2;
                                break;
                            default:
                                a.u("Ignoring unknown codec identifier for IAMF auxiliary profile: " + strArrSplit[3]);
                                return null;
                        }
                        return new Pair(Integer.valueOf(i43 | 16777216 | i21), 0);
                    } catch (NumberFormatException e11) {
                        a.v("Ignoring malformed primary profile in IAMF codec string: " + strArrSplit[1], e11);
                        return null;
                    }
                case 8:
                    if (strArrSplit.length != 3) {
                        k2.a.e0("Ignoring malformed MP4A codec string: ", str);
                        return null;
                    }
                    try {
                        if ("audio/mp4a-latm".equals(i0.e(Integer.parseInt(strArrSplit[1], 16)))) {
                            int i44 = Integer.parseInt(strArrSplit[2]);
                            int i45 = 17;
                            if (i44 == 17) {
                                i22 = i45;
                                i23 = -1;
                            } else {
                                if (i44 != 20) {
                                    i45 = 23;
                                    if (i44 != 23) {
                                        i45 = 29;
                                        if (i44 != 29) {
                                            i45 = 39;
                                            if (i44 != 39) {
                                                i45 = 42;
                                                if (i44 != 42) {
                                                    switch (i44) {
                                                        case 1:
                                                            i23 = -1;
                                                            i22 = 1;
                                                            break;
                                                        case 2:
                                                            i23 = -1;
                                                            i22 = 2;
                                                            break;
                                                        case 3:
                                                            i23 = -1;
                                                            i22 = 3;
                                                            break;
                                                        case 4:
                                                            i23 = -1;
                                                            i22 = 4;
                                                            break;
                                                        case 5:
                                                            i22 = 5;
                                                            break;
                                                        case 6:
                                                            i23 = -1;
                                                            i22 = 6;
                                                            break;
                                                        default:
                                                            i23 = -1;
                                                            i22 = -1;
                                                            break;
                                                    }
                                                } else {
                                                    i22 = i45;
                                                }
                                            } else {
                                                i22 = i45;
                                            }
                                        } else {
                                            i22 = i45;
                                        }
                                    } else {
                                        i22 = i45;
                                    }
                                } else {
                                    i22 = 20;
                                }
                                i23 = -1;
                            }
                            if (i22 != i23) {
                                return new Pair(Integer.valueOf(i22), 0);
                            }
                        }
                    } catch (NumberFormatException unused4) {
                        k2.a.e0("Ignoring malformed MP4A codec string: ", str);
                        return null;
                    }
                    break;
                case 9:
                    Pair pair = new Pair(1, 1);
                    if (strArrSplit.length < 3) {
                        k2.a.e0("Ignoring malformed H263 codec string: ", str);
                        return pair;
                    }
                    try {
                        return new Pair(Integer.valueOf(Integer.parseInt(strArrSplit[1])), Integer.valueOf(Integer.parseInt(strArrSplit[2])));
                    } catch (NumberFormatException unused5) {
                        k2.a.e0("Ignoring malformed H263 codec string: ", str);
                        return pair;
                    }
                case 10:
                    if (strArrSplit.length < 3) {
                        k2.a.e0("Ignoring malformed VP9 codec string: ", str);
                        return null;
                    }
                    try {
                        int i46 = Integer.parseInt(strArrSplit[1]);
                        int i47 = Integer.parseInt(strArrSplit[2]);
                        if (i46 == 0) {
                            i24 = 1;
                        } else if (i46 == 1) {
                            i24 = 2;
                        } else if (i46 != 2) {
                            i24 = i46 != 3 ? -1 : 8;
                        } else {
                            i24 = 4;
                        }
                        if (i24 == -1) {
                            k2.a.c0(i46, "Unknown VP9 profile: ");
                            return null;
                        }
                        if (i47 == 10) {
                            i25 = -1;
                            i26 = 1;
                        } else if (i47 == 11) {
                            i25 = -1;
                            i26 = 2;
                        } else if (i47 == 20) {
                            i25 = -1;
                            i26 = 4;
                        } else if (i47 == 21) {
                            i25 = -1;
                            i26 = 8;
                        } else if (i47 == 30) {
                            i25 = -1;
                            i26 = 16;
                        } else if (i47 == 31) {
                            i25 = -1;
                            i26 = 32;
                        } else if (i47 == 40) {
                            i25 = -1;
                            i26 = 64;
                        } else if (i47 != 41) {
                            if (i47 == 50) {
                                i26 = 256;
                            } else if (i47 != 51) {
                                switch (i47) {
                                    case q0.f13308r /* 60 */:
                                        i25 = -1;
                                        i26 = ModuleCopy.f10510b;
                                        break;
                                    case 61:
                                        i25 = -1;
                                        i26 = p9.b.k;
                                        break;
                                    case 62:
                                        i26 = 8192;
                                        break;
                                    default:
                                        i25 = -1;
                                        i26 = -1;
                                        break;
                                }
                            } else {
                                i25 = -1;
                                i26 = 512;
                            }
                            i25 = -1;
                        } else {
                            i25 = -1;
                            i26 = 128;
                        }
                        if (i26 != i25) {
                            return new Pair(Integer.valueOf(i24), Integer.valueOf(i26));
                        }
                        k2.a.c0(i47, "Unknown VP9 level: ");
                        return null;
                    } catch (NumberFormatException unused6) {
                        k2.a.e0("Ignoring malformed VP9 codec string: ", str);
                        return null;
                    }
                case 11:
                case 12:
                    if (strArrSplit.length < 3) {
                        k2.a.e0("Ignoring malformed VVC codec string: ", str);
                        return null;
                    }
                    try {
                        int i48 = Integer.parseInt(strArrSplit[1]);
                        if (i48 == 1) {
                            i27 = (jVar == null || jVar.f25534c != 6) ? (jVar == null || jVar.f25536e != 8) ? 2 : 1 : p9.b.k;
                        } else {
                            if (i48 != 65) {
                                a.u("Unknown VVC profile IDC: " + strArrSplit[1]);
                                return null;
                            }
                            i27 = 4;
                        }
                        String str5 = strArrSplit[2];
                        if (str5 != null) {
                            switch (str5.hashCode()) {
                                case 70918:
                                    if (!str5.equals("H64")) {
                                        b12 = -1;
                                    } else {
                                        b12 = 0;
                                    }
                                    break;
                                case 70921:
                                    if (!str5.equals("H67")) {
                                        b12 = -1;
                                    } else {
                                        b12 = 1;
                                    }
                                    break;
                                case 70976:
                                    if (!str5.equals("H80")) {
                                        b12 = -1;
                                    } else {
                                        b12 = 2;
                                    }
                                    break;
                                case 70979:
                                    if (!str5.equals("H83")) {
                                        b12 = -1;
                                    } else {
                                        b12 = 3;
                                    }
                                    break;
                                case 70982:
                                    if (!str5.equals("H86")) {
                                        b12 = -1;
                                    } else {
                                        b12 = 4;
                                    }
                                    break;
                                case 71013:
                                    if (!str5.equals("H96")) {
                                        b12 = -1;
                                    } else {
                                        b12 = 5;
                                    }
                                    break;
                                case 74609:
                                    if (!str5.equals("L16")) {
                                        b12 = -1;
                                    } else {
                                        b12 = 6;
                                    }
                                    break;
                                case 74667:
                                    if (!str5.equals("L32")) {
                                        b12 = -1;
                                    } else {
                                        b12 = 7;
                                    }
                                    break;
                                case 74670:
                                    if (!str5.equals("L35")) {
                                        b12 = -1;
                                    } else {
                                        b12 = 8;
                                    }
                                    break;
                                case 74704:
                                    if (!str5.equals("L48")) {
                                        b12 = -1;
                                    } else {
                                        b12 = 9;
                                    }
                                    break;
                                case 74728:
                                    if (!str5.equals("L51")) {
                                        b12 = -1;
                                    } else {
                                        b12 = 10;
                                    }
                                    break;
                                case 74762:
                                    if (!str5.equals("L64")) {
                                        b12 = -1;
                                    } else {
                                        b12 = 11;
                                    }
                                    break;
                                case 74765:
                                    if (!str5.equals("L67")) {
                                        b12 = -1;
                                    } else {
                                        b12 = 12;
                                    }
                                    break;
                                case 74820:
                                    if (!str5.equals("L80")) {
                                        b12 = -1;
                                    } else {
                                        b12 = com.huawei.hms.network.embedded.b.f11802f;
                                    }
                                    break;
                                case 74823:
                                    if (!str5.equals("L83")) {
                                        b12 = -1;
                                    } else {
                                        b12 = 14;
                                    }
                                    break;
                                case 74826:
                                    if (!str5.equals("L86")) {
                                        b12 = -1;
                                    } else {
                                        b12 = 15;
                                    }
                                    break;
                                case 74857:
                                    if (!str5.equals("L96")) {
                                        b12 = -1;
                                    } else {
                                        b12 = 16;
                                    }
                                    break;
                                case 2193610:
                                    if (!str5.equals("H112")) {
                                        b12 = -1;
                                    } else {
                                        b12 = 17;
                                    }
                                    break;
                                case 2193647:
                                    if (!str5.equals("H128")) {
                                        b12 = -1;
                                    } else {
                                        b12 = 18;
                                    }
                                    break;
                                case 2193705:
                                    if (!str5.equals("H144")) {
                                        b12 = -1;
                                    } else {
                                        b12 = 19;
                                    }
                                    break;
                                case 2312774:
                                    if (!str5.equals("L112")) {
                                        b12 = -1;
                                    } else {
                                        b12 = 20;
                                    }
                                    break;
                                case 2312811:
                                    if (!str5.equals("L128")) {
                                        b12 = -1;
                                    } else {
                                        b12 = 21;
                                    }
                                    break;
                                case 2312869:
                                    if (!str5.equals("L144")) {
                                        b12 = -1;
                                    } else {
                                        b12 = 22;
                                    }
                                    break;
                                default:
                                    b12 = -1;
                                    break;
                            }
                            switch (b12) {
                                case 0:
                                    numValueOf = 64;
                                    break;
                                case 1:
                                    numValueOf = 256;
                                    break;
                                case 2:
                                    break;
                                case 3:
                                    numValueOf = numValueOf3;
                                    break;
                                case 4:
                                    numValueOf = 16384;
                                    break;
                                case 5:
                                    numValueOf = Integer.valueOf(va.f14034h);
                                    break;
                                case 6:
                                    numValueOf = 1;
                                    break;
                                case 7:
                                    numValueOf = 2;
                                    break;
                                case 8:
                                    numValueOf = 4;
                                    break;
                                case 9:
                                    numValueOf = 8;
                                    break;
                                case 10:
                                    numValueOf = 16;
                                    break;
                                case 11:
                                    numValueOf = 32;
                                    break;
                                case 12:
                                    numValueOf = 128;
                                    break;
                                case 13:
                                    numValueOf = 512;
                                    break;
                                case 14:
                                    numValueOf = numValueOf2;
                                    break;
                                case 15:
                                    numValueOf = 8192;
                                    break;
                                case 16:
                                    numValueOf = Integer.valueOf(b2.f11821e);
                                    break;
                                case 17:
                                    numValueOf = Integer.valueOf(l9.f12755p);
                                    break;
                                case 18:
                                    numValueOf = 1048576;
                                    break;
                                case 19:
                                    numValueOf = 4194304;
                                    break;
                                case 20:
                                    numValueOf = 131072;
                                    break;
                                case 21:
                                    numValueOf = 524288;
                                    break;
                                case 22:
                                    numValueOf = Integer.valueOf(com.huawei.hms.network.embedded.k.e.f12587b);
                                    break;
                                default:
                                    numValueOf = null;
                                    break;
                            }
                        } else {
                            numValueOf = null;
                        }
                        if (numValueOf != null) {
                            return new Pair(Integer.valueOf(i27), numValueOf);
                        }
                        k2.a.e0("Unknown VVC level string: ", str5);
                        return null;
                    } catch (NumberFormatException unused7) {
                        k2.a.e0("Ignoring malformed VVC codec string: ", str);
                        return null;
                    }
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:165:0x0378  */
    /* JADX WARN: Code duplicated, block: B:167:0x0381  */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static Pair c(String str, String[] strArr, k2.j jVar) {
        int i11;
        Integer numValueOf;
        if (strArr.length < 4) {
            k2.a.e0("Ignoring malformed HEVC codec string: ", str);
            return null;
        }
        Matcher matcher = f29642c.matcher(strArr[1]);
        if (!matcher.matches()) {
            k2.a.e0("Ignoring malformed HEVC codec string: ", str);
            return null;
        }
        String strGroup = matcher.group(1);
        if ("1".equals(strGroup)) {
            i11 = 1;
        } else if ("2".equals(strGroup)) {
            i11 = (jVar == null || jVar.f25534c != 6) ? 2 : 4096;
        } else {
            if (!Defaults.ABLY_PROTOCOL_VERSION.equals(strGroup)) {
                k2.a.e0("Unknown HEVC profile string: ", strGroup);
                return null;
            }
            i11 = 6;
        }
        String str2 = strArr[3];
        if (str2 != null) {
            switch (str2) {
                case "H30":
                    numValueOf = 2;
                    break;
                case "H60":
                    numValueOf = 8;
                    break;
                case "H63":
                    numValueOf = 32;
                    break;
                case "H90":
                    numValueOf = 128;
                    break;
                case "H93":
                    numValueOf = 512;
                    break;
                case "L30":
                    numValueOf = 1;
                    break;
                case "L60":
                    numValueOf = 4;
                    break;
                case "L63":
                    numValueOf = 16;
                    break;
                case "L90":
                    numValueOf = 64;
                    break;
                case "L93":
                    numValueOf = 256;
                    break;
                case "H120":
                    numValueOf = Integer.valueOf(ModuleCopy.f10510b);
                    break;
                case "H123":
                    numValueOf = 8192;
                    break;
                case "H150":
                    numValueOf = Integer.valueOf(b2.f11821e);
                    break;
                case "H153":
                    numValueOf = 131072;
                    break;
                case "H156":
                    numValueOf = 524288;
                    break;
                case "H180":
                    numValueOf = Integer.valueOf(com.huawei.hms.network.embedded.k.e.f12587b);
                    break;
                case "H183":
                    numValueOf = 8388608;
                    break;
                case "H186":
                    numValueOf = 33554432;
                    break;
                case "L120":
                    numValueOf = 1024;
                    break;
                case "L123":
                    numValueOf = Integer.valueOf(p9.b.k);
                    break;
                case "L150":
                    numValueOf = 16384;
                    break;
                case "L153":
                    numValueOf = Integer.valueOf(va.f14034h);
                    break;
                case "L156":
                    numValueOf = Integer.valueOf(l9.f12755p);
                    break;
                case "L180":
                    numValueOf = 1048576;
                    break;
                case "L183":
                    numValueOf = 4194304;
                    break;
                case "L186":
                    numValueOf = 16777216;
                    break;
                default:
                    break;
            }
            if (numValueOf == null) {
                return new Pair(Integer.valueOf(i11), numValueOf);
            }
            k2.a.e0("Unknown HEVC level string: ", str2);
            return null;
        }
        numValueOf = null;
        if (numValueOf == null) {
            return new Pair(Integer.valueOf(i11), numValueOf);
        }
        k2.a.e0("Unknown HEVC level string: ", str2);
        return null;
    }
}
