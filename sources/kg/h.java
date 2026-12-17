package kg;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class h implements me.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f26354a = new h();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final me.b f26355b = me.b.b("sessionId");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final me.b f26356c = me.b.b("firstSessionId");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final me.b f26357d = me.b.b("sessionIndex");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final me.b f26358e = me.b.b("eventTimestampUs");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final me.b f26359f = me.b.b("dataCollectionStatus");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final me.b f26360g = me.b.b("firebaseInstallationId");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final me.b f26361h = me.b.b("firebaseAuthenticationToken");

    @Override // me.a
    public final void a(Object obj, Object obj2) {
        z0 z0Var = (z0) obj;
        me.d dVar = (me.d) obj2;
        dVar.b(f26355b, z0Var.f26476a);
        dVar.b(f26356c, z0Var.f26477b);
        dVar.e(f26357d, z0Var.f26478c);
        dVar.f(f26358e, z0Var.f26479d);
        dVar.b(f26359f, z0Var.f26480e);
        dVar.b(f26360g, z0Var.f26481f);
        dVar.b(f26361h, z0Var.f26482g);
    }
}
