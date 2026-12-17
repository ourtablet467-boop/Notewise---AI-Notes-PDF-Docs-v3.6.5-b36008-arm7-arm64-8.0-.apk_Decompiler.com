package kg;

import com.huawei.hms.network.embedded.q3;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class f implements me.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f26320a = new f();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final me.b f26321b = me.b.b("processName");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final me.b f26322c = me.b.b(q3.f13342l);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final me.b f26323d = me.b.b("importance");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final me.b f26324e = me.b.b("defaultProcess");

    @Override // me.a
    public final void a(Object obj, Object obj2) {
        g0 g0Var = (g0) obj;
        me.d dVar = (me.d) obj2;
        dVar.b(f26321b, g0Var.f26340a);
        dVar.e(f26322c, g0Var.f26341b);
        dVar.e(f26323d, g0Var.f26342c);
        dVar.g(f26324e, g0Var.f26343d);
    }
}
