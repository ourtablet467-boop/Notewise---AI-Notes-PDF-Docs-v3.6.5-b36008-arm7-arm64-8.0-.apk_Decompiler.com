package la;

import com.huawei.hms.push.AttributionReporter;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class n5 implements me.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final n5 f27496a = new n5();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final me.b f27497b = new me.b("appId", s.f.s(k2.a.Z(e.class, new a(1))));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final me.b f27498c = new me.b(AttributionReporter.APP_VERSION, s.f.s(k2.a.Z(e.class, new a(2))));

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final me.b f27499d = new me.b("firebaseProjectId", s.f.s(k2.a.Z(e.class, new a(3))));

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final me.b f27500e = new me.b("mlSdkVersion", s.f.s(k2.a.Z(e.class, new a(4))));

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final me.b f27501f = new me.b("tfliteSchemaVersion", s.f.s(k2.a.Z(e.class, new a(5))));

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final me.b f27502g = new me.b("gcmSenderId", s.f.s(k2.a.Z(e.class, new a(6))));

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final me.b f27503h = new me.b("apiKey", s.f.s(k2.a.Z(e.class, new a(7))));

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final me.b f27504i = new me.b("languages", s.f.s(k2.a.Z(e.class, new a(8))));

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final me.b f27505j = new me.b("mlSdkInstanceId", s.f.s(k2.a.Z(e.class, new a(9))));
    public static final me.b k = new me.b("isClearcutClient", s.f.s(k2.a.Z(e.class, new a(10))));

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final me.b f27506l = new me.b("isStandaloneMlkit", s.f.s(k2.a.Z(e.class, new a(11))));

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final me.b f27507m = new me.b("isJsonLogging", s.f.s(k2.a.Z(e.class, new a(12))));

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final me.b f27508n = new me.b("buildLevel", s.f.s(k2.a.Z(e.class, new a(13))));

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final me.b f27509o = new me.b("optionalModuleVersion", s.f.s(k2.a.Z(e.class, new a(14))));

    @Override // me.a
    public final void a(Object obj, Object obj2) {
        l9 l9Var = (l9) obj;
        me.d dVar = (me.d) obj2;
        dVar.b(f27497b, l9Var.f27468a);
        dVar.b(f27498c, l9Var.f27469b);
        dVar.b(f27499d, null);
        dVar.b(f27500e, l9Var.f27470c);
        dVar.b(f27501f, l9Var.f27471d);
        dVar.b(f27502g, null);
        dVar.b(f27503h, null);
        dVar.b(f27504i, l9Var.f27472e);
        dVar.b(f27505j, l9Var.f27473f);
        dVar.b(k, l9Var.f27474g);
        dVar.b(f27506l, l9Var.f27475h);
        dVar.b(f27507m, l9Var.f27476i);
        dVar.b(f27508n, l9Var.f27477j);
        dVar.b(f27509o, l9Var.k);
    }
}
