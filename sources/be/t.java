package be;

import com.revenuecat.purchases.common.diagnostics.DiagnosticsEntry;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class t implements me.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final t f2974a = new t();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final me.b f2975b = me.b.b(DiagnosticsEntry.TIMESTAMP_KEY);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final me.b f2976c = me.b.b("type");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final me.b f2977d = me.b.b("app");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final me.b f2978e = me.b.b("device");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final me.b f2979f = me.b.b("log");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final me.b f2980g = me.b.b("rollouts");

    @Override // me.a
    public final void a(Object obj, Object obj2) {
        me.d dVar = (me.d) obj2;
        o0 o0Var = (o0) ((i2) obj);
        dVar.f(f2975b, o0Var.f2925a);
        dVar.b(f2976c, o0Var.f2926b);
        dVar.b(f2977d, o0Var.f2927c);
        dVar.b(f2978e, o0Var.f2928d);
        dVar.b(f2979f, o0Var.f2929e);
        dVar.b(f2980g, o0Var.f2930f);
    }
}
