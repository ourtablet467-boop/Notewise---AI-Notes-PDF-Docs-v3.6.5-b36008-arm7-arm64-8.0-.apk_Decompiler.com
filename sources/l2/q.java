package l2;

import androidx.media3.common.audio.AudioProcessor$UnhandledAudioFormatException;
import java.nio.ByteBuffer;
import n2.d0;
import org.msgpack.core.MessagePack;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class q extends k {
    /* JADX WARN: Code duplicated, block: B:24:0x0059  */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // l2.j
    public final void d(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i11 = iLimit - iPosition;
        int i12 = this.f26961b.f26956c;
        if (i12 == 3) {
            i11 *= 2;
        } else if (i12 == 4) {
            i11 /= 2;
        } else {
            if (i12 != 21) {
                if (i12 == 22) {
                    i11 /= 2;
                } else if (i12 != 268435456) {
                    if (i12 != 1342177280) {
                        if (i12 == 1610612736) {
                            i11 /= 2;
                        } else {
                            if (i12 != 1879048192) {
                                throw new IllegalStateException();
                            }
                            i11 /= 4;
                        }
                    }
                }
            }
            i11 /= 3;
            i11 *= 2;
        }
        ByteBuffer byteBufferL = l(i11);
        int i13 = this.f26961b.f26956c;
        if (i13 == 3) {
            while (iPosition < iLimit) {
                byteBufferL.put((byte) 0);
                byteBufferL.put((byte) ((byteBuffer.get(iPosition) & MessagePack.Code.EXT_TIMESTAMP) - 128));
                iPosition++;
            }
        } else if (i13 == 4) {
            while (iPosition < iLimit) {
                short sG = (short) (d0.g(byteBuffer.getFloat(iPosition), -1.0f, 1.0f) * 32767.0f);
                byteBufferL.put((byte) (sG & 255));
                byteBufferL.put((byte) ((sG >> 8) & 255));
                iPosition += 4;
            }
        } else if (i13 == 21) {
            while (iPosition < iLimit) {
                byteBufferL.put(byteBuffer.get(iPosition + 1));
                byteBufferL.put(byteBuffer.get(iPosition + 2));
                iPosition += 3;
            }
        } else if (i13 == 22) {
            while (iPosition < iLimit) {
                byteBufferL.put(byteBuffer.get(iPosition + 2));
                byteBufferL.put(byteBuffer.get(iPosition + 3));
                iPosition += 4;
            }
        } else if (i13 == 268435456) {
            while (iPosition < iLimit) {
                byteBufferL.put(byteBuffer.get(iPosition + 1));
                byteBufferL.put(byteBuffer.get(iPosition));
                iPosition += 2;
            }
        } else if (i13 == 1342177280) {
            while (iPosition < iLimit) {
                byteBufferL.put(byteBuffer.get(iPosition + 1));
                byteBufferL.put(byteBuffer.get(iPosition));
                iPosition += 3;
            }
        } else if (i13 == 1610612736) {
            while (iPosition < iLimit) {
                byteBufferL.put(byteBuffer.get(iPosition + 1));
                byteBufferL.put(byteBuffer.get(iPosition));
                iPosition += 4;
            }
        } else {
            if (i13 != 1879048192) {
                throw new IllegalStateException();
            }
            while (iPosition < iLimit) {
                short sMax = (short) (Math.max(-1.0d, Math.min(byteBuffer.getDouble(iPosition), 1.0d)) * 32767.0d);
                byteBufferL.put((byte) (sMax & 255));
                byteBufferL.put((byte) ((sMax >> 8) & 255));
                iPosition += 8;
            }
        }
        byteBuffer.position(byteBuffer.limit());
        byteBufferL.flip();
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // l2.k
    public final h h(h hVar) throws AudioProcessor$UnhandledAudioFormatException {
        int i11 = hVar.f26956c;
        if (i11 == 3 || i11 == 2 || i11 == 268435456 || i11 == 21 || i11 == 1342177280 || i11 == 22 || i11 == 1610612736 || i11 == 4 || i11 == 1879048192) {
            return i11 != 2 ? new h(hVar.f26954a, hVar.f26955b, 2) : h.f26953e;
        }
        throw new AudioProcessor$UnhandledAudioFormatException(hVar);
    }
}
