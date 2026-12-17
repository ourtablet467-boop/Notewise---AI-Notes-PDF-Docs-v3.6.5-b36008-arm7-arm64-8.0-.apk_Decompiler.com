package be;

import com.huawei.hms.support.api.entity.common.CommonConstant;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class i implements me.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i f2808a = new i();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final me.b f2809b = me.b.b("arch");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final me.b f2810c = me.b.b("model");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final me.b f2811d = me.b.b("cores");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final me.b f2812e = me.b.b("ram");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final me.b f2813f = me.b.b("diskSpace");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final me.b f2814g = me.b.b("simulator");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final me.b f2815h = me.b.b(CommonConstant.ReqAccessTokenParam.STATE_LABEL);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final me.b f2816i = me.b.b("manufacturer");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final me.b f2817j = me.b.b("modelClass");

    @Override // me.a
    public final void a(Object obj, Object obj2) {
        me.d dVar = (me.d) obj2;
        n0 n0Var = (n0) ((u1) obj);
        dVar.e(f2809b, n0Var.f2912a);
        dVar.b(f2810c, n0Var.f2913b);
        dVar.e(f2811d, n0Var.f2914c);
        dVar.f(f2812e, n0Var.f2915d);
        dVar.f(f2813f, n0Var.f2916e);
        dVar.g(f2814g, n0Var.f2917f);
        dVar.e(f2815h, n0Var.f2918g);
        dVar.b(f2816i, n0Var.f2919h);
        dVar.b(f2817j, n0Var.f2920i);
    }
}
