package ar;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final h f1423b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final h f1424c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ h[] f1425d;

    static {
        h hVar = new h("NOTE_TOO_MUCH_CONTENT", 0);
        f1423b = hVar;
        h hVar2 = new h("NOTE_TOO_LITTLE_CONTENT", 1);
        f1424c = hVar2;
        f1425d = new h[]{hVar, hVar2};
    }

    public static h valueOf(String str) {
        return (h) Enum.valueOf(h.class, str);
    }

    public static h[] values() {
        return (h[]) f1425d.clone();
    }
}
