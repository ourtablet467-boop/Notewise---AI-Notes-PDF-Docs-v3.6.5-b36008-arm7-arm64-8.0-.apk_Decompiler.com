package n50;

import oa.sa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class d0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final d0 f29792b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final d0 f29793c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final d0 f29794d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final d0 f29795e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ d0[] f29796f;

    static {
        d0 d0Var = new d0("DEFAULT", 0);
        f29792b = d0Var;
        d0 d0Var2 = new d0("LAZY", 1);
        f29793c = d0Var2;
        d0 d0Var3 = new d0("ATOMIC", 2);
        f29794d = d0Var3;
        d0 d0Var4 = new d0("UNDISPATCHED", 3);
        f29795e = d0Var4;
        d0[] d0VarArr = {d0Var, d0Var2, d0Var3, d0Var4};
        f29796f = d0VarArr;
        sa.a(d0VarArr);
    }

    public static d0 valueOf(String str) {
        return (d0) Enum.valueOf(d0.class, str);
    }

    public static d0[] values() {
        return (d0[]) f29796f.clone();
    }
}
