package l60;

import com.google.android.gms.internal.measurement.ic;
import com.huawei.hms.network.embedded.va;
import com.onesignal.user.internal.operations.impl.executors.jQz.pXMeoIIoiRI;
import g1.o1;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.LongCompanionObject;
import na.fe;
import org.msgpack.core.MessagePack;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class h implements j, i, Cloneable, ByteChannel {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public f0 f27196b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f27197c;

    public final long A(k targetBytes) {
        Intrinsics.checkNotNullParameter(targetBytes, "targetBytes");
        return B(targetBytes, 0L);
    }

    public final long B(k targetBytes, long j11) {
        Intrinsics.checkNotNullParameter(targetBytes, "targetBytes");
        long j12 = 0;
        if (j11 < 0) {
            throw new IllegalArgumentException(n2.q.i(j11, "fromIndex < 0: ").toString());
        }
        f0 f0Var = this.f27196b;
        if (f0Var == null) {
            return -1L;
        }
        long j13 = this.f27197c;
        if (j13 - j11 < j11) {
            while (j13 > j11) {
                f0Var = f0Var.f27185g;
                Intrinsics.checkNotNull(f0Var);
                j13 -= (long) (f0Var.f27181c - f0Var.f27180b);
            }
            if (targetBytes.d() == 2) {
                byte bI = targetBytes.i(0);
                byte bI2 = targetBytes.i(1);
                while (j13 < this.f27197c) {
                    byte[] bArr = f0Var.f27179a;
                    int i11 = f0Var.f27181c;
                    for (int i12 = (int) ((((long) f0Var.f27180b) + j11) - j13); i12 < i11; i12++) {
                        byte b11 = bArr[i12];
                        if (b11 == bI || b11 == bI2) {
                            return ((long) (i12 - f0Var.f27180b)) + j13;
                        }
                    }
                    j13 += (long) (f0Var.f27181c - f0Var.f27180b);
                    f0Var = f0Var.f27184f;
                    Intrinsics.checkNotNull(f0Var);
                    j11 = j13;
                }
            } else {
                byte[] bArrH = targetBytes.h();
                while (j13 < this.f27197c) {
                    byte[] bArr2 = f0Var.f27179a;
                    int i13 = f0Var.f27181c;
                    for (int i14 = (int) ((((long) f0Var.f27180b) + j11) - j13); i14 < i13; i14++) {
                        byte b12 = bArr2[i14];
                        for (byte b13 : bArrH) {
                            if (b12 == b13) {
                                return ((long) (i14 - f0Var.f27180b)) + j13;
                            }
                        }
                    }
                    j13 += (long) (f0Var.f27181c - f0Var.f27180b);
                    f0Var = f0Var.f27184f;
                    Intrinsics.checkNotNull(f0Var);
                    j11 = j13;
                }
            }
            return -1L;
        }
        while (true) {
            long j14 = ((long) (f0Var.f27181c - f0Var.f27180b)) + j12;
            if (j14 > j11) {
                break;
            }
            f0Var = f0Var.f27184f;
            Intrinsics.checkNotNull(f0Var);
            j12 = j14;
        }
        if (targetBytes.d() == 2) {
            byte bI3 = targetBytes.i(0);
            byte bI4 = targetBytes.i(1);
            while (j12 < this.f27197c) {
                byte[] bArr3 = f0Var.f27179a;
                int i15 = f0Var.f27181c;
                for (int i16 = (int) ((((long) f0Var.f27180b) + j11) - j12); i16 < i15; i16++) {
                    byte b14 = bArr3[i16];
                    if (b14 == bI3 || b14 == bI4) {
                        return ((long) (i16 - f0Var.f27180b)) + j12;
                    }
                }
                j12 += (long) (f0Var.f27181c - f0Var.f27180b);
                f0Var = f0Var.f27184f;
                Intrinsics.checkNotNull(f0Var);
                j11 = j12;
            }
        } else {
            byte[] bArrH2 = targetBytes.h();
            while (j12 < this.f27197c) {
                byte[] bArr4 = f0Var.f27179a;
                int i17 = f0Var.f27181c;
                for (int i18 = (int) ((((long) f0Var.f27180b) + j11) - j12); i18 < i17; i18++) {
                    byte b15 = bArr4[i18];
                    for (byte b16 : bArrH2) {
                        if (b15 == b16) {
                            return ((long) (i18 - f0Var.f27180b)) + j12;
                        }
                    }
                }
                j12 += (long) (f0Var.f27181c - f0Var.f27180b);
                f0Var = f0Var.f27184f;
                Intrinsics.checkNotNull(f0Var);
                j11 = j12;
            }
        }
        return -1L;
    }

    @Override // l60.i0
    public final void B0(h source, long j11) {
        f0 f0Var;
        f0 f0VarB;
        Intrinsics.checkNotNullParameter(source, "source");
        if (source == this) {
            throw new IllegalArgumentException("source == this");
        }
        b.e(source.f27197c, 0L, j11);
        while (j11 > 0) {
            f0 f0Var2 = source.f27196b;
            Intrinsics.checkNotNull(f0Var2);
            int i11 = f0Var2.f27181c;
            f0 f0Var3 = source.f27196b;
            Intrinsics.checkNotNull(f0Var3);
            long j12 = i11 - f0Var3.f27180b;
            int i12 = 0;
            if (j11 < j12) {
                f0 f0Var4 = this.f27196b;
                if (f0Var4 != null) {
                    Intrinsics.checkNotNull(f0Var4);
                    f0Var = f0Var4.f27185g;
                } else {
                    f0Var = null;
                }
                if (f0Var != null && f0Var.f27183e) {
                    if ((((long) f0Var.f27181c) + j11) - ((long) (f0Var.f27182d ? 0 : f0Var.f27180b)) <= 8192) {
                        f0 f0Var5 = source.f27196b;
                        Intrinsics.checkNotNull(f0Var5);
                        f0Var5.d(f0Var, (int) j11);
                        source.f27197c -= j11;
                        this.f27197c += j11;
                        return;
                    }
                }
                f0 f0Var6 = source.f27196b;
                Intrinsics.checkNotNull(f0Var6);
                int i13 = (int) j11;
                if (i13 <= 0) {
                    f0Var6.getClass();
                } else if (i13 <= f0Var6.f27181c - f0Var6.f27180b) {
                    if (i13 >= 1024) {
                        f0VarB = f0Var6.c();
                    } else {
                        f0VarB = g0.b();
                        byte[] bArr = f0Var6.f27179a;
                        byte[] bArr2 = f0VarB.f27179a;
                        int i14 = f0Var6.f27180b;
                        fe.e(bArr, 0, bArr2, i14, i14 + i13);
                    }
                    f0VarB.f27181c = f0VarB.f27180b + i13;
                    f0Var6.f27180b += i13;
                    f0 f0Var7 = f0Var6.f27185g;
                    Intrinsics.checkNotNull(f0Var7);
                    f0Var7.b(f0VarB);
                    source.f27196b = f0VarB;
                }
                throw new IllegalArgumentException("byteCount out of range");
            }
            f0 f0Var8 = source.f27196b;
            Intrinsics.checkNotNull(f0Var8);
            long j13 = f0Var8.f27181c - f0Var8.f27180b;
            source.f27196b = f0Var8.a();
            f0 f0Var9 = this.f27196b;
            if (f0Var9 == null) {
                this.f27196b = f0Var8;
                f0Var8.f27185g = f0Var8;
                f0Var8.f27184f = f0Var8;
            } else {
                Intrinsics.checkNotNull(f0Var9);
                f0 f0Var10 = f0Var9.f27185g;
                Intrinsics.checkNotNull(f0Var10);
                f0Var10.b(f0Var8);
                f0 f0Var11 = f0Var8.f27185g;
                if (f0Var11 == f0Var8) {
                    throw new IllegalStateException("cannot compact");
                }
                Intrinsics.checkNotNull(f0Var11);
                if (f0Var11.f27183e) {
                    int i15 = f0Var8.f27181c - f0Var8.f27180b;
                    f0 f0Var12 = f0Var8.f27185g;
                    Intrinsics.checkNotNull(f0Var12);
                    int i16 = 8192 - f0Var12.f27181c;
                    f0 f0Var13 = f0Var8.f27185g;
                    Intrinsics.checkNotNull(f0Var13);
                    if (!f0Var13.f27182d) {
                        f0 f0Var14 = f0Var8.f27185g;
                        Intrinsics.checkNotNull(f0Var14);
                        i12 = f0Var14.f27180b;
                    }
                    if (i15 <= i16 + i12) {
                        f0 f0Var15 = f0Var8.f27185g;
                        Intrinsics.checkNotNull(f0Var15);
                        f0Var8.d(f0Var15, i15);
                        f0Var8.a();
                        g0.a(f0Var8);
                    }
                }
            }
            source.f27197c -= j13;
            this.f27197c += j13;
            j11 -= j13;
        }
    }

    public final k C0() {
        long j11 = this.f27197c;
        if (j11 <= 2147483647L) {
            return K0((int) j11);
        }
        throw new IllegalStateException(("size > Int.MAX_VALUE: " + this.f27197c).toString());
    }

    public final g I(g unsafeCursor) {
        Intrinsics.checkNotNullParameter(unsafeCursor, "unsafeCursor");
        byte[] bArr = m60.a.f28504a;
        Intrinsics.checkNotNullParameter(this, "<this>");
        Intrinsics.checkNotNullParameter(unsafeCursor, "unsafeCursor");
        Intrinsics.checkNotNullParameter(unsafeCursor, "unsafeCursor");
        if (unsafeCursor == b.f27150a) {
            unsafeCursor = new g();
        }
        if (unsafeCursor.f27186b != null) {
            throw new IllegalStateException("already attached to a buffer");
        }
        unsafeCursor.f27186b = this;
        unsafeCursor.f27187c = true;
        return unsafeCursor;
    }

    @Override // l60.j
    public final void I0(long j11) throws EOFException {
        if (this.f27197c < j11) {
            throw new EOFException();
        }
    }

    @Override // l60.k0
    public final long J(h sink, long j11) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        if (j11 < 0) {
            throw new IllegalArgumentException(n2.q.i(j11, "byteCount < 0: ").toString());
        }
        long j12 = this.f27197c;
        if (j12 == 0) {
            return -1L;
        }
        if (j11 > j12) {
            j11 = j12;
        }
        sink.B0(this, j11);
        return j11;
    }

    @Override // l60.j
    public final h K() {
        return this;
    }

    public final k K0(int i11) {
        if (i11 == 0) {
            return k.f27200e;
        }
        b.e(this.f27197c, 0L, i11);
        f0 f0Var = this.f27196b;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        while (i13 < i11) {
            Intrinsics.checkNotNull(f0Var);
            int i15 = f0Var.f27181c;
            int i16 = f0Var.f27180b;
            if (i15 == i16) {
                throw new AssertionError("s.limit == s.pos");
            }
            i13 += i15 - i16;
            i14++;
            f0Var = f0Var.f27184f;
        }
        byte[][] bArr = new byte[i14][];
        int[] iArr = new int[i14 * 2];
        f0 f0Var2 = this.f27196b;
        int i17 = 0;
        while (i12 < i11) {
            Intrinsics.checkNotNull(f0Var2);
            bArr[i17] = f0Var2.f27179a;
            i12 += f0Var2.f27181c - f0Var2.f27180b;
            iArr[i17] = Math.min(i12, i11);
            iArr[i17 + i14] = f0Var2.f27180b;
            f0Var2.f27182d = true;
            i17++;
            f0Var2 = f0Var2.f27184f;
        }
        return new h0(bArr, iArr);
    }

    @Override // l60.i
    public final OutputStream L0() {
        return new o1(this, 2);
    }

    @Override // l60.i
    public final h O() {
        return this;
    }

    @Override // l60.j
    public final long O0() throws EOFException {
        int i11;
        if (this.f27197c == 0) {
            throw new EOFException();
        }
        int i12 = 0;
        boolean z5 = false;
        long j11 = 0;
        do {
            f0 f0Var = this.f27196b;
            Intrinsics.checkNotNull(f0Var);
            byte[] bArr = f0Var.f27179a;
            int i13 = f0Var.f27180b;
            int i14 = f0Var.f27181c;
            while (i13 < i14) {
                byte b11 = bArr[i13];
                if (b11 >= 48 && b11 <= 57) {
                    i11 = b11 + MessagePack.Code.INT8;
                } else if (b11 >= 97 && b11 <= 102) {
                    i11 = b11 - 87;
                } else {
                    if (b11 < 65 || b11 > 70) {
                        if (i12 == 0) {
                            throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x".concat(b.m(b11)));
                        }
                        z5 = true;
                        break;
                    }
                    i11 = b11 + MessagePack.Code.EXT32;
                }
                if (((-1152921504606846976L) & j11) != 0) {
                    h hVar = new h();
                    hVar.X0(j11);
                    hVar.V0(b11);
                    throw new NumberFormatException("Number too large: ".concat(hVar.x0()));
                }
                j11 = (j11 << 4) | ((long) i11);
                i13++;
                i12++;
            }
            if (i13 == i14) {
                this.f27196b = f0Var.a();
                g0.a(f0Var);
            } else {
                f0Var.f27180b = i13;
            }
            if (z5) {
                break;
            }
        } while (this.f27196b != null);
        this.f27197c -= (long) i12;
        return j11;
    }

    @Override // l60.j
    public final InputStream Q0() {
        return new ic(this, 2);
    }

    @Override // l60.j
    public final long R0(h sink) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        long j11 = this.f27197c;
        if (j11 > 0) {
            sink.B0(this, j11);
        }
        return j11;
    }

    public final f0 S0(int i11) {
        if (i11 < 1 || i11 > 8192) {
            throw new IllegalArgumentException("unexpected capacity");
        }
        f0 f0Var = this.f27196b;
        if (f0Var == null) {
            f0 f0VarB = g0.b();
            this.f27196b = f0VarB;
            f0VarB.f27185g = f0VarB;
            f0VarB.f27184f = f0VarB;
            return f0VarB;
        }
        Intrinsics.checkNotNull(f0Var);
        f0 f0Var2 = f0Var.f27185g;
        Intrinsics.checkNotNull(f0Var2);
        if (f0Var2.f27181c + i11 <= 8192 && f0Var2.f27183e) {
            return f0Var2;
        }
        f0 f0VarB2 = g0.b();
        f0Var2.b(f0VarB2);
        return f0VarB2;
    }

    @Override // l60.i
    public final i T(long j11) {
        Z0(b.h(j11));
        return this;
    }

    public final void T0(k byteString) {
        Intrinsics.checkNotNullParameter(byteString, "byteString");
        byteString.u(this, byteString.d());
    }

    @Override // l60.j
    public final byte[] U() {
        return v0(this.f27197c);
    }

    public final long U0(k0 source) {
        Intrinsics.checkNotNullParameter(source, "source");
        long j11 = 0;
        while (true) {
            long J = source.J(this, 8192L);
            if (J == -1) {
                return j11;
            }
            j11 += J;
        }
    }

    public final void V0(int i11) {
        f0 f0VarS0 = S0(1);
        byte[] bArr = f0VarS0.f27179a;
        int i12 = f0VarS0.f27181c;
        f0VarS0.f27181c = i12 + 1;
        bArr[i12] = (byte) i11;
        this.f27197c++;
    }

    public final void W0(long j11) {
        boolean z5;
        if (j11 == 0) {
            V0(48);
            return;
        }
        if (j11 < 0) {
            j11 = -j11;
            if (j11 < 0) {
                d1("-9223372036854775808");
                return;
            }
            z5 = true;
        } else {
            z5 = false;
        }
        byte[] bArr = m60.a.f28504a;
        int iNumberOfLeadingZeros = ((64 - Long.numberOfLeadingZeros(j11)) * 10) >>> 5;
        int i11 = iNumberOfLeadingZeros + (j11 > m60.a.f28505b[iNumberOfLeadingZeros] ? 1 : 0);
        if (z5) {
            i11++;
        }
        f0 f0VarS0 = S0(i11);
        byte[] bArr2 = f0VarS0.f27179a;
        int i12 = f0VarS0.f27181c + i11;
        while (j11 != 0) {
            long j12 = 10;
            i12--;
            bArr2[i12] = m60.a.f28504a[(int) (j11 % j12)];
            j11 /= j12;
        }
        if (z5) {
            bArr2[i12 - 1] = 45;
        }
        f0VarS0.f27181c += i11;
        this.f27197c += (long) i11;
    }

    @Override // l60.i
    public final i X(int i11) {
        Y0(b.g(i11));
        return this;
    }

    public final void X0(long j11) {
        if (j11 == 0) {
            V0(48);
            return;
        }
        long j12 = (j11 >>> 1) | j11;
        long j13 = j12 | (j12 >>> 2);
        long j14 = j13 | (j13 >>> 4);
        long j15 = j14 | (j14 >>> 8);
        long j16 = j15 | (j15 >>> 16);
        long j17 = j16 | (j16 >>> 32);
        long j18 = j17 - ((j17 >>> 1) & 6148914691236517205L);
        long j19 = ((j18 >>> 2) & 3689348814741910323L) + (j18 & 3689348814741910323L);
        long j21 = ((j19 >>> 4) + j19) & 1085102592571150095L;
        long j22 = j21 + (j21 >>> 8);
        long j23 = j22 + (j22 >>> 16);
        int i11 = (int) ((((j23 & 63) + ((j23 >>> 32) & 63)) + ((long) 3)) / ((long) 4));
        f0 f0VarS0 = S0(i11);
        byte[] bArr = f0VarS0.f27179a;
        int i12 = f0VarS0.f27181c;
        for (int i13 = (i12 + i11) - 1; i13 >= i12; i13--) {
            bArr[i13] = m60.a.f28504a[(int) (15 & j11)];
            j11 >>>= 4;
        }
        f0VarS0.f27181c += i11;
        this.f27197c += (long) i11;
    }

    @Override // l60.j
    public final boolean Y() {
        return this.f27197c == 0;
    }

    public final void Y0(int i11) {
        f0 f0VarS0 = S0(4);
        byte[] bArr = f0VarS0.f27179a;
        int i12 = f0VarS0.f27181c;
        bArr[i12] = (byte) ((i11 >>> 24) & 255);
        bArr[i12 + 1] = (byte) ((i11 >>> 16) & 255);
        bArr[i12 + 2] = (byte) ((i11 >>> 8) & 255);
        bArr[i12 + 3] = (byte) (i11 & 255);
        f0VarS0.f27181c = i12 + 4;
        this.f27197c += 4;
    }

    @Override // l60.i
    public final /* bridge */ /* synthetic */ i Z(k kVar) {
        T0(kVar);
        return this;
    }

    public final void Z0(long j11) {
        f0 f0VarS0 = S0(8);
        byte[] bArr = f0VarS0.f27179a;
        int i11 = f0VarS0.f27181c;
        bArr[i11] = (byte) ((j11 >>> 56) & 255);
        bArr[i11 + 1] = (byte) ((j11 >>> 48) & 255);
        bArr[i11 + 2] = (byte) ((j11 >>> 40) & 255);
        bArr[i11 + 3] = (byte) ((j11 >>> 32) & 255);
        bArr[i11 + 4] = (byte) ((j11 >>> 24) & 255);
        bArr[i11 + 5] = (byte) ((j11 >>> 16) & 255);
        bArr[i11 + 6] = (byte) ((j11 >>> 8) & 255);
        bArr[i11 + 7] = (byte) (j11 & 255);
        f0VarS0.f27181c = i11 + 8;
        this.f27197c += 8;
    }

    public final void a1(int i11) {
        f0 f0VarS0 = S0(2);
        byte[] bArr = f0VarS0.f27179a;
        int i12 = f0VarS0.f27181c;
        bArr[i12] = (byte) ((i11 >>> 8) & 255);
        bArr[i12 + 1] = (byte) (i11 & 255);
        f0VarS0.f27181c = i12 + 2;
        this.f27197c += 2;
    }

    @Override // l60.j
    public final String b0(long j11) throws EOFException {
        if (j11 < 0) {
            throw new IllegalArgumentException(n2.q.i(j11, "limit < 0: ").toString());
        }
        long j12 = LongCompanionObject.MAX_VALUE;
        if (j11 != LongCompanionObject.MAX_VALUE) {
            j12 = j11 + 1;
        }
        long j13 = j12;
        long jZ = z((byte) 10, 0L, j13);
        if (jZ != -1) {
            return m60.a.c(this, jZ);
        }
        if (j13 < this.f27197c && w(j13 - 1) == 13 && w(j13) == 10) {
            return m60.a.c(this, j13);
        }
        h hVar = new h();
        u(hVar, 0L, Math.min(32, this.f27197c));
        throw new EOFException("\\n not found: limit=" + Math.min(this.f27197c, j11) + " content=" + hVar.l(hVar.f27197c).e() + (char) 8230);
    }

    public final void b1(OutputStream out, long j11) throws IOException {
        Intrinsics.checkNotNullParameter(out, "out");
        b.e(this.f27197c, 0L, j11);
        f0 f0Var = this.f27196b;
        long j12 = j11;
        while (j12 > 0) {
            Intrinsics.checkNotNull(f0Var);
            int iMin = (int) Math.min(j12, f0Var.f27181c - f0Var.f27180b);
            out.write(f0Var.f27179a, f0Var.f27180b, iMin);
            int i11 = f0Var.f27180b + iMin;
            f0Var.f27180b = i11;
            long j13 = iMin;
            this.f27197c -= j13;
            j12 -= j13;
            if (i11 == f0Var.f27181c) {
                f0 f0VarA = f0Var.a();
                this.f27196b = f0VarA;
                g0.a(f0Var);
                f0Var = f0VarA;
            }
        }
    }

    public final void c1(int i11, int i12, String string) {
        char cCharAt;
        Intrinsics.checkNotNullParameter(string, "string");
        if (i11 < 0) {
            throw new IllegalArgumentException(n2.q.g(i11, "beginIndex < 0: ").toString());
        }
        if (i12 < i11) {
            throw new IllegalArgumentException(a2.b.e(i12, "endIndex < beginIndex: ", i11, " < ").toString());
        }
        if (i12 > string.length()) {
            StringBuilder sbM = a2.b.m(i12, "endIndex > string.length: ", " > ");
            sbM.append(string.length());
            throw new IllegalArgumentException(sbM.toString().toString());
        }
        while (i11 < i12) {
            char cCharAt2 = string.charAt(i11);
            if (cCharAt2 < 128) {
                f0 f0VarS0 = S0(1);
                byte[] bArr = f0VarS0.f27179a;
                int i13 = f0VarS0.f27181c - i11;
                int iMin = Math.min(i12, 8192 - i13);
                int i14 = i11 + 1;
                bArr[i11 + i13] = (byte) cCharAt2;
                while (true) {
                    i11 = i14;
                    if (i11 >= iMin || (cCharAt = string.charAt(i11)) >= 128) {
                        break;
                    }
                    i14 = i11 + 1;
                    bArr[i11 + i13] = (byte) cCharAt;
                }
                int i15 = f0VarS0.f27181c;
                int i16 = (i13 + i11) - i15;
                f0VarS0.f27181c = i15 + i16;
                this.f27197c += (long) i16;
            } else {
                if (cCharAt2 < 2048) {
                    f0 f0VarS1 = S0(2);
                    byte[] bArr2 = f0VarS1.f27179a;
                    int i17 = f0VarS1.f27181c;
                    bArr2[i17] = (byte) ((cCharAt2 >> 6) | 192);
                    bArr2[i17 + 1] = (byte) ((cCharAt2 & '?') | 128);
                    f0VarS1.f27181c = i17 + 2;
                    this.f27197c += 2;
                } else if (cCharAt2 < 55296 || cCharAt2 > 57343) {
                    f0 f0VarS2 = S0(3);
                    byte[] bArr3 = f0VarS2.f27179a;
                    int i18 = f0VarS2.f27181c;
                    bArr3[i18] = (byte) ((cCharAt2 >> '\f') | 224);
                    bArr3[i18 + 1] = (byte) ((63 & (cCharAt2 >> 6)) | 128);
                    bArr3[i18 + 2] = (byte) ((cCharAt2 & '?') | 128);
                    f0VarS2.f27181c = i18 + 3;
                    this.f27197c += 3;
                } else {
                    int i19 = i11 + 1;
                    char cCharAt3 = i19 < i12 ? string.charAt(i19) : (char) 0;
                    if (cCharAt2 > 56319 || 56320 > cCharAt3 || cCharAt3 >= 57344) {
                        V0(63);
                        i11 = i19;
                    } else {
                        int i21 = (((cCharAt2 & 1023) << 10) | (cCharAt3 & 1023)) + va.f14034h;
                        f0 f0VarS3 = S0(4);
                        byte[] bArr4 = f0VarS3.f27179a;
                        int i22 = f0VarS3.f27181c;
                        bArr4[i22] = (byte) ((i21 >> 18) | 240);
                        bArr4[i22 + 1] = (byte) (((i21 >> 12) & 63) | 128);
                        bArr4[i22 + 2] = (byte) (((i21 >> 6) & 63) | 128);
                        bArr4[i22 + 3] = (byte) ((i21 & 63) | 128);
                        f0VarS3.f27181c = i22 + 4;
                        this.f27197c += 4;
                        i11 += 2;
                    }
                }
                i11++;
            }
        }
    }

    public final Object clone() {
        h hVar = new h();
        if (this.f27197c == 0) {
            return hVar;
        }
        f0 f0Var = this.f27196b;
        Intrinsics.checkNotNull(f0Var);
        f0 f0VarC = f0Var.c();
        hVar.f27196b = f0VarC;
        f0VarC.f27185g = f0VarC;
        f0VarC.f27184f = f0VarC;
        for (f0 f0Var2 = f0Var.f27184f; f0Var2 != f0Var; f0Var2 = f0Var2.f27184f) {
            f0 f0Var3 = f0VarC.f27185g;
            Intrinsics.checkNotNull(f0Var3);
            Intrinsics.checkNotNull(f0Var2);
            f0Var3.b(f0Var2.c());
        }
        hVar.f27197c = this.f27197c;
        return hVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel, l60.i0
    public final void close() {
    }

    public final void d1(String string) {
        Intrinsics.checkNotNullParameter(string, "string");
        c1(0, string.length(), string);
    }

    public final void e1(int i11) {
        if (i11 < 128) {
            V0(i11);
            return;
        }
        if (i11 < 2048) {
            f0 f0VarS0 = S0(2);
            byte[] bArr = f0VarS0.f27179a;
            int i12 = f0VarS0.f27181c;
            bArr[i12] = (byte) ((i11 >> 6) | 192);
            bArr[i12 + 1] = (byte) ((i11 & 63) | 128);
            f0VarS0.f27181c = i12 + 2;
            this.f27197c += 2;
            return;
        }
        if (55296 <= i11 && i11 < 57344) {
            V0(63);
            return;
        }
        if (i11 < 65536) {
            f0 f0VarS1 = S0(3);
            byte[] bArr2 = f0VarS1.f27179a;
            int i13 = f0VarS1.f27181c;
            bArr2[i13] = (byte) ((i11 >> 12) | 224);
            bArr2[i13 + 1] = (byte) (((i11 >> 6) & 63) | 128);
            bArr2[i13 + 2] = (byte) ((i11 & 63) | 128);
            f0VarS1.f27181c = i13 + 3;
            this.f27197c += 3;
            return;
        }
        if (i11 > 1114111) {
            throw new IllegalArgumentException("Unexpected code point: 0x".concat(b.n(i11)));
        }
        f0 f0VarS2 = S0(4);
        byte[] bArr3 = f0VarS2.f27179a;
        int i14 = f0VarS2.f27181c;
        bArr3[i14] = (byte) ((i11 >> 18) | 240);
        bArr3[i14 + 1] = (byte) (((i11 >> 12) & 63) | 128);
        bArr3[i14 + 2] = (byte) (((i11 >> 6) & 63) | 128);
        bArr3[i14 + 3] = (byte) ((i11 & 63) | 128);
        f0VarS2.f27181c = i14 + 4;
        this.f27197c += 4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        long j11 = this.f27197c;
        h hVar = (h) obj;
        if (j11 != hVar.f27197c) {
            return false;
        }
        if (j11 == 0) {
            return true;
        }
        f0 f0Var = this.f27196b;
        Intrinsics.checkNotNull(f0Var);
        f0 f0Var2 = hVar.f27196b;
        Intrinsics.checkNotNull(f0Var2);
        int i11 = f0Var.f27180b;
        int i12 = f0Var2.f27180b;
        long j12 = 0;
        while (j12 < this.f27197c) {
            long jMin = Math.min(f0Var.f27181c - i11, f0Var2.f27181c - i12);
            long j13 = 0;
            while (j13 < jMin) {
                int i13 = i11 + 1;
                int i14 = i12 + 1;
                if (f0Var.f27179a[i11] != f0Var2.f27179a[i12]) {
                    return false;
                }
                j13++;
                i11 = i13;
                i12 = i14;
            }
            if (i11 == f0Var.f27181c) {
                f0Var = f0Var.f27184f;
                Intrinsics.checkNotNull(f0Var);
                i11 = f0Var.f27180b;
            }
            if (i12 == f0Var2.f27181c) {
                f0Var2 = f0Var2.f27184f;
                Intrinsics.checkNotNull(f0Var2);
                i12 = f0Var2.f27180b;
            }
            j12 += jMin;
        }
        return true;
    }

    @Override // l60.i, l60.i0, java.io.Flushable
    public final void flush() {
    }

    public final int hashCode() {
        f0 f0Var = this.f27196b;
        if (f0Var == null) {
            return 0;
        }
        int i11 = 1;
        do {
            int i12 = f0Var.f27181c;
            for (int i13 = f0Var.f27180b; i13 < i12; i13++) {
                i11 = (i11 * 31) + f0Var.f27179a[i13];
            }
            f0Var = f0Var.f27184f;
            Intrinsics.checkNotNull(f0Var);
        } while (f0Var != this.f27196b);
        return i11;
    }

    @Override // l60.j
    public final int i0(x options) throws EOFException {
        Intrinsics.checkNotNullParameter(options, "options");
        int iD = m60.a.d(this, options, false);
        if (iD == -1) {
            return -1;
        }
        skip(options.f27241b[iD].d());
        return iD;
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return true;
    }

    @Override // l60.i
    public final /* bridge */ /* synthetic */ i j0(String str) {
        d1(str);
        return this;
    }

    @Override // l60.j
    public final k l(long j11) throws EOFException {
        if (j11 < 0 || j11 > 2147483647L) {
            throw new IllegalArgumentException(n2.q.i(j11, "byteCount: ").toString());
        }
        if (this.f27197c < j11) {
            throw new EOFException();
        }
        if (j11 < 4096) {
            return new k(v0(j11));
        }
        k kVarK0 = K0((int) j11);
        skip(j11);
        return kVarK0;
    }

    @Override // l60.j
    public final void m(h sink, long j11) throws EOFException {
        Intrinsics.checkNotNullParameter(sink, "sink");
        long j12 = this.f27197c;
        if (j12 >= j11) {
            sink.B0(this, j11);
        } else {
            sink.B0(this, j12);
            throw new EOFException();
        }
    }

    @Override // l60.j
    public final String m0(Charset charset) {
        Intrinsics.checkNotNullParameter(charset, "charset");
        return w0(this.f27197c, charset);
    }

    @Override // l60.i
    public final /* bridge */ /* synthetic */ i o0(long j11) {
        X0(j11);
        return this;
    }

    @Override // l60.j
    public final String q0() {
        return b0(LongCompanionObject.MAX_VALUE);
    }

    @Override // l60.j
    public final int r0() {
        return b.g(readInt());
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer sink) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        f0 f0Var = this.f27196b;
        if (f0Var == null) {
            return -1;
        }
        int iMin = Math.min(sink.remaining(), f0Var.f27181c - f0Var.f27180b);
        sink.put(f0Var.f27179a, f0Var.f27180b, iMin);
        int i11 = f0Var.f27180b + iMin;
        f0Var.f27180b = i11;
        this.f27197c -= (long) iMin;
        if (i11 == f0Var.f27181c) {
            this.f27196b = f0Var.a();
            g0.a(f0Var);
        }
        return iMin;
    }

    @Override // l60.j
    public final byte readByte() {
        if (this.f27197c == 0) {
            throw new EOFException();
        }
        f0 f0Var = this.f27196b;
        Intrinsics.checkNotNull(f0Var);
        int i11 = f0Var.f27180b;
        int i12 = f0Var.f27181c;
        int i13 = i11 + 1;
        byte b11 = f0Var.f27179a[i11];
        this.f27197c--;
        if (i13 != i12) {
            f0Var.f27180b = i13;
            return b11;
        }
        this.f27196b = f0Var.a();
        g0.a(f0Var);
        return b11;
    }

    @Override // l60.j
    public final void readFully(byte[] sink) throws EOFException {
        Intrinsics.checkNotNullParameter(sink, "sink");
        int i11 = 0;
        while (i11 < sink.length) {
            int i12 = read(sink, i11, sink.length - i11);
            if (i12 == -1) {
                throw new EOFException();
            }
            i11 += i12;
        }
    }

    @Override // l60.j
    public final int readInt() throws EOFException {
        if (this.f27197c < 4) {
            throw new EOFException();
        }
        f0 f0Var = this.f27196b;
        Intrinsics.checkNotNull(f0Var);
        int i11 = f0Var.f27180b;
        int i12 = f0Var.f27181c;
        if (i12 - i11 < 4) {
            return ((readByte() & MessagePack.Code.EXT_TIMESTAMP) << 24) | ((readByte() & MessagePack.Code.EXT_TIMESTAMP) << 16) | ((readByte() & MessagePack.Code.EXT_TIMESTAMP) << 8) | (readByte() & MessagePack.Code.EXT_TIMESTAMP);
        }
        byte[] bArr = f0Var.f27179a;
        int i13 = i11 + 3;
        int i14 = ((bArr[i11 + 1] & MessagePack.Code.EXT_TIMESTAMP) << 16) | ((bArr[i11] & MessagePack.Code.EXT_TIMESTAMP) << 24) | ((bArr[i11 + 2] & MessagePack.Code.EXT_TIMESTAMP) << 8);
        int i15 = i11 + 4;
        int i16 = (bArr[i13] & MessagePack.Code.EXT_TIMESTAMP) | i14;
        this.f27197c -= 4;
        if (i15 != i12) {
            f0Var.f27180b = i15;
            return i16;
        }
        this.f27196b = f0Var.a();
        g0.a(f0Var);
        return i16;
    }

    @Override // l60.j
    public final long readLong() throws EOFException {
        if (this.f27197c < 8) {
            throw new EOFException();
        }
        f0 f0Var = this.f27196b;
        Intrinsics.checkNotNull(f0Var);
        int i11 = f0Var.f27180b;
        int i12 = f0Var.f27181c;
        if (i12 - i11 < 8) {
            return ((((long) readInt()) & 4294967295L) << 32) | (4294967295L & ((long) readInt()));
        }
        byte[] bArr = f0Var.f27179a;
        int i13 = i11 + 7;
        long j11 = ((((long) bArr[i11]) & 255) << 56) | ((((long) bArr[i11 + 1]) & 255) << 48) | ((((long) bArr[i11 + 2]) & 255) << 40) | ((((long) bArr[i11 + 3]) & 255) << 32) | ((((long) bArr[i11 + 4]) & 255) << 24) | ((((long) bArr[i11 + 5]) & 255) << 16) | ((((long) bArr[i11 + 6]) & 255) << 8);
        int i14 = i11 + 8;
        long j12 = j11 | (((long) bArr[i13]) & 255);
        this.f27197c -= 8;
        if (i14 != i12) {
            f0Var.f27180b = i14;
            return j12;
        }
        this.f27196b = f0Var.a();
        g0.a(f0Var);
        return j12;
    }

    @Override // l60.j
    public final short readShort() throws EOFException {
        if (this.f27197c < 2) {
            throw new EOFException();
        }
        f0 f0Var = this.f27196b;
        Intrinsics.checkNotNull(f0Var);
        int i11 = f0Var.f27180b;
        int i12 = f0Var.f27181c;
        if (i12 - i11 < 2) {
            return (short) (((readByte() & MessagePack.Code.EXT_TIMESTAMP) << 8) | (readByte() & MessagePack.Code.EXT_TIMESTAMP));
        }
        byte[] bArr = f0Var.f27179a;
        int i13 = i11 + 1;
        int i14 = (bArr[i11] & MessagePack.Code.EXT_TIMESTAMP) << 8;
        int i15 = i11 + 2;
        int i16 = (bArr[i13] & MessagePack.Code.EXT_TIMESTAMP) | i14;
        this.f27197c -= 2;
        if (i15 == i12) {
            this.f27196b = f0Var.a();
            g0.a(f0Var);
        } else {
            f0Var.f27180b = i15;
        }
        return (short) i16;
    }

    @Override // l60.j
    public final boolean request(long j11) {
        return this.f27197c >= j11;
    }

    public final void s() throws EOFException {
        skip(this.f27197c);
    }

    @Override // l60.j
    public final void skip(long j11) throws EOFException {
        while (j11 > 0) {
            f0 f0Var = this.f27196b;
            if (f0Var == null) {
                throw new EOFException();
            }
            int iMin = (int) Math.min(j11, f0Var.f27181c - f0Var.f27180b);
            long j12 = iMin;
            this.f27197c -= j12;
            j11 -= j12;
            int i11 = f0Var.f27180b + iMin;
            f0Var.f27180b = i11;
            if (i11 == f0Var.f27181c) {
                this.f27196b = f0Var.a();
                g0.a(f0Var);
            }
        }
    }

    public final long t() {
        long j11 = this.f27197c;
        if (j11 == 0) {
            return 0L;
        }
        f0 f0Var = this.f27196b;
        Intrinsics.checkNotNull(f0Var);
        f0 f0Var2 = f0Var.f27185g;
        Intrinsics.checkNotNull(f0Var2);
        int i11 = f0Var2.f27181c;
        return (i11 >= 8192 || !f0Var2.f27183e) ? j11 : j11 - ((long) (i11 - f0Var2.f27180b));
    }

    @Override // l60.k0
    public final m0 timeout() {
        return m0.f27210d;
    }

    public final String toString() {
        return C0().toString();
    }

    public final void u(h out, long j11, long j12) {
        Intrinsics.checkNotNullParameter(out, "out");
        long j13 = j11;
        b.e(this.f27197c, j13, j12);
        if (j12 == 0) {
            return;
        }
        out.f27197c += j12;
        f0 f0Var = this.f27196b;
        while (true) {
            Intrinsics.checkNotNull(f0Var);
            long j14 = f0Var.f27181c - f0Var.f27180b;
            if (j13 < j14) {
                break;
            }
            j13 -= j14;
            f0Var = f0Var.f27184f;
        }
        f0 f0Var2 = f0Var;
        long j15 = j12;
        while (j15 > 0) {
            Intrinsics.checkNotNull(f0Var2);
            f0 f0VarC = f0Var2.c();
            int i11 = f0VarC.f27180b + ((int) j13);
            f0VarC.f27180b = i11;
            f0VarC.f27181c = Math.min(i11 + ((int) j15), f0VarC.f27181c);
            f0 f0Var3 = out.f27196b;
            if (f0Var3 == null) {
                f0VarC.f27185g = f0VarC;
                f0VarC.f27184f = f0VarC;
                out.f27196b = f0VarC;
            } else {
                Intrinsics.checkNotNull(f0Var3);
                f0 f0Var4 = f0Var3.f27185g;
                Intrinsics.checkNotNull(f0Var4);
                f0Var4.b(f0VarC);
            }
            j15 -= (long) (f0VarC.f27181c - f0VarC.f27180b);
            f0Var2 = f0Var2.f27184f;
            j13 = 0;
        }
    }

    public final byte[] v0(long j11) throws EOFException {
        if (j11 < 0 || j11 > 2147483647L) {
            throw new IllegalArgumentException(n2.q.i(j11, "byteCount: ").toString());
        }
        if (this.f27197c < j11) {
            throw new EOFException();
        }
        byte[] bArr = new byte[(int) j11];
        readFully(bArr);
        return bArr;
    }

    public final byte w(long j11) {
        b.e(this.f27197c, j11, 1L);
        f0 f0Var = this.f27196b;
        if (f0Var == null) {
            Intrinsics.checkNotNull(null);
            throw null;
        }
        long j12 = this.f27197c;
        if (j12 - j11 < j11) {
            while (j12 > j11) {
                f0Var = f0Var.f27185g;
                Intrinsics.checkNotNull(f0Var);
                j12 -= (long) (f0Var.f27181c - f0Var.f27180b);
            }
            Intrinsics.checkNotNull(f0Var);
            return f0Var.f27179a[(int) ((((long) f0Var.f27180b) + j11) - j12)];
        }
        long j13 = 0;
        while (true) {
            long j14 = ((long) (f0Var.f27181c - f0Var.f27180b)) + j13;
            if (j14 > j11) {
                Intrinsics.checkNotNull(f0Var);
                return f0Var.f27179a[(int) ((((long) f0Var.f27180b) + j11) - j13)];
            }
            f0Var = f0Var.f27184f;
            Intrinsics.checkNotNull(f0Var);
            j13 = j14;
        }
    }

    public final String w0(long j11, Charset charset) throws EOFException {
        Intrinsics.checkNotNullParameter(charset, "charset");
        if (j11 < 0 || j11 > 2147483647L) {
            throw new IllegalArgumentException(n2.q.i(j11, "byteCount: ").toString());
        }
        if (this.f27197c < j11) {
            throw new EOFException();
        }
        if (j11 == 0) {
            return "";
        }
        f0 f0Var = this.f27196b;
        Intrinsics.checkNotNull(f0Var);
        int i11 = f0Var.f27180b;
        if (((long) i11) + j11 > f0Var.f27181c) {
            return new String(v0(j11), charset);
        }
        int i12 = (int) j11;
        String str = new String(f0Var.f27179a, i11, i12, charset);
        int i13 = f0Var.f27180b + i12;
        f0Var.f27180b = i13;
        this.f27197c -= j11;
        if (i13 == f0Var.f27181c) {
            this.f27196b = f0Var.a();
            g0.a(f0Var);
        }
        return str;
    }

    @Override // l60.i
    public final i write(byte[] source) {
        Intrinsics.checkNotNullParameter(source, "source");
        m277write(source, 0, source.length);
        return this;
    }

    @Override // l60.i
    public final /* bridge */ /* synthetic */ i writeByte(int i11) {
        V0(i11);
        return this;
    }

    @Override // l60.i
    public final /* bridge */ /* synthetic */ i writeInt(int i11) {
        Y0(i11);
        return this;
    }

    @Override // l60.i
    public final /* bridge */ /* synthetic */ i writeShort(int i11) {
        a1(i11);
        return this;
    }

    public final String x0() {
        return w0(this.f27197c, k50.a.f25818a);
    }

    @Override // l60.j
    public final short y0() throws EOFException {
        short s4 = readShort();
        return (short) (((s4 & 255) << 8) | ((65280 & s4) >>> 8));
    }

    public final long z(byte b11, long j11, long j12) {
        f0 f0Var;
        long j13 = 0;
        if (0 > j11 || j11 > j12) {
            throw new IllegalArgumentException(("size=" + this.f27197c + " fromIndex=" + j11 + " toIndex=" + j12).toString());
        }
        long j14 = this.f27197c;
        if (j12 > j14) {
            j12 = j14;
        }
        if (j11 == j12 || (f0Var = this.f27196b) == null) {
            return -1L;
        }
        if (j14 - j11 < j11) {
            while (j14 > j11) {
                f0Var = f0Var.f27185g;
                Intrinsics.checkNotNull(f0Var);
                j14 -= (long) (f0Var.f27181c - f0Var.f27180b);
            }
            while (j14 < j12) {
                byte[] bArr = f0Var.f27179a;
                int iMin = (int) Math.min(f0Var.f27181c, (((long) f0Var.f27180b) + j12) - j14);
                for (int i11 = (int) ((((long) f0Var.f27180b) + j11) - j14); i11 < iMin; i11++) {
                    if (bArr[i11] == b11) {
                        return ((long) (i11 - f0Var.f27180b)) + j14;
                    }
                }
                j14 += (long) (f0Var.f27181c - f0Var.f27180b);
                f0Var = f0Var.f27184f;
                Intrinsics.checkNotNull(f0Var);
                j11 = j14;
            }
            return -1L;
        }
        while (true) {
            long j15 = ((long) (f0Var.f27181c - f0Var.f27180b)) + j13;
            if (j15 > j11) {
                break;
            }
            f0Var = f0Var.f27184f;
            Intrinsics.checkNotNull(f0Var);
            j13 = j15;
        }
        while (j13 < j12) {
            byte[] bArr2 = f0Var.f27179a;
            int iMin2 = (int) Math.min(f0Var.f27181c, (((long) f0Var.f27180b) + j12) - j13);
            for (int i12 = (int) ((((long) f0Var.f27180b) + j11) - j13); i12 < iMin2; i12++) {
                if (bArr2[i12] == b11) {
                    return ((long) (i12 - f0Var.f27180b)) + j13;
                }
            }
            j13 += (long) (f0Var.f27181c - f0Var.f27180b);
            f0Var = f0Var.f27184f;
            Intrinsics.checkNotNull(f0Var);
            j11 = j13;
        }
        return -1L;
    }

    public final boolean D(int i11, long j11, k kVar) {
        Intrinsics.checkNotNullParameter(kVar, pXMeoIIoiRI.hUUxzXmufr);
        if (i11 >= 0 && j11 >= 0 && ((long) i11) + j11 <= this.f27197c && i11 <= kVar.d()) {
            return i11 == 0 || m60.a.a(this, kVar, j11, j11 + 1, i11) != -1;
        }
        return false;
    }

    @Override // l60.i
    public final /* bridge */ /* synthetic */ i write(byte[] bArr, int i11, int i12) {
        m277write(bArr, i11, i12);
        return this;
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer source) {
        Intrinsics.checkNotNullParameter(source, "source");
        int iRemaining = source.remaining();
        int i11 = iRemaining;
        while (i11 > 0) {
            f0 f0VarS0 = S0(1);
            int iMin = Math.min(i11, 8192 - f0VarS0.f27181c);
            source.get(f0VarS0.f27179a, f0VarS0.f27181c, iMin);
            i11 -= iMin;
            f0VarS0.f27181c += iMin;
        }
        this.f27197c += (long) iRemaining;
        return iRemaining;
    }

    public final int read(byte[] sink, int i11, int i12) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        b.e(sink.length, i11, i12);
        f0 f0Var = this.f27196b;
        if (f0Var == null) {
            return -1;
        }
        int iMin = Math.min(i12, f0Var.f27181c - f0Var.f27180b);
        byte[] bArr = f0Var.f27179a;
        int i13 = f0Var.f27180b;
        fe.e(bArr, i11, sink, i13, i13 + iMin);
        int i14 = f0Var.f27180b + iMin;
        f0Var.f27180b = i14;
        this.f27197c -= (long) iMin;
        if (i14 == f0Var.f27181c) {
            this.f27196b = f0Var.a();
            g0.a(f0Var);
        }
        return iMin;
    }

    /* JADX INFO: renamed from: write, reason: collision with other method in class */
    public final void m277write(byte[] source, int i11, int i12) {
        Intrinsics.checkNotNullParameter(source, "source");
        long j11 = i12;
        b.e(source.length, i11, j11);
        int i13 = i12 + i11;
        while (i11 < i13) {
            f0 f0VarS0 = S0(1);
            int iMin = Math.min(i13 - i11, 8192 - f0VarS0.f27181c);
            int i14 = i11 + iMin;
            fe.e(source, f0VarS0.f27181c, f0VarS0.f27179a, i11, i14);
            f0VarS0.f27181c += iMin;
            i11 = i14;
        }
        this.f27197c += j11;
    }
}
