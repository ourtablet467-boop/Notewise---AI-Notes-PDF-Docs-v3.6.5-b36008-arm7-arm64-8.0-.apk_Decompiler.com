package j3;

import com.huawei.hms.network.embedded.p9;
import com.huawei.hms.network.embedded.va;
import java.io.EOFException;
import java.io.InterruptedIOException;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class j implements n {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k2.k f24620c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f24621d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f24622e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f24624g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f24625h;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public byte[] f24623f = new byte[va.f14034h];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f24619b = new byte[p9.b.k];

    static {
        k2.d0.a("media3.extractor");
    }

    public j(k2.k kVar, long j11, long j12) {
        this.f24620c = kVar;
        this.f24622e = j11;
        this.f24621d = j12;
    }

    public final boolean a(int i11, boolean z5) throws EOFException, InterruptedIOException {
        b(i11);
        int iF = this.f24625h - this.f24624g;
        while (iF < i11) {
            int i12 = i11;
            boolean z11 = z5;
            iF = f(this.f24623f, this.f24624g, i12, iF, z11);
            if (iF == -1) {
                return false;
            }
            this.f24625h = this.f24624g + iF;
            i11 = i12;
            z5 = z11;
        }
        this.f24624g += i11;
        return true;
    }

    public final void b(int i11) {
        int i12 = this.f24624g + i11;
        byte[] bArr = this.f24623f;
        if (i12 > bArr.length) {
            this.f24623f = Arrays.copyOf(this.f24623f, n2.d0.h(bArr.length * 2, va.f14034h + i12, i12 + 524288));
        }
    }

    @Override // j3.n
    public final boolean c(byte[] bArr, int i11, int i12, boolean z5) throws EOFException, InterruptedIOException {
        int iMin;
        int i13 = this.f24625h;
        if (i13 == 0) {
            iMin = 0;
        } else {
            iMin = Math.min(i13, i12);
            System.arraycopy(this.f24623f, 0, bArr, i11, iMin);
            g(iMin);
        }
        int iF = iMin;
        while (iF < i12 && iF != -1) {
            iF = f(bArr, i11, i12, iF, z5);
        }
        if (iF != -1) {
            this.f24622e += (long) iF;
        }
        return iF != -1;
    }

    @Override // j3.n
    public final boolean e(int i11, boolean z5) throws EOFException, InterruptedIOException {
        int iMin = Math.min(this.f24625h, i11);
        g(iMin);
        int iF = iMin;
        while (iF < i11 && iF != -1) {
            byte[] bArr = this.f24619b;
            iF = f(bArr, -iF, Math.min(i11, bArr.length + iF), iF, z5);
        }
        if (iF != -1) {
            this.f24622e += (long) iF;
        }
        return iF != -1;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public final int f(byte[] bArr, int i11, int i12, int i13, boolean z5) throws EOFException, InterruptedIOException {
        if (Thread.interrupted()) {
            throw new InterruptedIOException();
        }
        int i14 = this.f24620c.read(bArr, i11 + i13, i12 - i13);
        if (i14 != -1) {
            return i13 + i14;
        }
        if (i13 == 0 && z5) {
            return -1;
        }
        throw new EOFException();
    }

    public final void g(int i11) {
        int i12 = this.f24625h - i11;
        this.f24625h = i12;
        this.f24624g = 0;
        byte[] bArr = this.f24623f;
        byte[] bArr2 = i12 < bArr.length - 524288 ? new byte[va.f14034h + i12] : bArr;
        System.arraycopy(bArr, i11, bArr2, 0, i12);
        this.f24623f = bArr2;
    }

    @Override // j3.n
    public final long getLength() {
        return this.f24621d;
    }

    @Override // j3.n
    public final long getPosition() {
        return this.f24622e;
    }

    @Override // j3.n
    public final boolean h(byte[] bArr, int i11, int i12, boolean z5) {
        if (!a(i12, z5)) {
            return false;
        }
        System.arraycopy(this.f24623f, this.f24624g - i12, bArr, i11, i12);
        return true;
    }

    @Override // j3.n
    public final long k() {
        return this.f24622e + ((long) this.f24624g);
    }

    @Override // j3.n
    public final void l(int i11) throws EOFException, InterruptedIOException {
        a(i11, false);
    }

    @Override // j3.n
    public final int n(int i11) throws EOFException, InterruptedIOException {
        j jVar;
        int iMin = Math.min(this.f24625h, i11);
        g(iMin);
        if (iMin == 0) {
            byte[] bArr = this.f24619b;
            jVar = this;
            iMin = jVar.f(bArr, 0, Math.min(i11, bArr.length), 0, true);
        } else {
            jVar = this;
        }
        if (iMin != -1) {
            jVar.f24622e += (long) iMin;
        }
        return iMin;
    }

    @Override // j3.n
    public final int p(byte[] bArr, int i11, int i12) throws EOFException, InterruptedIOException {
        j jVar;
        int iMin;
        b(i12);
        int i13 = this.f24625h;
        int i14 = this.f24624g;
        int i15 = i13 - i14;
        if (i15 == 0) {
            jVar = this;
            iMin = jVar.f(this.f24623f, i14, i12, 0, true);
            if (iMin == -1) {
                return -1;
            }
            jVar.f24625h += iMin;
        } else {
            jVar = this;
            iMin = Math.min(i12, i15);
        }
        System.arraycopy(jVar.f24623f, jVar.f24624g, bArr, i11, iMin);
        jVar.f24624g += iMin;
        return iMin;
    }

    @Override // k2.k
    public final int read(byte[] bArr, int i11, int i12) throws EOFException, InterruptedIOException {
        j jVar;
        int i13 = this.f24625h;
        int iF = 0;
        if (i13 != 0) {
            int iMin = Math.min(i13, i12);
            System.arraycopy(this.f24623f, 0, bArr, i11, iMin);
            g(iMin);
            iF = iMin;
        }
        if (iF == 0) {
            jVar = this;
            iF = jVar.f(bArr, i11, i12, 0, true);
        } else {
            jVar = this;
        }
        if (iF != -1) {
            jVar.f24622e += (long) iF;
        }
        return iF;
    }

    @Override // j3.n
    public final void readFully(byte[] bArr, int i11, int i12) throws EOFException, InterruptedIOException {
        c(bArr, i11, i12, false);
    }

    @Override // j3.n
    public final void s() {
        this.f24624g = 0;
    }

    @Override // j3.n
    public final void t(int i11) throws EOFException, InterruptedIOException {
        e(i11, false);
    }

    @Override // j3.n
    public final void v(byte[] bArr, int i11, int i12) {
        h(bArr, i11, i12, false);
    }
}
