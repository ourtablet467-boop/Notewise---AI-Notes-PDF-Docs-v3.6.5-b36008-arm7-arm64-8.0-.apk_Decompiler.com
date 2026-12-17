package f00;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class p1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p1 f18863b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final p1 f18864c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ p1[] f18865d;

    /* JADX INFO: Fake field, exist only in values array */
    p1 EF0;

    static {
        p1 p1Var = new p1("FAKE", 0);
        p1 p1Var2 = new p1("MTLS", 1);
        f18863b = p1Var2;
        p1 p1Var3 = new p1("CUSTOM_MANAGERS", 2);
        f18864c = p1Var3;
        f18865d = new p1[]{p1Var, p1Var2, p1Var3};
    }

    public static p1 valueOf(String str) {
        return (p1) Enum.valueOf(p1.class, str);
    }

    public static p1[] values() {
        return (p1[]) f18865d.clone();
    }
}
