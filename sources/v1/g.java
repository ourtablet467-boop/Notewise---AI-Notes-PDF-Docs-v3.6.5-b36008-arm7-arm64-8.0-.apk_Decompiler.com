package v1;

import android.opengl.Matrix;
import android.os.Handler;
import com.google.android.gms.internal.p000firebaseauthapi.y0;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import oa.gd;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k00.d f41985a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f41986b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public y0 f41987c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public l f41988d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f41989e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f41990f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final f f41991g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final m f41992h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public a f41993i;

    public g(k00.d surfaceControlProvider, c callback, long j11, int i11, t mSyncStrategy, m mVar) {
        int i12;
        m mVar2 = mVar;
        Intrinsics.checkNotNullParameter(surfaceControlProvider, "surfaceControlProvider");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(mSyncStrategy, "mSyncStrategy");
        this.f41985a = surfaceControlProvider;
        this.f41986b = i11;
        f fVar = new f(this);
        this.f41991g = fVar;
        if (i11 < 1) {
            throw new IllegalArgumentException("FrameBufferRenderer must have at least 1 buffer");
        }
        if (mVar2 == null) {
            this.f41989e = true;
            mVar2 = new m();
            m.c(mVar2);
        } else {
            this.f41989e = false;
            if (mVar2.f42004c == null) {
                throw new IllegalStateException("The provided GLRenderer must be running prior to creation of GLFrameBufferRenderer, did you forget to call GLRenderer#start()?");
            }
        }
        m mVar3 = mVar2;
        mVar3.b(fVar);
        this.f41992h = mVar3;
        b callback2 = new b(0);
        surfaceControlProvider.getClass();
        Intrinsics.checkNotNullParameter(callback2, "callback");
        com.google.android.material.datepicker.n bufferTransformer = (com.google.android.material.datepicker.n) surfaceControlProvider.f25401e;
        int i13 = surfaceControlProvider.f25399c;
        int i14 = i13 != 0 ? i13 != 7 ? i13 != 3 ? i13 != 4 ? -1 : 7 : 3 : 4 : 0;
        int i15 = surfaceControlProvider.f25397a;
        int i16 = surfaceControlProvider.f25398b;
        float[] fArr = (float[]) bufferTransformer.f8945f;
        float f10 = i15;
        float f11 = i16;
        bufferTransformer.f8941b = i15;
        bufferTransformer.f8942c = i16;
        bufferTransformer.f8943d = i15;
        bufferTransformer.f8944e = i16;
        if (i14 == 0) {
            Matrix.setIdentityM(fArr, 0);
        } else if (i14 == 7) {
            Matrix.setRotateM(fArr, 0, 90.0f, 0.0f, 0.0f, 1.0f);
            Matrix.translateM(fArr, 0, 0.0f, -f11, 0.0f);
            bufferTransformer.f8943d = i16;
            bufferTransformer.f8944e = i15;
        } else if (i14 == 3) {
            Matrix.setRotateM(fArr, 0, 180.0f, 0.0f, 0.0f, 1.0f);
            Matrix.translateM(fArr, 0, -f10, -f11, 0.0f);
        } else if (i14 != 4) {
            Matrix.setIdentityM(fArr, 0);
        } else {
            Matrix.setRotateM(fArr, 0, -90.0f, 0.0f, 0.0f, 1.0f);
            Matrix.translateM(fArr, 0, -f10, 0.0f, 0.0f);
            bufferTransformer.f8943d = i16;
            bufferTransformer.f8944e = i15;
        }
        sd.d surfaceControl = (sd.d) surfaceControlProvider.f25400d;
        final int i17 = surfaceControlProvider.f25397a;
        final int i18 = surfaceControlProvider.f25398b;
        Intrinsics.checkNotNullParameter(surfaceControl, "surfaceControl");
        Intrinsics.checkNotNullParameter(bufferTransformer, "bufferTransformer");
        int i19 = bufferTransformer.f8943d;
        int i21 = bufferTransformer.f8944e;
        y0 frameBufferPool = new y0();
        frameBufferPool.f5827a = i19;
        frameBufferPool.f5830d = i21;
        frameBufferPool.f5828b = j11;
        frameBufferPool.f5829c = new a2.d(i11);
        Intrinsics.checkNotNullParameter(surfaceControl, "surfaceControl");
        Intrinsics.checkNotNullParameter(bufferTransformer, "bufferTransformer");
        Intrinsics.checkNotNullParameter(frameBufferPool, "frameBufferPool");
        Intrinsics.checkNotNullParameter(callback, "callback");
        final ko.t renderer = new ko.t(new e(bufferTransformer, this, frameBufferPool, callback, surfaceControl, i14), mSyncStrategy);
        this.f41987c = frameBufferPool;
        Intrinsics.checkNotNullParameter(renderer, "renderer");
        final r rVar = mVar3.f42004c;
        if (rVar == null) {
            throw new IllegalStateException("GLThread not started, did you forget to call start?");
        }
        final int andIncrement = m.f42001f.getAndIncrement();
        Intrinsics.checkNotNullParameter(renderer, "renderer");
        Handler handler = rVar.f42028g;
        if (handler == null) {
            throw new IllegalStateException("Did you forget to call GLThread.start()?");
        }
        if (rVar.f42025d.get()) {
            i12 = andIncrement;
        } else {
            Integer numValueOf = Integer.valueOf(andIncrement);
            Runnable runnable = new Runnable() { // from class: v1.o
                @Override // java.lang.Runnable
                public final void run() {
                    r this$0 = rVar;
                    Intrinsics.checkNotNullParameter(this$0, "this$0");
                    ko.t renderer2 = renderer;
                    Intrinsics.checkNotNullParameter(renderer2, "$renderer");
                    int i22 = andIncrement;
                    q qVar = new q(i22, renderer2);
                    qVar.f42020b = i17;
                    qVar.f42021c = i18;
                    this$0.f42027f.put(Integer.valueOf(i22), qVar);
                }
            };
            i12 = andIncrement;
            gd.a(handler, numValueOf, runnable);
        }
        l lVar = new l(i12, mVar3);
        mVar3.f42005d.add(lVar);
        this.f41988d = lVar;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x009f  */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static void a(g gVar) {
        m mVar;
        if (!gVar.f41990f) {
            y0 y0Var = gVar.f41987c;
            l target = gVar.f41988d;
            int i11 = 1;
            if (target != null && (mVar = target.f42000c) != null) {
                Intrinsics.checkNotNullParameter(target, "target");
                ArrayList arrayList = mVar.f42005d;
                if (arrayList.contains(target)) {
                    d5.b bVar = new d5.b(target, 2);
                    Intrinsics.checkNotNullParameter(target, "target");
                    t2.q qVar = new t2.q(13, bVar, target);
                    r rVar = mVar.f42004c;
                    if (rVar != null) {
                        int i12 = target.f41998a;
                        int i13 = r.f42022i;
                        String msg = "dispatching request to detach surface w/ token: " + i12;
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        Handler handler = rVar.f42028g;
                        if (handler == null) {
                            throw new IllegalStateException("Did you forget to call GLThread.start()?");
                        }
                        if (!rVar.f42025d.get()) {
                            handler.removeCallbacksAndMessages(Integer.valueOf(i12));
                            gd.a(handler, Integer.valueOf(i12), new p(rVar, i12, qVar, i11));
                        }
                    }
                    arrayList.remove(target);
                }
            }
            gVar.f41992h.a(new t2.q(11, gVar, y0Var));
            gVar.f41987c = null;
            gVar.f41988d = null;
            gVar.f41985a.getClass();
            gVar.f41992h.e(gVar.f41991g);
            if (gVar.f41989e) {
                m.d(gVar.f41992h);
            }
            gVar.f41990f = true;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void b() {
        l target;
        m mVar;
        if (!this.f41990f && (target = this.f41988d) != null && (mVar = target.f42000c) != null) {
            Intrinsics.checkNotNullParameter(target, "target");
            int i11 = target.f41998a;
            r rVar = mVar.f42004c;
            if (rVar != null) {
                int i12 = r.f42022i;
                String msg = "dispatching request to render for token: " + i11;
                Intrinsics.checkNotNullParameter(msg, "msg");
                Handler handler = rVar.f42028g;
                if (handler == null) {
                    throw new IllegalStateException("Did you forget to call GLThread.start()?");
                }
                if (!rVar.f42025d.get()) {
                    gd.a(handler, Integer.valueOf(i11), new p(rVar, i11, null, 0));
                }
            }
        }
    }
}
