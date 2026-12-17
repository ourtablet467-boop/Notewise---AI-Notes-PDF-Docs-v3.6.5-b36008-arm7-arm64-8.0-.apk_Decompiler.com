package t2;

import androidx.media3.common.audio.AudioProcessor$UnhandledAudioFormatException;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class m0 extends l2.k {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f39645i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f39646j;
    public boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f39647l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public byte[] f39648m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f39649n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f39650o;

    @Override // l2.k, l2.j
    public final boolean a() {
        return super.a() && this.f39649n == 0;
    }

    @Override // l2.k, l2.j
    public final ByteBuffer b() {
        int i11;
        if (super.a() && (i11 = this.f39649n) > 0) {
            l(i11).put(this.f39648m, 0, this.f39649n).flip();
            this.f39649n = 0;
        }
        return super.b();
    }

    @Override // l2.j
    public final void d(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i11 = iLimit - iPosition;
        if (i11 == 0) {
            return;
        }
        int iMin = Math.min(i11, this.f39647l);
        this.f39650o += (long) (iMin / this.f26961b.f26957d);
        this.f39647l -= iMin;
        byteBuffer.position(iPosition + iMin);
        if (this.f39647l > 0) {
            return;
        }
        int i12 = i11 - iMin;
        int length = (this.f39649n + i12) - this.f39648m.length;
        ByteBuffer byteBufferL = l(length);
        int iH = n2.d0.h(length, 0, this.f39649n);
        byteBufferL.put(this.f39648m, 0, iH);
        int iH2 = n2.d0.h(length - iH, 0, i12);
        byteBuffer.limit(byteBuffer.position() + iH2);
        byteBufferL.put(byteBuffer);
        byteBuffer.limit(iLimit);
        int i13 = i12 - iH2;
        int i14 = this.f39649n - iH;
        this.f39649n = i14;
        byte[] bArr = this.f39648m;
        System.arraycopy(bArr, iH, bArr, 0, i14);
        byteBuffer.get(this.f39648m, this.f39649n, i13);
        this.f39649n += i13;
        byteBufferL.flip();
    }

    @Override // l2.j
    public final long g(long j11) {
        return Math.max(0L, j11 - n2.d0.P(this.f26961b.f26954a, this.f39646j + this.f39645i));
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // l2.k
    public final l2.h h(l2.h hVar) throws AudioProcessor$UnhandledAudioFormatException {
        if (!n2.d0.H(hVar.f26956c)) {
            throw new AudioProcessor$UnhandledAudioFormatException(hVar);
        }
        this.k = true;
        if (this.f39645i == 0 && this.f39646j == 0) {
            hVar = l2.h.f26953e;
        }
        return hVar;
    }

    @Override // l2.k
    public final void i() {
        if (this.k) {
            this.k = false;
            int i11 = this.f39646j;
            int i12 = this.f26961b.f26957d;
            this.f39648m = new byte[i11 * i12];
            this.f39647l = this.f39645i * i12;
        }
        this.f39649n = 0;
    }

    @Override // l2.k
    public final void j() {
        if (this.k) {
            int i11 = this.f39649n;
            if (i11 > 0) {
                this.f39650o += (long) (i11 / this.f26961b.f26957d);
            }
            this.f39649n = 0;
        }
    }

    @Override // l2.k
    public final void k() {
        this.f39648m = n2.d0.f29649b;
    }
}
