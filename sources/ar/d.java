package ar;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final d f1398b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final d f1399c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ d[] f1400d;

    static {
        d dVar = new d("WINDOW", 0);
        f1398b = dVar;
        d dVar2 = new d("PODCAST_BAR", 1);
        f1399c = dVar2;
        f1400d = new d[]{dVar, dVar2};
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) f1400d.clone();
    }
}
