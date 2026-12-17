package u30;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class c implements r30.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c f40822b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ c[] f40823c;

    static {
        c cVar = new c("INSTANCE", 0);
        f40822b = cVar;
        f40823c = new c[]{cVar, new c("NEVER", 1)};
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) f40823c.clone();
    }

    @Override // r30.b
    public final void dispose() {
    }
}
