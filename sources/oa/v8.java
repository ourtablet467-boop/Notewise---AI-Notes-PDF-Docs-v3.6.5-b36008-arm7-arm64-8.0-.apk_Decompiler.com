package oa;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class v8 implements me.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final v8 f32394a = new v8();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final me.b f32395b = new me.b("isForegroundConfidenceMaskEnabled", s.f.s(n2.q.p(v.class, new r(1))));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final me.b f32396c = new me.b("isForegroundBitmapEnabled", s.f.s(n2.q.p(v.class, new r(2))));

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final me.b f32397d = new me.b("isMultipleSubjectsEnabled", s.f.s(n2.q.p(v.class, new r(3))));

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final me.b f32398e = new me.b("isSubjectConfidenceMaskEnabled", s.f.s(n2.q.p(v.class, new r(4))));

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final me.b f32399f = new me.b("isSubjectBitmapEnabled", s.f.s(n2.q.p(v.class, new r(5))));

    @Override // me.a
    public final void a(Object obj, Object obj2) {
        we weVar = (we) obj;
        me.d dVar = (me.d) obj2;
        dVar.b(f32395b, weVar.f32438a);
        dVar.b(f32396c, weVar.f32439b);
        dVar.b(f32397d, weVar.f32440c);
        dVar.b(f32398e, weVar.f32441d);
        dVar.b(f32399f, weVar.f32442e);
    }
}
