package t2;

import androidx.media3.common.audio.AudioProcessor$UnhandledAudioFormatException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class z extends l2.k {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int[] f39736i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int[] f39737j;

    /* JADX WARN: Code duplicated, block: B:27:0x0081  */
    /* JADX WARN: Code duplicated, block: B:28:0x008a  */
    /* JADX WARN: Code duplicated, block: B:30:0x0092  */
    /* JADX WARN: Code duplicated, block: B:31:0x0094  */
    /* JADX WARN: Code duplicated, block: B:34:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:41:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:45:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:48:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:50:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:53:0x0102  */
    /* JADX WARN: Code duplicated, block: B:55:0x0106  */
    /* JADX WARN: Code duplicated, block: B:59:0x0126  */
    @Override // l2.j
    public final void d(ByteBuffer byteBuffer) {
        ByteOrder byteOrderOrder;
        ByteOrder byteOrder;
        int i11;
        int i12;
        boolean z5;
        int i13;
        int i14;
        int[] iArr = this.f39737j;
        iArr.getClass();
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        ByteBuffer byteBufferL = l(((iLimit - iPosition) / this.f26961b.f26957d) * this.f26962c.f26957d);
        while (iPosition < iLimit) {
            for (int i15 : iArr) {
                int iR = (n2.d0.r(this.f26961b.f26956c) * i15) + iPosition;
                int i16 = this.f26961b.f26956c;
                if (i16 == 2) {
                    byteBufferL.putShort(byteBuffer.getShort(iR));
                } else if (i16 == 3) {
                    byteBufferL.put(byteBuffer.get(iR));
                } else if (i16 == 4) {
                    byteBufferL.putFloat(byteBuffer.getFloat(iR));
                } else if (i16 == 21) {
                    byteOrderOrder = byteBuffer.order();
                    byteOrder = ByteOrder.BIG_ENDIAN;
                    if (byteOrderOrder == byteOrder) {
                        i11 = iR;
                    } else {
                        i11 = iR + 2;
                    }
                    byte b11 = byteBuffer.get(i11);
                    byte b12 = byteBuffer.get(iR + 1);
                    if (byteBuffer.order() == byteOrder) {
                        iR += 2;
                    }
                    i12 = ((((b11 << 24) & (-16777216)) | ((b12 << 16) & 16711680)) | ((byteBuffer.get(iR) << 8) & 65280)) >> 8;
                    if ((i12 & (-16777216)) != 0 || (i12 & (-8388608)) == -8388608) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    tc.b.d(Integer.toHexString(i12), "Value out of range of 24-bit integer: %s", z5);
                    tc.b.e(byteBufferL.remaining() >= 3);
                    if (byteBufferL.order() == byteOrder) {
                        i13 = (i12 & 16711680) >> 16;
                    } else {
                        i13 = i12 & 255;
                    }
                    byte b13 = (byte) i13;
                    byte b14 = (byte) ((i12 & 65280) >> 8);
                    if (byteBufferL.order() == byteOrder) {
                        i14 = i12 & 255;
                    } else {
                        i14 = (i12 & 16711680) >> 16;
                    }
                    byteBufferL.put(b13).put(b14).put((byte) i14);
                } else if (i16 == 22) {
                    byteBufferL.putInt(byteBuffer.getInt(iR));
                } else if (i16 == 268435456) {
                    byteBufferL.putShort(byteBuffer.getShort(iR));
                } else if (i16 == 1342177280) {
                    byteOrderOrder = byteBuffer.order();
                    byteOrder = ByteOrder.BIG_ENDIAN;
                    if (byteOrderOrder == byteOrder) {
                        i11 = iR;
                    } else {
                        i11 = iR + 2;
                    }
                    byte b15 = byteBuffer.get(i11);
                    byte b16 = byteBuffer.get(iR + 1);
                    if (byteBuffer.order() == byteOrder) {
                        iR += 2;
                    }
                    i12 = ((((b15 << 24) & (-16777216)) | ((b16 << 16) & 16711680)) | ((byteBuffer.get(iR) << 8) & 65280)) >> 8;
                    if ((i12 & (-16777216)) != 0) {
                        z5 = true;
                    } else {
                        z5 = true;
                    }
                    tc.b.d(Integer.toHexString(i12), "Value out of range of 24-bit integer: %s", z5);
                    tc.b.e(byteBufferL.remaining() >= 3);
                    if (byteBufferL.order() == byteOrder) {
                        i13 = (i12 & 16711680) >> 16;
                    } else {
                        i13 = i12 & 255;
                    }
                    byte b17 = (byte) i13;
                    byte b18 = (byte) ((i12 & 65280) >> 8);
                    if (byteBufferL.order() == byteOrder) {
                        i14 = i12 & 255;
                    } else {
                        i14 = (i12 & 16711680) >> 16;
                    }
                    byteBufferL.put(b17).put(b18).put((byte) i14);
                } else if (i16 == 1610612736) {
                    byteBufferL.putInt(byteBuffer.getInt(iR));
                } else {
                    if (i16 != 1879048192) {
                        throw new IllegalStateException("Unexpected encoding: " + this.f26961b.f26956c);
                    }
                    byteBufferL.putDouble(byteBuffer.getDouble(iR));
                }
            }
            iPosition += this.f26961b.f26957d;
        }
        byteBuffer.position(iLimit);
        byteBufferL.flip();
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // l2.k
    public final l2.h h(l2.h hVar) throws AudioProcessor$UnhandledAudioFormatException {
        int i11 = hVar.f26956c;
        int[] iArr = this.f39736i;
        if (iArr == null) {
            return l2.h.f26953e;
        }
        int i12 = hVar.f26955b;
        if (!n2.d0.H(i11)) {
            throw new AudioProcessor$UnhandledAudioFormatException(hVar);
        }
        boolean z5 = i12 != iArr.length;
        int i13 = 0;
        while (i13 < iArr.length) {
            int i14 = iArr[i13];
            if (i14 >= i12) {
                throw new AudioProcessor$UnhandledAudioFormatException("Channel map (" + Arrays.toString(iArr) + ") trying to access non-existent input channel.", hVar);
            }
            z5 |= i14 != i13;
            i13++;
        }
        return z5 ? new l2.h(hVar.f26954a, iArr.length, i11) : l2.h.f26953e;
    }

    @Override // l2.k
    public final void i() {
        this.f39737j = this.f39736i;
    }

    @Override // l2.k
    public final void k() {
        this.f39737j = null;
        this.f39736i = null;
    }
}
