package bf;

import android.content.res.TypedArray;
import android.util.Base64;
import android.util.SparseArray;
import com.google.firebase.firestore.remote.BloomFilter$BloomFilterCreateException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public class i implements k8.k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3101a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3102b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3103c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f3104d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f3105e;

    public i(int i11, int i12, String str, Exception exc) {
        this.f3101a = 1;
        this.f3103c = i11;
        this.f3102b = i12;
        this.f3104d = str;
        this.f3105e = exc;
    }

    /* JADX WARN: Unreachable blocks removed: 4, instructions: 4 */
    public static i o(com.google.protobuf.m mVar, int i11, int i12) throws BloomFilter$BloomFilterCreateException {
        if (i11 < 0 || i11 >= 8) {
            throw new BloomFilter$BloomFilterCreateException(n2.q.g(i11, "Invalid padding: "));
        }
        if (i12 < 0) {
            throw new BloomFilter$BloomFilterCreateException(n2.q.g(i12, "Invalid hash count: "));
        }
        if (mVar.size() > 0 && i12 == 0) {
            throw new BloomFilter$BloomFilterCreateException(n2.q.g(i12, "Invalid hash count: "));
        }
        if (mVar.size() != 0 || i11 == 0) {
            return new i(mVar, i11, i12);
        }
        throw new BloomFilter$BloomFilterCreateException(n2.q.g(i11, "Expected padding of 0 when bitmap length is 0, but got "));
    }

    public static long s(int i11, byte[] bArr) {
        long j11 = 0;
        for (int i12 = 0; i12 < 8; i12++) {
            j11 |= (((long) bArr[i11 + i12]) & 255) << (i12 * 8);
        }
        return j11;
    }

    public static boolean t(int i11) {
        return i11 == 32 || i11 == 10 || i11 == 13 || i11 == 9;
    }

    public int A() {
        String str = (String) this.f3104d;
        if (q()) {
            return 0;
        }
        if (str.charAt(this.f3102b) == '%') {
            this.f3102b++;
            return 9;
        }
        int i11 = this.f3102b;
        if (i11 > this.f3103c - 2) {
            return 0;
        }
        try {
            int iK0 = k2.a.k0(str.substring(i11, i11 + 2).toLowerCase(Locale.US));
            this.f3102b += 2;
            return iK0;
        } catch (IllegalArgumentException unused) {
            return 0;
        }
    }

    public Object B(long j11, boolean z5) {
        Object objE = null;
        long j12 = LongCompanionObject.MAX_VALUE;
        while (this.f3103c > 0) {
            long j13 = j11 - ((long[]) this.f3104d)[this.f3102b];
            if (j13 < 0) {
                if (z5) {
                    break;
                }
                if ((-j13) >= j12) {
                }
                return objE;
            }
            objE = E();
            j12 = j13;
        }
        return objE;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public synchronized Object C() {
        try {
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f3103c == 0 ? null : E();
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public synchronized Object D(long j11) {
        try {
        } catch (Throwable th2) {
            throw th2;
        }
        return B(j11, true);
    }

    public Object E() {
        tc.b.q(this.f3103c > 0);
        Object[] objArr = (Object[]) this.f3105e;
        int i11 = this.f3102b;
        Object obj = objArr[i11];
        objArr[i11] = null;
        this.f3102b = (i11 + 1) % objArr.length;
        this.f3103c--;
        return obj;
    }

    public float F() {
        H();
        k8.p pVar = (k8.p) this.f3105e;
        float fA = pVar.a(this.f3102b, this.f3103c, (String) this.f3104d);
        if (!Float.isNaN(fA)) {
            this.f3102b = pVar.f26033a;
        }
        return fA;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public synchronized int G() {
        try {
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f3103c;
    }

    public boolean H() {
        I();
        int i11 = this.f3102b;
        if (i11 != this.f3103c && ((String) this.f3104d).charAt(i11) == ',') {
            this.f3102b++;
            I();
            return true;
        }
        return false;
    }

    public void I() {
        while (true) {
            int i11 = this.f3102b;
            if (i11 < this.f3103c && t(((String) this.f3104d).charAt(i11))) {
                this.f3102b++;
            }
            return;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public synchronized void a(long j11, Object obj) {
        try {
            int i11 = this.f3103c;
            if (i11 > 0) {
                if (j11 <= ((long[]) this.f3104d)[((this.f3102b + i11) - 1) % ((Object[]) this.f3105e).length]) {
                    k();
                }
            }
            p();
            int i12 = this.f3102b;
            int i13 = this.f3103c;
            Object[] objArr = (Object[]) this.f3105e;
            int length = (i12 + i13) % objArr.length;
            ((long[]) this.f3104d)[length] = j11;
            objArr[length] = obj;
            this.f3103c = i13 + 1;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // k8.k0
    public void b(float f10, float f11) {
        g((byte) 0);
        n(2);
        float[] fArr = (float[]) this.f3105e;
        int i11 = this.f3103c;
        int i12 = i11 + 1;
        this.f3103c = i12;
        fArr[i11] = f10;
        this.f3103c = i11 + 2;
        fArr[i12] = f11;
    }

    @Override // k8.k0
    public void c(float f10, float f11, float f12, float f13) {
        g((byte) 3);
        n(4);
        float[] fArr = (float[]) this.f3105e;
        int i11 = this.f3103c;
        int i12 = i11 + 1;
        this.f3103c = i12;
        fArr[i11] = f10;
        int i13 = i11 + 2;
        this.f3103c = i13;
        fArr[i12] = f11;
        int i14 = i11 + 3;
        this.f3103c = i14;
        fArr[i13] = f12;
        this.f3103c = i11 + 4;
        fArr[i14] = f13;
    }

    @Override // k8.k0
    public void close() {
        g((byte) 8);
    }

    @Override // k8.k0
    public void d(float f10, float f11, float f12, float f13, float f14, float f15) {
        g((byte) 2);
        n(6);
        float[] fArr = (float[]) this.f3105e;
        int i11 = this.f3103c;
        int i12 = i11 + 1;
        this.f3103c = i12;
        fArr[i11] = f10;
        int i13 = i11 + 2;
        this.f3103c = i13;
        fArr[i12] = f11;
        int i14 = i11 + 3;
        this.f3103c = i14;
        fArr[i13] = f12;
        int i15 = i11 + 4;
        this.f3103c = i15;
        fArr[i14] = f13;
        int i16 = i11 + 5;
        this.f3103c = i16;
        fArr[i15] = f14;
        this.f3103c = i11 + 6;
        fArr[i16] = f15;
    }

    @Override // k8.k0
    public void e(float f10, float f11, float f12, boolean z5, boolean z11, float f13, float f14) {
        g((byte) ((z5 ? 2 : 0) | 4 | (z11 ? 1 : 0)));
        n(5);
        float[] fArr = (float[]) this.f3105e;
        int i11 = this.f3103c;
        int i12 = i11 + 1;
        this.f3103c = i12;
        fArr[i11] = f10;
        int i13 = i11 + 2;
        this.f3103c = i13;
        fArr[i12] = f11;
        int i14 = i11 + 3;
        this.f3103c = i14;
        fArr[i13] = f12;
        int i15 = i11 + 4;
        this.f3103c = i15;
        fArr[i14] = f13;
        this.f3103c = i11 + 5;
        fArr[i15] = f14;
    }

    @Override // k8.k0
    public void f(float f10, float f11) {
        g((byte) 1);
        n(2);
        float[] fArr = (float[]) this.f3105e;
        int i11 = this.f3103c;
        int i12 = i11 + 1;
        this.f3103c = i12;
        fArr[i11] = f10;
        this.f3103c = i11 + 2;
        fArr[i12] = f11;
    }

    public void g(byte b11) {
        int i11 = this.f3102b;
        byte[] bArr = (byte[]) this.f3104d;
        if (i11 == bArr.length) {
            byte[] bArr2 = new byte[bArr.length * 2];
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            this.f3104d = bArr2;
        }
        byte[] bArr3 = (byte[]) this.f3104d;
        int i12 = this.f3102b;
        this.f3102b = i12 + 1;
        bArr3[i12] = b11;
    }

    public int h() {
        int i11 = this.f3102b;
        int i12 = this.f3103c;
        if (i11 == i12) {
            return -1;
        }
        int i13 = i11 + 1;
        this.f3102b = i13;
        if (i13 < i12) {
            return ((String) this.f3104d).charAt(i13);
        }
        return -1;
    }

    public Boolean i(Object obj) {
        char cCharAt;
        if (obj != null) {
            H();
            int i11 = this.f3102b;
            if (i11 != this.f3103c && ((cCharAt = ((String) this.f3104d).charAt(i11)) == '0' || cCharAt == '1')) {
                boolean z5 = true;
                this.f3102b++;
                if (cCharAt != '1') {
                    z5 = false;
                }
                return Boolean.valueOf(z5);
            }
        }
        return null;
    }

    public float j(float f10) {
        if (Float.isNaN(f10)) {
            return Float.NaN;
        }
        H();
        return v();
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public synchronized void k() {
        try {
            this.f3102b = 0;
            this.f3103c = 0;
            Arrays.fill((Object[]) this.f3105e, (Object) null);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public boolean l(char c8) {
        int i11 = this.f3102b;
        boolean z5 = i11 < this.f3103c && ((String) this.f3104d).charAt(i11) == c8;
        if (z5) {
            this.f3102b++;
        }
        return z5;
    }

    public boolean m(String str) {
        int length = str.length();
        int i11 = this.f3102b;
        boolean z5 = i11 <= this.f3103c - length && ((String) this.f3104d).substring(i11, i11 + length).equals(str);
        if (z5) {
            this.f3102b += length;
        }
        return z5;
    }

    public void n(int i11) {
        float[] fArr = (float[]) this.f3105e;
        if (fArr.length < this.f3103c + i11) {
            float[] fArr2 = new float[fArr.length * 2];
            System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
            this.f3105e = fArr2;
        }
    }

    public void p() {
        int length = ((Object[]) this.f3105e).length;
        if (this.f3103c < length) {
            return;
        }
        int i11 = length * 2;
        long[] jArr = new long[i11];
        Object[] objArr = new Object[i11];
        int i12 = this.f3102b;
        int i13 = length - i12;
        System.arraycopy((long[]) this.f3104d, i12, jArr, 0, i13);
        System.arraycopy((Object[]) this.f3105e, this.f3102b, objArr, 0, i13);
        int i14 = this.f3102b;
        if (i14 > 0) {
            System.arraycopy((long[]) this.f3104d, 0, jArr, i13, i14);
            System.arraycopy((Object[]) this.f3105e, 0, objArr, i13, this.f3102b);
        }
        this.f3104d = jArr;
        this.f3105e = objArr;
        this.f3102b = 0;
    }

    public boolean q() {
        return this.f3102b == this.f3103c;
    }

    public void r(k8.k0 k0Var) {
        int i11 = 0;
        for (int i12 = 0; i12 < this.f3102b; i12++) {
            byte b11 = ((byte[]) this.f3104d)[i12];
            if (b11 == 0) {
                float[] fArr = (float[]) this.f3105e;
                int i13 = i11 + 1;
                float f10 = fArr[i11];
                i11 += 2;
                k0Var.b(f10, fArr[i13]);
            } else if (b11 == 1) {
                float[] fArr2 = (float[]) this.f3105e;
                int i14 = i11 + 1;
                float f11 = fArr2[i11];
                i11 += 2;
                k0Var.f(f11, fArr2[i14]);
            } else if (b11 == 2) {
                float[] fArr3 = (float[]) this.f3105e;
                k0Var.d(fArr3[i11], fArr3[i11 + 1], fArr3[i11 + 2], fArr3[i11 + 3], fArr3[i11 + 4], fArr3[i11 + 5]);
                i11 += 6;
            } else if (b11 == 3) {
                float[] fArr4 = (float[]) this.f3105e;
                float f12 = fArr4[i11];
                float f13 = fArr4[i11 + 1];
                int i15 = i11 + 3;
                float f14 = fArr4[i11 + 2];
                i11 += 4;
                k0Var.c(f12, f13, f14, fArr4[i15]);
            } else if (b11 != 8) {
                boolean z5 = (b11 & 2) != 0;
                boolean z11 = (b11 & 1) != 0;
                float[] fArr5 = (float[]) this.f3105e;
                k0Var.e(fArr5[i11], fArr5[i11 + 1], fArr5[i11 + 2], z5, z11, fArr5[i11 + 3], fArr5[i11 + 4]);
                i11 += 5;
            } else {
                k0Var.close();
            }
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public String toString() {
        switch (this.f3101a) {
            case 0:
                return "BloomFilter{hashCount=" + this.f3103c + ", size=" + this.f3102b + ", bitmap=\"" + Base64.encodeToString(((com.google.protobuf.m) this.f3104d).u(), 2) + "\"}";
            default:
                return super.toString();
        }
    }

    public Integer u() {
        int i11 = this.f3102b;
        if (i11 == this.f3103c) {
            return null;
        }
        String str = (String) this.f3104d;
        this.f3102b = i11 + 1;
        return Integer.valueOf(str.charAt(i11));
    }

    public float v() {
        k8.p pVar = (k8.p) this.f3105e;
        float fA = pVar.a(this.f3102b, this.f3103c, (String) this.f3104d);
        if (!Float.isNaN(fA)) {
            this.f3102b = pVar.f26033a;
        }
        return fA;
    }

    public k8.d0 w() {
        float fV = v();
        if (Float.isNaN(fV)) {
            return null;
        }
        int iA = A();
        return iA == 0 ? new k8.d0(1, fV) : new k8.d0(iA, fV);
    }

    public String x() {
        String str = (String) this.f3104d;
        if (q()) {
            return null;
        }
        int i11 = this.f3102b;
        char cCharAt = str.charAt(i11);
        if (cCharAt != '\'' && cCharAt != '\"') {
            return null;
        }
        int iH = h();
        while (iH != -1 && iH != cCharAt) {
            iH = h();
        }
        if (iH == -1) {
            this.f3102b = i11;
            return null;
        }
        int i12 = this.f3102b;
        this.f3102b = i12 + 1;
        return str.substring(i11 + 1, i12);
    }

    public String y() {
        return z(' ', false);
    }

    public String z(char c8, boolean z5) {
        String str = (String) this.f3104d;
        if (!q()) {
            char cCharAt = str.charAt(this.f3102b);
            if (z5 || !t(cCharAt)) {
                if (cCharAt != c8) {
                    int i11 = this.f3102b;
                    int iH = h();
                    while (true) {
                        int i12 = iH;
                        if (i12 == -1 || i12 == c8 || (!z5 && t(i12))) {
                            break;
                            break;
                            break;
                        }
                        iH = h();
                    }
                    return str.substring(i11, this.f3102b);
                }
            }
        }
        return null;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public i(int i11, byte b11) {
        this.f3101a = i11;
        switch (i11) {
            case 8:
                this.f3104d = new long[10];
                this.f3105e = new Object[10];
                break;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 5, instructions: 5 */
    public i(com.google.protobuf.m mVar, int i11, int i12) {
        this.f3101a = 0;
        if (i11 < 0 || i11 >= 8) {
            throw new IllegalArgumentException(n2.q.g(i11, "Invalid padding: "));
        }
        if (i12 >= 0) {
            if (mVar.size() > 0 && i12 == 0) {
                throw new IllegalArgumentException(n2.q.g(i12, "Invalid hash count: "));
            }
            if (mVar.size() == 0 && i11 != 0) {
                throw new IllegalArgumentException(n2.q.g(i11, "Expected padding of 0 when bitmap length is 0, but got "));
            }
            this.f3104d = mVar;
            this.f3103c = i12;
            this.f3102b = (mVar.size() * 8) - i11;
            try {
                this.f3105e = MessageDigest.getInstance("MD5");
                return;
            } catch (NoSuchAlgorithmException e10) {
                throw new RuntimeException("Missing MD5 MessageDigest provider: ", e10);
            }
        }
        throw new IllegalArgumentException(n2.q.g(i12, "Invalid hash count: "));
    }

    public i(int i11, int i12, float[] fArr, float[] fArr2) {
        this.f3101a = 3;
        this.f3102b = i11;
        tc.b.e(((long) fArr.length) * 2 == ((long) fArr2.length) * 3);
        this.f3104d = fArr;
        this.f3105e = fArr2;
        this.f3103c = i12;
    }

    public i(i iVar) {
        this.f3101a = 4;
        float[] fArr = (float[]) iVar.f3104d;
        this.f3102b = fArr.length / 3;
        this.f3104d = n2.a.e(fArr);
        this.f3105e = n2.a.e((float[]) iVar.f3105e);
        int i11 = iVar.f3103c;
        if (i11 == 1) {
            this.f3103c = 5;
        } else if (i11 != 2) {
            this.f3103c = 4;
        } else {
            this.f3103c = 6;
        }
    }

    public i(jc.m mVar, ko.t tVar) {
        this.f3101a = 5;
        this.f3104d = new SparseArray();
        this.f3105e = mVar;
        TypedArray typedArray = (TypedArray) tVar.f26628d;
        this.f3102b = typedArray.getResourceId(28, 0);
        this.f3103c = typedArray.getResourceId(53, 0);
    }

    public i(String str) {
        this.f3101a = 7;
        this.f3102b = 0;
        this.f3103c = 0;
        this.f3105e = new k8.p();
        String strTrim = str.trim();
        this.f3104d = strTrim;
        this.f3103c = strTrim.length();
    }

    public i(int i11) {
        this.f3101a = 2;
        this.f3104d = new d4.u[i11];
        this.f3103c = 0;
    }
}
