package h3;

import android.view.Choreographer;
import android.view.Display;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class b0 extends a0 implements Choreographer.FrameCallback {
    @Override // h3.a0
    public final void a() {
        long refreshRate;
        this.f21548c.registerDisplayListener(this, n2.d0.n(null));
        this.f21547b.postFrameCallback(this);
        Display display = this.f21548c.getDisplay(0);
        if (display != null) {
            refreshRate = (long) (1.0E9d / ((double) display.getRefreshRate()));
        } else {
            n2.a.u("Unable to query display refresh rate");
            refreshRate = -9223372036854775807L;
        }
        this.f21550e = refreshRate;
    }

    @Override // h3.a0
    public final void b() {
        this.f21548c.unregisterDisplayListener(this);
        this.f21547b.removeFrameCallback(this);
        this.f21549d = -9223372036854775807L;
        this.f21550e = -9223372036854775807L;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j11) {
        this.f21549d = j11;
        this.f21547b.postFrameCallbackDelayed(this, 500L);
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayChanged(int i11) {
        long refreshRate;
        if (i11 == 0) {
            this.f21547b.postFrameCallback(this);
            Display display = this.f21548c.getDisplay(0);
            if (display != null) {
                refreshRate = (long) (1.0E9d / ((double) display.getRefreshRate()));
            } else {
                n2.a.u("Unable to query display refresh rate");
                refreshRate = -9223372036854775807L;
            }
            this.f21550e = refreshRate;
        }
    }
}
