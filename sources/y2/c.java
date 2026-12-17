package y2;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Trace;
import android.view.Surface;
import g5.w;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import n2.d0;
import xq.z0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class c implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MediaCodec f45834a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f f45835b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final m f45836c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final j f45837d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f45838e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f45839f = 0;

    public c(MediaCodec mediaCodec, HandlerThread handlerThread, m mVar, j jVar) {
        this.f45834a = mediaCodec;
        this.f45835b = new f(handlerThread);
        this.f45836c = mVar;
        this.f45837d = jVar;
    }

    public static void c(c cVar, MediaFormat mediaFormat, Surface surface, MediaCrypto mediaCrypto, int i11) {
        j jVar;
        f fVar = cVar.f45835b;
        MediaCodec mediaCodec = cVar.f45834a;
        HandlerThread handlerThread = fVar.f45854b;
        tc.b.q(fVar.f45855c == null);
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        mediaCodec.setCallback(fVar, handler);
        fVar.f45855c = handler;
        Trace.beginSection("configureCodec");
        mediaCodec.configure(mediaFormat, surface, mediaCrypto, i11);
        Trace.endSection();
        cVar.f45836c.start();
        Trace.beginSection("startCodec");
        mediaCodec.start();
        Trace.endSection();
        if (Build.VERSION.SDK_INT >= 35 && (jVar = cVar.f45837d) != null) {
            jVar.a(mediaCodec);
        }
        cVar.f45839f = 1;
    }

    public static String t(int i11, String str) {
        StringBuilder sb2 = new StringBuilder(str);
        if (i11 == 1) {
            sb2.append("Audio");
        } else if (i11 == 2) {
            sb2.append("Video");
        } else {
            sb2.append("Unknown(");
            sb2.append(i11);
            sb2.append(")");
        }
        return sb2.toString();
    }

    @Override // y2.l
    public final void a(Bundle bundle) {
        this.f45836c.a(bundle);
    }

    @Override // y2.l
    public final void b(long j11, int i11, int i12, int i13) {
        this.f45836c.b(j11, i11, i12, i13);
    }

    @Override // y2.l
    public final void d(int i11, q2.b bVar, long j11, int i12) {
        this.f45836c.d(i11, bVar, j11, i12);
    }

    @Override // y2.l
    public final void e(int i11) {
        this.f45834a.releaseOutputBuffer(i11, false);
    }

    @Override // y2.l
    public final void f(h3.j jVar, Handler handler) {
        this.f45834a.setOnFrameRenderedListener(new a(this, jVar, 0), handler);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // y2.l
    public final void flush() {
        this.f45836c.flush();
        this.f45834a.flush();
        f fVar = this.f45835b;
        synchronized (fVar.f45853a) {
            try {
                fVar.f45863l++;
                Handler handler = fVar.f45855c;
                String str = d0.f29648a;
                handler.post(new t2.c(fVar, 24));
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.f45834a.start();
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // y2.l
    public final MediaFormat g() {
        MediaFormat mediaFormat;
        f fVar = this.f45835b;
        synchronized (fVar.f45853a) {
            try {
                mediaFormat = fVar.f45860h;
                if (mediaFormat == null) {
                    throw new IllegalStateException();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return mediaFormat;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // y2.l
    public final boolean h(sd.d dVar) {
        f fVar = this.f45835b;
        synchronized (fVar.f45853a) {
            fVar.f45866o = dVar;
        }
        return true;
    }

    @Override // y2.l
    public final void i() {
        this.f45834a.detachOutputSurface();
    }

    @Override // y2.l
    public final void j(int i11, long j11) {
        this.f45834a.releaseOutputBuffer(i11, j11);
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // y2.l
    public final int k() {
        this.f45836c.j();
        f fVar = this.f45835b;
        synchronized (fVar.f45853a) {
            try {
                fVar.b();
                boolean z5 = false;
                int i11 = -1;
                if (fVar.f45863l > 0 || fVar.f45864m) {
                    return -1;
                }
                w wVar = fVar.f45856d;
                int i12 = wVar.f20238b;
                int i13 = wVar.f20239c;
                if (i12 == i13) {
                    z5 = true;
                }
                if (!z5) {
                    if (i12 == i13) {
                        throw new ArrayIndexOutOfBoundsException();
                    }
                    i11 = wVar.f20237a[i12];
                    wVar.f20238b = (i12 + 1) & wVar.f20240d;
                }
                return i11;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // y2.l
    public final int l(MediaCodec.BufferInfo bufferInfo) {
        this.f45836c.j();
        f fVar = this.f45835b;
        synchronized (fVar.f45853a) {
            try {
                fVar.b();
                boolean z5 = false;
                if (fVar.f45863l > 0 || fVar.f45864m) {
                    return -1;
                }
                w wVar = fVar.f45857e;
                int i11 = wVar.f20238b;
                int i12 = wVar.f20239c;
                if (i11 == i12) {
                    z5 = true;
                }
                if (z5) {
                    return -1;
                }
                if (i11 == i12) {
                    throw new ArrayIndexOutOfBoundsException();
                }
                int i13 = wVar.f20237a[i11];
                wVar.f20238b = wVar.f20240d & (i11 + 1);
                if (i13 >= 0) {
                    fVar.f45860h.getClass();
                    MediaCodec.BufferInfo bufferInfo2 = (MediaCodec.BufferInfo) fVar.f45858f.remove();
                    bufferInfo.set(bufferInfo2.offset, bufferInfo2.size, bufferInfo2.presentationTimeUs, bufferInfo2.flags);
                } else if (i13 == -2) {
                    fVar.f45860h = (MediaFormat) fVar.f45859g.remove();
                }
                return i13;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // y2.l
    public final void m(int i11) {
        this.f45834a.setVideoScalingMode(i11);
    }

    @Override // y2.l
    public final ByteBuffer n(int i11) {
        return this.f45834a.getInputBuffer(i11);
    }

    @Override // y2.l
    public final void o(Surface surface) {
        this.f45834a.setOutputSurface(surface);
    }

    @Override // y2.l
    public final ByteBuffer p(int i11) {
        return this.f45834a.getOutputBuffer(i11);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // y2.l
    public final void q(z0 z0Var) {
        f fVar = this.f45835b;
        z0 z0Var2 = new z0(11, this, z0Var);
        synchronized (fVar.f45853a) {
            fVar.b();
            z0Var2.run();
        }
    }

    @Override // y2.l
    public final void r(ArrayList arrayList) {
        this.f45834a.subscribeToVendorParameters(arrayList);
    }

    /* JADX WARN: Unreachable blocks removed: 4, instructions: 4 */
    @Override // y2.l
    public final void release() {
        j jVar;
        j jVar2;
        j jVar3;
        j jVar4;
        try {
            if (this.f45839f == 1) {
                this.f45836c.shutdown();
                f fVar = this.f45835b;
                synchronized (fVar.f45853a) {
                    try {
                        fVar.f45864m = true;
                        fVar.f45854b.quit();
                        fVar.a();
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            this.f45839f = 2;
            if (this.f45838e) {
                return;
            }
            try {
                int i11 = Build.VERSION.SDK_INT;
                if (i11 >= 30 && i11 < 33) {
                    this.f45834a.stop();
                }
                if (i11 >= 35 && (jVar4 = this.f45837d) != null) {
                    jVar4.c(this.f45834a);
                }
                this.f45834a.release();
                this.f45838e = true;
            } catch (Throwable th3) {
                if (Build.VERSION.SDK_INT >= 35 && (jVar3 = this.f45837d) != null) {
                    jVar3.c(this.f45834a);
                }
                this.f45834a.release();
                this.f45838e = true;
                throw th3;
            }
        } catch (Throwable th4) {
            if (!this.f45838e) {
                try {
                    int i12 = Build.VERSION.SDK_INT;
                    if (i12 >= 30 && i12 < 33) {
                        this.f45834a.stop();
                    }
                    if (i12 >= 35 && (jVar2 = this.f45837d) != null) {
                        jVar2.c(this.f45834a);
                    }
                    this.f45834a.release();
                    this.f45838e = true;
                } catch (Throwable th5) {
                    if (Build.VERSION.SDK_INT >= 35 && (jVar = this.f45837d) != null) {
                        jVar.c(this.f45834a);
                    }
                    this.f45834a.release();
                    this.f45838e = true;
                    throw th5;
                }
            }
            throw th4;
        }
    }

    @Override // y2.l
    public final void s(ArrayList arrayList) {
        this.f45834a.unsubscribeFromVendorParameters(arrayList);
    }
}
