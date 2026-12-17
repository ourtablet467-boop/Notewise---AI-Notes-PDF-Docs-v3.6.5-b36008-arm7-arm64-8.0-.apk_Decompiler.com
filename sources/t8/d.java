package t8;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class d implements me.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f40134a = new d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final me.b f40135b = new me.b("logSource", s.f.s(s.f.r(pe.d.class, new pe.a(1))));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final me.b f40136c = new me.b("logEventDropped", s.f.s(s.f.r(pe.d.class, new pe.a(2))));

    @Override // me.a
    public final void a(Object obj, Object obj2) {
        w8.e eVar = (w8.e) obj;
        me.d dVar = (me.d) obj2;
        dVar.b(f40135b, eVar.f44123a);
        dVar.b(f40136c, eVar.f44124b);
    }
}
