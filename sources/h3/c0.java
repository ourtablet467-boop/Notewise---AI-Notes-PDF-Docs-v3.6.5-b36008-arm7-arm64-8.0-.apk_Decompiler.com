package h3;

import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.view.Choreographer;
import android.view.Choreographer$VsyncCallback;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class c0 extends a0 implements Choreographer$VsyncCallback {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Handler f21555f;

    public c0(Choreographer choreographer, DisplayManager displayManager) {
        super(choreographer, displayManager);
        this.f21555f = n2.d0.n(null);
    }

    @Override // h3.a0
    public final void a() {
        this.f21548c.registerDisplayListener(this, n2.d0.n(null));
        this.f21547b.postVsyncCallback(this);
    }

    @Override // h3.a0
    public final void b() {
        this.f21548c.unregisterDisplayListener(this);
        this.f21555f.removeCallbacksAndMessages(null);
        this.f21547b.removeVsyncCallback(this);
        this.f21549d = -9223372036854775807L;
        this.f21550e = -9223372036854775807L;
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayChanged(int i11) {
        if (i11 == 0) {
            this.f21547b.postVsyncCallback(this);
        }
    }

    public final void onVsync(Choreographer.FrameData frameData) {
        this.f21549d = frameData.getFrameTimeNanos();
        Choreographer.FrameTimeline[] frameTimelines = frameData.getFrameTimelines();
        long j11 = -9223372036854775807L;
        if (frameTimelines.length >= 2) {
            long expectedPresentationTimeNanos = frameTimelines[1].getExpectedPresentationTimeNanos() - frameTimelines[0].getExpectedPresentationTimeNanos();
            if (expectedPresentationTimeNanos != 0) {
                j11 = expectedPresentationTimeNanos;
            }
            this.f21550e = j11;
        } else {
            this.f21550e = -9223372036854775807L;
        }
        this.f21555f.postDelayed(new b(this, 2), 500L);
    }
}
