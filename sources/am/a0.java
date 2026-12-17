package am;

import oa.sa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class a0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a0 f396b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ a0[] f397c;

    static {
        a0 a0Var = new a0("ALIGNMENT", 0);
        f396b = a0Var;
        a0[] a0VarArr = {a0Var, new a0("DROPDOWN", 1), new a0("CENTER", 2)};
        f397c = a0VarArr;
        sa.a(a0VarArr);
    }

    public static a0 valueOf(String str) {
        return (a0) Enum.valueOf(a0.class, str);
    }

    public static a0[] values() {
        return (a0[]) f397c.clone();
    }
}
