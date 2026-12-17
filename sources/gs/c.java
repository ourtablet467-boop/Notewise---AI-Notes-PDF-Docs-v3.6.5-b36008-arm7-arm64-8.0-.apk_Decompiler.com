package gs;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import com.google.android.gms.internal.measurement.vg;
import d4.f;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import na.id;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f20735a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public vg f20736b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public f f20738d;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f20737c = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f20739e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f20740f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f20741g = -1;

    public c(Context context) {
        this.f20735a = context;
    }

    public static float[] a(List list) {
        float[] fArr = new float[list.size() * 48];
        Iterator it = list.iterator();
        int i11 = 0;
        int i12 = 0;
        while (it.hasNext()) {
            gu.a aVar = (gu.a) it.next();
            float f10 = aVar.f20759d / 2.0f;
            double d11 = aVar.f20760e;
            float fCos = (float) Math.cos(Math.toRadians(d11));
            float fSin = (float) Math.sin(Math.toRadians(d11));
            float f11 = -f10;
            float[] fArr2 = new float[4];
            fArr2[i11] = f11;
            char c8 = 1;
            fArr2[1] = f11;
            fArr2[2] = 0.0f;
            fArr2[3] = 0.0f;
            float[] fArr3 = new float[4];
            fArr3[i11] = f10;
            fArr3[1] = f11;
            fArr3[2] = 1.0f;
            fArr3[3] = 0.0f;
            int i13 = i11;
            float[] fArr4 = new float[4];
            fArr4[i13] = f10;
            fArr4[1] = f10;
            fArr4[2] = 1.0f;
            fArr4[3] = 1.0f;
            float[] fArr5 = new float[4];
            fArr5[i13] = f11;
            fArr5[1] = f10;
            fArr5[2] = 0.0f;
            fArr5[3] = 1.0f;
            float[][] fArr6 = {fArr2, fArr3, fArr4, fArr5};
            int i14 = 6;
            int[] iArr = {0, 1, 2, 0, 2, 3};
            int i15 = i13;
            while (i15 < i14) {
                float[] fArr7 = fArr6[iArr[i15]];
                float f12 = fArr7[i13];
                float f13 = fArr7[c8];
                float f14 = fArr7[2];
                float f15 = fArr7[3];
                fArr[i12] = ((f12 * fCos) - (f13 * fSin)) + aVar.f20757b;
                fArr[i12 + 1] = (f13 * fCos) + (f12 * fSin) + aVar.f20758c;
                fArr[i12 + 2] = f14;
                fArr[i12 + 3] = f15;
                fArr[i12 + 4] = aVar.f20761f;
                fArr[i12 + 5] = 0.0f;
                int i16 = i12 + 7;
                fArr[i12 + 6] = 0.0f;
                i12 += 8;
                fArr[i16] = 0.0f;
                i15++;
                i14 = 6;
                c8 = 1;
            }
            i11 = i13;
        }
        return fArr;
    }

    public final void b() {
        HashMap map = this.f20737c;
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            ((d) it.next()).a();
        }
        map.clear();
        f fVar = this.f20738d;
        if (fVar != null) {
            fVar.i();
            this.f20738d = null;
        }
        vg vgVar = this.f20736b;
        if (vgVar != null) {
            vgVar.f();
            this.f20736b = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:52:0x010b  */
    /* JADX WARN: Code duplicated, block: B:53:0x0111  */
    /* JADX WARN: Code duplicated, block: B:56:0x012a  */
    /* JADX WARN: Code duplicated, block: B:58:0x0130  */
    /* JADX WARN: Code duplicated, block: B:59:0x0136  */
    /* JADX WARN: Code duplicated, block: B:60:0x013b  */
    /* JADX WARN: Code duplicated, block: B:63:0x0149  */
    /* JADX WARN: Code duplicated, block: B:65:0x014f  */
    /* JADX WARN: Code duplicated, block: B:66:0x0155  */
    /* JADX WARN: Code duplicated, block: B:67:0x015a  */
    /* JADX WARN: Code duplicated, block: B:70:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:71:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:74:0x020e  */
    /* JADX WARN: Code duplicated, block: B:75:0x0214  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void c(int i11, int i12, float[] fArr, float[] fArr2) {
        int iD;
        int iD2;
        int i13;
        Bitmap bitmapDecodeResource;
        vg vgVar = this.f20736b;
        if (vgVar != null && vgVar.f6728d != 0 && fArr != null) {
            if (fArr.length == 0) {
                return;
            }
            d dVar = (d) this.f20737c.get(Integer.valueOf(i11));
            if (dVar == null) {
                dVar = new d();
                dVar.f20742a = 0;
                Context context = this.f20735a;
                dVar.a();
                int[] iArr = new int[1];
                if (id.f30200a == 1) {
                    GLES20.glGenTextures(1, iArr, 0);
                } else {
                    GLES20.glGenTextures(1, iArr, 0);
                }
                int i14 = iArr[0];
                dVar.f20742a = i14;
                Bitmap bitmap = 0;
                if (i14 != 0) {
                    id.a(i14);
                    id.h(10241, 9729);
                    id.h(10240, 9729);
                    id.h(10242, 33071);
                    id.h(10243, 33071);
                    try {
                        try {
                            BitmapFactory.Options options = new BitmapFactory.Options();
                            options.inScaled = false;
                            bitmapDecodeResource = BitmapFactory.decodeResource(context.getResources(), i11, options);
                            try {
                                if (bitmapDecodeResource == null) {
                                    dVar.a();
                                    if (bitmapDecodeResource != null) {
                                        bitmapDecodeResource.recycle();
                                    }
                                    id.a(0);
                                } else {
                                    bitmapDecodeResource.getWidth();
                                    bitmapDecodeResource.getHeight();
                                    GLUtils.texImage2D(3553, 0, bitmapDecodeResource, 0);
                                    bitmapDecodeResource.recycle();
                                    id.a(0);
                                    this.f20737c.put(Integer.valueOf(i11), dVar);
                                }
                            } catch (Exception unused) {
                                dVar.a();
                                if (bitmapDecodeResource != null) {
                                }
                                id.a(0);
                                dVar = null;
                                if (dVar != null) {
                                    this.f20736b.j();
                                    if (id.f30200a == 1) {
                                        GLES20.glActiveTexture(33984);
                                    } else {
                                        GLES20.glActiveTexture(33984);
                                    }
                                    id.a(dVar.f20742a);
                                    iD = this.f20736b.d("u_tipTexture");
                                    if (iD < 0) {
                                        if (id.f30200a == 1) {
                                            GLES20.glUniform1i(iD, 0);
                                        } else {
                                            GLES20.glUniform1i(iD, 0);
                                        }
                                    }
                                    iD2 = this.f20736b.d("u_mvp");
                                    if (iD2 < 0) {
                                        if (id.f30200a == 1) {
                                            GLES20.glUniformMatrix4fv(iD2, 1, false, fArr2, 0);
                                        } else {
                                            GLES20.glUniformMatrix4fv(iD2, 1, false, fArr2, 0);
                                        }
                                    }
                                    this.f20736b.h(((i12 >> 16) & 255) / 255.0f, ((i12 >> 8) & 255) / 255.0f, (i12 & 255) / 255.0f, ((i12 >> 24) & 255) / 255.0f);
                                    this.f20738d.g(fArr.length);
                                    this.f20738d.j(fArr, fArr.length, 0);
                                    i13 = this.f20738d.f16417b;
                                    if (id.f30200a == 1) {
                                        GLES20.glBindBuffer(34962, i13);
                                    } else {
                                        GLES20.glBindBuffer(34962, i13);
                                    }
                                    id.g(this.f20739e);
                                    id.i(this.f20739e, 2, 32, 0);
                                    id.g(this.f20740f);
                                    id.i(this.f20740f, 2, 32, 8);
                                    id.g(this.f20741g);
                                    id.i(this.f20741g, 4, 32, 16);
                                    id.f(fArr.length / 8);
                                    id.e(this.f20739e);
                                    id.e(this.f20740f);
                                    id.e(this.f20741g);
                                    if (id.f30200a == 1) {
                                        GLES20.glBindBuffer(34962, 0);
                                    } else {
                                        GLES20.glBindBuffer(34962, 0);
                                    }
                                    id.a(0);
                                }
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            bitmap = context;
                            if (bitmap != 0) {
                                bitmap.recycle();
                            }
                            id.a(0);
                            throw th;
                        }
                    } catch (Exception unused2) {
                        bitmapDecodeResource = null;
                    } catch (Throwable th3) {
                        th = th3;
                        if (bitmap != 0) {
                            bitmap.recycle();
                        }
                        id.a(0);
                        throw th;
                    }
                }
                dVar = null;
            }
            if (dVar != null && dVar.f20742a != 0) {
                this.f20736b.j();
                if (id.f30200a == 1) {
                    GLES20.glActiveTexture(33984);
                } else {
                    GLES20.glActiveTexture(33984);
                }
                id.a(dVar.f20742a);
                iD = this.f20736b.d("u_tipTexture");
                if (iD < 0) {
                    if (id.f30200a == 1) {
                        GLES20.glUniform1i(iD, 0);
                    } else {
                        GLES20.glUniform1i(iD, 0);
                    }
                }
                iD2 = this.f20736b.d("u_mvp");
                if (iD2 < 0) {
                    if (id.f30200a == 1) {
                        GLES20.glUniformMatrix4fv(iD2, 1, false, fArr2, 0);
                    } else {
                        GLES20.glUniformMatrix4fv(iD2, 1, false, fArr2, 0);
                    }
                }
                this.f20736b.h(((i12 >> 16) & 255) / 255.0f, ((i12 >> 8) & 255) / 255.0f, (i12 & 255) / 255.0f, ((i12 >> 24) & 255) / 255.0f);
                this.f20738d.g(fArr.length);
                this.f20738d.j(fArr, fArr.length, 0);
                i13 = this.f20738d.f16417b;
                if (id.f30200a == 1) {
                    GLES20.glBindBuffer(34962, i13);
                } else {
                    GLES20.glBindBuffer(34962, i13);
                }
                id.g(this.f20739e);
                id.i(this.f20739e, 2, 32, 0);
                id.g(this.f20740f);
                id.i(this.f20740f, 2, 32, 8);
                id.g(this.f20741g);
                id.i(this.f20741g, 4, 32, 16);
                id.f(fArr.length / 8);
                id.e(this.f20739e);
                id.e(this.f20740f);
                id.e(this.f20741g);
                if (id.f30200a == 1) {
                    GLES20.glBindBuffer(34962, 0);
                } else {
                    GLES20.glBindBuffer(34962, 0);
                }
                id.a(0);
            }
        }
    }
}
