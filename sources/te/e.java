package te;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final e f40283b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final e f40284c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final e f40285d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final e f40286e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ e[] f40287f;

    static {
        e eVar = new e("REMOVED", 0);
        f40283b = eVar;
        e eVar2 = new e("ADDED", 1);
        f40284c = eVar2;
        e eVar3 = new e("MODIFIED", 2);
        f40285d = eVar3;
        e eVar4 = new e("METADATA", 3);
        f40286e = eVar4;
        f40287f = new e[]{eVar, eVar2, eVar3, eVar4};
    }

    public static e valueOf(String str) {
        return (e) Enum.valueOf(e.class, str);
    }

    public static e[] values() {
        return (e[]) f40287f.clone();
    }
}
