package h5;

import oa.sa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class o0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final o0 f21927b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final o0 f21928c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ o0[] f21929d;

    static {
        o0 o0Var = new o0("DEFERRED", 0);
        f21927b = o0Var;
        o0 o0Var2 = new o0("IMMEDIATE", 1);
        f21928c = o0Var2;
        o0[] o0VarArr = {o0Var, o0Var2, new o0("EXCLUSIVE", 2)};
        f21929d = o0VarArr;
        sa.a(o0VarArr);
    }

    public static o0 valueOf(String str) {
        return (o0) Enum.valueOf(o0.class, str);
    }

    public static o0[] values() {
        return (o0[]) f21929d.clone();
    }
}
