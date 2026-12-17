package i00;

import java.io.EOFException;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import org.msgpack.core.MessagePack;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class q extends h00.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l60.h f22858b;

    public q(l60.h hVar) {
        this.f22858b = hVar;
    }

    @Override // h00.c
    public final void A(byte[] bArr, int i11, int i12) {
        while (i12 > 0) {
            int i13 = this.f22858b.read(bArr, i11, i12);
            if (i13 == -1) {
                throw new IndexOutOfBoundsException(a2.b.f(i12, "EOF trying to read ", " bytes"));
            }
            i12 -= i13;
            i11 += i13;
        }
    }

    @Override // h00.c
    public final int B() {
        try {
            return this.f22858b.readByte() & MessagePack.Code.EXT_TIMESTAMP;
        } catch (EOFException e10) {
            throw new IndexOutOfBoundsException(e10.getMessage());
        }
    }

    @Override // h00.c
    public final int D() {
        return (int) this.f22858b.f27197c;
    }

    @Override // h00.c
    public final void I(int i11) {
        try {
            this.f22858b.skip(i11);
        } catch (EOFException e10) {
            throw new IndexOutOfBoundsException(e10.getMessage());
        }
    }

    @Override // h00.c, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws EOFException {
        this.f22858b.s();
    }

    @Override // h00.c
    public final h00.c u(int i11) {
        l60.h hVar = new l60.h();
        hVar.B0(this.f22858b, i11);
        return new q(hVar);
    }

    @Override // h00.c
    public final void w(OutputStream outputStream, int i11) throws IOException {
        this.f22858b.b1(outputStream, i11);
    }

    @Override // h00.c
    public final void z(ByteBuffer byteBuffer) {
        throw new UnsupportedOperationException();
    }
}
