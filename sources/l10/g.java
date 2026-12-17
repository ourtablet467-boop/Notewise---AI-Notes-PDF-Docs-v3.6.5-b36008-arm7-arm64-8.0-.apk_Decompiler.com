package l10;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class g extends Throwable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f26909b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f26910c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a f26911d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile boolean f26912e;

    public g(a aVar) {
        super("Thread [" + Thread.currentThread().getName() + "] opened scope for " + aVar + " here:");
        this.f26909b = Thread.currentThread().getName();
        this.f26910c = Thread.currentThread().getId();
        this.f26911d = aVar;
    }
}
