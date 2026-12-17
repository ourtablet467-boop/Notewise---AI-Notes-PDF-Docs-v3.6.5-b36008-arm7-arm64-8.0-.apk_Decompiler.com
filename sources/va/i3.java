package va;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class i3 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final i3 f42645b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final i3 f42646c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ i3[] f42647d;

    static {
        i3 i3Var = new i3("CONSENT", 0);
        f42645b = i3Var;
        i3 i3Var2 = new i3("LEGITIMATE_INTEREST", 1);
        i3 i3Var3 = new i3("FLEXIBLE_CONSENT", 2);
        i3 i3Var4 = new i3("FLEXIBLE_LEGITIMATE_INTEREST", 3);
        f42646c = i3Var4;
        f42647d = new i3[]{i3Var, i3Var2, i3Var3, i3Var4};
    }

    public static i3[] values() {
        return (i3[]) f42647d.clone();
    }
}
