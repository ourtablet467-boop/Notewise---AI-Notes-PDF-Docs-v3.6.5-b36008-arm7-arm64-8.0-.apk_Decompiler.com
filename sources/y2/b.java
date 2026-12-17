package y2;

import android.os.HandlerThread;
import tc.b0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements b0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f45832b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f45833c;

    public /* synthetic */ b(int i11, int i12) {
        this.f45832b = i12;
        this.f45833c = i11;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.function.Supplier
    public final Object get() {
        switch (this.f45832b) {
            case 0:
                return new HandlerThread(c.t(this.f45833c, "ExoPlayer:MediaCodecAsyncAdapter:"));
            default:
                return new HandlerThread(c.t(this.f45833c, "ExoPlayer:MediaCodecQueueingThread:"));
        }
    }
}
