package a2;

import android.hardware.SyncFence;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class j implements i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SyncFence f52b;

    public j(SyncFence syncFence) {
        Intrinsics.checkNotNullParameter(syncFence, "syncFence");
        this.f52b = syncFence;
    }

    @Override // a2.i
    public final void close() {
        this.f52b.close();
    }

    @Override // a2.i
    public final long s() {
        return this.f52b.getSignalTime();
    }

    @Override // a2.i
    public final boolean t() {
        return this.f52b.awaitForever();
    }
}
