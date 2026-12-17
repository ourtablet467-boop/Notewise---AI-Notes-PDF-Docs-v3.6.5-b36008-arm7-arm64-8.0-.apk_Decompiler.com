package n50;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class y implements t40.h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d50.a f29896b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final t40.h f29897c;

    public y(t40.h baseKey, d50.a safeCast) {
        Intrinsics.checkNotNullParameter(baseKey, "baseKey");
        Intrinsics.checkNotNullParameter(safeCast, "safeCast");
        this.f29896b = safeCast;
        this.f29897c = baseKey instanceof y ? ((y) baseKey).f29897c : baseKey;
    }
}
