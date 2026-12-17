package g3;

import android.media.Spatializer;
import android.media.Spatializer$OnSpatializerStateChangedListener;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class c implements Spatializer$OnSpatializerStateChangedListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Runnable f19856a;

    public c(Runnable runnable) {
        this.f19856a = runnable;
    }

    public final void onSpatializerAvailableChanged(Spatializer spatializer, boolean z5) {
        this.f19856a.run();
    }

    public final void onSpatializerEnabledChanged(Spatializer spatializer, boolean z5) {
        this.f19856a.run();
    }
}
