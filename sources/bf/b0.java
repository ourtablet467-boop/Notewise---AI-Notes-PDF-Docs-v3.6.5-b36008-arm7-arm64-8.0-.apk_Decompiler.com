package bf;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class b0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b0 f3048b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b0 f3049c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final b0 f3050d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final b0 f3051e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final b0 f3052f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final b0 f3053g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ b0[] f3054h;

    static {
        b0 b0Var = new b0("Initial", 0);
        f3048b = b0Var;
        b0 b0Var2 = new b0("Starting", 1);
        f3049c = b0Var2;
        b0 b0Var3 = new b0("Open", 2);
        f3050d = b0Var3;
        b0 b0Var4 = new b0("Healthy", 3);
        f3051e = b0Var4;
        b0 b0Var5 = new b0("Error", 4);
        f3052f = b0Var5;
        b0 b0Var6 = new b0("Backoff", 5);
        f3053g = b0Var6;
        f3054h = new b0[]{b0Var, b0Var2, b0Var3, b0Var4, b0Var5, b0Var6};
    }

    public static b0 valueOf(String str) {
        return (b0) Enum.valueOf(b0.class, str);
    }

    public static b0[] values() {
        return (b0[]) f3054h.clone();
    }
}
