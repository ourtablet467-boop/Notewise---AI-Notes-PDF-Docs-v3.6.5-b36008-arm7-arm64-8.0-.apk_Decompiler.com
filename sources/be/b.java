package be;

import com.huawei.hms.network.embedded.q3;
import com.revenuecat.purchases.common.diagnostics.DiagnosticsEntry;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class b implements me.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f2707a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final me.b f2708b = me.b.b(q3.f13342l);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final me.b f2709c = me.b.b("processName");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final me.b f2710d = me.b.b("reasonCode");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final me.b f2711e = me.b.b("importance");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final me.b f2712f = me.b.b("pss");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final me.b f2713g = me.b.b("rss");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final me.b f2714h = me.b.b(DiagnosticsEntry.TIMESTAMP_KEY);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final me.b f2715i = me.b.b("traceFile");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final me.b f2716j = me.b.b("buildIdMappingForArch");

    @Override // me.a
    public final void a(Object obj, Object obj2) {
        me.d dVar = (me.d) obj2;
        d0 d0Var = (d0) ((o1) obj);
        dVar.e(f2708b, d0Var.f2759a);
        dVar.b(f2709c, d0Var.f2760b);
        dVar.e(f2710d, d0Var.f2761c);
        dVar.e(f2711e, d0Var.f2762d);
        dVar.f(f2712f, d0Var.f2763e);
        dVar.f(f2713g, d0Var.f2764f);
        dVar.f(f2714h, d0Var.f2765g);
        dVar.b(f2715i, d0Var.f2766h);
        dVar.b(f2716j, d0Var.f2767i);
    }
}
