package kg;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class g implements me.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f26336a = new g();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final me.b f26337b = me.b.b("eventType");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final me.b f26338c = me.b.b("sessionData");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final me.b f26339d = me.b.b("applicationInfo");

    @Override // me.a
    public final void a(Object obj, Object obj2) {
        q0 q0Var = (q0) obj;
        me.d dVar = (me.d) obj2;
        q0Var.getClass();
        dVar.b(f26337b, n.SESSION_START);
        dVar.b(f26338c, q0Var.f26421a);
        dVar.b(f26339d, q0Var.f26422b);
    }
}
