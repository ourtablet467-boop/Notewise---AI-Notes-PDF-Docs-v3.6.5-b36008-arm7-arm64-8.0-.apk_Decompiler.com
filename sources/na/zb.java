package na;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class zb {
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public static o1.b a(MappedByteBuffer mappedByteBuffer) throws IOException {
        long j11;
        int i11;
        ByteBuffer byteBufferDuplicate = mappedByteBuffer.duplicate();
        byteBufferDuplicate.order(ByteOrder.BIG_ENDIAN);
        byteBufferDuplicate.position(byteBufferDuplicate.position() + 4);
        int i12 = byteBufferDuplicate.getShort() & 65535;
        if (i12 > 100) {
            throw new IOException("Cannot read metadata.");
        }
        byteBufferDuplicate.position(byteBufferDuplicate.position() + 6);
        int i13 = 0;
        while (true) {
            if (i13 >= i12) {
                j11 = -1;
                break;
            }
            int i14 = byteBufferDuplicate.getInt();
            byteBufferDuplicate.position(byteBufferDuplicate.position() + 4);
            j11 = ((long) byteBufferDuplicate.getInt()) & 4294967295L;
            byteBufferDuplicate.position(byteBufferDuplicate.position() + 4);
            if (1835365473 == i14) {
                break;
            }
            i13++;
        }
        if (j11 != -1) {
            byteBufferDuplicate.position(byteBufferDuplicate.position() + ((int) (j11 - ((long) byteBufferDuplicate.position()))));
            byteBufferDuplicate.position(byteBufferDuplicate.position() + 12);
            long j12 = ((long) byteBufferDuplicate.getInt()) & 4294967295L;
            for (0; i11 < j12; i11 + 1) {
                int i15 = byteBufferDuplicate.getInt();
                long j13 = ((long) byteBufferDuplicate.getInt()) & 4294967295L;
                byteBufferDuplicate.getInt();
                i11 = (1164798569 == i15 || 1701669481 == i15) ? 0 : i11 + 1;
                byteBufferDuplicate.position((int) (j13 + j11));
                o1.b bVar = new o1.b();
                byteBufferDuplicate.order(ByteOrder.LITTLE_ENDIAN);
                int iPosition = byteBufferDuplicate.position() + byteBufferDuplicate.getInt(byteBufferDuplicate.position());
                bVar.f31335e = byteBufferDuplicate;
                bVar.f31332b = iPosition;
                int i16 = iPosition - byteBufferDuplicate.getInt(iPosition);
                bVar.f31333c = i16;
                bVar.f31334d = ((ByteBuffer) bVar.f31335e).getShort(i16);
                return bVar;
            }
        }
        throw new IOException("Cannot read metadata.");
    }
}
