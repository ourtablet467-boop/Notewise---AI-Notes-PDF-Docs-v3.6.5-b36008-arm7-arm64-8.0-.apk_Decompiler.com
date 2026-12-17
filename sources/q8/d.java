package q8;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final d f36681b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final d f36682c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final d f36683d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ d[] f36684e;

    static {
        d dVar = new d("DEFAULT", 0);
        f36681b = dVar;
        d dVar2 = new d("VERY_LOW", 1);
        f36682c = dVar2;
        d dVar3 = new d("HIGHEST", 2);
        f36683d = dVar3;
        f36684e = new d[]{dVar, dVar2, dVar3};
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) f36684e.clone();
    }
}
