package k8;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.util.HashMap;
import jr.DA.SBbC;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes2.dex */
public final class e2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final e2 f25938b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final e2 f25939c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final e2 f25940d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final e2 f25941e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final HashMap f25942f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ e2[] f25943g;

    public static e2 a(String str) {
        e2 e2Var = (e2) f25942f.get(str);
        return e2Var != null ? e2Var : f25941e;
    }

    public static e2 valueOf(String str) {
        return (e2) Enum.valueOf(e2.class, str);
    }

    public static e2[] values() {
        return (e2[]) f25943g.clone();
    }

    static {
        e2 e2Var = new e2("CLASS", 0);
        f25938b = e2Var;
        e2 e2Var2 = new e2("clip", 1);
        e2 e2Var3 = new e2("clip_path", 2);
        e2 e2Var4 = new e2("clipPathUnits", 3);
        e2 e2Var5 = new e2("clip_rule", 4);
        e2 e2Var6 = new e2(RemoteMessageConst.Notification.COLOR, 5);
        e2 e2Var7 = new e2("cx", 6);
        e2 e2Var8 = new e2("cy", 7);
        e2 e2Var9 = new e2(HiAnalyticsConstant.HaKey.BI_KEY_DIRECTION, 8);
        e2 e2Var10 = new e2("dx", 9);
        e2 e2Var11 = new e2("dy", 10);
        e2 e2Var12 = new e2("fx", 11);
        e2 e2Var13 = new e2("fy", 12);
        e2 e2Var14 = new e2("d", 13);
        e2 e2Var15 = new e2(CommonConstant.ReqAccessTokenParam.DISPLAY_LABEL, 14);
        e2 e2Var16 = new e2("fill", 15);
        e2 e2Var17 = new e2("fill_rule", 16);
        e2 e2Var18 = new e2("fill_opacity", 17);
        e2 e2Var19 = new e2("font", 18);
        e2 e2Var20 = new e2("font_family", 19);
        e2 e2Var21 = new e2("font_size", 20);
        e2 e2Var22 = new e2("font_weight", 21);
        e2 e2Var23 = new e2("font_style", 22);
        e2 e2Var24 = new e2("gradientTransform", 23);
        e2 e2Var25 = new e2("gradientUnits", 24);
        e2 e2Var26 = new e2("height", 25);
        e2 e2Var27 = new e2("href", 26);
        e2 e2Var28 = new e2("image_rendering", 27);
        e2 e2Var29 = new e2("marker", 28);
        e2 e2Var30 = new e2("marker_start", 29);
        e2 e2Var31 = new e2("marker_mid", 30);
        e2 e2Var32 = new e2("marker_end", 31);
        e2 e2Var33 = new e2("markerHeight", 32);
        e2 e2Var34 = new e2("markerUnits", 33);
        e2 e2Var35 = new e2("markerWidth", 34);
        e2 e2Var36 = new e2("mask", 35);
        e2 e2Var37 = new e2("maskContentUnits", 36);
        e2 e2Var38 = new e2("maskUnits", 37);
        e2 e2Var39 = new e2("media", 38);
        e2 e2Var40 = new e2("offset", 39);
        e2 e2Var41 = new e2("opacity", 40);
        e2 e2Var42 = new e2("orient", 41);
        e2 e2Var43 = new e2("overflow", 42);
        e2 e2Var44 = new e2("pathLength", 43);
        e2 e2Var45 = new e2("patternContentUnits", 44);
        e2 e2Var46 = new e2("patternTransform", 45);
        e2 e2Var47 = new e2("patternUnits", 46);
        e2 e2Var48 = new e2("points", 47);
        f25939c = e2Var48;
        e2 e2Var49 = new e2("preserveAspectRatio", 48);
        e2 e2Var50 = new e2("r", 49);
        e2 e2Var51 = new e2("refX", 50);
        e2 e2Var52 = new e2("refY", 51);
        e2 e2Var53 = new e2("requiredFeatures", 52);
        e2 e2Var54 = new e2("requiredExtensions", 53);
        e2 e2Var55 = new e2("requiredFormats", 54);
        e2 e2Var56 = new e2("requiredFonts", 55);
        e2 e2Var57 = new e2("rx", 56);
        e2 e2Var58 = new e2("ry", 57);
        e2 e2Var59 = new e2("solid_color", 58);
        e2 e2Var60 = new e2("solid_opacity", 59);
        e2 e2Var61 = new e2("spreadMethod", 60);
        e2 e2Var62 = new e2("startOffset", 61);
        e2 e2Var63 = new e2(SBbC.HBybcSw, 62);
        e2 e2Var64 = new e2("stop_opacity", 63);
        e2 e2Var65 = new e2("stroke", 64);
        e2 e2Var66 = new e2("stroke_dasharray", 65);
        e2 e2Var67 = new e2("stroke_dashoffset", 66);
        e2 e2Var68 = new e2("stroke_linecap", 67);
        e2 e2Var69 = new e2("stroke_linejoin", 68);
        e2 e2Var70 = new e2("stroke_miterlimit", 69);
        e2 e2Var71 = new e2("stroke_opacity", 70);
        e2 e2Var72 = new e2("stroke_width", 71);
        e2 e2Var73 = new e2("style", 72);
        e2 e2Var74 = new e2("systemLanguage", 73);
        e2 e2Var75 = new e2("text_anchor", 74);
        e2 e2Var76 = new e2("text_decoration", 75);
        e2 e2Var77 = new e2("transform", 76);
        f25940d = e2Var77;
        e2 e2Var78 = new e2("type", 77);
        e2 e2Var79 = new e2("vector_effect", 78);
        e2 e2Var80 = new e2("version", 79);
        e2 e2Var81 = new e2("viewBox", 80);
        e2 e2Var82 = new e2("width", 81);
        e2 e2Var83 = new e2("x", 82);
        e2 e2Var84 = new e2("y", 83);
        e2 e2Var85 = new e2("x1", 84);
        e2 e2Var86 = new e2("y1", 85);
        e2 e2Var87 = new e2("x2", 86);
        e2 e2Var88 = new e2("y2", 87);
        e2 e2Var89 = new e2("viewport_fill", 88);
        e2 e2Var90 = new e2("viewport_fill_opacity", 89);
        e2 e2Var91 = new e2(RemoteMessageConst.Notification.VISIBILITY, 90);
        e2 e2Var92 = new e2("UNSUPPORTED", 91);
        f25941e = e2Var92;
        f25943g = new e2[]{e2Var, e2Var2, e2Var3, e2Var4, e2Var5, e2Var6, e2Var7, e2Var8, e2Var9, e2Var10, e2Var11, e2Var12, e2Var13, e2Var14, e2Var15, e2Var16, e2Var17, e2Var18, e2Var19, e2Var20, e2Var21, e2Var22, e2Var23, e2Var24, e2Var25, e2Var26, e2Var27, e2Var28, e2Var29, e2Var30, e2Var31, e2Var32, e2Var33, e2Var34, e2Var35, e2Var36, e2Var37, e2Var38, e2Var39, e2Var40, e2Var41, e2Var42, e2Var43, e2Var44, e2Var45, e2Var46, e2Var47, e2Var48, e2Var49, e2Var50, e2Var51, e2Var52, e2Var53, e2Var54, e2Var55, e2Var56, e2Var57, e2Var58, e2Var59, e2Var60, e2Var61, e2Var62, e2Var63, e2Var64, e2Var65, e2Var66, e2Var67, e2Var68, e2Var69, e2Var70, e2Var71, e2Var72, e2Var73, e2Var74, e2Var75, e2Var76, e2Var77, e2Var78, e2Var79, e2Var80, e2Var81, e2Var82, e2Var83, e2Var84, e2Var85, e2Var86, e2Var87, e2Var88, e2Var89, e2Var90, e2Var91, e2Var92};
        f25942f = new HashMap();
        for (e2 e2Var93 : values()) {
            if (e2Var93 == f25938b) {
                f25942f.put("class", e2Var93);
            } else if (e2Var93 != f25941e) {
                f25942f.put(e2Var93.name().replace('_', '-'), e2Var93);
            }
        }
    }
}
