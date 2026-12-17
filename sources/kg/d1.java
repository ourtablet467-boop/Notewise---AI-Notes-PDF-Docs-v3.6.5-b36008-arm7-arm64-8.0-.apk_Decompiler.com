package kg;

import oa.sa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class d1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final d1 f26308b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final d1 f26309c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ d1[] f26310d;

    static {
        d1 d1Var = new d1("GENERAL", 0);
        f26308b = d1Var;
        d1 d1Var2 = new d1("FALLBACK", 1);
        f26309c = d1Var2;
        d1[] d1VarArr = {d1Var, d1Var2};
        f26310d = d1VarArr;
        sa.a(d1VarArr);
    }

    public static d1 valueOf(String str) {
        return (d1) Enum.valueOf(d1.class, str);
    }

    public static d1[] values() {
        return (d1[]) f26310d.clone();
    }
}
