package pa;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class x4 implements me.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final x4 f35080a = new x4();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final me.b f35081b = new me.b("maxMs", s.f.s(n2.q.q(f0.class, new c0(1))));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final me.b f35082c = new me.b("minMs", s.f.s(n2.q.q(f0.class, new c0(2))));

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final me.b f35083d = new me.b("avgMs", s.f.s(n2.q.q(f0.class, new c0(3))));

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final me.b f35084e = new me.b("firstQuartileMs", s.f.s(n2.q.q(f0.class, new c0(4))));

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final me.b f35085f = new me.b("medianMs", s.f.s(n2.q.q(f0.class, new c0(5))));

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final me.b f35086g = new me.b("thirdQuartileMs", s.f.s(n2.q.q(f0.class, new c0(6))));

    @Override // me.a
    public final void a(Object obj, Object obj2) {
        cb cbVar = (cb) obj;
        me.d dVar = (me.d) obj2;
        dVar.b(f35081b, cbVar.f34666a);
        dVar.b(f35082c, cbVar.f34667b);
        dVar.b(f35083d, cbVar.f34668c);
        dVar.b(f35084e, cbVar.f34669d);
        dVar.b(f35085f, cbVar.f34670e);
        dVar.b(f35086g, cbVar.f34671f);
    }
}
