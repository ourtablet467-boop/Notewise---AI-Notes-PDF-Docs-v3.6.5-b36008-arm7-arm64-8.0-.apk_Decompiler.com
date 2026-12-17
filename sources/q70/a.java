package q70;

import com.onesignal.user.internal.operations.impl.executors.jQz.pXMeoIIoiRI;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import n2.q;
import na.f0;
import org.msgpack.core.MessagePack;
import z.d;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ByteBuffer f36671a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f36672b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f36673c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f36674d = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f36675e;

    public a(int i11, int[] iArr) {
        this.f36675e = i11;
        a(iArr);
    }

    public static int c(int[] iArr) {
        f0.b(iArr, "Shape cannot be null.");
        int i11 = 1;
        for (int i12 : iArr) {
            i11 *= i12;
        }
        return i11;
    }

    public static a e(int i11) {
        int iE = d.e(i11);
        if (iE == 0) {
            return new a(0);
        }
        if (iE == 2) {
            return new a(1);
        }
        throw new AssertionError("TensorBuffer does not support data type: ".concat(q.y(i11)));
    }

    public static a f(int i11, int[] iArr) {
        int iE = d.e(i11);
        if (iE == 0) {
            return new a(0, iArr);
        }
        if (iE == 2) {
            return new a(1, iArr);
        }
        throw new AssertionError("TensorBuffer does not support data type: ".concat(q.y(i11)));
    }

    public final void a(int[] iArr) {
        f0.b(iArr, "TensorBuffer shape cannot be null.");
        boolean z5 = true;
        if (iArr.length != 0) {
            for (int i11 : iArr) {
                if (i11 < 0) {
                    z5 = false;
                    break;
                }
            }
        }
        f0.a("Values in TensorBuffer shape should be non-negative.", z5);
        int iC = c(iArr);
        this.f36672b = (int[]) iArr.clone();
        if (this.f36673c == iC) {
            return;
        }
        this.f36673c = iC;
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(l() * iC);
        this.f36671a = byteBufferAllocateDirect;
        byteBufferAllocateDirect.order(ByteOrder.nativeOrder());
    }

    public final void b() {
        boolean z5 = this.f36671a.limit() == l() * c(this.f36672b);
        String str = String.format("The size of underlying ByteBuffer (%d) and the shape (%s) do not match. The ByteBuffer may have been changed.", Integer.valueOf(this.f36671a.limit()), Arrays.toString(this.f36672b));
        if (!z5) {
            throw new IllegalStateException(str);
        }
    }

    public final synchronized void d() {
        if (this.f36671a.isReadOnly()) {
            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(this.f36671a.capacity());
            byteBufferAllocateDirect.order(this.f36671a.order());
            byteBufferAllocateDirect.put(this.f36671a);
            byteBufferAllocateDirect.rewind();
            this.f36671a = byteBufferAllocateDirect;
        }
    }

    public final int h() {
        switch (this.f36675e) {
            case 0:
                return 1;
            default:
                return 3;
        }
    }

    public final float[] i() {
        switch (this.f36675e) {
            case 0:
                this.f36671a.rewind();
                float[] fArr = new float[this.f36673c];
                this.f36671a.asFloatBuffer().get(fArr);
                return fArr;
            default:
                this.f36671a.rewind();
                byte[] bArr = new byte[this.f36673c];
                this.f36671a.get(bArr);
                float[] fArr2 = new float[this.f36673c];
                for (int i11 = 0; i11 < this.f36673c; i11++) {
                    fArr2[i11] = bArr[i11] & MessagePack.Code.EXT_TIMESTAMP;
                }
                return fArr2;
        }
    }

    public final int[] j() {
        switch (this.f36675e) {
            case 0:
                this.f36671a.rewind();
                float[] fArr = new float[this.f36673c];
                this.f36671a.asFloatBuffer().get(fArr);
                int[] iArr = new int[this.f36673c];
                for (int i11 = 0; i11 < this.f36673c; i11++) {
                    iArr[i11] = (int) fArr[i11];
                }
                return iArr;
            default:
                this.f36671a.rewind();
                byte[] bArr = new byte[this.f36673c];
                this.f36671a.get(bArr);
                int[] iArr2 = new int[this.f36673c];
                for (int i12 = 0; i12 < this.f36673c; i12++) {
                    iArr2[i12] = bArr[i12] & MessagePack.Code.EXT_TIMESTAMP;
                }
                return iArr2;
        }
    }

    public final int[] k() {
        b();
        int[] iArr = this.f36672b;
        return Arrays.copyOf(iArr, iArr.length);
    }

    public final int l() {
        switch (this.f36675e) {
            case 0:
                return q.a(1);
            default:
                return q.a(3);
        }
    }

    public final void m(float[] fArr, int[] iArr) {
        switch (this.f36675e) {
            case 0:
                f0.b(fArr, "The array to be loaded cannot be null.");
                f0.a("The size of the array to be loaded does not match the specified shape.", fArr.length == c(iArr));
                d();
                n(iArr);
                this.f36671a.rewind();
                this.f36671a.asFloatBuffer().put(fArr);
                break;
            default:
                f0.b(fArr, "The array to be loaded cannot be null.");
                int i11 = 0;
                f0.a("The size of the array to be loaded does not match the specified shape.", fArr.length == c(iArr));
                d();
                n(iArr);
                this.f36671a.rewind();
                byte[] bArr = new byte[fArr.length];
                int length = fArr.length;
                int i12 = 0;
                while (i11 < length) {
                    bArr[i12] = (byte) Math.max(Math.min(fArr[i11], 255.0d), 0.0d);
                    i11++;
                    i12++;
                }
                this.f36671a.put(bArr);
                break;
        }
    }

    public final void n(int[] iArr) {
        if (this.f36674d) {
            a(iArr);
        } else {
            if (!Arrays.equals(iArr, this.f36672b)) {
                throw new IllegalArgumentException();
            }
            this.f36672b = (int[]) iArr.clone();
        }
    }

    public static a g(a aVar, int i11) {
        f0.b(aVar, "Cannot create a buffer from null");
        a aVarE = aVar.f36674d ? e(i11) : f(i11, aVar.f36672b);
        if (aVar.h() == 1 && i11 == 1) {
            aVarE.m(aVar.i(), aVar.f36672b);
            return aVarE;
        }
        int[] iArrJ = aVar.j();
        int[] iArr = aVar.f36672b;
        switch (aVarE.f36675e) {
            case 0:
                f0.b(iArrJ, "The array to be loaded cannot be null.");
                int i12 = 0;
                f0.a("The size of the array to be loaded does not match the specified shape.", iArrJ.length == c(iArr));
                aVarE.d();
                aVarE.n(iArr);
                aVarE.f36671a.rewind();
                float[] fArr = new float[iArrJ.length];
                int length = iArrJ.length;
                int i13 = 0;
                while (i12 < length) {
                    fArr[i13] = iArrJ[i12];
                    i12++;
                    i13++;
                }
                aVarE.f36671a.asFloatBuffer().put(fArr);
                return aVarE;
            default:
                f0.b(iArrJ, "The array to be loaded cannot be null.");
                int i14 = 0;
                f0.a(pXMeoIIoiRI.MCaTevOfnGpb, iArrJ.length == c(iArr));
                aVarE.d();
                aVarE.n(iArr);
                aVarE.f36671a.rewind();
                byte[] bArr = new byte[iArrJ.length];
                int length2 = iArrJ.length;
                int i15 = 0;
                while (i14 < length2) {
                    bArr[i15] = (byte) Math.max(Math.min(iArrJ[i14], 255.0f), 0.0f);
                    i14++;
                    i15++;
                }
                aVarE.f36671a.put(bArr);
                return aVarE;
        }
    }

    public a(int i11) {
        this.f36675e = i11;
        a(new int[]{0});
    }
}
