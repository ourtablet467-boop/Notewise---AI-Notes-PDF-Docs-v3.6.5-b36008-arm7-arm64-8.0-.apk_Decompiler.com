package bf;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class j0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final j0 f3113b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final j0 f3114c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final j0 f3115d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final j0 f3116e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final j0 f3117f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ j0[] f3118g;

    static {
        j0 j0Var = new j0("NoChange", 0);
        f3113b = j0Var;
        j0 j0Var2 = new j0("Added", 1);
        f3114c = j0Var2;
        j0 j0Var3 = new j0("Removed", 2);
        f3115d = j0Var3;
        j0 j0Var4 = new j0("Current", 3);
        f3116e = j0Var4;
        j0 j0Var5 = new j0("Reset", 4);
        f3117f = j0Var5;
        f3118g = new j0[]{j0Var, j0Var2, j0Var3, j0Var4, j0Var5};
    }

    public static j0 valueOf(String str) {
        return (j0) Enum.valueOf(j0.class, str);
    }

    public static j0[] values() {
        return (j0[]) f3118g.clone();
    }
}
