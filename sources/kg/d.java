package kg;

import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class d implements me.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f26299a = new d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final me.b f26300b = me.b.b("appId");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final me.b f26301c = me.b.b("deviceModel");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final me.b f26302d = me.b.b("sessionSdkVersion");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final me.b f26303e = me.b.b("osVersion");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final me.b f26304f = me.b.b("logEnvironment");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final me.b f26305g = me.b.b("androidAppInfo");

    @Override // me.a
    public final void a(Object obj, Object obj2) {
        b bVar = (b) obj;
        me.d dVar = (me.d) obj2;
        dVar.b(f26300b, bVar.f26281a);
        dVar.b(f26301c, Build.MODEL);
        dVar.b(f26302d, "3.0.6");
        dVar.b(f26303e, Build.VERSION.RELEASE);
        dVar.b(f26304f, a0.LOG_ENVIRONMENT_PROD);
        dVar.b(f26305g, bVar.f26282b);
    }
}
