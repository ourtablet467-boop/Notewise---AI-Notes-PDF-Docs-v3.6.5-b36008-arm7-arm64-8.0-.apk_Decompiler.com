package ng;

import android.net.Uri;
import java.net.URL;
import kotlin.jvm.internal.Intrinsics;
import u0.lb.gMKEqXwFUcyne;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes2.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kg.b f30736a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final t40.i f30737b;

    public e(kg.b appInfo, t40.i blockingDispatcher) {
        Intrinsics.checkNotNullParameter(appInfo, "appInfo");
        Intrinsics.checkNotNullParameter(blockingDispatcher, "blockingDispatcher");
        this.f30736a = appInfo;
        this.f30737b = blockingDispatcher;
    }

    public static final URL a(e eVar) {
        eVar.getClass();
        Uri.Builder builderAppendPath = new Uri.Builder().scheme("https").authority("firebase-settings.crashlytics.com").appendPath("spi").appendPath(gMKEqXwFUcyne.gUhDDwWcJDZSlU).appendPath("platforms").appendPath("android").appendPath("gmp");
        kg.b bVar = eVar.f30736a;
        Uri.Builder builderAppendPath2 = builderAppendPath.appendPath(bVar.f26281a).appendPath("settings");
        kg.a aVar = bVar.f26282b;
        return new URL(builderAppendPath2.appendQueryParameter("build_version", aVar.f26274c).appendQueryParameter("display_version", aVar.f26273b).build().toString());
    }
}
