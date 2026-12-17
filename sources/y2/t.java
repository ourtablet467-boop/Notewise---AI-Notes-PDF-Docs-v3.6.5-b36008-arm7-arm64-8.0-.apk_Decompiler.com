package y2;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class t implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MediaCodec f45923a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j f45924b;

    public t(MediaCodec mediaCodec, j jVar) {
        this.f45923a = mediaCodec;
        this.f45924b = jVar;
        if (Build.VERSION.SDK_INT >= 35 && jVar != null) {
            jVar.a(mediaCodec);
        }
    }

    @Override // y2.l
    public final void a(Bundle bundle) {
        this.f45923a.setParameters(bundle);
    }

    @Override // y2.l
    public final void b(long j11, int i11, int i12, int i13) {
        this.f45923a.queueInputBuffer(i11, 0, i12, j11, i13);
    }

    @Override // y2.l
    public final void d(int i11, q2.b bVar, long j11, int i12) {
        this.f45923a.queueSecureInputBuffer(i11, 0, bVar.f36103i, j11, i12);
    }

    @Override // y2.l
    public final void e(int i11) {
        this.f45923a.releaseOutputBuffer(i11, false);
    }

    @Override // y2.l
    public final void f(h3.j jVar, Handler handler) {
        this.f45923a.setOnFrameRenderedListener(new a(this, jVar, 1), handler);
    }

    @Override // y2.l
    public final void flush() {
        this.f45923a.flush();
    }

    @Override // y2.l
    public final MediaFormat g() {
        return this.f45923a.getOutputFormat();
    }

    @Override // y2.l
    public final void i() {
        this.f45923a.detachOutputSurface();
    }

    @Override // y2.l
    public final void j(int i11, long j11) {
        this.f45923a.releaseOutputBuffer(i11, j11);
    }

    @Override // y2.l
    public final int k() {
        return this.f45923a.dequeueInputBuffer(0L);
    }

    @Override // y2.l
    public final int l(MediaCodec.BufferInfo bufferInfo) {
        int iDequeueOutputBuffer;
        do {
            iDequeueOutputBuffer = this.f45923a.dequeueOutputBuffer(bufferInfo, 0L);
        } while (iDequeueOutputBuffer == -3);
        return iDequeueOutputBuffer;
    }

    @Override // y2.l
    public final void m(int i11) {
        this.f45923a.setVideoScalingMode(i11);
    }

    @Override // y2.l
    public final ByteBuffer n(int i11) {
        return this.f45923a.getInputBuffer(i11);
    }

    @Override // y2.l
    public final void o(Surface surface) {
        this.f45923a.setOutputSurface(surface);
    }

    @Override // y2.l
    public final ByteBuffer p(int i11) {
        return this.f45923a.getOutputBuffer(i11);
    }

    @Override // y2.l
    public final void r(ArrayList arrayList) {
        this.f45923a.subscribeToVendorParameters(arrayList);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // y2.l
    public final void release() {
        j jVar = this.f45924b;
        MediaCodec mediaCodec = this.f45923a;
        try {
            int i11 = Build.VERSION.SDK_INT;
            if (i11 >= 30 && i11 < 33) {
                mediaCodec.stop();
            }
            if (i11 >= 35 && jVar != null) {
                jVar.c(mediaCodec);
            }
            mediaCodec.release();
        } catch (Throwable th2) {
            if (Build.VERSION.SDK_INT >= 35 && jVar != null) {
                jVar.c(mediaCodec);
            }
            mediaCodec.release();
            throw th2;
        }
    }

    @Override // y2.l
    public final void s(ArrayList arrayList) {
        this.f45923a.unsubscribeFromVendorParameters(arrayList);
    }
}
