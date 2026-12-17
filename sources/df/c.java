package df;

import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final jf.b f16889a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final jf.b f16890b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Executor f16891c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicReference f16892d;

    public c(jf.b tokenProvider, jf.b instanceId, sd.o appCheckDeferred, Executor executor) {
        Intrinsics.checkNotNullParameter(tokenProvider, "tokenProvider");
        Intrinsics.checkNotNullParameter(instanceId, "instanceId");
        Intrinsics.checkNotNullParameter(appCheckDeferred, "appCheckDeferred");
        Intrinsics.checkNotNullParameter(executor, "executor");
        this.f16889a = tokenProvider;
        this.f16890b = instanceId;
        this.f16891c = executor;
        this.f16892d = new AtomicReference();
        appCheckDeferred.a(new a(this));
    }
}
