package k2;

import android.text.TextUtils;
import bt.QGKR.VoPyuxrK;
import com.google.android.gms.internal.measurement.ke;
import com.huawei.hms.support.api.push.emHT.IXayQIX;
import com.onesignal.common.IVU.hoJsJDhUUYm;
import com.onesignal.inAppMessages.internal.prompt.impl.zGo.sFYok;
import io.ably.lib.platform.Oq.tgIawRYiTG;
import io.ably.lib.util.Log;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import s3.NmQI.dkBqHxjtKjAwuU;
import w70.kPhI.mpuninjbYrVp;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ArrayList f25529a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Pattern f25530b = Pattern.compile("^mp4a\\.([a-zA-Z0-9]{2})(?:\\.([0-9]{1,2}))?$");

    public static boolean a(String str, String str2) {
        ke keVarF;
        int iB;
        if (str == null) {
            return false;
        }
        byte b11 = -1;
        switch (str.hashCode()) {
            case -2123537834:
                if (str.equals("audio/eac3-joc")) {
                    b11 = 0;
                }
                break;
            case -1354451219:
                if (str.equals("application/vnd.dvb.ait")) {
                    b11 = 1;
                }
                break;
            case -1348231605:
                if (str.equals("application/x-icy")) {
                    b11 = 2;
                }
                break;
            case -1265048566:
                if (str.equals("application/x-camera-motion")) {
                    b11 = 3;
                }
                break;
            case -1248341703:
                if (str.equals("application/id3")) {
                    b11 = 4;
                }
                break;
            case -432837260:
                if (str.equals("audio/mpeg-L1")) {
                    b11 = 5;
                }
                break;
            case -432837259:
                if (str.equals("audio/mpeg-L2")) {
                    b11 = 6;
                }
                break;
            case -53558318:
                if (str.equals(IXayQIX.nMrVdS)) {
                    b11 = 7;
                }
                break;
            case -43764892:
                if (str.equals("application/meta")) {
                    b11 = 8;
                }
                break;
            case 187078296:
                if (str.equals("audio/ac3")) {
                    b11 = 9;
                }
                break;
            case 187094639:
                if (str.equals("audio/raw")) {
                    b11 = 10;
                }
                break;
            case 469933706:
                if (str.equals("application/x-media3-cues")) {
                    b11 = 11;
                }
                break;
            case 1054472807:
                if (str.equals("application/x-itut-t35")) {
                    b11 = 12;
                }
                break;
            case 1154383568:
                if (str.equals("application/x-emsg")) {
                    b11 = com.huawei.hms.network.embedded.b.f11802f;
                }
                break;
            case 1331836563:
                if (str.equals("video/apv")) {
                    b11 = 14;
                }
                break;
            case 1504578661:
                if (str.equals("audio/eac3")) {
                    b11 = 15;
                }
                break;
            case 1504619009:
                if (str.equals("audio/flac")) {
                    b11 = 16;
                }
                break;
            case 1504831518:
                if (str.equals("audio/mpeg")) {
                    b11 = 17;
                }
                break;
            case 1652648887:
                if (str.equals("application/x-scte35")) {
                    b11 = 18;
                }
                break;
            case 1903231877:
                if (str.equals("audio/g711-alaw")) {
                    b11 = 19;
                }
                break;
            case 1903589369:
                if (str.equals("audio/g711-mlaw")) {
                    b11 = 20;
                }
                break;
        }
        switch (b11) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
                return true;
            case 7:
                return (str2 == null || (keVarF = f(str2)) == null || (iB = keVarF.b()) == 0 || iB == 16) ? false : true;
            default:
                return false;
        }
    }

    public static String b(String str) {
        if (str == null) {
            return null;
        }
        for (String str2 : n2.d0.U(str)) {
            String strD = d(str2);
            if (strD != null && j(strD)) {
                return strD;
            }
        }
        return null;
    }

    public static int c(String str, String str2) {
        ke keVarF;
        str.getClass();
        switch (str) {
            case "audio/eac3-joc":
                return 18;
            case "audio/vnd.dts.hd;profile=lbr":
                return 8;
            case "audio/vnd.dts":
                return 7;
            case "audio/mp4a-latm":
                if (str2 == null || (keVarF = f(str2)) == null) {
                    return 0;
                }
                return keVarF.b();
            case "audio/ac3":
                return 5;
            case "audio/ac4":
                return 17;
            case "audio/dsd":
                return 31;
            case "audio/vnd.dts.uhd;profile=p2":
                return 30;
            case "audio/eac3":
                return 6;
            case "audio/mpeg":
                return 9;
            case "audio/opus":
                return 20;
            case "audio/vnd.dts.hd":
                return 8;
            case "audio/true-hd":
                return 14;
            default:
                return 0;
        }
    }

    public static String d(String str) {
        ke keVarF;
        String strE = null;
        if (str != null) {
            String strW = tc.b.w(str.trim());
            if (strW.startsWith("avc1") || strW.startsWith("avc3")) {
                return "video/avc";
            }
            if (strW.startsWith("hev1") || strW.startsWith("hvc1")) {
                return "video/hevc";
            }
            if (strW.startsWith("vvc1") || strW.startsWith("vvi1")) {
                return "video/vvc";
            }
            if (strW.startsWith("dvav") || strW.startsWith("dva1") || strW.startsWith("dvhe") || strW.startsWith("dvh1") || strW.startsWith("dav1")) {
                return "video/dolby-vision";
            }
            if (strW.startsWith(sFYok.hCgTVCMhRxlzm)) {
                return "video/av01";
            }
            if (strW.startsWith("vp9") || strW.startsWith("vp09")) {
                return "video/x-vnd.on2.vp9";
            }
            if (strW.startsWith("vp8") || strW.startsWith("vp08")) {
                return "video/x-vnd.on2.vp8";
            }
            if (strW.startsWith("mp4a")) {
                if (strW.startsWith("mp4a.") && (keVarF = f(strW)) != null) {
                    strE = e(keVarF.f6318b);
                }
                return strE == null ? "audio/mp4a-latm" : strE;
            }
            if (strW.startsWith("mha1")) {
                return "audio/mha1";
            }
            if (strW.startsWith("mhm1")) {
                return "audio/mhm1";
            }
            if (strW.startsWith("ac-3") || strW.startsWith("dac3")) {
                return "audio/ac3";
            }
            if (strW.startsWith(mpuninjbYrVp.iiLh) || strW.startsWith("dec3")) {
                return "audio/eac3";
            }
            if (strW.startsWith("ec+3")) {
                return "audio/eac3-joc";
            }
            if (strW.startsWith("ac-4") || strW.startsWith("dac4")) {
                return "audio/ac4";
            }
            if (strW.startsWith("dtsc")) {
                return "audio/vnd.dts";
            }
            if (strW.startsWith("dtse")) {
                return "audio/vnd.dts.hd;profile=lbr";
            }
            if (strW.startsWith("dtsh") || strW.startsWith("dtsl")) {
                return "audio/vnd.dts.hd";
            }
            if (strW.startsWith("dtsx")) {
                return "audio/vnd.dts.uhd;profile=p2";
            }
            if (strW.startsWith("opus")) {
                return "audio/opus";
            }
            if (strW.startsWith("vorbis")) {
                return "audio/vorbis";
            }
            if (strW.startsWith("flac")) {
                return "audio/flac";
            }
            if (strW.startsWith("stpp")) {
                return "application/ttml+xml";
            }
            if (strW.startsWith("wvtt")) {
                return "text/vtt";
            }
            if (strW.contains("cea708")) {
                return "application/cea-708";
            }
            if (strW.contains("eia608") || strW.contains("cea608")) {
                return "application/cea-608";
            }
            ArrayList arrayList = f25529a;
            if (arrayList.size() > 0) {
                arrayList.get(0).getClass();
                throw new ClassCastException();
            }
        }
        return null;
    }

    public static String e(int i11) {
        if (i11 == 32) {
            return "video/mp4v-es";
        }
        if (i11 == 33) {
            return "video/avc";
        }
        if (i11 == 35) {
            return "video/hevc";
        }
        if (i11 == 64) {
            return "audio/mp4a-latm";
        }
        if (i11 == 163) {
            return "video/wvc1";
        }
        if (i11 == 177) {
            return "video/x-vnd.on2.vp9";
        }
        if (i11 == 221) {
            return "audio/vorbis";
        }
        if (i11 == 165) {
            return "audio/ac3";
        }
        if (i11 == 166) {
            return "audio/eac3";
        }
        switch (i11) {
            case 96:
            case 97:
            case 98:
            case Log.NONE /* 99 */:
            case 100:
            case com.huawei.hms.network.embedded.a1.f11732q /* 101 */:
                return "video/mpeg2";
            case 102:
            case 103:
            case 104:
                return "audio/mp4a-latm";
            case 105:
            case 107:
                return "audio/mpeg";
            case 106:
                return "video/mpeg";
            case 108:
                return "image/jpeg";
            default:
                switch (i11) {
                    case 169:
                    case 172:
                        return "audio/vnd.dts";
                    case 170:
                    case 171:
                        return "audio/vnd.dts.hd";
                    case 173:
                        return "audio/opus";
                    case 174:
                        return "audio/ac4";
                    default:
                        return null;
                }
        }
    }

    public static ke f(String str) {
        Matcher matcher = f25530b.matcher(str);
        if (!matcher.matches()) {
            return null;
        }
        String strGroup = matcher.group(1);
        strGroup.getClass();
        String strGroup2 = matcher.group(2);
        try {
            return new ke(Integer.parseInt(strGroup, 16), strGroup2 != null ? Integer.parseInt(strGroup2) : 0, 4);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    public static String g(String str) {
        int iIndexOf;
        if (str == null || (iIndexOf = str.indexOf(47)) == -1) {
            return null;
        }
        return str.substring(0, iIndexOf);
    }

    public static String i(String str) {
        if (str == null) {
            return null;
        }
        for (String str2 : n2.d0.U(str)) {
            String strD = d(str2);
            if (strD != null && n(strD)) {
                return strD;
            }
        }
        return null;
    }

    public static boolean j(String str) {
        return "audio".equals(g(str));
    }

    public static boolean k(String str, String str2) {
        if (str == null) {
            return false;
        }
        if (str.startsWith("dvhe") || str.startsWith("dvh1") || str.startsWith("dav1")) {
            return true;
        }
        if (str2 == null) {
            return false;
        }
        return (str2.startsWith("dvhe") && str.startsWith("hev1")) || (str2.startsWith("dvh1") && str.startsWith("hvc1")) || ((str2.startsWith("dvav") && str.startsWith("avc3")) || ((str2.startsWith("dva1") && str.startsWith("avc1")) || (str2.startsWith("dav1") && str.startsWith("av01"))));
    }

    public static boolean l(String str) {
        return ao.e.COLLECTION_NAME.equals(g(str)) || "application/x-image-uri".equals(str);
    }

    public static boolean n(String str) {
        return ao.t.COLLECTION_NAME.equals(g(str));
    }

    public static boolean m(String str) {
        return tgIawRYiTG.TIv.equals(g(str)) || "application/x-media3-cues".equals(str) || "application/cea-608".equals(str) || "application/cea-708".equals(str) || "application/x-mp4-cea-608".equals(str) || "application/x-subrip".equals(str) || "application/ttml+xml".equals(str) || "application/x-quicktime-tx3g".equals(str) || "application/x-mp4-vtt".equals(str) || "application/x-rawcc".equals(str) || "application/vobsub".equals(str) || "application/pgs".equals(str) || "application/dvbsubs".equals(str);
    }

    public static String o(String str) {
        if (str == null) {
            return null;
        }
        String strW = tc.b.w(str);
        strW.getClass();
        byte b11 = -1;
        switch (strW.hashCode()) {
            case -1833600100:
                if (strW.equals("video/x-mvhevc")) {
                    b11 = 0;
                }
                break;
            case -1007807498:
                if (strW.equals("audio/x-flac")) {
                    b11 = 1;
                }
                break;
            case -979095690:
                if (strW.equals("application/x-mpegurl")) {
                    b11 = 2;
                }
                break;
            case -586683234:
                if (strW.equals(dkBqHxjtKjAwuU.hHoL)) {
                    b11 = 3;
                }
                break;
            case -432836268:
                if (strW.equals("audio/mpeg-l1")) {
                    b11 = 4;
                }
                break;
            case -432836267:
                if (strW.equals("audio/mpeg-l2")) {
                    b11 = 5;
                }
                break;
            case 187090231:
                if (strW.equals("audio/mp3")) {
                    b11 = 6;
                }
                break;
        }
        switch (b11) {
            case 0:
                return hoJsJDhUUYm.GbsWtNcWK;
            case 1:
                return "audio/flac";
            case 2:
                return "application/x-mpegURL";
            case 3:
                return "audio/wav";
            case 4:
                return "audio/mpeg-L1";
            case 5:
                return "audio/mpeg-L2";
            case 6:
                return "audio/mpeg";
            default:
                return strW;
        }
    }

    public static int h(String str) {
        if (!TextUtils.isEmpty(str)) {
            if (j(str)) {
                return 1;
            }
            if (n(str)) {
                return 2;
            }
            if (m(str)) {
                return 3;
            }
            if (l(str)) {
                return 4;
            }
            if (!"application/id3".equals(str) && !"application/x-emsg".equals(str) && !"application/x-scte35".equals(str) && !"application/x-icy".equals(str) && !"application/vnd.dvb.ait".equals(str) && !"application/meta".equals(str) && !VoPyuxrK.NyEgdyWQRcdNaB.equals(str)) {
                if ("application/x-camera-motion".equals(str)) {
                    return 6;
                }
                ArrayList arrayList = f25529a;
                if (arrayList.size() <= 0) {
                    return -1;
                }
                arrayList.get(0).getClass();
                throw new ClassCastException();
            }
            return 5;
        }
        return -1;
    }
}
