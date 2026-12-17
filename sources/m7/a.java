package m7;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f28555b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f28556c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f28557d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ a[] f28558e;

    static {
        a aVar = new a("PREFER_ARGB_8888", 0);
        f28555b = aVar;
        a aVar2 = new a("PREFER_RGB_565", 1);
        f28556c = aVar2;
        f28558e = new a[]{aVar, aVar2};
        f28557d = aVar;
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f28558e.clone();
    }
}
