package n8;

import com.davidehrmann.vcdiff.util.VarInt$VarIntEndOfBufferException;
import com.davidehrmann.vcdiff.util.VarInt$VarIntParseException;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.ByteCompanionObject;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    static {
        c70.b.e(a.class);
    }

    public static int a(int i11) {
        int i12 = 0;
        for (int i13 = 28; i13 >= 0; i13 -= 7) {
            if ((i11 >> i13) != 0 || i13 == 0) {
                i12++;
            }
        }
        return i12;
    }

    /* JADX WARN: Unreachable blocks removed: 3, instructions: 3 */
    public static int b(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int i11 = 0;
        while (byteBuffer.hasRemaining()) {
            if (byteBuffer.position() - iPosition >= 5) {
                throw new VarInt$VarIntParseException("Data too long for a 32-bit int");
            }
            byte b11 = byteBuffer.get();
            int i12 = i11 + (b11 & ByteCompanionObject.MAX_VALUE);
            if ((b11 & 128) == 0) {
                return i12;
            }
            if (i12 > 16777215) {
                throw new VarInt$VarIntParseException("Value too large to fit in an int");
            }
            i11 = i12 << 7;
        }
        throw new VarInt$VarIntEndOfBufferException();
    }

    /* JADX WARN: Unreachable blocks removed: 3, instructions: 3 */
    public static long c(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        long j11 = 0;
        while (byteBuffer.hasRemaining()) {
            if (byteBuffer.position() - iPosition >= 10) {
                throw new VarInt$VarIntParseException("Data too long for a 64-bit int");
            }
            byte b11 = byteBuffer.get();
            long j12 = j11 + ((long) (b11 & ByteCompanionObject.MAX_VALUE));
            if ((b11 & 128) == 0) {
                if (j12 < 0) {
                    new Exception().printStackTrace();
                }
                return j12;
            }
            if (j12 > 72057594037927935L) {
                throw new VarInt$VarIntParseException("Value too large to fit in an int");
            }
            j11 = j12 << 7;
        }
        throw new VarInt$VarIntEndOfBufferException();
    }
}
