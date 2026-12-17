package kg;

import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class c implements me.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f26289a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final me.b f26290b = me.b.b("packageName");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final me.b f26291c = me.b.b("versionName");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final me.b f26292d = me.b.b("appBuildVersion");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final me.b f26293e = me.b.b("deviceManufacturer");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final me.b f26294f = me.b.b("currentProcessDetails");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final me.b f26295g = me.b.b("appProcessDetails");

    @Override // me.a
    public final void a(Object obj, Object obj2) {
        a aVar = (a) obj;
        me.d dVar = (me.d) obj2;
        dVar.b(f26290b, aVar.f26272a);
        dVar.b(f26291c, aVar.f26273b);
        dVar.b(f26292d, aVar.f26274c);
        dVar.b(f26293e, Build.MANUFACTURER);
        dVar.b(f26294f, aVar.f26275d);
        dVar.b(f26295g, aVar.f26276e);
    }
}
