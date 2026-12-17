package oa;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class t8 implements me.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final t8 f32366a = new t8();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final me.b f32367b = new me.b("width", s.f.s(n2.q.p(v.class, new r(1))));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final me.b f32368c = new me.b("height", s.f.s(n2.q.p(v.class, new r(2))));

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final me.b f32369d = new me.b("startX", s.f.s(n2.q.p(v.class, new r(3))));

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final me.b f32370e = new me.b("startY", s.f.s(n2.q.p(v.class, new r(4))));

    @Override // me.a
    public final void a(Object obj, Object obj2) {
        ue ueVar = (ue) obj;
        me.d dVar = (me.d) obj2;
        dVar.b(f32367b, ueVar.f32383a);
        dVar.b(f32368c, ueVar.f32384b);
        dVar.b(f32369d, ueVar.f32385c);
        dVar.b(f32370e, ueVar.f32386d);
    }
}
