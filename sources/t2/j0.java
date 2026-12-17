package t2;

import androidx.media3.common.audio.AudioProcessor$UnhandledAudioFormatException;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.ByteCompanionObject;
import org.msgpack.core.MessagePack;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class j0 extends l2.k {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f39622n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f39623o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f39624p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f39625q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public byte[] f39627s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public byte[] f39630v;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f39626r = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f39628t = 0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f39629u = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final long f39620l = 100000;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f39618i = 0.2f;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final long f39621m = 2000000;
    public final int k = 10;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final short f39619j = 1024;

    public j0() {
        byte[] bArr = n2.d0.f29649b;
        this.f39627s = bArr;
        this.f39630v = bArr;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // l2.j
    public final void d(ByteBuffer byteBuffer) {
        int iLimit;
        int iPosition;
        while (byteBuffer.hasRemaining() && !this.f26966g.hasRemaining()) {
            int i11 = this.f39624p;
            short s4 = this.f39619j;
            boolean z5 = true;
            if (i11 == 0) {
                int iLimit2 = byteBuffer.limit();
                byteBuffer.limit(Math.min(iLimit2, byteBuffer.position() + this.f39627s.length));
                int iLimit3 = byteBuffer.limit() - 1;
                while (true) {
                    if (iLimit3 < byteBuffer.position()) {
                        iPosition = byteBuffer.position();
                        break;
                    }
                    if (Math.abs((byteBuffer.get(iLimit3) << 8) | (byteBuffer.get(iLimit3 - 1) & MessagePack.Code.EXT_TIMESTAMP)) > s4) {
                        int i12 = this.f39622n;
                        iPosition = ((iLimit3 / i12) * i12) + i12;
                        break;
                    }
                    iLimit3 -= 2;
                }
                if (iPosition == byteBuffer.position()) {
                    this.f39624p = 1;
                } else {
                    byteBuffer.limit(Math.min(iPosition, byteBuffer.capacity()));
                    l(byteBuffer.remaining()).put(byteBuffer).flip();
                }
                byteBuffer.limit(iLimit2);
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException();
                }
                tc.b.q(this.f39628t < this.f39627s.length);
                int iLimit4 = byteBuffer.limit();
                int iPosition2 = byteBuffer.position() + 1;
                while (true) {
                    if (iPosition2 >= byteBuffer.limit()) {
                        iLimit = byteBuffer.limit();
                        break;
                    }
                    if (Math.abs((byteBuffer.get(iPosition2) << 8) | (byteBuffer.get(iPosition2 - 1) & MessagePack.Code.EXT_TIMESTAMP)) > s4) {
                        int i13 = this.f39622n;
                        iLimit = (iPosition2 / i13) * i13;
                        break;
                    }
                    iPosition2 += 2;
                }
                int iPosition3 = iLimit - byteBuffer.position();
                int length = this.f39628t;
                int i14 = this.f39629u;
                int length2 = length + i14;
                byte[] bArr = this.f39627s;
                if (length2 < bArr.length) {
                    length = bArr.length;
                } else {
                    length2 = i14 - (bArr.length - length);
                }
                int i15 = length - length2;
                boolean z11 = iLimit < iLimit4;
                int iMin = Math.min(iPosition3, i15);
                byteBuffer.limit(byteBuffer.position() + iMin);
                byteBuffer.get(this.f39627s, length2, iMin);
                int i16 = this.f39629u + iMin;
                this.f39629u = i16;
                tc.b.q(i16 <= this.f39627s.length);
                if (!z11 || iPosition3 >= i15) {
                    z5 = false;
                }
                n(z5);
                if (z5) {
                    this.f39624p = 0;
                    this.f39626r = 0;
                }
                byteBuffer.limit(iLimit4);
            }
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // l2.k
    public final l2.h h(l2.h hVar) throws AudioProcessor$UnhandledAudioFormatException {
        if (hVar.f26956c != 2) {
            throw new AudioProcessor$UnhandledAudioFormatException(hVar);
        }
        if (hVar.f26954a == -1) {
            hVar = l2.h.f26953e;
        }
        return hVar;
    }

    @Override // l2.k
    public final void i() {
        if (isActive()) {
            l2.h hVar = this.f26961b;
            int i11 = hVar.f26955b * 2;
            this.f39622n = i11;
            int i12 = ((((int) ((this.f39620l * ((long) hVar.f26954a)) / 1000000)) / 2) / i11) * i11 * 2;
            if (this.f39627s.length != i12) {
                this.f39627s = new byte[i12];
                this.f39630v = new byte[i12];
            }
        }
        this.f39624p = 0;
        this.f39625q = 0L;
        this.f39626r = 0;
        this.f39628t = 0;
        this.f39629u = 0;
    }

    @Override // l2.k, l2.j
    public final boolean isActive() {
        return super.isActive() && this.f39623o;
    }

    @Override // l2.k
    public final void j() {
        if (this.f39629u > 0) {
            n(true);
            this.f39626r = 0;
        }
    }

    @Override // l2.k
    public final void k() {
        this.f39623o = false;
        byte[] bArr = n2.d0.f29649b;
        this.f39627s = bArr;
        this.f39630v = bArr;
    }

    public final int m(int i11) {
        int length = ((((int) ((this.f39621m * ((long) this.f26961b.f26954a)) / 1000000)) - this.f39626r) * this.f39622n) - (this.f39627s.length / 2);
        tc.b.q(length >= 0);
        int iMin = (int) Math.min((i11 * this.f39618i) + 0.5f, length);
        int i12 = this.f39622n;
        return (iMin / i12) * i12;
    }

    public final void n(boolean z5) {
        int length;
        int iM;
        int i11 = this.f39629u;
        byte[] bArr = this.f39627s;
        if (i11 == bArr.length || z5) {
            boolean z11 = false;
            if (this.f39626r == 0) {
                if (z5) {
                    o(i11, 3);
                    length = i11;
                } else {
                    tc.b.q(i11 >= bArr.length / 2);
                    length = this.f39627s.length / 2;
                    o(length, 0);
                }
                iM = length;
            } else if (z5) {
                int length2 = i11 - (bArr.length / 2);
                int length3 = (bArr.length / 2) + length2;
                int iM2 = m(length2) + (this.f39627s.length / 2);
                o(iM2, 2);
                iM = iM2;
                length = length3;
            } else {
                length = i11 - (bArr.length / 2);
                iM = m(length);
                o(iM, 1);
            }
            tc.b.n(length, "bytesConsumed is not aligned to frame size: %s", length % this.f39622n == 0);
            if (i11 >= iM) {
                z11 = true;
            }
            tc.b.q(z11);
            this.f39629u -= length;
            int i12 = this.f39628t + length;
            this.f39628t = i12;
            this.f39628t = i12 % this.f39627s.length;
            int i13 = this.f39626r;
            int i14 = this.f39622n;
            this.f39626r = (iM / i14) + i13;
            this.f39625q += (long) ((length - iM) / i14);
        }
    }

    public final void o(int i11, int i12) {
        if (i11 == 0) {
            return;
        }
        boolean z5 = true;
        tc.b.e(this.f39629u >= i11);
        if (i12 == 2) {
            int i13 = this.f39628t;
            int i14 = this.f39629u;
            int i15 = i13 + i14;
            byte[] bArr = this.f39627s;
            if (i15 <= bArr.length) {
                System.arraycopy(bArr, i15 - i11, this.f39630v, 0, i11);
            } else {
                int length = i14 - (bArr.length - i13);
                if (length >= i11) {
                    System.arraycopy(bArr, length - i11, this.f39630v, 0, i11);
                } else {
                    int i16 = i11 - length;
                    System.arraycopy(bArr, bArr.length - i16, this.f39630v, 0, i16);
                    System.arraycopy(this.f39627s, 0, this.f39630v, i16, length);
                }
            }
        } else {
            int i17 = this.f39628t;
            int i18 = i17 + i11;
            byte[] bArr2 = this.f39627s;
            if (i18 <= bArr2.length) {
                System.arraycopy(bArr2, i17, this.f39630v, 0, i11);
            } else {
                int length2 = bArr2.length - i17;
                System.arraycopy(bArr2, i17, this.f39630v, 0, length2);
                System.arraycopy(this.f39627s, 0, this.f39630v, length2, i11 - length2);
            }
        }
        tc.b.b(i11, "sizeToOutput is not aligned to frame size: %s", i11 % this.f39622n == 0);
        tc.b.q(this.f39628t < this.f39627s.length);
        byte[] bArr3 = this.f39630v;
        if (i11 % this.f39622n != 0) {
            z5 = false;
        }
        tc.b.b(i11, "byteOutput size is not aligned to frame size %s", z5);
        if (i12 != 3) {
            for (int i19 = 0; i19 < i11; i19 += 2) {
                int i21 = i19 + 1;
                int i22 = (bArr3[i21] << 8) | (bArr3[i19] & MessagePack.Code.EXT_TIMESTAMP);
                int i23 = this.k;
                if (i12 == 0) {
                    i23 = ((((i19 * 1000) / (i11 - 1)) * (i23 - 100)) / 1000) + 100;
                } else if (i12 == 2) {
                    i23 += (((i19 * 1000) * (100 - i23)) / (i11 - 1)) / 1000;
                }
                int i24 = (i22 * i23) / 100;
                if (i24 >= 32767) {
                    bArr3[i19] = -1;
                    bArr3[i21] = ByteCompanionObject.MAX_VALUE;
                } else if (i24 <= -32768) {
                    bArr3[i19] = 0;
                    bArr3[i21] = -128;
                } else {
                    bArr3[i19] = (byte) (i24 & 255);
                    bArr3[i21] = (byte) (i24 >> 8);
                }
            }
        }
        l(i11).put(bArr3, 0, i11).flip();
    }
}
