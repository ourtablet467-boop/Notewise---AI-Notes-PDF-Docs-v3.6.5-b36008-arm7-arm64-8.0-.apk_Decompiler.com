package ar;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f1387b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f1388c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f1389d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ a[] f1390e;

    static {
        a aVar = new a("READY", 0);
        f1387b = aVar;
        a aVar2 = new a("PLAYING", 1);
        f1388c = aVar2;
        a aVar3 = new a("PAUSED", 2);
        f1389d = aVar3;
        f1390e = new a[]{aVar, aVar2, aVar3};
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f1390e.clone();
    }
}
