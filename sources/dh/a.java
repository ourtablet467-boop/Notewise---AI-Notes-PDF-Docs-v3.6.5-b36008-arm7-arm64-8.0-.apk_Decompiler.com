package dh;

import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.google.android.gms.internal.mlkit_vision_digital_ink_common.zzip;
import com.google.android.gms.internal.mlkit_vision_digital_ink_common.zziq;
import com.google.mlkit.common.MlKitException;
import com.huawei.hms.network.ai.a0;
import com.huawei.hms.network.ai.o0;
import com.huawei.hms.network.ai.z;
import com.huawei.hms.network.embedded.a1;
import com.huawei.hms.network.embedded.p9;
import com.huawei.hms.network.embedded.q0;
import com.huawei.hms.network.embedded.ra;
import com.revenuecat.purchases.common.networking.RCHTTPStatusCodes;
import df.f;
import io.ably.lib.transport.Defaults;
import io.ably.lib.util.Log;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import ma.o2;
import ma.p2;
import n2.q;
import p9.e0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f16981a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f16982b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f16983c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f16984d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f16985e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f16986f;

    /* JADX WARN: Unreachable blocks removed: 3, instructions: 3 */
    public a(String str) throws MlKitException {
        String str2;
        try {
            o2 o2VarA = o2.a(str);
            String str3 = o2VarA.f28857c;
            Objects.requireNonNull(str3);
            Object obj = o2.b(2, str3).f28856b;
            Object obj2 = c.f16990a.get(obj);
            String str4 = (String) (obj2 != null ? obj2 : obj);
            this.f16981a = str4;
            this.f16984d = (String) c.f16991b.get(str4);
            int i11 = o2VarA.f28858d;
            if (i11 != 0) {
                q.v(i11);
                switch (i11) {
                    case 1:
                        str2 = "Adlm";
                        break;
                    case 2:
                        str2 = "Afak";
                        break;
                    case 3:
                        str2 = "Aghb";
                        break;
                    case 4:
                        str2 = "Ahom";
                        break;
                    case 5:
                        str2 = "Arab";
                        break;
                    case 6:
                        str2 = "Aran";
                        break;
                    case 7:
                        str2 = "Armi";
                        break;
                    case 8:
                        str2 = "Armn";
                        break;
                    case 9:
                        str2 = "Avst";
                        break;
                    case 10:
                        str2 = "Bali";
                        break;
                    case 11:
                        str2 = "Bamu";
                        break;
                    case 12:
                        str2 = "Bass";
                        break;
                    case 13:
                        str2 = "Batk";
                        break;
                    case 14:
                        str2 = "Beng";
                        break;
                    case 15:
                        str2 = "Bhks";
                        break;
                    case 16:
                        str2 = "Blis";
                        break;
                    case 17:
                        str2 = "Bopo";
                        break;
                    case 18:
                        str2 = "Brah";
                        break;
                    case 19:
                        str2 = "Brai";
                        break;
                    case 20:
                        str2 = "Bugi";
                        break;
                    case 21:
                        str2 = "Buhd";
                        break;
                    case 22:
                        str2 = "Cakm";
                        break;
                    case 23:
                        str2 = "Cans";
                        break;
                    case 24:
                        str2 = "Cari";
                        break;
                    case 25:
                        str2 = "Cham";
                        break;
                    case 26:
                        str2 = "Cher";
                        break;
                    case 27:
                        str2 = "Chrs";
                        break;
                    case 28:
                        str2 = "Cirt";
                        break;
                    case 29:
                        str2 = "Copt";
                        break;
                    case 30:
                        str2 = "Cpmn";
                        break;
                    case 31:
                        str2 = "Cprt";
                        break;
                    case 32:
                        str2 = "Cyrl";
                        break;
                    case 33:
                        str2 = "Cyrs";
                        break;
                    case 34:
                        str2 = "Deva";
                        break;
                    case 35:
                        str2 = "Diak";
                        break;
                    case 36:
                        str2 = "Dogr";
                        break;
                    case 37:
                        str2 = "Dsrt";
                        break;
                    case 38:
                        str2 = "Dupl";
                        break;
                    case 39:
                        str2 = "Egyd";
                        break;
                    case 40:
                        str2 = "Egyh";
                        break;
                    case WIRE_AI_ERROR_NOTE_NOT_FOUND_VALUE:
                        str2 = "Egyp";
                        break;
                    case WIRE_AI_ERROR_SESSION_NOT_FOUND_VALUE:
                        str2 = "Elba";
                        break;
                    case 43:
                        str2 = "Elym";
                        break;
                    case o0.f11476g /* 44 */:
                        str2 = "Ethi";
                        break;
                    case 45:
                        str2 = "Gara";
                        break;
                    case 46:
                        str2 = "Geok";
                        break;
                    case 47:
                        str2 = "Geor";
                        break;
                    case 48:
                        str2 = "Glag";
                        break;
                    case 49:
                        str2 = "Gong";
                        break;
                    case 50:
                        str2 = "Gonm";
                        break;
                    case 51:
                        str2 = "Goth";
                        break;
                    case 52:
                        str2 = "Gran";
                        break;
                    case 53:
                        str2 = "Grek";
                        break;
                    case 54:
                        str2 = "Gujr";
                        break;
                    case 55:
                        str2 = "Gukh";
                        break;
                    case 56:
                        str2 = "Guru";
                        break;
                    case 57:
                        str2 = "Hanb";
                        break;
                    case 58:
                        str2 = "Hang";
                        break;
                    case 59:
                        str2 = "Hani";
                        break;
                    case q0.f13308r /* 60 */:
                        str2 = "Hano";
                        break;
                    case 61:
                        str2 = "Hans";
                        break;
                    case 62:
                        str2 = "Hant";
                        break;
                    case p9.f13264c /* 63 */:
                        str2 = "Hatr";
                        break;
                    case 64:
                        str2 = "Hebr";
                        break;
                    case 65:
                        str2 = "Hira";
                        break;
                    case 66:
                        str2 = "Hluw";
                        break;
                    case 67:
                        str2 = "Hmng";
                        break;
                    case 68:
                        str2 = "Hmnp";
                        break;
                    case 69:
                        str2 = "Hrkt";
                        break;
                    case 70:
                        str2 = "Hung";
                        break;
                    case 71:
                        str2 = "Inds";
                        break;
                    case 72:
                        str2 = "Ital";
                        break;
                    case 73:
                        str2 = "Jamo";
                        break;
                    case 74:
                        str2 = "Java";
                        break;
                    case 75:
                        str2 = "Jpan";
                        break;
                    case 76:
                        str2 = "Jurc";
                        break;
                    case 77:
                        str2 = "Kali";
                        break;
                    case 78:
                        str2 = "Kana";
                        break;
                    case 79:
                        str2 = "Kawi";
                        break;
                    case Defaults.PORT /* 80 */:
                        str2 = "Khar";
                        break;
                    case WIRE_AI_ERROR_NOTE_TOO_MANY_PAGES_VALUE:
                        str2 = "Khmr";
                        break;
                    case WIRE_AI_ERROR_NOTE_CONTENT_TOO_LARGE_VALUE:
                        str2 = "Khoj";
                        break;
                    case WIRE_AI_ERROR_NOTE_CONTENT_EMPTY_VALUE:
                        str2 = "Kits";
                        break;
                    case 84:
                        str2 = "Knda";
                        break;
                    case 85:
                        str2 = "Kore";
                        break;
                    case 86:
                        str2 = "Kpel";
                        break;
                    case 87:
                        str2 = "Krai";
                        break;
                    case 88:
                        str2 = "Kthi";
                        break;
                    case 89:
                        str2 = "Lana";
                        break;
                    case 90:
                        str2 = "Laoo";
                        break;
                    case 91:
                        str2 = "Latf";
                        break;
                    case 92:
                        str2 = "Latg";
                        break;
                    case 93:
                        str2 = "Latn";
                        break;
                    case 94:
                        str2 = "Lepc";
                        break;
                    case 95:
                        str2 = "Limb";
                        break;
                    case 96:
                        str2 = "Lina";
                        break;
                    case 97:
                        str2 = "Linb";
                        break;
                    case 98:
                        str2 = "Lisu";
                        break;
                    case Log.NONE /* 99 */:
                        str2 = "Loma";
                        break;
                    case 100:
                        str2 = "Lyci";
                        break;
                    case a1.f11732q /* 101 */:
                        str2 = "Lydi";
                        break;
                    case 102:
                        str2 = "Mahj";
                        break;
                    case 103:
                        str2 = "Maka";
                        break;
                    case 104:
                        str2 = "Mand";
                        break;
                    case 105:
                        str2 = "Mani";
                        break;
                    case 106:
                        str2 = "Marc";
                        break;
                    case 107:
                        str2 = "Maya";
                        break;
                    case 108:
                        str2 = "Medf";
                        break;
                    case 109:
                        str2 = "Mend";
                        break;
                    case 110:
                        str2 = "Merc";
                        break;
                    case 111:
                        str2 = "Mero";
                        break;
                    case 112:
                        str2 = "Mlym";
                        break;
                    case 113:
                        str2 = "Modi";
                        break;
                    case 114:
                        str2 = "Mong";
                        break;
                    case 115:
                        str2 = "Moon";
                        break;
                    case 116:
                        str2 = "Mroo";
                        break;
                    case 117:
                        str2 = "Mtei";
                        break;
                    case 118:
                        str2 = "Mult";
                        break;
                    case 119:
                        str2 = "Mymr";
                        break;
                    case 120:
                        str2 = "Nagm";
                        break;
                    case 121:
                        str2 = "Nand";
                        break;
                    case 122:
                        str2 = "Narb";
                        break;
                    case 123:
                        str2 = "Nbat";
                        break;
                    case 124:
                        str2 = "Newa";
                        break;
                    case 125:
                        str2 = "Nkgb";
                        break;
                    case ra.f13630r /* 126 */:
                        str2 = "Nkoo";
                        break;
                    case 127:
                        str2 = "Nshu";
                        break;
                    case 128:
                        str2 = "Ogam";
                        break;
                    case 129:
                        str2 = "Olck";
                        break;
                    case 130:
                        str2 = "Onao";
                        break;
                    case 131:
                        str2 = "Orkh";
                        break;
                    case 132:
                        str2 = "Orya";
                        break;
                    case 133:
                        str2 = "Osge";
                        break;
                    case 134:
                        str2 = "Osma";
                        break;
                    case 135:
                        str2 = "Ougr";
                        break;
                    case 136:
                        str2 = "Palm";
                        break;
                    case 137:
                        str2 = "Pauc";
                        break;
                    case 138:
                        str2 = "Perm";
                        break;
                    case 139:
                        str2 = "Phag";
                        break;
                    case 140:
                        str2 = "Phli";
                        break;
                    case 141:
                        str2 = "Phlp";
                        break;
                    case 142:
                        str2 = "Phlv";
                        break;
                    case 143:
                        str2 = "Phnx";
                        break;
                    case 144:
                        str2 = "Plrd";
                        break;
                    case 145:
                        str2 = "Prti";
                        break;
                    case 146:
                        str2 = "Rjng";
                        break;
                    case 147:
                        str2 = "Rohg";
                        break;
                    case 148:
                        str2 = "Roro";
                        break;
                    case 149:
                        str2 = "Runr";
                        break;
                    case z.f11586t /* 150 */:
                        str2 = "Samr";
                        break;
                    case 151:
                        str2 = "Sara";
                        break;
                    case 152:
                        str2 = "Sarb";
                        break;
                    case 153:
                        str2 = "Saur";
                        break;
                    case 154:
                        str2 = "Sgnw";
                        break;
                    case 155:
                        str2 = "Shaw";
                        break;
                    case 156:
                        str2 = "Shrd";
                        break;
                    case 157:
                        str2 = "Sidd";
                        break;
                    case 158:
                        str2 = "Sind";
                        break;
                    case 159:
                        str2 = "Sinh";
                        break;
                    case 160:
                        str2 = "Sogd";
                        break;
                    case 161:
                        str2 = "Sogo";
                        break;
                    case 162:
                        str2 = "Sora";
                        break;
                    case 163:
                        str2 = "Soyo";
                        break;
                    case 164:
                        str2 = "Sund";
                        break;
                    case 165:
                        str2 = "Sunu";
                        break;
                    case 166:
                        str2 = "Sylo";
                        break;
                    case 167:
                        str2 = "Syrc";
                        break;
                    case 168:
                        str2 = "Syre";
                        break;
                    case 169:
                        str2 = "Syrj";
                        break;
                    case 170:
                        str2 = "Syrn";
                        break;
                    case 171:
                        str2 = "Tagb";
                        break;
                    case 172:
                        str2 = "Takr";
                        break;
                    case 173:
                        str2 = "Tale";
                        break;
                    case 174:
                        str2 = "Talu";
                        break;
                    case 175:
                        str2 = "Taml";
                        break;
                    case 176:
                        str2 = "Tang";
                        break;
                    case 177:
                        str2 = "Tavt";
                        break;
                    case 178:
                        str2 = "Telu";
                        break;
                    case 179:
                        str2 = "Teng";
                        break;
                    case 180:
                        str2 = "Tfng";
                        break;
                    case 181:
                        str2 = "Tglg";
                        break;
                    case 182:
                        str2 = "Thaa";
                        break;
                    case 183:
                        str2 = "Thai";
                        break;
                    case 184:
                        str2 = "Tibt";
                        break;
                    case ModuleDescriptor.MODULE_VERSION /* 185 */:
                        str2 = "Tirh";
                        break;
                    case 186:
                        str2 = "Tnsa";
                        break;
                    case 187:
                        str2 = "Todr";
                        break;
                    case 188:
                        str2 = "Toto";
                        break;
                    case 189:
                        str2 = "Tutg";
                        break;
                    case 190:
                        str2 = "Ugar";
                        break;
                    case 191:
                        str2 = "Vaii";
                        break;
                    case 192:
                        str2 = "Visp";
                        break;
                    case 193:
                        str2 = "Vith";
                        break;
                    case 194:
                        str2 = "Wara";
                        break;
                    case 195:
                        str2 = "Wcho";
                        break;
                    case 196:
                        str2 = "Wole";
                        break;
                    case 197:
                        str2 = "Xpeo";
                        break;
                    case 198:
                        str2 = "Xsux";
                        break;
                    case 199:
                        str2 = "Yezi";
                        break;
                    case 200:
                        str2 = "Yiii";
                        break;
                    case RCHTTPStatusCodes.CREATED /* 201 */:
                        str2 = "Zanb";
                        break;
                    case 202:
                        str2 = "Zinh";
                        break;
                    case 203:
                        str2 = "Zmth";
                        break;
                    case 204:
                        str2 = "Zsye";
                        break;
                    case 205:
                        str2 = "Zsym";
                        break;
                    case 206:
                        str2 = "Zxxx";
                        break;
                    case 207:
                        str2 = "Zyyy";
                        break;
                    case 208:
                        str2 = "Zzzz";
                        break;
                    default:
                        throw null;
                }
            } else {
                str2 = (String) c.f16992c.get(str4);
            }
            this.f16982b = str2;
            this.f16985e = (String) c.f16994e.get(str2);
            p2 p2Var = o2VarA.f28859e;
            this.f16983c = p2Var != null ? p2Var.f29030b : null;
            List listAsList = Arrays.asList(str.split(a0.f11194n));
            int iIndexOf = listAsList.indexOf("x");
            if (iIndexOf < 0) {
                this.f16986f = null;
                return;
            }
            Iterator it = listAsList.subList(iIndexOf + 1, listAsList.size()).iterator();
            StringBuilder sb2 = new StringBuilder();
            try {
                if (it.hasNext()) {
                    Object next = it.next();
                    Objects.requireNonNull(next);
                    sb2.append(next instanceof CharSequence ? (CharSequence) next : next.toString());
                    while (it.hasNext()) {
                        sb2.append((CharSequence) a0.f11194n);
                        Object next2 = it.next();
                        Objects.requireNonNull(next2);
                        sb2.append(next2 instanceof CharSequence ? (CharSequence) next2 : next2.toString());
                    }
                }
                this.f16986f = sb2.toString();
            } catch (IOException e10) {
                throw new AssertionError(e10);
            }
        } catch (zzip | zziq e11) {
            throw new MlKitException(f.l("Invalid language code in BCP 47 language tag '", str, "'."), 3, e11);
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x004d  */
    /* JADX WARN: Code duplicated, block: B:21:0x0053  */
    /* JADX WARN: Code duplicated, block: B:24:0x0057  */
    /* JADX WARN: Code duplicated, block: B:26:0x005a  */
    /* JADX WARN: Code duplicated, block: B:32:0x007b  */
    /* JADX WARN: Code duplicated, block: B:35:0x0088  */
    /* JADX WARN: Code duplicated, block: B:37:0x008b  */
    /* JADX WARN: Code duplicated, block: B:43:0x0096  */
    /* JADX WARN: Code duplicated, block: B:46:0x009a  */
    /* JADX WARN: Code duplicated, block: B:48:0x009d  */
    public final int a(a aVar) {
        int i11;
        String str;
        Collection collection;
        String str2;
        String str3;
        String str4 = aVar.f16981a;
        String str5 = aVar.f16986f;
        String str6 = aVar.f16983c;
        if (!this.f16981a.equals(str4)) {
            if (str4.equals(this.f16984d)) {
                i11 = 1;
            }
            return 0;
        }
        i11 = 17;
        String str7 = this.f16982b;
        if (str7 == null || (str3 = aVar.f16982b) == null) {
            str = this.f16983c;
            if (str != null && str6 == null) {
                i11 += 4;
            } else if (str == null && str.equals(str6)) {
                i11 += 4;
            } else {
                collection = (Collection) c.f16993d.a().get(str6);
                if (collection == null && collection.contains(str)) {
                    i11 += 2;
                } else if (str != null || str6 == null) {
                }
            }
            str2 = this.f16986f;
            if (str2 != null && str5 == null) {
                i11++;
            } else if (str2 != null && str2.equals(str5)) {
                i11++;
            }
            return i11;
        }
        if (str7.equals(str3)) {
            i11 += 8;
            str = this.f16983c;
            if (str != null) {
                if (str == null) {
                }
                collection = (Collection) c.f16993d.a().get(str6);
                if (collection == null) {
                    if (str != null) {
                    }
                } else if (str != null) {
                }
            } else {
                if (str == null) {
                }
                collection = (Collection) c.f16993d.a().get(str6);
                if (collection == null) {
                    if (str != null) {
                    }
                } else if (str != null) {
                }
            }
            str2 = this.f16986f;
            if (str2 != null) {
                if (str2 != null) {
                    i11++;
                }
            } else if (str2 != null) {
                i11++;
            }
            return i11;
        }
        if (str3.equals(this.f16985e)) {
            str = this.f16983c;
            if (str != null) {
                if (str == null) {
                }
                collection = (Collection) c.f16993d.a().get(str6);
                if (collection == null) {
                    if (str != null) {
                    }
                } else if (str != null) {
                }
            } else {
                if (str == null) {
                }
                collection = (Collection) c.f16993d.a().get(str6);
                if (collection == null) {
                    if (str != null) {
                    }
                } else if (str != null) {
                }
            }
            str2 = this.f16986f;
            if (str2 != null) {
                if (str2 != null) {
                    i11++;
                }
            } else if (str2 != null) {
                i11++;
            }
            return i11;
        }
        return 0;
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (a.class != obj.getClass()) {
            return false;
        }
        a aVar = (a) obj;
        return e0.k(this.f16981a, aVar.f16981a) && e0.k(this.f16982b, aVar.f16982b) && e0.k(this.f16983c, aVar.f16983c) && e0.k(this.f16984d, aVar.f16984d) && e0.k(this.f16985e, aVar.f16985e) && e0.k(this.f16986f, aVar.f16986f);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(super.hashCode()), this.f16981a, this.f16982b, this.f16983c, this.f16984d, this.f16985e, this.f16986f});
    }
}
