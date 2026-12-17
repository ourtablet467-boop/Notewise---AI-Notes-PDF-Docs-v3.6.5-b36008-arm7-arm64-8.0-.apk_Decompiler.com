package cv;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f15682b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b f15683c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final b f15684d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ b[] f15685e;

    static {
        b bVar = new b("INITIATED", 0);
        f15682b = bVar;
        b bVar2 = new b("CANCELED", 1);
        f15683c = bVar2;
        b bVar3 = new b("COMPLETED", 2);
        f15684d = bVar3;
        f15685e = new b[]{bVar, bVar2, bVar3};
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) f15685e.clone();
    }
}
