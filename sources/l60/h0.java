package l60;

import com.huawei.hms.network.embedded.c4;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import kotlin.jvm.internal.Intrinsics;
import na.fe;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class h0 extends k {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final transient byte[][] f27198f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final transient int[] f27199g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(byte[][] segments, int[] directory) {
        super(k.f27200e.f27201b);
        Intrinsics.checkNotNullParameter(segments, "segments");
        Intrinsics.checkNotNullParameter(directory, "directory");
        this.f27198f = segments;
        this.f27199g = directory;
    }

    @Override // l60.k
    public final String a() {
        throw null;
    }

    @Override // l60.k
    public final k c(String algorithm) throws NoSuchAlgorithmException {
        Intrinsics.checkNotNullParameter(algorithm, "algorithm");
        MessageDigest messageDigest = MessageDigest.getInstance(algorithm);
        byte[][] bArr = this.f27198f;
        int length = bArr.length;
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            int[] iArr = this.f27199g;
            int i13 = iArr[length + i11];
            int i14 = iArr[i11];
            messageDigest.update(bArr[i11], i13, i14 - i12);
            i11++;
            i12 = i14;
        }
        byte[] bArrDigest = messageDigest.digest();
        Intrinsics.checkNotNull(bArrDigest);
        return new k(bArrDigest);
    }

    @Override // l60.k
    public final int d() {
        return this.f27199g[this.f27198f.length - 1];
    }

    @Override // l60.k
    public final String e() {
        return v().e();
    }

    @Override // l60.k
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof k) {
            k kVar = (k) obj;
            if (kVar.d() == d() && l(0, kVar, d())) {
                return true;
            }
        }
        return false;
    }

    @Override // l60.k
    public final int f(byte[] other, int i11) {
        Intrinsics.checkNotNullParameter(other, "other");
        return v().f(other, i11);
    }

    @Override // l60.k
    public final byte[] h() {
        return s();
    }

    @Override // l60.k
    public final int hashCode() {
        int i11 = this.f27202c;
        if (i11 != 0) {
            return i11;
        }
        byte[][] bArr = this.f27198f;
        int length = bArr.length;
        int i12 = 0;
        int i13 = 1;
        int i14 = 0;
        while (i12 < length) {
            int[] iArr = this.f27199g;
            int i15 = iArr[length + i12];
            int i16 = iArr[i12];
            byte[] bArr2 = bArr[i12];
            int i17 = (i16 - i14) + i15;
            while (i15 < i17) {
                i13 = (i13 * 31) + bArr2[i15];
                i15++;
            }
            i12++;
            i14 = i16;
        }
        this.f27202c = i13;
        return i13;
    }

    @Override // l60.k
    public final byte i(int i11) {
        byte[][] bArr = this.f27198f;
        int length = bArr.length - 1;
        int[] iArr = this.f27199g;
        b.e(iArr[length], i11, 1L);
        int iA = m60.d.a(this, i11);
        return bArr[iA][(i11 - (iA == 0 ? 0 : iArr[iA - 1])) + iArr[bArr.length + iA]];
    }

    @Override // l60.k
    public final int j(byte[] other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return v().j(other);
    }

    @Override // l60.k
    public final boolean l(int i11, k other, int i12) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (i11 >= 0 && i11 <= d() - i12) {
            int i13 = i12 + i11;
            int iA = m60.d.a(this, i11);
            int i14 = 0;
            while (i11 < i13) {
                int[] iArr = this.f27199g;
                int i15 = iA == 0 ? 0 : iArr[iA - 1];
                int i16 = iArr[iA] - i15;
                byte[][] bArr = this.f27198f;
                int i17 = iArr[bArr.length + iA];
                int iMin = Math.min(i13, i16 + i15) - i11;
                if (other.m(i14, bArr[iA], (i11 - i15) + i17, iMin)) {
                    i14 += iMin;
                    i11 += iMin;
                    iA++;
                }
            }
            return true;
        }
        return false;
    }

    @Override // l60.k
    public final boolean m(int i11, byte[] other, int i12, int i13) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (i11 < 0 || i11 > d() - i13 || i12 < 0 || i12 > other.length - i13) {
            return false;
        }
        int i14 = i13 + i11;
        int iA = m60.d.a(this, i11);
        while (i11 < i14) {
            int[] iArr = this.f27199g;
            int i15 = iA == 0 ? 0 : iArr[iA - 1];
            int i16 = iArr[iA] - i15;
            byte[][] bArr = this.f27198f;
            int i17 = iArr[bArr.length + iA];
            int iMin = Math.min(i14, i16 + i15) - i11;
            if (!b.a(bArr[iA], (i11 - i15) + i17, other, i12, iMin)) {
                return false;
            }
            i12 += iMin;
            i11 += iMin;
            iA++;
        }
        return true;
    }

    @Override // l60.k
    public final String o(Charset charset) {
        Intrinsics.checkNotNullParameter(charset, "charset");
        return v().o(charset);
    }

    @Override // l60.k
    public final k p(int i11, int i12) {
        Intrinsics.checkNotNullParameter(this, "<this>");
        if (i12 == -1234567890) {
            i12 = d();
        }
        if (i11 < 0) {
            throw new IllegalArgumentException(a2.b.f(i11, "beginIndex=", " < 0").toString());
        }
        if (i12 > d()) {
            StringBuilder sbM = a2.b.m(i12, "endIndex=", " > length(");
            sbM.append(d());
            sbM.append(c4.f11940l);
            throw new IllegalArgumentException(sbM.toString().toString());
        }
        int i13 = i12 - i11;
        if (i13 < 0) {
            throw new IllegalArgumentException(a2.b.e(i12, "endIndex=", i11, " < beginIndex=").toString());
        }
        if (i11 == 0 && i12 == d()) {
            return this;
        }
        if (i11 == i12) {
            return k.f27200e;
        }
        int iA = m60.d.a(this, i11);
        int iA2 = m60.d.a(this, i12 - 1);
        byte[][] bArr = this.f27198f;
        byte[][] bArr2 = (byte[][]) fe.h(iA, iA2 + 1, bArr);
        int[] iArr = new int[bArr2.length * 2];
        int[] iArr2 = this.f27199g;
        if (iA <= iA2) {
            int i14 = iA;
            int i15 = 0;
            while (true) {
                iArr[i15] = Math.min(iArr2[i14] - i11, i13);
                int i16 = i15 + 1;
                iArr[i15 + bArr2.length] = iArr2[bArr.length + i14];
                if (i14 == iA2) {
                    break;
                }
                i14++;
                i15 = i16;
            }
        }
        int i17 = iA != 0 ? iArr2[iA - 1] : 0;
        int length = bArr2.length;
        iArr[length] = (i11 - i17) + iArr[length];
        return new h0(bArr2, iArr);
    }

    @Override // l60.k
    public final k r() {
        return v().r();
    }

    @Override // l60.k
    public final byte[] s() {
        byte[] bArr = new byte[d()];
        byte[][] bArr2 = this.f27198f;
        int length = bArr2.length;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        while (i11 < length) {
            int[] iArr = this.f27199g;
            int i14 = iArr[length + i11];
            int i15 = iArr[i11];
            int i16 = i15 - i12;
            fe.e(bArr2[i11], i13, bArr, i14, i14 + i16);
            i13 += i16;
            i11++;
            i12 = i15;
        }
        return bArr;
    }

    @Override // l60.k
    public final String toString() {
        return v().toString();
    }

    @Override // l60.k
    public final void u(h buffer, int i11) {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        int iA = m60.d.a(this, 0);
        int i12 = 0;
        while (i12 < i11) {
            int[] iArr = this.f27199g;
            int i13 = iA == 0 ? 0 : iArr[iA - 1];
            int i14 = iArr[iA] - i13;
            byte[][] bArr = this.f27198f;
            int i15 = iArr[bArr.length + iA];
            int iMin = Math.min(i11, i14 + i13) - i12;
            int i16 = (i12 - i13) + i15;
            f0 f0Var = new f0(bArr[iA], i16, i16 + iMin, true, false);
            f0 f0Var2 = buffer.f27196b;
            if (f0Var2 == null) {
                f0Var.f27185g = f0Var;
                f0Var.f27184f = f0Var;
                buffer.f27196b = f0Var;
            } else {
                Intrinsics.checkNotNull(f0Var2);
                f0 f0Var3 = f0Var2.f27185g;
                Intrinsics.checkNotNull(f0Var3);
                f0Var3.b(f0Var);
            }
            i12 += iMin;
            iA++;
        }
        buffer.f27197c += (long) i11;
    }

    public final k v() {
        return new k(s());
    }
}
