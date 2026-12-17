package l60;

import com.google.android.gms.internal.measurement.ic;
import com.huawei.agconnect.config.naP.hQxdeJovh;
import com.huawei.hms.network.embedded.c4;
import java.io.EOFException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.LongCompanionObject;
import na.t0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class e0 implements j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k0 f27168b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final h f27169c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f27170d;

    public e0(k0 source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.f27168b = source;
        this.f27169c = new h();
    }

    @Override // l60.j
    public final void I0(long j11) throws EOFException {
        if (!request(j11)) {
            throw new EOFException();
        }
    }

    @Override // l60.k0
    public final long J(h sink, long j11) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        if (j11 < 0) {
            throw new IllegalArgumentException(n2.q.i(j11, "byteCount < 0: ").toString());
        }
        if (this.f27170d) {
            throw new IllegalStateException("closed");
        }
        h hVar = this.f27169c;
        if (hVar.f27197c == 0) {
            if (j11 == 0) {
                return 0L;
            }
            if (this.f27168b.J(hVar, 8192L) == -1) {
                return -1L;
            }
        }
        return hVar.J(sink, Math.min(j11, hVar.f27197c));
    }

    @Override // l60.j
    public final h K() {
        return this.f27169c;
    }

    @Override // l60.j
    public final long O0() throws EOFException {
        h hVar;
        I0(1L);
        int i11 = 0;
        while (true) {
            int i12 = i11 + 1;
            boolean zRequest = request(i12);
            hVar = this.f27169c;
            if (!zRequest) {
                break;
            }
            byte bW = hVar.w(i11);
            if ((bW < 48 || bW > 57) && ((bW < 97 || bW > 102) && (bW < 65 || bW > 70))) {
                if (i11 != 0) {
                    break;
                }
                StringBuilder sb2 = new StringBuilder("Expected leading [0-9a-fA-F] character but was 0x");
                t0.a(16);
                String string = Integer.toString(bW, 16);
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                sb2.append(string);
                throw new NumberFormatException(sb2.toString());
            }
            i11 = i12;
        }
        return hVar.O0();
    }

    @Override // l60.j
    public final InputStream Q0() {
        return new ic(this, 3);
    }

    @Override // l60.j
    public final long R0(h sink) {
        h hVar;
        Intrinsics.checkNotNullParameter(sink, "sink");
        long j11 = 0;
        while (true) {
            k0 k0Var = this.f27168b;
            hVar = this.f27169c;
            if (k0Var.J(hVar, 8192L) == -1) {
                break;
            }
            long jT = hVar.t();
            if (jT > 0) {
                j11 += jT;
                sink.B0(hVar, jT);
            }
        }
        long j12 = hVar.f27197c;
        if (j12 <= 0) {
            return j11;
        }
        long j13 = j11 + j12;
        sink.B0(hVar, j12);
        return j13;
    }

    @Override // l60.j
    public final byte[] U() {
        k0 k0Var = this.f27168b;
        h hVar = this.f27169c;
        hVar.U0(k0Var);
        return hVar.v0(hVar.f27197c);
    }

    public final long b(byte b11, long j11, long j12) {
        if (this.f27170d) {
            throw new IllegalStateException("closed");
        }
        if (0 > j12) {
            throw new IllegalArgumentException(n2.q.i(j12, "fromIndex=0 toIndex=").toString());
        }
        long jMax = 0;
        while (jMax < j12) {
            h hVar = this.f27169c;
            byte b12 = b11;
            long j13 = j12;
            long jZ = hVar.z(b12, jMax, j13);
            if (jZ != -1) {
                return jZ;
            }
            long j14 = hVar.f27197c;
            if (j14 >= j13 || this.f27168b.J(hVar, 8192L) == -1) {
                break;
            }
            jMax = Math.max(jMax, j14);
            b11 = b12;
            j12 = j13;
        }
        return -1L;
    }

    @Override // l60.j
    public final String b0(long j11) throws EOFException {
        if (j11 < 0) {
            throw new IllegalArgumentException(n2.q.i(j11, "limit < 0: ").toString());
        }
        long j12 = j11 == LongCompanionObject.MAX_VALUE ? Long.MAX_VALUE : j11 + 1;
        long jB = b((byte) 10, 0L, j12);
        h hVar = this.f27169c;
        if (jB != -1) {
            return m60.a.c(hVar, jB);
        }
        if (j12 < LongCompanionObject.MAX_VALUE && request(j12) && hVar.w(j12 - 1) == 13 && request(j12 + 1) && hVar.w(j12) == 10) {
            return m60.a.c(hVar, j12);
        }
        h hVar2 = new h();
        hVar.u(hVar2, 0L, Math.min(32, hVar.f27197c));
        throw new EOFException("\\n not found: limit=" + Math.min(hVar.f27197c, j11) + " content=" + hVar2.l(hVar2.f27197c).e() + (char) 8230);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public final void close() {
        if (this.f27170d) {
            return;
        }
        this.f27170d = true;
        this.f27168b.close();
        this.f27169c.s();
    }

    public final long i(k targetBytes) {
        Intrinsics.checkNotNullParameter(targetBytes, "targetBytes");
        Intrinsics.checkNotNullParameter(targetBytes, "targetBytes");
        if (this.f27170d) {
            throw new IllegalStateException("closed");
        }
        long jMax = 0;
        while (true) {
            h hVar = this.f27169c;
            long jB = hVar.B(targetBytes, jMax);
            if (jB != -1) {
                return jB;
            }
            long j11 = hVar.f27197c;
            if (this.f27168b.J(hVar, 8192L) == -1) {
                return -1L;
            }
            jMax = Math.max(jMax, j11);
        }
    }

    @Override // l60.j
    public final int i0(x options) throws EOFException {
        h hVar;
        Intrinsics.checkNotNullParameter(options, "options");
        if (this.f27170d) {
            throw new IllegalStateException("closed");
        }
        do {
            hVar = this.f27169c;
            int iD = m60.a.d(hVar, options, true);
            if (iD != -2) {
                if (iD == -1) {
                    break;
                }
                hVar.skip(options.f27241b[iD].d());
                return iD;
            }
        } while (this.f27168b.J(hVar, 8192L) != -1);
        return -1;
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.f27170d;
    }

    @Override // l60.j
    public final k l(long j11) throws EOFException {
        I0(j11);
        return this.f27169c.l(j11);
    }

    @Override // l60.j
    public final void m(h sink, long j11) throws EOFException {
        h hVar = this.f27169c;
        Intrinsics.checkNotNullParameter(sink, "sink");
        try {
            I0(j11);
            hVar.m(sink, j11);
        } catch (EOFException e10) {
            sink.U0(hVar);
            throw e10;
        }
    }

    @Override // l60.j
    public final String m0(Charset charset) {
        Intrinsics.checkNotNullParameter(charset, "charset");
        k0 k0Var = this.f27168b;
        h hVar = this.f27169c;
        hVar.U0(k0Var);
        return hVar.m0(charset);
    }

    @Override // l60.j
    public final String q0() {
        return b0(LongCompanionObject.MAX_VALUE);
    }

    @Override // l60.j
    public final int r0() throws EOFException {
        I0(4L);
        return this.f27169c.r0();
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer sink) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        h hVar = this.f27169c;
        if (hVar.f27197c == 0 && this.f27168b.J(hVar, 8192L) == -1) {
            return -1;
        }
        return hVar.read(sink);
    }

    @Override // l60.j
    public final byte readByte() throws EOFException {
        I0(1L);
        return this.f27169c.readByte();
    }

    @Override // l60.j
    public final void readFully(byte[] sink) throws EOFException {
        h hVar = this.f27169c;
        Intrinsics.checkNotNullParameter(sink, "sink");
        try {
            I0(sink.length);
            hVar.readFully(sink);
        } catch (EOFException e10) {
            int i11 = 0;
            while (true) {
                long j11 = hVar.f27197c;
                if (j11 <= 0) {
                    throw e10;
                }
                int i12 = hVar.read(sink, i11, (int) j11);
                if (i12 == -1) {
                    throw new AssertionError();
                }
                i11 += i12;
            }
        }
    }

    @Override // l60.j
    public final int readInt() throws EOFException {
        I0(4L);
        return this.f27169c.readInt();
    }

    @Override // l60.j
    public final long readLong() throws EOFException {
        I0(8L);
        return this.f27169c.readLong();
    }

    @Override // l60.j
    public final short readShort() throws EOFException {
        I0(2L);
        return this.f27169c.readShort();
    }

    @Override // l60.j
    public final boolean request(long j11) {
        h hVar;
        if (j11 < 0) {
            throw new IllegalArgumentException(n2.q.i(j11, "byteCount < 0: ").toString());
        }
        if (this.f27170d) {
            throw new IllegalStateException("closed");
        }
        do {
            hVar = this.f27169c;
            if (hVar.f27197c >= j11) {
                return true;
            }
        } while (this.f27168b.J(hVar, 8192L) != -1);
        return false;
    }

    public final long s() throws EOFException {
        I0(8L);
        return b.h(this.f27169c.readLong());
    }

    @Override // l60.j
    public final void skip(long j11) throws EOFException {
        if (this.f27170d) {
            throw new IllegalStateException("closed");
        }
        while (j11 > 0) {
            h hVar = this.f27169c;
            if (hVar.f27197c == 0 && this.f27168b.J(hVar, 8192L) == -1) {
                throw new EOFException();
            }
            long jMin = Math.min(j11, hVar.f27197c);
            hVar.skip(jMin);
            j11 -= jMin;
        }
    }

    public final String t(long j11) throws EOFException {
        I0(j11);
        h hVar = this.f27169c;
        hVar.getClass();
        return hVar.w0(j11, k50.a.f25818a);
    }

    @Override // l60.k0
    public final m0 timeout() {
        return this.f27168b.timeout();
    }

    public final String toString() {
        return "buffer(" + this.f27168b + c4.f11940l;
    }

    @Override // l60.j
    public final short y0() throws EOFException {
        I0(2L);
        return this.f27169c.y0();
    }

    @Override // l60.j
    public final boolean Y() {
        if (this.f27170d) {
            throw new IllegalStateException(hQxdeJovh.TPlgHoNMSw);
        }
        h hVar = this.f27169c;
        return hVar.Y() && this.f27168b.J(hVar, 8192L) == -1;
    }
}
