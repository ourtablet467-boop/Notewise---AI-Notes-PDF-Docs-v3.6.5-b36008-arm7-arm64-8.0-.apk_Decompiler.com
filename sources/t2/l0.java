package t2;

import androidx.media3.common.audio.AudioProcessor$UnhandledAudioFormatException;
import java.nio.ByteBuffer;
import org.msgpack.core.MessagePack;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class l0 extends l2.k {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f39642i = Float.floatToIntBits(Float.NaN);

    public static void m(int i11, ByteBuffer byteBuffer) {
        int iFloatToIntBits = Float.floatToIntBits((float) (((double) i11) * 4.656612875245797E-10d));
        if (iFloatToIntBits == f39642i) {
            iFloatToIntBits = Float.floatToIntBits(0.0f);
        }
        byteBuffer.putInt(iFloatToIntBits);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // l2.j
    public final void d(ByteBuffer byteBuffer) {
        ByteBuffer byteBufferL;
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i11 = iLimit - iPosition;
        int i12 = this.f26961b.f26956c;
        if (i12 == 2) {
            byteBufferL = l(i11 * 2);
            while (iPosition < iLimit) {
                m(((byteBuffer.get(iPosition) & MessagePack.Code.EXT_TIMESTAMP) << 16) | ((byteBuffer.get(iPosition + 1) & MessagePack.Code.EXT_TIMESTAMP) << 24), byteBufferL);
                iPosition += 2;
            }
        } else if (i12 == 1342177280) {
            byteBufferL = l((i11 / 3) * 4);
            while (iPosition < iLimit) {
                m(((byteBuffer.get(iPosition + 2) & MessagePack.Code.EXT_TIMESTAMP) << 8) | ((byteBuffer.get(iPosition + 1) & MessagePack.Code.EXT_TIMESTAMP) << 16) | ((byteBuffer.get(iPosition) & MessagePack.Code.EXT_TIMESTAMP) << 24), byteBufferL);
                iPosition += 3;
            }
        } else if (i12 == 1610612736) {
            byteBufferL = l(i11);
            while (iPosition < iLimit) {
                m((byteBuffer.get(iPosition + 3) & MessagePack.Code.EXT_TIMESTAMP) | ((byteBuffer.get(iPosition + 2) & MessagePack.Code.EXT_TIMESTAMP) << 8) | ((byteBuffer.get(iPosition + 1) & MessagePack.Code.EXT_TIMESTAMP) << 16) | ((byteBuffer.get(iPosition) & MessagePack.Code.EXT_TIMESTAMP) << 24), byteBufferL);
                iPosition += 4;
            }
        } else if (i12 == 1879048192) {
            byteBufferL = l(i11 / 2);
            while (iPosition < iLimit) {
                byteBufferL.putFloat((float) byteBuffer.getDouble(iPosition));
                iPosition += 8;
            }
        } else if (i12 == 21) {
            byteBufferL = l((i11 / 3) * 4);
            while (iPosition < iLimit) {
                m(((byteBuffer.get(iPosition) & MessagePack.Code.EXT_TIMESTAMP) << 8) | ((byteBuffer.get(iPosition + 1) & MessagePack.Code.EXT_TIMESTAMP) << 16) | ((byteBuffer.get(iPosition + 2) & MessagePack.Code.EXT_TIMESTAMP) << 24), byteBufferL);
                iPosition += 3;
            }
        } else {
            if (i12 != 22) {
                throw new IllegalStateException();
            }
            byteBufferL = l(i11);
            while (iPosition < iLimit) {
                m((byteBuffer.get(iPosition) & MessagePack.Code.EXT_TIMESTAMP) | ((byteBuffer.get(iPosition + 1) & MessagePack.Code.EXT_TIMESTAMP) << 8) | ((byteBuffer.get(iPosition + 2) & MessagePack.Code.EXT_TIMESTAMP) << 16) | ((byteBuffer.get(iPosition + 3) & MessagePack.Code.EXT_TIMESTAMP) << 24), byteBufferL);
                iPosition += 4;
            }
        }
        byteBuffer.position(byteBuffer.limit());
        byteBufferL.flip();
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // l2.k
    public final l2.h h(l2.h hVar) throws AudioProcessor$UnhandledAudioFormatException {
        int i11 = hVar.f26956c;
        if (n2.d0.G(i11) || i11 == 2) {
            return i11 != 4 ? new l2.h(hVar.f26954a, hVar.f26955b, 4) : l2.h.f26953e;
        }
        throw new AudioProcessor$UnhandledAudioFormatException(hVar);
    }
}
