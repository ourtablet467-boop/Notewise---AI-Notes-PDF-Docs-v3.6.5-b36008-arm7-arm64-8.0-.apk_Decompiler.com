package e40;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f17756b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ a[] f17757c;

    static {
        a aVar = new a("NO_POLICY", 0);
        f17756b = aVar;
        f17757c = new a[]{aVar, new a("IDENTITY", 1), new a("CAMEL_CASE", 2), new a("PASCAL_CASE", 3), new a("LOWER_CASE_WITH_UNDERSCORES", 4)};
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f17757c.clone();
    }
}
