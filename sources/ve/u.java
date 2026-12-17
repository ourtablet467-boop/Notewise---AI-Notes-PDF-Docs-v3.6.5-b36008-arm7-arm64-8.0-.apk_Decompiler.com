package ve;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class u {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final u f43233b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final u f43234c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final u f43235d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final u f43236e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ u[] f43237f;

    static {
        u uVar = new u("LISTEN", 0);
        f43233b = uVar;
        u uVar2 = new u("EXISTENCE_FILTER_MISMATCH", 1);
        f43234c = uVar2;
        u uVar3 = new u("EXISTENCE_FILTER_MISMATCH_BLOOM", 2);
        f43235d = uVar3;
        u uVar4 = new u("LIMBO_RESOLUTION", 3);
        f43236e = uVar4;
        f43237f = new u[]{uVar, uVar2, uVar3, uVar4};
    }

    public static u valueOf(String str) {
        return (u) Enum.valueOf(u.class, str);
    }

    public static u[] values() {
        return (u[]) f43237f.clone();
    }
}
