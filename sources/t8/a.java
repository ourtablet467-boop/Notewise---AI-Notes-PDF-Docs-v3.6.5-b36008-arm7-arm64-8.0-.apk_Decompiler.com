package t8;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a implements me.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f40124a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final me.b f40125b = new me.b("window", s.f.s(s.f.r(pe.d.class, new pe.a(1))));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final me.b f40126c = new me.b("logSourceMetrics", s.f.s(s.f.r(pe.d.class, new pe.a(2))));

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final me.b f40127d = new me.b("globalMetrics", s.f.s(s.f.r(pe.d.class, new pe.a(3))));

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final me.b f40128e = new me.b("appNamespace", s.f.s(s.f.r(pe.d.class, new pe.a(4))));

    @Override // me.a
    public final void a(Object obj, Object obj2) {
        w8.a aVar = (w8.a) obj;
        me.d dVar = (me.d) obj2;
        dVar.b(f40125b, aVar.f44106a);
        dVar.b(f40126c, aVar.f44107b);
        dVar.b(f40127d, aVar.f44108c);
        dVar.b(f40128e, aVar.f44109d);
    }
}
