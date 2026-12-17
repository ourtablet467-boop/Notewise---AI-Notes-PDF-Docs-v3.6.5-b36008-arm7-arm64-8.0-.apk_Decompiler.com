package d4;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.opengl.GLES20;
import com.huawei.hms.network.embedded.p9;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.List;
import na.id;
import na.wh;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class f implements d, p2.e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f16417b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f16418c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f16419d;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public f(int i11) {
        switch (i11) {
            case 4:
                this.f16419d = new f[256];
                this.f16417b = 0;
                this.f16418c = 0;
                return;
            case 6:
                this.f16419d = new wh();
                this.f16417b = 8000;
                this.f16418c = 8000;
                return;
            case 7:
                this.f16419d = new double[16];
                this.f16417b = -1;
                this.f16418c = -1;
                return;
        }
        this.f16417b = 0;
        this.f16418c = 0;
        this.f16419d = ByteBuffer.allocateDirect(Math.max(p9.b.k, p9.b.k)).order(ByteOrder.nativeOrder()).asFloatBuffer();
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public static double h(f fVar) {
        double d11;
        int i11 = fVar.f16418c;
        int i12 = fVar.f16417b;
        int i13 = i11 - i12;
        int i14 = i13 + 1;
        int i15 = 1;
        if (i14 < 1) {
            fVar.getClass();
            throw new IllegalArgumentException("inclusionCount cannot be less than 1.");
        }
        if (i14 > (i11 - i12) + 1) {
            throw new IllegalArgumentException("inclusionCount cannot be greater than the inserted value count.");
        }
        double d12 = 0.0d;
        if (1 <= i14) {
            d11 = 0.0d;
            while (true) {
                d11 += (double) i15;
                if (i15 == i14) {
                    break;
                }
                i15++;
            }
        } else {
            d11 = 0.0d;
        }
        int i16 = fVar.f16418c;
        int i17 = i16 - i13;
        if (i17 <= i16) {
            while (true) {
                d12 += (((double) i14) / d11) * ((double[]) fVar.f16419d)[i16];
                i14--;
                if (i16 == i17) {
                    break;
                }
                i16--;
            }
        }
        return d12;
    }

    @Override // d4.d
    public int a() {
        return this.f16417b;
    }

    @Override // d4.d
    public int b() {
        return this.f16418c;
    }

    @Override // d4.d
    public int c() {
        int iD = this.f16417b;
        if (iD == -1) {
            iD = ((n2.r) this.f16419d).D();
        }
        return iD;
    }

    @Override // p2.e
    public p2.f d() {
        return new p2.k(this.f16417b, this.f16418c, (wh) this.f16419d);
    }

    public void e(double d11) {
        int i11 = this.f16418c;
        int i12 = this.f16417b;
        if ((i11 - i12) + 1 == 5) {
            this.f16417b = i12 + 1;
        }
        double[] dArr = (double[]) this.f16419d;
        if (i11 == dArr.length - 1) {
            double[] dArr2 = new double[dArr.length * 2];
            int i13 = this.f16417b;
            int i14 = i11 - i13;
            System.arraycopy(dArr, i13, dArr2, 0, i14 + 1);
            this.f16419d = dArr2;
            this.f16417b = 0;
            this.f16418c = i14;
        }
        int i15 = this.f16418c + 1;
        this.f16418c = i15;
        if (i15 == 0) {
            this.f16417b = 0;
        }
        ((double[]) this.f16419d)[i15] = d11;
    }

    public void f() {
        if (this.f16417b != 0) {
            return;
        }
        int[] iArr = new int[1];
        if (id.f30200a == 1) {
            GLES20.glGenBuffers(1, iArr, 0);
        } else {
            GLES20.glGenBuffers(1, iArr, 0);
        }
        this.f16417b = iArr[0];
        this.f16418c = 0;
    }

    public boolean g(int i11) {
        if (this.f16417b == 0) {
            f();
        }
        if (i11 * 4 <= this.f16418c) {
            return false;
        }
        int iMax = Math.max(i11 * 8, p9.b.k);
        int i12 = this.f16417b;
        if (id.f30200a == 1) {
            GLES20.glBindBuffer(34962, i12);
        } else {
            GLES20.glBindBuffer(34962, i12);
        }
        if (id.f30200a == 1) {
            GLES20.glBufferData(34962, iMax, null, 35048);
        } else {
            GLES20.glBufferData(34962, iMax, null, 35048);
        }
        if (id.f30200a == 1) {
            GLES20.glBindBuffer(34962, 0);
        } else {
            GLES20.glBindBuffer(34962, 0);
        }
        this.f16418c = iMax;
        return true;
    }

    public void i() {
        int i11 = this.f16417b;
        if (i11 != 0) {
            int[] iArr = {i11};
            if (id.f30200a == 1) {
                GLES20.glDeleteBuffers(1, iArr, 0);
            } else {
                GLES20.glDeleteBuffers(1, iArr, 0);
            }
            this.f16417b = 0;
            this.f16418c = 0;
        }
    }

    public void j(float[] fArr, int i11, int i12) {
        FloatBuffer floatBufferAsFloatBuffer;
        if (this.f16417b != 0 && fArr != null) {
            if (i11 == 0) {
                return;
            }
            if (((FloatBuffer) this.f16419d).capacity() >= i11) {
                floatBufferAsFloatBuffer = (FloatBuffer) this.f16419d;
            } else {
                floatBufferAsFloatBuffer = ByteBuffer.allocateDirect(Math.max(i11 * 2, ((FloatBuffer) this.f16419d).capacity() * 2) * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
                this.f16419d = floatBufferAsFloatBuffer;
            }
            floatBufferAsFloatBuffer.clear();
            floatBufferAsFloatBuffer.put(fArr, 0, i11);
            floatBufferAsFloatBuffer.flip();
            int i13 = this.f16417b;
            if (id.f30200a == 1) {
                GLES20.glBindBuffer(34962, i13);
            } else {
                GLES20.glBindBuffer(34962, i13);
            }
            int i14 = i12 * 4;
            int i15 = i11 * 4;
            if (id.f30200a == 1) {
                GLES20.glBufferSubData(34962, i14, i15, floatBufferAsFloatBuffer);
            } else {
                GLES20.glBufferSubData(34962, i14, i15, floatBufferAsFloatBuffer);
            }
            if (id.f30200a == 1) {
                GLES20.glBindBuffer(34962, 0);
                return;
            }
            GLES20.glBindBuffer(34962, 0);
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public synchronized int k() {
        PackageInfo packageInfoE;
        try {
            if (this.f16417b == 0) {
                try {
                    packageInfoE = y9.b.a((Context) this.f16419d).e("com.google.android.gms", 0);
                } catch (PackageManager.NameNotFoundException e10) {
                    "Failed to find package ".concat(e10.toString());
                    packageInfoE = null;
                }
                if (packageInfoE != null) {
                    this.f16417b = packageInfoE.versionCode;
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f16417b;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public synchronized int l() {
        try {
            int i11 = this.f16418c;
            if (i11 != 0) {
                return i11;
            }
            Context context = (Context) this.f16419d;
            PackageManager packageManager = context.getPackageManager();
            if (y9.b.a(context).f2547b.getPackageManager().checkPermission("com.google.android.c2dm.permission.SEND", "com.google.android.gms") == -1) {
                return 0;
            }
            Intent intent = new Intent("com.google.iid.TOKEN_REQUEST");
            intent.setPackage("com.google.android.gms");
            List<ResolveInfo> listQueryBroadcastReceivers = packageManager.queryBroadcastReceivers(intent, 0);
            if (listQueryBroadcastReceivers == null || listQueryBroadcastReceivers.isEmpty()) {
                this.f16418c = 2;
                return 2;
            }
            this.f16418c = 2;
            return 2;
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
