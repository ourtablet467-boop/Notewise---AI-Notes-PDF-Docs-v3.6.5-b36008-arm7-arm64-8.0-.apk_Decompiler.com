package pf;

import com.huawei.hms.push.constant.RemoteMessageConst;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a implements me.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f35339a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final me.b f35340b = new me.b("projectNumber", s.f.s(s.f.r(pe.d.class, new pe.a(1))));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final me.b f35341c = new me.b("messageId", s.f.s(s.f.r(pe.d.class, new pe.a(2))));

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final me.b f35342d = new me.b("instanceId", s.f.s(s.f.r(pe.d.class, new pe.a(3))));

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final me.b f35343e = new me.b("messageType", s.f.s(s.f.r(pe.d.class, new pe.a(4))));

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final me.b f35344f = new me.b("sdkPlatform", s.f.s(s.f.r(pe.d.class, new pe.a(5))));

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final me.b f35345g = new me.b("packageName", s.f.s(s.f.r(pe.d.class, new pe.a(6))));

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final me.b f35346h = new me.b(RemoteMessageConst.COLLAPSE_KEY, s.f.s(s.f.r(pe.d.class, new pe.a(7))));

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final me.b f35347i = new me.b(RemoteMessageConst.Notification.PRIORITY, s.f.s(s.f.r(pe.d.class, new pe.a(8))));

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final me.b f35348j = new me.b("ttl", s.f.s(s.f.r(pe.d.class, new pe.a(9))));
    public static final me.b k = new me.b("topic", s.f.s(s.f.r(pe.d.class, new pe.a(10))));

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final me.b f35349l = new me.b("bulkId", s.f.s(s.f.r(pe.d.class, new pe.a(11))));

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final me.b f35350m = new me.b("event", s.f.s(s.f.r(pe.d.class, new pe.a(12))));

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final me.b f35351n = new me.b("analyticsLabel", s.f.s(s.f.r(pe.d.class, new pe.a(13))));

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final me.b f35352o = new me.b("campaignId", s.f.s(s.f.r(pe.d.class, new pe.a(14))));

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final me.b f35353p = new me.b("composerLabel", s.f.s(s.f.r(pe.d.class, new pe.a(15))));

    @Override // me.a
    public final void a(Object obj, Object obj2) {
        qf.d dVar = (qf.d) obj;
        me.d dVar2 = (me.d) obj2;
        dVar2.f(f35340b, dVar.f36771a);
        dVar2.b(f35341c, dVar.f36772b);
        dVar2.b(f35342d, dVar.f36773c);
        dVar2.b(f35343e, dVar.f36774d);
        dVar2.b(f35344f, qf.c.ANDROID);
        dVar2.b(f35345g, dVar.f36775e);
        dVar2.b(f35346h, dVar.f36776f);
        dVar2.e(f35347i, dVar.f36777g);
        dVar2.e(f35348j, dVar.f36778h);
        dVar2.b(k, dVar.f36779i);
        dVar2.f(f35349l, 0L);
        dVar2.b(f35350m, qf.a.MESSAGE_DELIVERED);
        dVar2.b(f35351n, dVar.f36780j);
        dVar2.f(f35352o, 0L);
        dVar2.b(f35353p, dVar.k);
    }
}
