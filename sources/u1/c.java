package u1;

import android.hardware.HardwareBuffer;
import android.opengl.GLES20;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f40646b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ j f40647c;

    public /* synthetic */ c(j jVar, int i11) {
        this.f40646b = i11;
        this.f40647c = jVar;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.lang.Runnable
    public final void run() {
        boolean z5;
        switch (this.f40646b) {
            case 0:
                j this$0 = this.f40647c;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                v1.a aVar = this$0.f40667m;
                if (aVar != null) {
                    HardwareBuffer hardwareBuffer = aVar.f41949c;
                    if (this$0.f40663h.compareAndSet(true, false) && !(z5 = aVar.f41953g)) {
                        if (!z5) {
                            GLES20.glBindFramebuffer(36160, aVar.f41952f);
                            GLES20.glFramebufferTexture2D(36160, 36064, 3553, aVar.f41951e, 0);
                        }
                        a2.e eVar = this$0.f40658c;
                        if (eVar != null) {
                            eVar.f48b.t();
                            this$0.f40658c = null;
                        }
                        GLES20.glViewport(0, 0, hardwareBuffer.getWidth(), hardwareBuffer.getHeight());
                        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                        GLES20.glClear(16384);
                        GLES20.glFlush();
                    }
                }
                break;
            default:
                j this$1 = this.f40647c;
                Intrinsics.checkNotNullParameter(this$1, "this$0");
                this$1.a();
                break;
        }
    }
}
