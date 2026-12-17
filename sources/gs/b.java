package gs;

import android.content.Context;
import android.opengl.GLES20;
import com.google.android.gms.internal.measurement.vg;
import d4.f;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.Arrays;
import na.id;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f20724a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f20725b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f20726c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a[] f20727d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f20728e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f20729f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public vg f20730g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public f f20731h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public FloatBuffer f20732i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f20733j = false;
    public float[] k = new float[1024];

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f20734l = 0;

    public b(Context context, int i11, int i12, a[] aVarArr) {
        this.f20724a = context;
        this.f20725b = i11;
        this.f20726c = i12;
        this.f20727d = aVarArr;
        int i13 = 0;
        for (a aVar : aVarArr) {
            i13 += aVar.f20721a;
        }
        this.f20728e = i13;
        this.f20729f = i13 * 4;
    }

    public final void a(float[] fArr) {
        if (this.f20733j && fArr != null) {
            if (fArr.length == 0) {
                return;
            }
            int i11 = this.f20734l;
            int length = fArr.length + i11;
            float[] fArr2 = this.k;
            if (fArr2.length < length) {
                this.k = Arrays.copyOf(this.k, Math.max(length, fArr2.length * 2));
            }
            System.arraycopy(fArr, 0, this.k, this.f20734l, fArr.length);
            this.f20734l = length;
            if (this.f20731h.g(length)) {
                this.f20731h.j(this.k, this.f20734l, 0);
                return;
            }
            this.f20731h.j(fArr, fArr.length, i11);
        }
    }

    public final boolean b() {
        if (this.f20733j) {
            return true;
        }
        vg vgVar = new vg(this.f20724a, this.f20725b, this.f20726c);
        this.f20730g = vgVar;
        if (!vgVar.a()) {
            return false;
        }
        for (a aVar : this.f20727d) {
            aVar.f20722b = this.f20730g.c(aVar.f20723c);
        }
        f fVar = new f(1);
        this.f20731h = fVar;
        fVar.f();
        this.f20732i = ByteBuffer.allocateDirect(16384).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.f20733j = true;
        return true;
    }

    public final void c() {
        vg vgVar = this.f20730g;
        if (vgVar != null) {
            vgVar.f();
            this.f20730g = null;
        }
        f fVar = this.f20731h;
        if (fVar != null) {
            fVar.i();
            this.f20731h = null;
        }
        this.f20732i = null;
        this.k = new float[1024];
        this.f20734l = 0;
        this.f20733j = false;
    }

    public final void d(int i11, float[] fArr) {
        if (this.f20733j) {
            int i12 = this.f20734l;
            if (i12 == 0) {
                return;
            }
            this.f20730g.j();
            int iD = this.f20730g.d("u_mvp");
            if (iD >= 0) {
                if (id.f30200a == 1) {
                    GLES20.glUniformMatrix4fv(iD, 1, false, fArr, 0);
                } else {
                    GLES20.glUniformMatrix4fv(iD, 1, false, fArr, 0);
                }
            }
            this.f20730g.h(((i11 >> 16) & 255) / 255.0f, ((i11 >> 8) & 255) / 255.0f, (i11 & 255) / 255.0f, ((i11 >> 24) & 255) / 255.0f);
            int i13 = this.f20731h.f16417b;
            if (id.f30200a == 1) {
                GLES20.glBindBuffer(34962, i13);
            } else {
                GLES20.glBindBuffer(34962, i13);
            }
            int i14 = 0;
            for (a aVar : this.f20727d) {
                id.g(aVar.f20722b);
                id.i(aVar.f20722b, aVar.f20721a, this.f20729f, i14);
                i14 += aVar.f20721a * 4;
            }
            id.f(i12 / this.f20728e);
            for (a aVar2 : this.f20727d) {
                id.e(aVar2.f20722b);
            }
            if (id.f30200a == 1) {
                GLES20.glBindBuffer(34962, 0);
                return;
            }
            GLES20.glBindBuffer(34962, 0);
        }
    }

    public final void e(int i11, int i12, float[] fArr, float[] fArr2) {
        FloatBuffer floatBufferAsFloatBuffer;
        if (!this.f20733j || fArr == null || i11 == 0) {
            return;
        }
        if (this.f20732i.capacity() >= i11) {
            floatBufferAsFloatBuffer = this.f20732i;
        } else {
            floatBufferAsFloatBuffer = ByteBuffer.allocateDirect(Math.max(i11 * 2, this.f20732i.capacity() * 2) * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
            this.f20732i = floatBufferAsFloatBuffer;
        }
        FloatBuffer floatBuffer = floatBufferAsFloatBuffer;
        floatBuffer.clear();
        floatBuffer.put(fArr, 0, i11);
        floatBuffer.flip();
        this.f20730g.j();
        int iD = this.f20730g.d("u_mvp");
        if (iD >= 0) {
            if (id.f30200a == 1) {
                GLES20.glUniformMatrix4fv(iD, 1, false, fArr2, 0);
            } else {
                GLES20.glUniformMatrix4fv(iD, 1, false, fArr2, 0);
            }
        }
        this.f20730g.h(((i12 >> 16) & 255) / 255.0f, ((i12 >> 8) & 255) / 255.0f, (i12 & 255) / 255.0f, ((i12 >> 24) & 255) / 255.0f);
        int i13 = 0;
        for (a aVar : this.f20727d) {
            floatBuffer.position(i13);
            id.g(aVar.f20722b);
            int i14 = aVar.f20722b;
            int i15 = aVar.f20721a;
            int i16 = this.f20729f;
            if (id.f30200a == 1) {
                GLES20.glVertexAttribPointer(i14, i15, 5126, false, i16, (Buffer) floatBuffer);
            } else {
                GLES20.glVertexAttribPointer(i14, i15, 5126, false, i16, (Buffer) floatBuffer);
            }
            i13 += aVar.f20721a;
        }
        id.f(i11 / this.f20728e);
        for (a aVar2 : this.f20727d) {
            id.e(aVar2.f20722b);
        }
    }
}
