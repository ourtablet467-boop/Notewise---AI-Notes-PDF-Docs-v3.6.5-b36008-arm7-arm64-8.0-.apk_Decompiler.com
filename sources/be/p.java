package be;

import com.revenuecat.purchases.common.diagnostics.DiagnosticsEntry;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class p implements me.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p f2931a = new p();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final me.b f2932b = me.b.b(DiagnosticsEntry.NAME_KEY);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final me.b f2933c = me.b.b("importance");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final me.b f2934d = me.b.b("frames");

    @Override // me.a
    public final void a(Object obj, Object obj2) {
        me.d dVar = (me.d) obj2;
        u0 u0Var = (u0) ((z1) obj);
        dVar.b(f2932b, u0Var.f2986a);
        dVar.e(f2933c, u0Var.f2987b);
        dVar.b(f2934d, u0Var.f2988c);
    }
}
