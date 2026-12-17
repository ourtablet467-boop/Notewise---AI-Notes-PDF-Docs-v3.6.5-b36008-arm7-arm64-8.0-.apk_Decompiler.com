package oa;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class i4 implements me.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i4 f32166a = new i4();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final me.b f32167b = new me.b("maxMs", s.f.s(n2.q.p(v.class, new r(1))));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final me.b f32168c = new me.b("minMs", s.f.s(n2.q.p(v.class, new r(2))));

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final me.b f32169d = new me.b("avgMs", s.f.s(n2.q.p(v.class, new r(3))));

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final me.b f32170e = new me.b("firstQuartileMs", s.f.s(n2.q.p(v.class, new r(4))));

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final me.b f32171f = new me.b("medianMs", s.f.s(n2.q.p(v.class, new r(5))));

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final me.b f32172g = new me.b("thirdQuartileMs", s.f.s(n2.q.p(v.class, new r(6))));

    @Override // me.a
    public final void a(Object obj, Object obj2) {
        la laVar = (la) obj;
        me.d dVar = (me.d) obj2;
        dVar.b(f32167b, laVar.f32241a);
        dVar.b(f32168c, laVar.f32242b);
        dVar.b(f32169d, laVar.f32243c);
        dVar.b(f32170e, laVar.f32244d);
        dVar.b(f32171f, laVar.f32245e);
        dVar.b(f32172g, laVar.f32246f);
    }
}
