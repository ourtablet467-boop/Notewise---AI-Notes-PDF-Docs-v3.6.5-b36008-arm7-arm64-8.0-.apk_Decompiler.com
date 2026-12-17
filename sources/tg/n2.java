package tg;

import io.ably.lib.http.HttpConstants;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class n2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final n2 f40423b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final n2 f40424c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final n2 f40425d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final n2 f40426e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final n2 f40427f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ n2[] f40428g;

    static {
        n2 n2Var = new n2("UPDATE", 0);
        f40423b = n2Var;
        n2 n2Var2 = new n2(HttpConstants.Methods.DELETE, 1);
        f40424c = n2Var2;
        n2 n2Var3 = new n2("VERIFY", 2);
        f40425d = n2Var3;
        n2 n2Var4 = new n2("TRANSFORM", 3);
        f40426e = n2Var4;
        n2 n2Var5 = new n2("OPERATION_NOT_SET", 4);
        f40427f = n2Var5;
        f40428g = new n2[]{n2Var, n2Var2, n2Var3, n2Var4, n2Var5};
    }

    public static n2 valueOf(String str) {
        return (n2) Enum.valueOf(n2.class, str);
    }

    public static n2[] values() {
        return (n2[]) f40428g.clone();
    }
}
