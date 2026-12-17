package uu;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f41612b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b f41613c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final b f41614d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final b f41615e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ b[] f41616f;

    static {
        b bVar = new b("NONE", 0);
        f41612b = bVar;
        b bVar2 = new b("SMOOTH", 1);
        f41613c = bVar2;
        b bVar3 = new b("RULER", 2);
        f41614d = bVar3;
        b bVar4 = new b("SNAP", 3);
        f41615e = bVar4;
        f41616f = new b[]{bVar, bVar2, bVar3, bVar4};
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) f41616f.clone();
    }
}
