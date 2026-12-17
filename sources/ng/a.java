package ng;

import android.content.Context;
import android.os.Bundle;
import kotlin.jvm.internal.Intrinsics;
import o40.w;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Bundle f30718a;

    public a(Context appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Bundle bundle = appContext.getPackageManager().getApplicationInfo(appContext.getPackageName(), 128).metaData;
        this.f30718a = bundle == null ? Bundle.EMPTY : bundle;
    }

    @Override // ng.p
    public final Boolean a() {
        Bundle bundle = this.f30718a;
        if (bundle.containsKey("firebase_sessions_enabled")) {
            return Boolean.valueOf(bundle.getBoolean("firebase_sessions_enabled"));
        }
        return null;
    }

    @Override // ng.p
    public final l50.b b() {
        Bundle bundle = this.f30718a;
        if (bundle.containsKey("firebase_sessions_sessions_restart_timeout")) {
            return new l50.b(l50.d.e(bundle.getInt("firebase_sessions_sessions_restart_timeout"), l50.e.SECONDS));
        }
        return null;
    }

    @Override // ng.p
    public final Object c(t40.c cVar) {
        return w.f31517a;
    }

    @Override // ng.p
    public final Double d() {
        Bundle bundle = this.f30718a;
        if (bundle.containsKey("firebase_sessions_sampling_rate")) {
            return Double.valueOf(bundle.getDouble("firebase_sessions_sampling_rate"));
        }
        return null;
    }
}
