package y2;

import android.media.MediaCodec;
import android.os.Build;
import android.os.Handler;
import android.os.Message;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements MediaCodec.OnFrameRenderedListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f45830a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h3.j f45831b;

    public /* synthetic */ a(l lVar, h3.j jVar, int i11) {
        this.f45830a = i11;
        this.f45831b = jVar;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // android.media.MediaCodec.OnFrameRenderedListener
    public final void onFrameRendered(MediaCodec mediaCodec, long j11, long j12) {
        switch (this.f45830a) {
            case 0:
                h3.j jVar = this.f45831b;
                Handler handler = jVar.f21626b;
                if (Build.VERSION.SDK_INT >= 30) {
                    jVar.a(j11);
                } else {
                    handler.sendMessageAtFrontOfQueue(Message.obtain(handler, 0, (int) (j11 >> 32), (int) j11));
                }
                break;
            default:
                h3.j jVar2 = this.f45831b;
                Handler handler2 = jVar2.f21626b;
                if (Build.VERSION.SDK_INT >= 30) {
                    jVar2.a(j11);
                } else {
                    handler2.sendMessageAtFrontOfQueue(Message.obtain(handler2, 0, (int) (j11 >> 32), (int) j11));
                }
                break;
        }
    }
}
