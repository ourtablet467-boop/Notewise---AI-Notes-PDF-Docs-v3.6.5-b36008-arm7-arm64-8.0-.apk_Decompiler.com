package i3;

import ae.s;
import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.opengl.Matrix;
import androidx.media3.common.util.GlUtil$GlException;
import java.nio.Buffer;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class j implements GLSurfaceView.Renderer, c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i f22968b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float[] f22971e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float[] f22972f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float[] f22973g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f22974h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f22975i;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ k f22977l;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float[] f22969c = new float[16];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float[] f22970d = new float[16];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float[] f22976j = new float[16];
    public final float[] k = new float[16];

    public j(k kVar, i iVar) {
        this.f22977l = kVar;
        float[] fArr = new float[16];
        this.f22971e = fArr;
        float[] fArr2 = new float[16];
        this.f22972f = fArr2;
        float[] fArr3 = new float[16];
        this.f22973g = fArr3;
        this.f22968b = iVar;
        Matrix.setIdentityM(fArr, 0);
        Matrix.setIdentityM(fArr2, 0);
        Matrix.setIdentityM(fArr3, 0);
        this.f22975i = 3.1415927f;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // i3.c
    public final synchronized void a(float f10, float[] fArr) {
        try {
            float[] fArr2 = this.f22971e;
            System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
            float f11 = -f10;
            this.f22975i = f11;
            Matrix.setRotateM(this.f22972f, 0, -this.f22974h, (float) Math.cos(f11), (float) Math.sin(this.f22975i), 0.0f);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public final void onDrawFrame(GL10 gl10) {
        float[] fArr;
        Object objB;
        synchronized (this) {
            Matrix.multiplyMM(this.k, 0, this.f22971e, 0, this.f22973g, 0);
            Matrix.multiplyMM(this.f22976j, 0, this.f22972f, 0, this.k, 0);
        }
        Matrix.multiplyMM(this.f22970d, 0, this.f22969c, 0, this.f22976j, 0);
        i iVar = this.f22968b;
        float[] fArr2 = this.f22970d;
        GLES20.glClear(16384);
        try {
            n2.a.c();
        } catch (GlUtil$GlException e10) {
            n2.a.h("Failed to draw a frame", e10);
        }
        if (iVar.f22956b.compareAndSet(true, false)) {
            SurfaceTexture surfaceTexture = iVar.k;
            surfaceTexture.getClass();
            surfaceTexture.updateTexImage();
            try {
                n2.a.c();
            } catch (GlUtil$GlException e11) {
                n2.a.h("Failed to draw a frame", e11);
            }
            if (iVar.f22957c.compareAndSet(true, false)) {
                Matrix.setIdentityM(iVar.f22962h, 0);
            }
            long timestamp = iVar.k.getTimestamp();
            bf.i iVar2 = iVar.f22960f;
            synchronized (iVar2) {
                objB = iVar2.B(timestamp, false);
            }
            Long l11 = (Long) objB;
            if (l11 != null) {
                s sVar = iVar.f22959e;
                float[] fArr3 = iVar.f22962h;
                float[] fArr4 = (float[]) ((bf.i) sVar.f356f).D(l11.longValue());
                if (fArr4 != null) {
                    float[] fArr5 = (float[]) sVar.f355e;
                    float f10 = fArr4[0];
                    float f11 = -fArr4[1];
                    float f12 = -fArr4[2];
                    float length = Matrix.length(f10, f11, f12);
                    if (length != 0.0f) {
                        Matrix.setRotateM(fArr5, 0, (float) Math.toDegrees(length), f10 / length, f11 / length, f12 / length);
                    } else {
                        Matrix.setIdentityM(fArr5, 0);
                    }
                    if (!sVar.f353c) {
                        s.i((float[]) sVar.f354d, (float[]) sVar.f355e);
                        sVar.f353c = true;
                    }
                    Matrix.multiplyMM(fArr3, 0, (float[]) sVar.f354d, 0, (float[]) sVar.f355e, 0);
                }
            }
            f fVar = (f) iVar.f22961g.D(timestamp);
            if (fVar != null) {
                g gVar = iVar.f22958d;
                gVar.getClass();
                if (g.b(fVar)) {
                    gVar.f22947a = fVar.f22943c;
                    gVar.f22948b = new bf.i(fVar.f22941a.f22940a[0]);
                    if (!fVar.f22944d) {
                        bf.i iVar3 = fVar.f22942b.f22940a[0];
                        float[] fArr6 = (float[]) iVar3.f3104d;
                        int length2 = fArr6.length;
                        n2.a.e(fArr6);
                        n2.a.e((float[]) iVar3.f3105e);
                    }
                }
            }
        }
        Matrix.multiplyMM(iVar.f22963i, 0, fArr2, 0, iVar.f22962h, 0);
        g gVar2 = iVar.f22958d;
        int i11 = iVar.f22964j;
        float[] fArr7 = iVar.f22963i;
        bf.i iVar4 = gVar2.f22948b;
        if (iVar4 == null) {
            return;
        }
        int i12 = gVar2.f22947a;
        if (i12 == 1) {
            fArr = g.f22946j;
        } else {
            fArr = i12 == 2 ? g.k : g.f22945i;
        }
        GLES20.glUniformMatrix3fv(gVar2.f22951e, 1, false, fArr, 0);
        GLES20.glUniformMatrix4fv(gVar2.f22950d, 1, false, fArr7, 0);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, i11);
        GLES20.glUniform1i(gVar2.f22954h, 0);
        try {
            n2.a.c();
        } catch (GlUtil$GlException e12) {
            n2.a.h("Failed to bind uniforms", e12);
        }
        GLES20.glVertexAttribPointer(gVar2.f22952f, 3, 5126, false, 12, (Buffer) iVar4.f3104d);
        try {
            n2.a.c();
        } catch (GlUtil$GlException e13) {
            n2.a.h("Failed to load position data", e13);
        }
        GLES20.glVertexAttribPointer(gVar2.f22953g, 2, 5126, false, 8, (Buffer) iVar4.f3105e);
        try {
            n2.a.c();
        } catch (GlUtil$GlException e14) {
            n2.a.h("Failed to load texture data", e14);
        }
        GLES20.glDrawArrays(iVar4.f3103c, 0, iVar4.f3102b);
        try {
            n2.a.c();
        } catch (GlUtil$GlException e15) {
            n2.a.h("Failed to render", e15);
        }
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public final void onSurfaceChanged(GL10 gl10, int i11, int i12) {
        GLES20.glViewport(0, 0, i11, i12);
        float f10 = i11 / i12;
        Matrix.perspectiveM(this.f22969c, 0, f10 > 1.0f ? (float) (Math.toDegrees(Math.atan(Math.tan(Math.toRadians(45.0d)) / ((double) f10))) * 2.0d) : 90.0f, f10, 0.1f, 100.0f);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // android.opengl.GLSurfaceView.Renderer
    public final synchronized void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
        try {
            k kVar = this.f22977l;
            kVar.f22983f.post(new ey.h(12, kVar, this.f22968b.d()));
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
