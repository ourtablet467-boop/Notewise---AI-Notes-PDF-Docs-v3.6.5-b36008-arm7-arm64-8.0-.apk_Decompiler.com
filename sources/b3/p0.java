package b3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class p0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p0 f2259b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final p0 f2260c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final p0 f2261d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ p0[] f2262e;

    static {
        p0 p0Var = new p0("PASS_THROUGH", 0);
        f2259b = p0Var;
        p0 p0Var2 = new p0("DISCARD_AFTER_NEXT_SAMPLE_METADATA", 1);
        f2260c = p0Var2;
        p0 p0Var3 = new p0("DISCARDING", 2);
        f2261d = p0Var3;
        f2262e = new p0[]{p0Var, p0Var2, p0Var3};
    }

    public static p0 valueOf(String str) {
        return (p0) Enum.valueOf(p0.class, str);
    }

    public static p0[] values() {
        return (p0[]) f2262e.clone();
    }
}
