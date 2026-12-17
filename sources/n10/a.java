package n10;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f29626b = new a(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f29627c = new a(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29628a;

    public /* synthetic */ a(int i11) {
        this.f29628a = i11;
    }

    public final String toString() {
        switch (this.f29628a) {
            case 0:
                return "DefaultContextPropagators{textMapPropagator=" + f29627c + "}";
            default:
                return "NoopTextMapPropagator";
        }
    }
}
