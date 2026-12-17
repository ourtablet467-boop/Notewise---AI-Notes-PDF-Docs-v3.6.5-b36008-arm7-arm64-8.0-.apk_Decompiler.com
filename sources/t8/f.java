package t8;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class f implements me.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f40138a = new f();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final me.b f40139b = new me.b("currentCacheSizeBytes", s.f.s(s.f.r(pe.d.class, new pe.a(1))));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final me.b f40140c = new me.b("maxCacheSizeBytes", s.f.s(s.f.r(pe.d.class, new pe.a(2))));

    @Override // me.a
    public final void a(Object obj, Object obj2) {
        w8.f fVar = (w8.f) obj;
        me.d dVar = (me.d) obj2;
        dVar.f(f40139b, fVar.f44125a);
        dVar.f(f40140c, fVar.f44126b);
    }
}
