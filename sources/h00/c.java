package h00;

import java.io.Closeable;
import java.io.OutputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public abstract class c implements Closeable {
    public abstract void A(byte[] bArr, int i11, int i12);

    public abstract int B();

    public abstract int D();

    public abstract void I(int i11);

    public final void i(int i11) {
        if (D() < i11) {
            throw new IndexOutOfBoundsException();
        }
    }

    public void reset() {
        throw new UnsupportedOperationException();
    }

    public boolean t() {
        return this instanceof r3;
    }

    public abstract c u(int i11);

    public abstract void w(OutputStream outputStream, int i11);

    public abstract void z(ByteBuffer byteBuffer);

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    public void s() {
    }
}
