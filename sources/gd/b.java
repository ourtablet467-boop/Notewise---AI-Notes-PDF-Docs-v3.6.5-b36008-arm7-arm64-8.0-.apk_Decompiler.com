package gd;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f20469b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b f20470c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final b f20471d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final b f20472e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ b[] f20473f;

    static {
        b bVar = new b("AD_STORAGE", 0);
        f20469b = bVar;
        b bVar2 = new b("ANALYTICS_STORAGE", 1);
        f20470c = bVar2;
        b bVar3 = new b("AD_USER_DATA", 2);
        f20471d = bVar3;
        b bVar4 = new b("AD_PERSONALIZATION", 3);
        f20472e = bVar4;
        f20473f = new b[]{bVar, bVar2, bVar3, bVar4};
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) f20473f.clone();
    }
}
