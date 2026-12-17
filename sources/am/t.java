package am;

import oa.sa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class t {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final t f482b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ t[] f483c;

    static {
        t tVar = new t("NONE", 0);
        f482b = tVar;
        t[] tVarArr = {tVar, new t("HEARTBEAT", 1), new t("SHAKE", 2), new t("BREATH", 3), new t("ROTATE", 4)};
        f483c = tVarArr;
        sa.a(tVarArr);
    }

    public static t valueOf(String str) {
        return (t) Enum.valueOf(t.class, str);
    }

    public static t[] values() {
        return (t[]) f483c.clone();
    }
}
