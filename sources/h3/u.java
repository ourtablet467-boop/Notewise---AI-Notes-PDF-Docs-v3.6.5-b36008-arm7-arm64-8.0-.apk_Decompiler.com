package h3;

import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import androidx.media3.common.util.GlUtil$GlException;
import gt.ZllD.AZrwAcPg;
import java.nio.Buffer;
import java.nio.FloatBuffer;
import java.util.concurrent.atomic.AtomicReference;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes2.dex */
public final class u implements GLSurfaceView.Renderer {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String[] f21692i = {"y_tex", "u_tex", "v_tex"};

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final FloatBuffer f21693j = n2.a.e(new float[]{-1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f, -1.0f});

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final v f21694b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int[] f21695c = new int[3];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int[] f21696d = new int[3];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int[] f21697e = new int[3];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int[] f21698f = new int[3];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final AtomicReference f21699g = new AtomicReference();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public com.google.firebase.storage.d0 f21700h;

    public u(v vVar) {
        this.f21694b = vVar;
        for (int i11 = 0; i11 < 3; i11++) {
            int[] iArr = this.f21697e;
            this.f21698f[i11] = -1;
            iArr[i11] = -1;
        }
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public final void onDrawFrame(GL10 gl10) {
        if (this.f21699g.getAndSet(null) != null) {
            throw new ClassCastException();
        }
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public final void onSurfaceChanged(GL10 gl10, int i11, int i12) {
        GLES20.glViewport(0, 0, i11, i12);
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public final void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
        int[] iArr = this.f21696d;
        try {
            com.google.firebase.storage.d0 d0Var = new com.google.firebase.storage.d0("varying vec2 interp_tc_y;\nvarying vec2 interp_tc_u;\nvarying vec2 interp_tc_v;\nattribute vec4 in_pos;\nattribute vec2 in_tc_y;\nattribute vec2 in_tc_u;\nattribute vec2 in_tc_v;\nvoid main() {\n  gl_Position = in_pos;\n  interp_tc_y = in_tc_y;\n  interp_tc_u = in_tc_u;\n  interp_tc_v = in_tc_v;\n}\n", "precision mediump float;\nvarying vec2 interp_tc_y;\nvarying vec2 interp_tc_u;\nvarying vec2 interp_tc_v;\nuniform sampler2D y_tex;\nuniform sampler2D u_tex;\nuniform sampler2D v_tex;\nuniform mat3 mColorConversion;\nvoid main() {\n  vec3 yuv;\n  yuv.x = texture2D(y_tex, interp_tc_y).r - 0.0625;\n  yuv.y = texture2D(u_tex, interp_tc_u).r - 0.5;\n  yuv.z = texture2D(v_tex, interp_tc_v).r - 0.5;\n  gl_FragColor = vec4(mColorConversion * yuv, 1.0);\n}\n");
            this.f21700h = d0Var;
            GLES20.glVertexAttribPointer(d0Var.w("in_pos"), 2, 5126, false, 0, (Buffer) f21693j);
            iArr[0] = this.f21700h.w(AZrwAcPg.vfSPHYhgOU);
            iArr[1] = this.f21700h.w("in_tc_u");
            iArr[2] = this.f21700h.w("in_tc_v");
            GLES20.glGetUniformLocation(this.f21700h.f9683c, "mColorConversion");
            n2.a.c();
            int[] iArr2 = this.f21695c;
            try {
                GLES20.glGenTextures(3, iArr2, 0);
                for (int i11 = 0; i11 < 3; i11++) {
                    com.google.firebase.storage.d0 d0Var2 = this.f21700h;
                    GLES20.glUniform1i(GLES20.glGetUniformLocation(d0Var2.f9683c, f21692i[i11]), i11);
                    GLES20.glActiveTexture(33984 + i11);
                    n2.a.b(3553, iArr2[i11]);
                }
                n2.a.c();
            } catch (GlUtil$GlException e10) {
                n2.a.h("Failed to set up the textures", e10);
            }
            n2.a.c();
        } catch (GlUtil$GlException e11) {
            n2.a.h("Failed to set up the textures and program", e11);
        }
    }
}
