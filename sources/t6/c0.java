package t6;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class c0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c0 f39967b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final c0 f39968c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final c0 f39969d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ c0[] f39970e;

    static {
        c0 c0Var = new c0("AUTOMATIC", 0);
        f39967b = c0Var;
        c0 c0Var2 = new c0("HARDWARE", 1);
        f39968c = c0Var2;
        c0 c0Var3 = new c0("SOFTWARE", 2);
        f39969d = c0Var3;
        f39970e = new c0[]{c0Var, c0Var2, c0Var3};
    }

    public static c0 valueOf(String str) {
        return (c0) Enum.valueOf(c0.class, str);
    }

    public static c0[] values() {
        return (c0[]) f39970e.clone();
    }
}
