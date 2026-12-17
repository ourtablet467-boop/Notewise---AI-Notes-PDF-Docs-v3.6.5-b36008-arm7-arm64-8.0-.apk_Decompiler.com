package a2;

import android.hardware.SyncFence;
import androidx.hardware.SyncFenceV19;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class e implements AutoCloseable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i f48b;

    public e(SyncFenceV19 syncFence) {
        Intrinsics.checkNotNullParameter(syncFence, "syncFence");
        this.f48b = syncFence;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.f48b.close();
    }

    public e(SyncFence syncFence) {
        Intrinsics.checkNotNullParameter(syncFence, "syncFence");
        this.f48b = new j(syncFence);
    }
}
