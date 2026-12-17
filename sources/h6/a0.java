package h6;

import oa.sa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a0 f22052b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a0 f22053c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a0 f22054d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a0 f22055e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a0 f22056f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a0 f22057g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ a0[] f22058h;

    static {
        a0 a0Var = new a0("NOT_REQUIRED", 0);
        f22052b = a0Var;
        a0 a0Var2 = new a0("CONNECTED", 1);
        f22053c = a0Var2;
        a0 a0Var3 = new a0("UNMETERED", 2);
        f22054d = a0Var3;
        a0 a0Var4 = new a0("NOT_ROAMING", 3);
        f22055e = a0Var4;
        a0 a0Var5 = new a0("METERED", 4);
        f22056f = a0Var5;
        a0 a0Var6 = new a0("TEMPORARILY_UNMETERED", 5);
        f22057g = a0Var6;
        a0[] a0VarArr = {a0Var, a0Var2, a0Var3, a0Var4, a0Var5, a0Var6};
        f22058h = a0VarArr;
        sa.a(a0VarArr);
    }

    public static a0 valueOf(String str) {
        return (a0) Enum.valueOf(a0.class, str);
    }

    public static a0[] values() {
        return (a0[]) f22058h.clone();
    }
}
