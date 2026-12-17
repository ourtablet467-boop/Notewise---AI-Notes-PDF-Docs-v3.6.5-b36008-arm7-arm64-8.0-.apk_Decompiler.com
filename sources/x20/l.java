package x20;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public class l implements h10.f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final boolean f44891c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f44892a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final u20.a f44893b;

    static {
        ((h10.h) g10.c.c(h10.d.f21527b, "io.opentelemetry.api.incubator.logs.ExtendedDefaultLoggerProvider")).get();
        f44891c = true;
    }

    public l(h hVar, u20.a aVar, b30.a aVar2) {
        this.f44892a = hVar;
        this.f44893b = aVar;
    }

    @Override // h10.f
    public h10.e a() {
        boolean z5 = f44891c;
        u20.a aVar = this.f44893b;
        h hVar = this.f44892a;
        return z5 ? new d(hVar, aVar) : new k(hVar, aVar);
    }
}
