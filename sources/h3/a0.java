package h3;

import android.hardware.display.DisplayManager;
import android.view.Choreographer;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class a0 implements DisplayManager.DisplayListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Choreographer f21547b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final DisplayManager f21548c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile long f21549d = -9223372036854775807L;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile long f21550e = -9223372036854775807L;

    public a0(Choreographer choreographer, DisplayManager displayManager) {
        this.f21547b = choreographer;
        this.f21548c = displayManager;
    }

    public abstract void a();

    public abstract void b();

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayAdded(int i11) {
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayRemoved(int i11) {
    }
}
