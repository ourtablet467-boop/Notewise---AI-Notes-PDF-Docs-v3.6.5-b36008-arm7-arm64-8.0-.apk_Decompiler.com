package k8;

import com.huawei.hms.support.api.entity.common.CommonConstant;
import java.util.HashMap;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final h f25969b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final h f25970c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final h f25971d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final h f25972e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final HashMap f25973f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ h[] f25974g;

    /* JADX INFO: Fake field, exist only in values array */
    h EF1;

    static {
        h hVar = new h("target", 0);
        h hVar2 = new h("root", 1);
        h hVar3 = new h("nth_child", 2);
        f25969b = hVar3;
        h hVar4 = new h("nth_last_child", 3);
        h hVar5 = new h("nth_of_type", 4);
        f25970c = hVar5;
        h hVar6 = new h("nth_last_of_type", 5);
        f25971d = hVar6;
        h hVar7 = new h("first_child", 6);
        h hVar8 = new h("last_child", 7);
        h hVar9 = new h("first_of_type", 8);
        h hVar10 = new h("last_of_type", 9);
        h hVar11 = new h("only_child", 10);
        h hVar12 = new h("only_of_type", 11);
        h hVar13 = new h("empty", 12);
        h hVar14 = new h("not", 13);
        h hVar15 = new h(CommonConstant.ReqAccessTokenParam.LANGUAGE_LABEL, 14);
        h hVar16 = new h("link", 15);
        h hVar17 = new h("visited", 16);
        h hVar18 = new h("hover", 17);
        h hVar19 = new h("active", 18);
        h hVar20 = new h("focus", 19);
        h hVar21 = new h("enabled", 20);
        h hVar22 = new h("disabled", 21);
        h hVar23 = new h("checked", 22);
        h hVar24 = new h("indeterminate", 23);
        h hVar25 = new h("UNSUPPORTED", 24);
        f25972e = hVar25;
        f25974g = new h[]{hVar, hVar2, hVar3, hVar4, hVar5, hVar6, hVar7, hVar8, hVar9, hVar10, hVar11, hVar12, hVar13, hVar14, hVar15, hVar16, hVar17, hVar18, hVar19, hVar20, hVar21, hVar22, hVar23, hVar24, hVar25};
        f25973f = new HashMap();
        for (h hVar26 : values()) {
            if (hVar26 != f25972e) {
                f25973f.put(hVar26.name().replace('_', '-'), hVar26);
            }
        }
    }

    public static h valueOf(String str) {
        return (h) Enum.valueOf(h.class, str);
    }

    public static h[] values() {
        return (h[]) f25974g.clone();
    }
}
