package a40;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class a implements y60.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f92b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ a[] f93c;

    static {
        a aVar = new a("CANCELLED", 0);
        f92b = aVar;
        f93c = new a[]{aVar};
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f93c.clone();
    }

    @Override // y60.a
    public final void cancel() {
    }

    @Override // y60.a
    public final void request(long j11) {
    }
}
