package h6;

import oa.sa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class f0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final f0 f22086b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final f0 f22087c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ f0[] f22088d;

    static {
        f0 f0Var = new f0("RUN_AS_NON_EXPEDITED_WORK_REQUEST", 0);
        f22086b = f0Var;
        f0 f0Var2 = new f0("DROP_WORK_REQUEST", 1);
        f22087c = f0Var2;
        f0[] f0VarArr = {f0Var, f0Var2};
        f22088d = f0VarArr;
        sa.a(f0VarArr);
    }

    public static f0 valueOf(String str) {
        return (f0) Enum.valueOf(f0.class, str);
    }

    public static f0[] values() {
        return (f0[]) f22088d.clone();
    }
}
