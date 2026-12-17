package n2;

import android.graphics.Color;
import android.text.TextUtils;
import bt.QGKR.VoPyuxrK;
import com.onesignal.user.internal.operations.impl.executors.jQz.pXMeoIIoiRI;
import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import ud.mSe.SRcMOMBVE;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Pattern f29644a = Pattern.compile("^rgb\\((\\d{1,3}),(\\d{1,3}),(\\d{1,3})\\)$");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Pattern f29645b = Pattern.compile(pXMeoIIoiRI.UdmyL);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Pattern f29646c = Pattern.compile("^rgba\\((\\d{1,3}),(\\d{1,3}),(\\d{1,3}),(\\d*\\.?\\d*?)\\)$");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final HashMap f29647d;

    public static int a(String str, boolean z5) {
        int i11;
        tc.b.e(!TextUtils.isEmpty(str));
        String strReplace = str.replace(" ", "");
        if (strReplace.charAt(0) == '#') {
            int i12 = (int) Long.parseLong(strReplace.substring(1), 16);
            if (strReplace.length() == 7) {
                return (-16777216) | i12;
            }
            if (strReplace.length() == 9) {
                return ((i12 & 255) << 24) | (i12 >>> 8);
            }
            throw new IllegalArgumentException();
        }
        if (strReplace.startsWith("rgba")) {
            Matcher matcher = (z5 ? f29646c : f29645b).matcher(strReplace);
            if (matcher.matches()) {
                if (z5) {
                    String strGroup = matcher.group(4);
                    strGroup.getClass();
                    i11 = (int) (Float.parseFloat(strGroup) * 255.0f);
                } else {
                    String strGroup2 = matcher.group(4);
                    strGroup2.getClass();
                    i11 = Integer.parseInt(strGroup2, 10);
                }
                String strGroup3 = matcher.group(1);
                strGroup3.getClass();
                int i13 = Integer.parseInt(strGroup3, 10);
                String strGroup4 = matcher.group(2);
                strGroup4.getClass();
                int i14 = Integer.parseInt(strGroup4, 10);
                String strGroup5 = matcher.group(3);
                strGroup5.getClass();
                return Color.argb(i11, i13, i14, Integer.parseInt(strGroup5, 10));
            }
        } else if (strReplace.startsWith("rgb")) {
            Matcher matcher2 = f29644a.matcher(strReplace);
            if (matcher2.matches()) {
                String strGroup6 = matcher2.group(1);
                strGroup6.getClass();
                int i15 = Integer.parseInt(strGroup6, 10);
                String strGroup7 = matcher2.group(2);
                strGroup7.getClass();
                int i16 = Integer.parseInt(strGroup7, 10);
                String strGroup8 = matcher2.group(3);
                strGroup8.getClass();
                return Color.rgb(i15, i16, Integer.parseInt(strGroup8, 10));
            }
        } else {
            Integer num = (Integer) f29647d.get(tc.b.w(strReplace));
            if (num != null) {
                return num.intValue();
            }
        }
        throw new IllegalArgumentException();
    }

    static {
        HashMap map = new HashMap();
        f29647d = map;
        k2.a.d0(-984833, map, "aliceblue", -332841, "antiquewhite");
        k2.a.h0(map, "aqua", -16711681, -8388652, "aquamarine");
        k2.a.d0(-983041, map, "azure", -657956, "beige");
        k2.a.d0(-6972, map, "bisque", -16777216, "black");
        k2.a.d0(-5171, map, "blanchedalmond", -16776961, "blue");
        k2.a.d0(-7722014, map, "blueviolet", -5952982, "brown");
        k2.a.d0(-2180985, map, "burlywood", -10510688, "cadetblue");
        k2.a.d0(-8388864, map, "chartreuse", -2987746, "chocolate");
        k2.a.d0(-32944, map, "coral", -10185235, "cornflowerblue");
        k2.a.d0(-1828, map, "cornsilk", -2354116, "crimson");
        k2.a.h0(map, "cyan", -16711681, -16777077, "darkblue");
        k2.a.d0(-16741493, map, "darkcyan", -4684277, "darkgoldenrod");
        k2.a.h0(map, "darkgray", -5658199, -16751616, "darkgreen");
        k2.a.h0(map, "darkgrey", -5658199, -4343957, "darkkhaki");
        k2.a.d0(-7667573, map, SRcMOMBVE.AFREwXJ, -11179217, "darkolivegreen");
        k2.a.d0(-29696, map, "darkorange", -6737204, "darkorchid");
        k2.a.d0(-7667712, map, "darkred", -1468806, "darksalmon");
        k2.a.d0(-7357297, map, "darkseagreen", -12042869, "darkslateblue");
        map.put("darkslategray", -13676721);
        map.put("darkslategrey", -13676721);
        k2.a.h0(map, "darkturquoise", -16724271, -7077677, "darkviolet");
        k2.a.d0(-60269, map, "deeppink", -16728065, "deepskyblue");
        map.put("dimgray", -9868951);
        map.put("dimgrey", -9868951);
        k2.a.h0(map, "dodgerblue", -14774017, -5103070, "firebrick");
        k2.a.d0(-1296, map, "floralwhite", -14513374, "forestgreen");
        k2.a.h0(map, "fuchsia", -65281, -2302756, "gainsboro");
        k2.a.d0(-460545, map, "ghostwhite", -10496, "gold");
        map.put("goldenrod", -2448096);
        map.put("gray", -8355712);
        k2.a.d0(-16744448, map, "green", -5374161, "greenyellow");
        k2.a.h0(map, "grey", -8355712, -983056, "honeydew");
        k2.a.d0(-38476, map, VoPyuxrK.qVOQsxPUWg, -3318692, "indianred");
        k2.a.d0(-11861886, map, "indigo", -16, "ivory");
        k2.a.d0(-989556, map, "khaki", -1644806, "lavender");
        k2.a.d0(-3851, map, "lavenderblush", -8586240, "lawngreen");
        k2.a.d0(-1331, map, "lemonchiffon", -5383962, "lightblue");
        k2.a.d0(-1015680, map, "lightcoral", -2031617, "lightcyan");
        map.put("lightgoldenrodyellow", -329006);
        map.put("lightgray", -2894893);
        map.put("lightgreen", -7278960);
        map.put("lightgrey", -2894893);
        k2.a.d0(-18751, map, "lightpink", -24454, "lightsalmon");
        k2.a.d0(-14634326, map, "lightseagreen", -7876870, "lightskyblue");
        map.put("lightslategray", -8943463);
        map.put("lightslategrey", -8943463);
        k2.a.h0(map, "lightsteelblue", -5192482, -32, "lightyellow");
        k2.a.d0(-16711936, map, "lime", -13447886, "limegreen");
        map.put("linen", -331546);
        map.put("magenta", -65281);
        k2.a.d0(-8388608, map, "maroon", -10039894, "mediumaquamarine");
        k2.a.d0(-16777011, map, "mediumblue", -4565549, "mediumorchid");
        k2.a.d0(-7114533, map, "mediumpurple", -12799119, "mediumseagreen");
        k2.a.d0(-8689426, map, "mediumslateblue", -16713062, "mediumspringgreen");
        k2.a.d0(-12004916, map, "mediumturquoise", -3730043, "mediumvioletred");
        k2.a.d0(-15132304, map, "midnightblue", -655366, "mintcream");
        k2.a.d0(-6943, map, "mistyrose", -6987, "moccasin");
        k2.a.d0(-8531, map, "navajowhite", -16777088, "navy");
        k2.a.d0(-133658, map, "oldlace", -8355840, "olive");
        k2.a.d0(-9728477, map, "olivedrab", -23296, "orange");
        k2.a.d0(-47872, map, "orangered", -2461482, "orchid");
        k2.a.d0(-1120086, map, "palegoldenrod", -6751336, "palegreen");
        k2.a.d0(-5247250, map, "paleturquoise", -2396013, "palevioletred");
        k2.a.d0(-4139, map, "papayawhip", -9543, "peachpuff");
        k2.a.d0(-3308225, map, "peru", -16181, "pink");
        k2.a.d0(-2252579, map, "plum", -5185306, "powderblue");
        k2.a.d0(-8388480, map, "purple", -10079335, "rebeccapurple");
        k2.a.d0(-65536, map, "red", -4419697, "rosybrown");
        k2.a.d0(-12490271, map, "royalblue", -7650029, "saddlebrown");
        k2.a.d0(-360334, map, "salmon", -744352, "sandybrown");
        k2.a.d0(-13726889, map, "seagreen", -2578, "seashell");
        k2.a.d0(-6270419, map, "sienna", -4144960, "silver");
        k2.a.d0(-7876885, map, "skyblue", -9807155, "slateblue");
        map.put("slategray", -9404272);
        map.put("slategrey", -9404272);
        k2.a.h0(map, "snow", -1286, -16711809, "springgreen");
        k2.a.d0(-12156236, map, "steelblue", -2968436, "tan");
        k2.a.d0(-16744320, map, "teal", -2572328, "thistle");
        k2.a.d0(-40121, map, "tomato", 0, "transparent");
        k2.a.d0(-12525360, map, "turquoise", -1146130, "violet");
        k2.a.d0(-663885, map, "wheat", -1, "white");
        k2.a.d0(-657931, map, "whitesmoke", -256, "yellow");
        map.put("yellowgreen", -6632142);
    }
}
