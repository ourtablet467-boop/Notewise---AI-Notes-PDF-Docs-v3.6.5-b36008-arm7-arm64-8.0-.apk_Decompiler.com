package l10;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class k implements f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final k f26919b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ k[] f26920c;

    static {
        k kVar = new k("INSTANCE", 0);
        f26919b = kVar;
        f26920c = new k[]{kVar};
    }

    public static k valueOf(String str) {
        return (k) Enum.valueOf(k.class, str);
    }

    public static k[] values() {
        return (k[]) f26920c.clone();
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
    }
}
