package k2;

import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.huawei.hms.network.embedded.ra;
import com.revenuecat.purchases.common.networking.RCHTTPStatusCodes;
import es.wMBu.UeRcSHE;
import io.ably.lib.platform.Oq.tgIawRYiTG;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import k8.e2;
import ma.o2;
import org.xml.sax.Attributes;
import xh.ILq.ctspoNwSI;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class a {
    public static int[] I(int i11, int[] iArr) {
        int length = iArr.length + 1;
        int[] iArr2 = new int[length];
        for (int i12 = 0; i12 < i11; i12++) {
            iArr2[i12] = iArr[i12];
        }
        iArr2[i11] = 1;
        for (int i13 = i11 + 1; i13 < length; i13++) {
            iArr2[i13] = iArr[i13 - 1];
        }
        return iArr2;
    }

    public static int J(int i11, int i12) {
        return (((i12 + 1) / 2) * ((i11 + 1) / 2) * 2) + (i11 * i12);
    }

    public static final void K(int i11, int i12, int i13, int i14) {
        na.f0.a(String.format("The given number of elements (%d) does not match the image (%s) in %d x %d. The expected number of elements should be at least %d.", Integer.valueOf(i12), i0(i11), Integer.valueOf(i13), Integer.valueOf(i14), Integer.valueOf(O(i11, i13, i14))), i12 >= O(i11, i13, i14));
    }

    public static final void L(int i11, String str) {
        if (i11 == 1 || i11 == 2) {
            return;
        }
        StringBuilder sbD = z.d.d(str, " only supports RGB and GRAYSCALE formats, but not ");
        sbD.append(i0(i11));
        throw new UnsupportedOperationException(sbD.toString());
    }

    public static final void M(int i11, int[] iArr) {
        String str;
        L(i11, "assertShape()");
        int[] iArrN = N(i11, iArr);
        boolean z5 = false;
        if (iArrN[0] == 1 && iArrN[1] > 0 && iArrN[2] > 0) {
            int i12 = iArrN[3];
            int i13 = 1;
            if (i11 == 1) {
                i13 = 3;
            } else if (i11 != 2) {
                throw new UnsupportedOperationException("getChannelValue() is unsupported for the color space type ".concat(i0(i11)));
            }
            if (i12 == i13) {
                z5 = true;
            }
        }
        StringBuilder sb2 = new StringBuilder();
        if (i11 == 1) {
            str = "The shape of a RGB image should be (h, w, c) or (1, h, w, c), and channels representing R, G, B in order. ";
        } else {
            if (i11 != 2) {
                throw new UnsupportedOperationException("getShapeInfoMessage() is unsupported for the color space type ".concat(i0(i11)));
            }
            str = "The shape of a grayscale image should be (h, w) or (1, h, w, 1). ";
        }
        sb2.append(str);
        sb2.append("The provided image shape is ");
        sb2.append(Arrays.toString(iArr));
        na.f0.a(sb2.toString(), z5);
    }

    public static int[] N(int i11, int[] iArr) {
        if (i11 == 1) {
            int length = iArr.length;
            if (length == 3) {
                return I(0, iArr);
            }
            if (length == 4) {
                return iArr;
            }
            throw new IllegalArgumentException("The shape of a RGB image should be (h, w, c) or (1, h, w, c), and channels representing R, G, B in order. The provided image shape is " + Arrays.toString(iArr));
        }
        if (i11 != 2) {
            throw new UnsupportedOperationException("getNormalizedShape() is unsupported for the color space type ".concat(i0(i11)));
        }
        int length2 = iArr.length;
        if (length2 == 2) {
            return I(3, I(0, iArr));
        }
        if (length2 == 4) {
            return iArr;
        }
        throw new IllegalArgumentException("The shape of a grayscale image should be (h, w) or (1, h, w, 1). The provided image shape is " + Arrays.toString(iArr));
    }

    public static int O(int i11, int i12, int i13) {
        switch (i11) {
            case 1:
                return i12 * i13 * 3;
            case 2:
                return i12 * i13;
            case 3:
                return J(i12, i13);
            case 4:
                return J(i12, i13);
            case 5:
                return J(i12, i13);
            case 6:
                return J(i12, i13);
            default:
                return J(i12, i13);
        }
    }

    public static final boolean P(int i11) {
        return i11 == 4 || i11 == 5 || i11 == 6 || i11 == 7;
    }

    public static String Q(String str, char c8) {
        StringBuilder sb2 = new StringBuilder();
        int length = str.length();
        for (int i11 = 0; i11 < length; i11++) {
            char cCharAt = str.charAt(i11);
            if (Character.isUpperCase(cCharAt) && sb2.length() != 0) {
                sb2.append(c8);
            }
            sb2.append(cCharAt);
        }
        return sb2.toString();
    }

    public static String R(String str) {
        int length = str.length();
        for (int i11 = 0; i11 < length; i11++) {
            char cCharAt = str.charAt(i11);
            if (Character.isLetter(cCharAt)) {
                if (Character.isUpperCase(cCharAt)) {
                    break;
                }
                char upperCase = Character.toUpperCase(cCharAt);
                if (i11 == 0) {
                    return upperCase + str.substring(1);
                }
                return str.substring(0, i11) + upperCase + str.substring(i11 + 1);
            }
        }
        return str;
    }

    public static float S(float f10, float f11, float f12, float f13) {
        return ((f10 - f11) * f12) + f13;
    }

    public static int T(int i11, int i12, String str) {
        return (str.hashCode() + i11) * i12;
    }

    public static int U(int i11, int i12, boolean z5) {
        return (Boolean.hashCode(z5) + i11) * i12;
    }

    public static int V(Attributes attributes, int i11) {
        return e2.a(attributes.getLocalName(i11)).ordinal();
    }

    public static String W(String str, String str2, String str3, String str4) {
        return str + str2 + str3 + str4;
    }

    public static String X(StringBuilder sb2, int i11, char c8) {
        sb2.append(i11);
        sb2.append(c8);
        return sb2.toString();
    }

    public static StringBuilder Y(String str, String str2, String str3, String str4, String str5) {
        StringBuilder sb2 = new StringBuilder(str);
        sb2.append(str2);
        sb2.append(str3);
        sb2.append(str4);
        sb2.append(str5);
        return sb2;
    }

    public static HashMap Z(Class cls, la.a aVar) {
        HashMap map = new HashMap();
        map.put(cls, aVar);
        return map;
    }

    public static la.a a0(int i11, HashMap map) {
        Collections.unmodifiableMap(new HashMap(map));
        return new la.a(i11);
    }

    public static void b0(int i11, int i12, int i13, int i14, int i15) {
        n2.d0.F(i11);
        n2.d0.F(i12);
        n2.d0.F(i13);
        n2.d0.F(i14);
        n2.d0.F(i15);
    }

    public static void c0(int i11, String str) {
        n2.a.u(str + i11);
    }

    public static void d0(int i11, HashMap map, String str, int i12, String str2) {
        map.put(str, Integer.valueOf(i11));
        map.put(str2, Integer.valueOf(i12));
    }

    public static void e0(String str, String str2) {
        n2.a.u(str + str2);
    }

    public static void f0(String str, String str2, String str3, String str4, String str5) {
        o2.a(str);
        o2.a(str2);
        o2.a(str3);
        o2.a(str4);
        o2.a(str5);
    }

    public static void g0(HashMap map) {
        Collections.unmodifiableMap(new HashMap(map));
    }

    public static void h0(HashMap map, String str, Integer num, int i11, String str2) {
        map.put(str, num);
        map.put(str2, Integer.valueOf(i11));
    }

    public static /* synthetic */ String i0(int i11) {
        switch (i11) {
            case 1:
                return "RGB";
            case 2:
                return "GRAYSCALE";
            case 3:
                return "NV12";
            case 4:
                return "NV21";
            case 5:
                return "YV12";
            case 6:
                return "YV21";
            case 7:
                return "YUV_420_888";
            default:
                throw null;
        }
    }

    public static /* synthetic */ int j0(String str) {
        if (str == null) {
            throw new NullPointerException("Name is null");
        }
        if (str.equals("pad")) {
            return 1;
        }
        if (str.equals("reflect")) {
            return 2;
        }
        if (str.equals("repeat")) {
            return 3;
        }
        throw new IllegalArgumentException("No enum constant com.caverock.androidsvg.SVG.GradientSpread.".concat(str));
    }

    public static /* synthetic */ int k0(String str) {
        if (str == null) {
            throw new NullPointerException("Name is null");
        }
        if (str.equals("px")) {
            return 1;
        }
        if (str.equals(ctspoNwSI.dRAst)) {
            return 2;
        }
        if (str.equals("ex")) {
            return 3;
        }
        if (str.equals("in")) {
            return 4;
        }
        if (str.equals("cm")) {
            return 5;
        }
        if (str.equals("mm")) {
            return 6;
        }
        if (str.equals("pt")) {
            return 7;
        }
        if (str.equals("pc")) {
            return 8;
        }
        if (str.equals("percent")) {
            return 9;
        }
        throw new IllegalArgumentException("No enum constant com.caverock.androidsvg.SVG.Unit.".concat(str));
    }

    public static /* synthetic */ int l0(String str) {
        if (str == null) {
            throw new NullPointerException("Name is null");
        }
        if (str.equals("Adlm")) {
            return 1;
        }
        if (str.equals("Afak")) {
            return 2;
        }
        if (str.equals("Aghb")) {
            return 3;
        }
        if (str.equals("Ahom")) {
            return 4;
        }
        if (str.equals("Arab")) {
            return 5;
        }
        if (str.equals("Aran")) {
            return 6;
        }
        if (str.equals("Armi")) {
            return 7;
        }
        if (str.equals("Armn")) {
            return 8;
        }
        if (str.equals("Avst")) {
            return 9;
        }
        if (str.equals("Bali")) {
            return 10;
        }
        if (str.equals("Bamu")) {
            return 11;
        }
        if (str.equals("Bass")) {
            return 12;
        }
        if (str.equals("Batk")) {
            return 13;
        }
        if (str.equals("Beng")) {
            return 14;
        }
        if (str.equals("Bhks")) {
            return 15;
        }
        if (str.equals("Blis")) {
            return 16;
        }
        if (str.equals("Bopo")) {
            return 17;
        }
        if (str.equals("Brah")) {
            return 18;
        }
        if (str.equals("Brai")) {
            return 19;
        }
        if (str.equals("Bugi")) {
            return 20;
        }
        if (str.equals("Buhd")) {
            return 21;
        }
        if (str.equals("Cakm")) {
            return 22;
        }
        if (str.equals("Cans")) {
            return 23;
        }
        if (str.equals("Cari")) {
            return 24;
        }
        if (str.equals("Cham")) {
            return 25;
        }
        if (str.equals("Cher")) {
            return 26;
        }
        if (str.equals("Chrs")) {
            return 27;
        }
        if (str.equals("Cirt")) {
            return 28;
        }
        if (str.equals("Copt")) {
            return 29;
        }
        if (str.equals("Cpmn")) {
            return 30;
        }
        if (str.equals("Cprt")) {
            return 31;
        }
        if (str.equals("Cyrl")) {
            return 32;
        }
        if (str.equals("Cyrs")) {
            return 33;
        }
        if (str.equals("Deva")) {
            return 34;
        }
        if (str.equals("Diak")) {
            return 35;
        }
        if (str.equals("Dogr")) {
            return 36;
        }
        if (str.equals("Dsrt")) {
            return 37;
        }
        if (str.equals("Dupl")) {
            return 38;
        }
        if (str.equals("Egyd")) {
            return 39;
        }
        if (str.equals("Egyh")) {
            return 40;
        }
        if (str.equals("Egyp")) {
            return 41;
        }
        if (str.equals("Elba")) {
            return 42;
        }
        if (str.equals("Elym")) {
            return 43;
        }
        if (str.equals("Ethi")) {
            return 44;
        }
        if (str.equals("Gara")) {
            return 45;
        }
        if (str.equals("Geok")) {
            return 46;
        }
        if (str.equals("Geor")) {
            return 47;
        }
        if (str.equals("Glag")) {
            return 48;
        }
        if (str.equals("Gong")) {
            return 49;
        }
        if (str.equals("Gonm")) {
            return 50;
        }
        if (str.equals("Goth")) {
            return 51;
        }
        if (str.equals("Gran")) {
            return 52;
        }
        if (str.equals("Grek")) {
            return 53;
        }
        if (str.equals("Gujr")) {
            return 54;
        }
        if (str.equals("Gukh")) {
            return 55;
        }
        if (str.equals("Guru")) {
            return 56;
        }
        if (str.equals("Hanb")) {
            return 57;
        }
        if (str.equals("Hang")) {
            return 58;
        }
        if (str.equals("Hani")) {
            return 59;
        }
        if (str.equals("Hano")) {
            return 60;
        }
        if (str.equals("Hans")) {
            return 61;
        }
        if (str.equals("Hant")) {
            return 62;
        }
        if (str.equals("Hatr")) {
            return 63;
        }
        if (str.equals("Hebr")) {
            return 64;
        }
        if (str.equals("Hira")) {
            return 65;
        }
        if (str.equals("Hluw")) {
            return 66;
        }
        if (str.equals("Hmng")) {
            return 67;
        }
        if (str.equals("Hmnp")) {
            return 68;
        }
        if (str.equals("Hrkt")) {
            return 69;
        }
        if (str.equals("Hung")) {
            return 70;
        }
        if (str.equals("Inds")) {
            return 71;
        }
        if (str.equals("Ital")) {
            return 72;
        }
        if (str.equals("Jamo")) {
            return 73;
        }
        if (str.equals("Java")) {
            return 74;
        }
        if (str.equals("Jpan")) {
            return 75;
        }
        if (str.equals("Jurc")) {
            return 76;
        }
        if (str.equals("Kali")) {
            return 77;
        }
        if (str.equals("Kana")) {
            return 78;
        }
        if (str.equals("Kawi")) {
            return 79;
        }
        if (str.equals("Khar")) {
            return 80;
        }
        if (str.equals("Khmr")) {
            return 81;
        }
        if (str.equals("Khoj")) {
            return 82;
        }
        if (str.equals("Kits")) {
            return 83;
        }
        if (str.equals("Knda")) {
            return 84;
        }
        if (str.equals("Kore")) {
            return 85;
        }
        if (str.equals("Kpel")) {
            return 86;
        }
        if (str.equals("Krai")) {
            return 87;
        }
        if (str.equals("Kthi")) {
            return 88;
        }
        if (str.equals("Lana")) {
            return 89;
        }
        if (str.equals("Laoo")) {
            return 90;
        }
        if (str.equals("Latf")) {
            return 91;
        }
        if (str.equals("Latg")) {
            return 92;
        }
        if (str.equals("Latn")) {
            return 93;
        }
        if (str.equals("Lepc")) {
            return 94;
        }
        if (str.equals("Limb")) {
            return 95;
        }
        if (str.equals("Lina")) {
            return 96;
        }
        if (str.equals("Linb")) {
            return 97;
        }
        if (str.equals("Lisu")) {
            return 98;
        }
        if (str.equals("Loma")) {
            return 99;
        }
        if (str.equals("Lyci")) {
            return 100;
        }
        if (str.equals(tgIawRYiTG.jFPuQHt)) {
            return com.huawei.hms.network.embedded.a1.f11732q;
        }
        if (str.equals("Mahj")) {
            return 102;
        }
        if (str.equals("Maka")) {
            return 103;
        }
        if (str.equals("Mand")) {
            return 104;
        }
        if (str.equals("Mani")) {
            return 105;
        }
        if (str.equals("Marc")) {
            return 106;
        }
        if (str.equals("Maya")) {
            return 107;
        }
        if (str.equals("Medf")) {
            return 108;
        }
        if (str.equals("Mend")) {
            return 109;
        }
        if (str.equals("Merc")) {
            return 110;
        }
        if (str.equals("Mero")) {
            return 111;
        }
        if (str.equals("Mlym")) {
            return 112;
        }
        if (str.equals("Modi")) {
            return 113;
        }
        if (str.equals("Mong")) {
            return 114;
        }
        if (str.equals("Moon")) {
            return 115;
        }
        if (str.equals("Mroo")) {
            return 116;
        }
        if (str.equals(UeRcSHE.nSbFsxkVBOHvR)) {
            return 117;
        }
        if (str.equals("Mult")) {
            return 118;
        }
        if (str.equals("Mymr")) {
            return 119;
        }
        if (str.equals("Nagm")) {
            return 120;
        }
        if (str.equals("Nand")) {
            return 121;
        }
        if (str.equals("Narb")) {
            return 122;
        }
        if (str.equals("Nbat")) {
            return 123;
        }
        if (str.equals("Newa")) {
            return 124;
        }
        if (str.equals("Nkgb")) {
            return 125;
        }
        if (str.equals("Nkoo")) {
            return ra.f13630r;
        }
        if (str.equals("Nshu")) {
            return 127;
        }
        if (str.equals("Ogam")) {
            return 128;
        }
        if (str.equals("Olck")) {
            return 129;
        }
        if (str.equals("Onao")) {
            return 130;
        }
        if (str.equals("Orkh")) {
            return 131;
        }
        if (str.equals("Orya")) {
            return 132;
        }
        if (str.equals("Osge")) {
            return 133;
        }
        if (str.equals("Osma")) {
            return 134;
        }
        if (str.equals("Ougr")) {
            return 135;
        }
        if (str.equals("Palm")) {
            return 136;
        }
        if (str.equals("Pauc")) {
            return 137;
        }
        if (str.equals("Perm")) {
            return 138;
        }
        if (str.equals("Phag")) {
            return 139;
        }
        if (str.equals("Phli")) {
            return 140;
        }
        if (str.equals("Phlp")) {
            return 141;
        }
        if (str.equals("Phlv")) {
            return 142;
        }
        if (str.equals("Phnx")) {
            return 143;
        }
        if (str.equals("Plrd")) {
            return 144;
        }
        if (str.equals("Prti")) {
            return 145;
        }
        if (str.equals("Rjng")) {
            return 146;
        }
        if (str.equals("Rohg")) {
            return 147;
        }
        if (str.equals("Roro")) {
            return 148;
        }
        if (str.equals("Runr")) {
            return 149;
        }
        if (str.equals("Samr")) {
            return com.huawei.hms.network.ai.z.f11586t;
        }
        if (str.equals("Sara")) {
            return 151;
        }
        if (str.equals("Sarb")) {
            return 152;
        }
        if (str.equals("Saur")) {
            return 153;
        }
        if (str.equals("Sgnw")) {
            return 154;
        }
        if (str.equals("Shaw")) {
            return 155;
        }
        if (str.equals("Shrd")) {
            return 156;
        }
        if (str.equals("Sidd")) {
            return 157;
        }
        if (str.equals("Sind")) {
            return 158;
        }
        if (str.equals("Sinh")) {
            return 159;
        }
        if (str.equals("Sogd")) {
            return 160;
        }
        if (str.equals("Sogo")) {
            return 161;
        }
        if (str.equals("Sora")) {
            return 162;
        }
        if (str.equals("Soyo")) {
            return 163;
        }
        if (str.equals("Sund")) {
            return 164;
        }
        if (str.equals("Sunu")) {
            return 165;
        }
        if (str.equals("Sylo")) {
            return 166;
        }
        if (str.equals("Syrc")) {
            return 167;
        }
        if (str.equals("Syre")) {
            return 168;
        }
        if (str.equals("Syrj")) {
            return 169;
        }
        if (str.equals("Syrn")) {
            return 170;
        }
        if (str.equals("Tagb")) {
            return 171;
        }
        if (str.equals("Takr")) {
            return 172;
        }
        if (str.equals("Tale")) {
            return 173;
        }
        if (str.equals("Talu")) {
            return 174;
        }
        if (str.equals("Taml")) {
            return 175;
        }
        if (str.equals("Tang")) {
            return 176;
        }
        if (str.equals("Tavt")) {
            return 177;
        }
        if (str.equals("Telu")) {
            return 178;
        }
        if (str.equals("Teng")) {
            return 179;
        }
        if (str.equals("Tfng")) {
            return 180;
        }
        if (str.equals("Tglg")) {
            return 181;
        }
        if (str.equals("Thaa")) {
            return 182;
        }
        if (str.equals("Thai")) {
            return 183;
        }
        if (str.equals("Tibt")) {
            return 184;
        }
        if (str.equals("Tirh")) {
            return ModuleDescriptor.MODULE_VERSION;
        }
        if (str.equals("Tnsa")) {
            return 186;
        }
        if (str.equals("Todr")) {
            return 187;
        }
        if (str.equals("Toto")) {
            return 188;
        }
        if (str.equals("Tutg")) {
            return 189;
        }
        if (str.equals("Ugar")) {
            return 190;
        }
        if (str.equals("Vaii")) {
            return 191;
        }
        if (str.equals("Visp")) {
            return 192;
        }
        if (str.equals("Vith")) {
            return 193;
        }
        if (str.equals("Wara")) {
            return 194;
        }
        if (str.equals("Wcho")) {
            return 195;
        }
        if (str.equals("Wole")) {
            return 196;
        }
        if (str.equals("Xpeo")) {
            return 197;
        }
        if (str.equals("Xsux")) {
            return 198;
        }
        if (str.equals("Yezi")) {
            return 199;
        }
        if (str.equals("Yiii")) {
            return 200;
        }
        if (str.equals("Zanb")) {
            return RCHTTPStatusCodes.CREATED;
        }
        if (str.equals("Zinh")) {
            return 202;
        }
        if (str.equals("Zmth")) {
            return 203;
        }
        if (str.equals("Zsye")) {
            return 204;
        }
        if (str.equals("Zsym")) {
            return 205;
        }
        if (str.equals("Zxxx")) {
            return 206;
        }
        if (str.equals("Zyyy")) {
            return 207;
        }
        if (str.equals("Zzzz")) {
            return 208;
        }
        throw new IllegalArgumentException("No enum constant com.google.android.gms.internal.mlkit_vision_digital_ink_common.zziu.".concat(str));
    }
}
