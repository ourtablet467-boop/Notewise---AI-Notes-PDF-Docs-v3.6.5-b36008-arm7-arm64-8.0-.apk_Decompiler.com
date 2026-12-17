package re;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class c0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c0 f38088b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final c0 f38089c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ c0[] f38090d;

    static {
        c0 c0Var = new c0("EXCLUDE", 0);
        f38088b = c0Var;
        c0 c0Var2 = new c0("INCLUDE", 1);
        f38089c = c0Var2;
        f38090d = new c0[]{c0Var, c0Var2};
    }

    public static c0 valueOf(String str) {
        return (c0) Enum.valueOf(c0.class, str);
    }

    public static c0[] values() {
        return (c0[]) f38090d.clone();
    }
}
