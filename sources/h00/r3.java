package h00;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.InvalidMarkException;
import org.msgpack.core.MessagePack;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class r3 extends c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f21392b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f21393c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f21394d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f21395e = -1;

    public r3(byte[] bArr, int i11, int i12) {
        tc.b.f(i11 >= 0, "offset must be >= 0");
        tc.b.f(i12 >= 0, "length must be >= 0");
        int i13 = i12 + i11;
        tc.b.f(i13 <= bArr.length, "offset + length exceeds array boundary");
        this.f21394d = bArr;
        this.f21392b = i11;
        this.f21393c = i13;
    }

    @Override // h00.c
    public final void A(byte[] bArr, int i11, int i12) {
        System.arraycopy(this.f21394d, this.f21392b, bArr, i11, i12);
        this.f21392b += i12;
    }

    @Override // h00.c
    public final int B() {
        i(1);
        int i11 = this.f21392b;
        this.f21392b = i11 + 1;
        return this.f21394d[i11] & MessagePack.Code.EXT_TIMESTAMP;
    }

    @Override // h00.c
    public final int D() {
        return this.f21393c - this.f21392b;
    }

    @Override // h00.c
    public final void I(int i11) {
        i(i11);
        this.f21392b += i11;
    }

    @Override // h00.c
    public final void reset() {
        int i11 = this.f21395e;
        if (i11 == -1) {
            throw new InvalidMarkException();
        }
        this.f21392b = i11;
    }

    @Override // h00.c
    public final void s() {
        this.f21395e = this.f21392b;
    }

    @Override // h00.c
    public final c u(int i11) {
        i(i11);
        int i12 = this.f21392b;
        this.f21392b = i12 + i11;
        return new r3(this.f21394d, i12, i11);
    }

    @Override // h00.c
    public final void w(OutputStream outputStream, int i11) throws IOException {
        i(i11);
        outputStream.write(this.f21394d, this.f21392b, i11);
        this.f21392b += i11;
    }

    @Override // h00.c
    public final void z(ByteBuffer byteBuffer) {
        tc.b.k(byteBuffer, "dest");
        int iRemaining = byteBuffer.remaining();
        i(iRemaining);
        byteBuffer.put(this.f21394d, this.f21392b, iRemaining);
        this.f21392b += iRemaining;
    }
}
