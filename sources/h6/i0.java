package h6;

import oa.sa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class i0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final i0 f22095b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final i0 f22096c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final i0 f22097d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final i0 f22098e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final i0 f22099f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final i0 f22100g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ i0[] f22101h;

    static {
        i0 i0Var = new i0("ENQUEUED", 0);
        f22095b = i0Var;
        i0 i0Var2 = new i0("RUNNING", 1);
        f22096c = i0Var2;
        i0 i0Var3 = new i0("SUCCEEDED", 2);
        f22097d = i0Var3;
        i0 i0Var4 = new i0("FAILED", 3);
        f22098e = i0Var4;
        i0 i0Var5 = new i0("BLOCKED", 4);
        f22099f = i0Var5;
        i0 i0Var6 = new i0("CANCELLED", 5);
        f22100g = i0Var6;
        i0[] i0VarArr = {i0Var, i0Var2, i0Var3, i0Var4, i0Var5, i0Var6};
        f22101h = i0VarArr;
        sa.a(i0VarArr);
    }

    public static i0 valueOf(String str) {
        return (i0) Enum.valueOf(i0.class, str);
    }

    public static i0[] values() {
        return (i0[]) f22101h.clone();
    }

    public final boolean a() {
        return this == f22097d || this == f22098e || this == f22100g;
    }
}
