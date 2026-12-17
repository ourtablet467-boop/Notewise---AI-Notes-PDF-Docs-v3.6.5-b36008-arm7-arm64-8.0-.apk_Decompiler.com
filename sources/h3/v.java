package h3;

import android.content.Context;
import android.opengl.GLSurfaceView;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class v extends GLSurfaceView implements w {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f21701c = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final u f21702b;

    public v(Context context) {
        super(context, null);
        u uVar = new u(this);
        this.f21702b = uVar;
        setPreserveEGLContextOnPause(true);
        setEGLContextClientVersion(2);
        setRenderer(uVar);
        setRenderMode(0);
    }

    @Deprecated
    public w getVideoDecoderOutputBufferRenderer() {
        return this;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public void setOutputBuffer(q2.g gVar) {
        u uVar = this.f21702b;
        if (uVar.f21699g.getAndSet(gVar) != null) {
            throw new ClassCastException();
        }
        uVar.f21694b.requestRender();
    }
}
