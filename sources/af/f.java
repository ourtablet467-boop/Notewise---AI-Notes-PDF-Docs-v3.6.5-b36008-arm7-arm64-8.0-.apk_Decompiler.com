package af;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final f f357b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final f f358c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final f f359d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final f f360e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ f[] f361f;

    static {
        f fVar = new f("QUERY", 0);
        f357b = fVar;
        f fVar2 = new f("DOCUMENTS", 1);
        f358c = fVar2;
        f fVar3 = new f("PIPELINE_QUERY", 2);
        f359d = fVar3;
        f fVar4 = new f("TARGETTYPE_NOT_SET", 3);
        f360e = fVar4;
        f361f = new f[]{fVar, fVar2, fVar3, fVar4};
    }

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) f361f.clone();
    }
}
