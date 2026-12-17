package be;

import com.revenuecat.purchases.common.diagnostics.DiagnosticsEntry;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class l implements me.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l f2877a = new l();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final me.b f2878b = me.b.b("baseAddress");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final me.b f2879c = me.b.b("size");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final me.b f2880d = me.b.b(DiagnosticsEntry.NAME_KEY);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final me.b f2881e = me.b.b("uuid");

    @Override // me.a
    public final void a(Object obj, Object obj2) {
        me.d dVar = (me.d) obj2;
        r0 r0Var = (r0) ((v1) obj);
        dVar.f(f2878b, r0Var.f2958a);
        dVar.f(f2879c, r0Var.f2959b);
        dVar.b(f2880d, r0Var.f2960c);
        String str = r0Var.f2961d;
        dVar.b(f2881e, str != null ? str.getBytes(m2.f2905a) : null);
    }
}
