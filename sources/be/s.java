package be;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class s implements me.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final s f2962a = new s();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final me.b f2963b = me.b.b("batteryLevel");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final me.b f2964c = me.b.b("batteryVelocity");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final me.b f2965d = me.b.b("proximityOn");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final me.b f2966e = me.b.b("orientation");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final me.b f2967f = me.b.b("ramUsed");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final me.b f2968g = me.b.b("diskUsed");

    @Override // me.a
    public final void a(Object obj, Object obj2) {
        me.d dVar = (me.d) obj2;
        a1 a1Var = (a1) ((d2) obj);
        dVar.b(f2963b, a1Var.f2701a);
        dVar.e(f2964c, a1Var.f2702b);
        dVar.g(f2965d, a1Var.f2703c);
        dVar.e(f2966e, a1Var.f2704d);
        dVar.f(f2967f, a1Var.f2705e);
        dVar.f(f2968g, a1Var.f2706f);
    }
}
