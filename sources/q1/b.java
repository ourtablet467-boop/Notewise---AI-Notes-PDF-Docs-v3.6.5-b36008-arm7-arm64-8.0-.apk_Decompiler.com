package q1;

import java.io.ByteArrayInputStream;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public class b extends InputStream implements DataInput {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final ByteOrder f36054f = ByteOrder.LITTLE_ENDIAN;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final ByteOrder f36055g = ByteOrder.BIG_ENDIAN;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final DataInputStream f36056b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ByteOrder f36057c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f36058d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte[] f36059e;

    public b(byte[] bArr) {
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
        this(byteArrayInputStream, 0);
    }

    @Override // java.io.InputStream
    public final int available() {
        return this.f36056b.available();
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void i(int i11) throws IOException {
        int i12 = 0;
        while (i12 < i11) {
            int i13 = i11 - i12;
            DataInputStream dataInputStream = this.f36056b;
            int iSkip = (int) dataInputStream.skip(i13);
            if (iSkip <= 0) {
                if (this.f36059e == null) {
                    this.f36059e = new byte[8192];
                }
                iSkip = dataInputStream.read(this.f36059e, 0, Math.min(8192, i13));
                if (iSkip == -1) {
                    throw new EOFException(a2.b.f(i11, "Reached EOF while skipping ", " bytes."));
                }
            }
            i12 += iSkip;
        }
        this.f36058d += i12;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.io.InputStream
    public final void mark(int i11) {
        throw new UnsupportedOperationException("Mark is currently unsupported");
    }

    @Override // java.io.InputStream
    public final int read() {
        this.f36058d++;
        return this.f36056b.read();
    }

    @Override // java.io.DataInput
    public final boolean readBoolean() {
        this.f36058d++;
        return this.f36056b.readBoolean();
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.io.DataInput
    public final byte readByte() throws IOException {
        this.f36058d++;
        int i11 = this.f36056b.read();
        if (i11 >= 0) {
            return (byte) i11;
        }
        throw new EOFException();
    }

    @Override // java.io.DataInput
    public final char readChar() {
        this.f36058d += 2;
        return this.f36056b.readChar();
    }

    @Override // java.io.DataInput
    public final double readDouble() {
        return Double.longBitsToDouble(readLong());
    }

    @Override // java.io.DataInput
    public final float readFloat() {
        return Float.intBitsToFloat(readInt());
    }

    @Override // java.io.DataInput
    public final void readFully(byte[] bArr, int i11, int i12) throws IOException {
        this.f36058d += i12;
        this.f36056b.readFully(bArr, i11, i12);
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // java.io.DataInput
    public final int readInt() throws IOException {
        this.f36058d += 4;
        DataInputStream dataInputStream = this.f36056b;
        int i11 = dataInputStream.read();
        int i12 = dataInputStream.read();
        int i13 = dataInputStream.read();
        int i14 = dataInputStream.read();
        if ((i11 | i12 | i13 | i14) < 0) {
            throw new EOFException();
        }
        ByteOrder byteOrder = this.f36057c;
        if (byteOrder == f36054f) {
            return (i14 << 24) + (i13 << 16) + (i12 << 8) + i11;
        }
        if (byteOrder == f36055g) {
            return (i11 << 24) + (i12 << 16) + (i13 << 8) + i14;
        }
        throw new IOException("Invalid byte order: " + this.f36057c);
    }

    @Override // java.io.DataInput
    public final String readLine() {
        return null;
    }

    @Override // java.io.DataInput
    public final long readLong() throws IOException {
        long j11;
        long j12;
        this.f36058d += 8;
        DataInputStream dataInputStream = this.f36056b;
        int i11 = dataInputStream.read();
        int i12 = dataInputStream.read();
        int i13 = dataInputStream.read();
        int i14 = dataInputStream.read();
        int i15 = dataInputStream.read();
        int i16 = dataInputStream.read();
        int i17 = dataInputStream.read();
        int i18 = dataInputStream.read();
        if ((i11 | i12 | i13 | i14 | i15 | i16 | i17 | i18) < 0) {
            throw new EOFException();
        }
        ByteOrder byteOrder = this.f36057c;
        if (byteOrder == f36054f) {
            j11 = (((long) i18) << 56) + (((long) i17) << 48) + (((long) i16) << 40) + (((long) i15) << 32) + (((long) i14) << 24) + (((long) i13) << 16) + (((long) i12) << 8);
            j12 = i11;
        } else {
            if (byteOrder != f36055g) {
                throw new IOException("Invalid byte order: " + this.f36057c);
            }
            j11 = (((long) i11) << 56) + (((long) i12) << 48) + (((long) i13) << 40) + (((long) i14) << 32) + (((long) i15) << 24) + (((long) i16) << 16) + (((long) i17) << 8);
            j12 = i18;
        }
        return j11 + j12;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // java.io.DataInput
    public final short readShort() throws IOException {
        this.f36058d += 2;
        DataInputStream dataInputStream = this.f36056b;
        int i11 = dataInputStream.read();
        int i12 = dataInputStream.read();
        if ((i11 | i12) < 0) {
            throw new EOFException();
        }
        ByteOrder byteOrder = this.f36057c;
        if (byteOrder == f36054f) {
            return (short) ((i12 << 8) + i11);
        }
        if (byteOrder == f36055g) {
            return (short) ((i11 << 8) + i12);
        }
        throw new IOException("Invalid byte order: " + this.f36057c);
    }

    @Override // java.io.DataInput
    public final String readUTF() {
        this.f36058d += 2;
        return this.f36056b.readUTF();
    }

    @Override // java.io.DataInput
    public final int readUnsignedByte() {
        this.f36058d++;
        return this.f36056b.readUnsignedByte();
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // java.io.DataInput
    public final int readUnsignedShort() throws IOException {
        this.f36058d += 2;
        DataInputStream dataInputStream = this.f36056b;
        int i11 = dataInputStream.read();
        int i12 = dataInputStream.read();
        if ((i11 | i12) < 0) {
            throw new EOFException();
        }
        ByteOrder byteOrder = this.f36057c;
        if (byteOrder == f36054f) {
            return (i12 << 8) + i11;
        }
        if (byteOrder == f36055g) {
            return (i11 << 8) + i12;
        }
        throw new IOException("Invalid byte order: " + this.f36057c);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.io.InputStream
    public final void reset() {
        throw new UnsupportedOperationException("Reset is currently unsupported");
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.io.DataInput
    public final int skipBytes(int i11) {
        throw new UnsupportedOperationException("skipBytes is currently unsupported");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public b(InputStream inputStream) {
        this(inputStream, 0);
        ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
    }

    public b(InputStream inputStream, int i11) {
        ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
        this.f36057c = byteOrder;
        DataInputStream dataInputStream = new DataInputStream(inputStream);
        this.f36056b = dataInputStream;
        dataInputStream.mark(0);
        this.f36058d = 0;
        this.f36057c = byteOrder;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i11, int i12) throws IOException {
        int i13 = this.f36056b.read(bArr, i11, i12);
        this.f36058d += i13;
        return i13;
    }

    @Override // java.io.DataInput
    public final void readFully(byte[] bArr) throws IOException {
        this.f36058d += bArr.length;
        this.f36056b.readFully(bArr);
    }
}
