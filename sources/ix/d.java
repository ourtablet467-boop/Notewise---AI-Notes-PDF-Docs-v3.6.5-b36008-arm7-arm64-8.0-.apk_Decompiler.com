package ix;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final d f24173b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final d f24174c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final d f24175d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ d[] f24176e;

    static {
        d dVar = new d("NOT_AVAILABLE", 0);
        f24173b = dVar;
        d dVar2 = new d("PARTIALLY_AVAILABLE", 1);
        f24174c = dVar2;
        d dVar3 = new d("FULLY_AVAILABLE", 2);
        f24175d = dVar3;
        f24176e = new d[]{dVar, dVar2, dVar3};
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) f24176e.clone();
    }
}
