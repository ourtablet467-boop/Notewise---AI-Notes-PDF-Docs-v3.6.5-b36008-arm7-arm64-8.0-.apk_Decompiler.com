package t8;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class c implements me.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f40131a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final me.b f40132b = new me.b("eventsDroppedCount", s.f.s(s.f.r(pe.d.class, new pe.a(1))));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final me.b f40133c = new me.b("reason", s.f.s(s.f.r(pe.d.class, new pe.a(3))));

    @Override // me.a
    public final void a(Object obj, Object obj2) {
        w8.d dVar = (w8.d) obj;
        me.d dVar2 = (me.d) obj2;
        dVar2.f(f40132b, dVar.f44120a);
        dVar2.b(f40133c, dVar.f44121b);
    }
}
