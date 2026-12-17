package la;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final d f27295b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ d[] f27296c;

    static {
        d dVar = new d("DEFAULT", 0);
        f27295b = dVar;
        f27296c = new d[]{dVar, new d("SIGNED", 1), new d("FIXED", 2)};
    }

    public static d[] values() {
        return (d[]) f27296c.clone();
    }
}
