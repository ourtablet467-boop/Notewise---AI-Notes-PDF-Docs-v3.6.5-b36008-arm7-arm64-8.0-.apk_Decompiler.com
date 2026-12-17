package bf;

import android.content.Context;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class b implements j3.n, j3.o, u2.g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f3045b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f3046c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f3047d;

    public /* synthetic */ b(long j11, Object obj, int i11) {
        this.f3045b = i11;
        this.f3046c = j11;
        this.f3047d = obj;
    }

    public boolean A(int i11) {
        if (i11 < 64) {
            return (this.f3046c & (1 << i11)) != 0;
        }
        z();
        return ((b) this.f3047d).A(i11 - 64);
    }

    public void B(int i11, boolean z5) {
        if (i11 >= 64) {
            z();
            ((b) this.f3047d).B(i11 - 64, z5);
            return;
        }
        long j11 = this.f3046c;
        boolean z11 = (Long.MIN_VALUE & j11) != 0;
        long j12 = (1 << i11) - 1;
        this.f3046c = ((j11 & (~j12)) << 1) | (j11 & j12);
        if (z5) {
            I(i11);
        } else {
            w(i11);
        }
        if (z11 || ((b) this.f3047d) != null) {
            z();
            ((b) this.f3047d).B(0, z11);
        }
    }

    @Override // u2.g
    public boolean C() {
        return true;
    }

    public boolean D(int i11) {
        if (i11 >= 64) {
            z();
            return ((b) this.f3047d).D(i11 - 64);
        }
        long j11 = 1 << i11;
        long j12 = this.f3046c;
        boolean z5 = (j12 & j11) != 0;
        long j13 = j12 & (~j11);
        this.f3046c = j13;
        long j14 = j11 - 1;
        this.f3046c = (j13 & j14) | Long.rotateRight((~j14) & j13, 1);
        b bVar = (b) this.f3047d;
        if (bVar != null) {
            if (bVar.A(0)) {
                I(63);
            }
            ((b) this.f3047d).D(0);
        }
        return z5;
    }

    public void E() {
        this.f3046c = 0L;
        b bVar = (b) this.f3047d;
        if (bVar != null) {
            bVar.E();
        }
    }

    @Override // u2.g
    public long F() {
        return 0L;
    }

    @Override // u2.g
    public long G(long j11) {
        return ((j3.i) this.f3047d).f24611a;
    }

    public void H(Runnable runnable) {
        e eVar = (e) this.f3047d;
        eVar.f3076f.d();
        if (eVar.f3079i == this.f3046c) {
            runnable.run();
        } else {
            la.z.a(1, eVar.getClass().getSimpleName(), "stream callback skipped by CloseGuardedRunner.", new Object[0]);
        }
    }

    public void I(int i11) {
        if (i11 < 64) {
            this.f3046c |= 1 << i11;
        } else {
            z();
            ((b) this.f3047d).I(i11 - 64);
        }
    }

    @Override // u2.g
    public long J(long j11, long j12) {
        return ((j3.i) this.f3047d).f24611a;
    }

    @Override // u2.g
    public long a(long j11) {
        return ((j3.i) this.f3047d).f24615e[(int) j11] - this.f3046c;
    }

    @Override // u2.g
    public long b(long j11, long j12) {
        return ((j3.i) this.f3047d).f24614d[(int) j11];
    }

    @Override // j3.n
    public boolean c(byte[] bArr, int i11, int i12, boolean z5) {
        return ((j3.n) this.f3047d).c(bArr, 0, i12, z5);
    }

    @Override // j3.n
    public boolean e(int i11, boolean z5) {
        return ((j3.n) this.f3047d).e(i11, true);
    }

    @Override // u2.g
    public long f(long j11, long j12) {
        return 0L;
    }

    @Override // j3.o
    public void g(j3.z zVar) {
        ((j3.o) this.f3047d).g(new j3.e0(this, zVar, zVar));
    }

    @Override // j3.n
    public long getLength() {
        return ((j3.n) this.f3047d).getLength() - this.f3046c;
    }

    @Override // j3.n
    public long getPosition() {
        return ((j3.n) this.f3047d).getPosition() - this.f3046c;
    }

    @Override // j3.n
    public boolean h(byte[] bArr, int i11, int i12, boolean z5) {
        return ((j3.n) this.f3047d).h(bArr, i11, i12, z5);
    }

    @Override // u2.g
    public long i(long j11, long j12) {
        return -9223372036854775807L;
    }

    @Override // u2.g
    public v2.j j(long j11) {
        j3.i iVar = (j3.i) this.f3047d;
        int i11 = (int) j11;
        return new v2.j(iVar.f24613c[i11], iVar.f24612b[i11], null);
    }

    @Override // j3.n
    public long k() {
        return ((j3.n) this.f3047d).k() - this.f3046c;
    }

    @Override // j3.n
    public void l(int i11) {
        ((j3.n) this.f3047d).l(i11);
    }

    @Override // j3.n
    public int n(int i11) {
        return ((j3.n) this.f3047d).n(i11);
    }

    @Override // j3.o
    public void o() {
        ((j3.o) this.f3047d).o();
    }

    @Override // j3.n
    public int p(byte[] bArr, int i11, int i12) {
        return ((j3.n) this.f3047d).p(bArr, i11, i12);
    }

    @Override // u2.g
    public long r(long j11, long j12) {
        return n2.d0.e(((j3.i) this.f3047d).f24615e, j11 + this.f3046c, true);
    }

    @Override // k2.k
    public int read(byte[] bArr, int i11, int i12) {
        return ((j3.n) this.f3047d).read(bArr, i11, i12);
    }

    @Override // j3.n
    public void readFully(byte[] bArr, int i11, int i12) {
        ((j3.n) this.f3047d).readFully(bArr, i11, i12);
    }

    @Override // j3.n
    public void s() {
        ((j3.n) this.f3047d).s();
    }

    @Override // j3.n
    public void t(int i11) {
        ((j3.n) this.f3047d).t(i11);
    }

    public String toString() {
        switch (this.f3045b) {
            case 2:
                if (((b) this.f3047d) == null) {
                    return Long.toBinaryString(this.f3046c);
                }
                return ((b) this.f3047d).toString() + "xx" + Long.toBinaryString(this.f3046c);
            default:
                return super.toString();
        }
    }

    @Override // j3.o
    public j3.g0 u(int i11, int i12) {
        return ((j3.o) this.f3047d).u(i11, i12);
    }

    @Override // j3.n
    public void v(byte[] bArr, int i11, int i12) {
        ((j3.n) this.f3047d).v(bArr, i11, i12);
    }

    public void w(int i11) {
        if (i11 < 64) {
            this.f3046c &= ~(1 << i11);
            return;
        }
        b bVar = (b) this.f3047d;
        if (bVar != null) {
            bVar.w(i11 - 64);
        }
    }

    public int x(int i11) {
        b bVar = (b) this.f3047d;
        if (bVar == null) {
            return i11 >= 64 ? Long.bitCount(this.f3046c) : Long.bitCount(this.f3046c & ((1 << i11) - 1));
        }
        if (i11 < 64) {
            return Long.bitCount(this.f3046c & ((1 << i11) - 1));
        }
        return Long.bitCount(this.f3046c) + bVar.x(i11 - 64);
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public void y(BufferedInputStream bufferedInputStream) throws IOException {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[16384];
            int i11 = 0;
            while (true) {
                int i12 = bufferedInputStream.read(bArr, 0, 16384);
                if (i12 == -1) {
                    byteArrayOutputStream.flush();
                    ((TaskCompletionSource) this.f3047d).setResult(byteArrayOutputStream.toByteArray());
                    bufferedInputStream.close();
                    return;
                } else {
                    i11 += i12;
                    if (i11 > this.f3046c) {
                        throw new IndexOutOfBoundsException("the maximum allowed buffer size was exceeded.");
                    }
                    byteArrayOutputStream.write(bArr, 0, i12);
                }
            }
        } catch (Throwable th2) {
            bufferedInputStream.close();
            throw th2;
        }
    }

    public void z() {
        if (((b) this.f3047d) == null) {
            this.f3047d = new b();
        }
    }

    public /* synthetic */ b(Object obj, long j11, int i11) {
        this.f3045b = i11;
        this.f3047d = obj;
        this.f3046c = j11;
    }

    public b(w9.a aVar) {
        this.f3045b = 9;
        p9.e0.g(aVar);
        this.f3047d = aVar;
    }

    public b(Context context, long j11) {
        this.f3045b = 6;
        n1.m mVar = new n1.m(context, 2, false);
        this.f3046c = j11;
        this.f3047d = mVar;
    }

    public b(j3.n nVar, long j11) {
        this.f3045b = 4;
        this.f3047d = nVar;
        tc.b.e(nVar.getPosition() >= j11);
        this.f3046c = j11;
    }

    public b() {
        this.f3045b = 2;
        this.f3046c = 0L;
    }
}
