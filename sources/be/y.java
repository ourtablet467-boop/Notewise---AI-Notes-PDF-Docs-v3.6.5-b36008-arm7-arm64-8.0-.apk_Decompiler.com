package be;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class y implements me.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final y f3015a = new y();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final me.b f3016b = me.b.b("platform");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final me.b f3017c = me.b.b("version");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final me.b f3018d = me.b.b("buildVersion");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final me.b f3019e = me.b.b("jailbroken");

    @Override // me.a
    public final void a(Object obj, Object obj2) {
        me.d dVar = (me.d) obj2;
        h1 h1Var = (h1) ((j2) obj);
        dVar.e(f3016b, h1Var.f2804a);
        dVar.b(f3017c, h1Var.f2805b);
        dVar.b(f3018d, h1Var.f2806c);
        dVar.g(f3019e, h1Var.f2807d);
    }
}
