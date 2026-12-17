package e5;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import java.util.Random;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements Choreographer.FrameCallback {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f17786b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f17787c;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j11) {
        switch (this.f17786b) {
            case 0:
                (Build.VERSION.SDK_INT >= 28 ? f.a(Looper.getMainLooper()) : new Handler(Looper.getMainLooper())).postDelayed(new df.g((Context) this.f17787c, 1), new Random().nextInt(Math.max(1000, 1)) + 5000);
                break;
            default:
                ((Runnable) this.f17787c).run();
                break;
        }
    }

    public /* synthetic */ e(Runnable runnable) {
        this.f17787c = runnable;
    }
}
