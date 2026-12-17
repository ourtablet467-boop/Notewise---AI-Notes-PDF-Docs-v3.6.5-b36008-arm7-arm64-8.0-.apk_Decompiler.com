package bt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class j0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final j0 f3582b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final j0 f3583c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ j0[] f3584d;

    static {
        j0 j0Var = new j0("CANVAS", 0);
        f3582b = j0Var;
        j0 j0Var2 = new j0("ZOOMBOX", 1);
        f3583c = j0Var2;
        f3584d = new j0[]{j0Var, j0Var2};
    }

    public static j0 valueOf(String str) {
        return (j0) Enum.valueOf(j0.class, str);
    }

    public static j0[] values() {
        return (j0[]) f3584d.clone();
    }
}
