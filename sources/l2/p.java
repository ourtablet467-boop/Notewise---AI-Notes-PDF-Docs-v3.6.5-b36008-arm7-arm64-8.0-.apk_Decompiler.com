package l2;

import androidx.media3.common.audio.AudioProcessor$UnhandledAudioFormatException;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import n2.d0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class p implements j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f27000b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f27001c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f27002d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public h f27003e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public h f27004f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public h f27005g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public h f27006h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f27007i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public o f27008j;
    public ByteBuffer k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ByteBuffer f27009l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f27010m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f27011n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f27012o;

    @Override // l2.j
    public final boolean a() {
        if (this.f27012o) {
            o oVar = this.f27008j;
            if (oVar != null) {
                tc.b.q(oVar.k >= 0);
                if (oVar.f26992i.o() * oVar.k * oVar.f26985b == 0) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // l2.j
    public final ByteBuffer b() {
        o oVar = this.f27008j;
        if (oVar != null) {
            m mVar = oVar.f26992i;
            int i11 = oVar.f26985b;
            boolean z5 = true;
            tc.b.q(oVar.k >= 0);
            int iO = mVar.o() * oVar.k * i11;
            if (iO > 0) {
                if (this.k.capacity() < iO) {
                    this.k = ByteBuffer.allocateDirect(iO).order(ByteOrder.nativeOrder());
                } else {
                    this.k.clear();
                }
                ByteBuffer byteBuffer = this.k;
                if (oVar.k < 0) {
                    z5 = false;
                }
                tc.b.q(z5);
                int iMin = Math.min(byteBuffer.remaining() / (mVar.o() * i11), oVar.k);
                mVar.b(iMin, byteBuffer);
                oVar.k -= iMin;
                System.arraycopy(mVar.h(), iMin * i11, mVar.h(), 0, oVar.k * i11);
                this.k.flip();
                this.f27011n += (long) iO;
                this.f27009l = this.k;
            }
        }
        ByteBuffer byteBuffer2 = this.f27009l;
        this.f27009l = j.f26960a;
        return byteBuffer2;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // l2.j
    public final h c(h hVar) throws AudioProcessor$UnhandledAudioFormatException {
        int i11 = hVar.f26956c;
        if (i11 != 2 && i11 != 4) {
            throw new AudioProcessor$UnhandledAudioFormatException(hVar);
        }
        int i12 = this.f27000b;
        if (i12 == -1) {
            i12 = hVar.f26954a;
        }
        this.f27003e = hVar;
        h hVar2 = new h(i12, hVar.f26955b, i11);
        this.f27004f = hVar2;
        this.f27007i = true;
        return hVar2;
    }

    @Override // l2.j
    public final void d(ByteBuffer byteBuffer) {
        if (byteBuffer.hasRemaining()) {
            o oVar = this.f27008j;
            oVar.getClass();
            this.f27010m += (long) byteBuffer.remaining();
            int iRemaining = byteBuffer.remaining();
            int i11 = oVar.f26985b;
            m mVar = oVar.f26992i;
            int iO = iRemaining / (mVar.o() * i11);
            mVar.p(iO);
            mVar.a(iRemaining, byteBuffer);
            oVar.f26993j += iO;
            oVar.b();
        }
    }

    @Override // l2.j
    public final void e() {
        o oVar = this.f27008j;
        if (oVar != null) {
            int i11 = oVar.f26993j;
            float f10 = oVar.f26986c;
            float f11 = oVar.f26987d;
            double d11 = f10 / f11;
            double d12 = oVar.f26988e * f11;
            int i12 = oVar.f26997o;
            int i13 = oVar.k + ((int) ((((((((double) (i11 - i12)) / d11) + ((double) i12)) + oVar.f26999q) + ((double) oVar.f26994l)) / d12) + 0.5d));
            oVar.f26999q = 0.0d;
            m mVar = oVar.f26992i;
            int i14 = oVar.f26991h * 2;
            mVar.p(i14 + i11);
            mVar.c(i11 * oVar.f26985b, i14);
            oVar.f26993j = i14 + oVar.f26993j;
            oVar.b();
            if (oVar.k > i13) {
                oVar.k = Math.max(i13, 0);
            }
            oVar.f26993j = 0;
            oVar.f26997o = 0;
            oVar.f26994l = 0;
        }
        this.f27012o = true;
    }

    @Override // l2.j
    public final void f(i iVar) {
        if (isActive()) {
            h hVar = this.f27003e;
            this.f27005g = hVar;
            h hVar2 = this.f27004f;
            this.f27006h = hVar2;
            if (this.f27007i) {
                this.f27008j = new o(hVar.f26954a, hVar.f26955b, this.f27001c, this.f27002d, hVar2.f26954a, hVar.f26956c == 4);
            } else {
                o oVar = this.f27008j;
                if (oVar != null) {
                    oVar.f26993j = 0;
                    oVar.k = 0;
                    oVar.f26994l = 0;
                    oVar.f26995m = 0;
                    oVar.f26996n = 0;
                    oVar.f26997o = 0;
                    oVar.f26998p = 0;
                    oVar.f26999q = 0.0d;
                    oVar.f26992i.flush();
                }
            }
        }
        this.f27009l = j.f26960a;
        this.f27010m = 0L;
        this.f27011n = 0L;
        this.f27012o = false;
    }

    @Override // l2.j
    public final long g(long j11) {
        if (this.f27011n < 1024) {
            return (long) (j11 / ((double) this.f27001c));
        }
        long j12 = this.f27010m;
        o oVar = this.f27008j;
        oVar.getClass();
        long jO = j12 - ((long) (oVar.f26992i.o() * (oVar.f26993j * oVar.f26985b)));
        int i11 = this.f27006h.f26954a;
        int i12 = this.f27005g.f26954a;
        return i11 == i12 ? d0.R(j11, this.f27011n, jO, RoundingMode.DOWN) : d0.R(j11, this.f27011n * ((long) i12), jO * ((long) i11), RoundingMode.DOWN);
    }

    @Override // l2.j
    public final boolean isActive() {
        return this.f27004f.f26954a != -1 && (Math.abs(this.f27001c - 1.0f) >= 1.0E-4f || Math.abs(this.f27002d - 1.0f) >= 1.0E-4f || this.f27004f.f26954a != this.f27003e.f26954a);
    }

    @Override // l2.j
    public final void reset() {
        this.f27001c = 1.0f;
        this.f27002d = 1.0f;
        h hVar = h.f26953e;
        this.f27003e = hVar;
        this.f27004f = hVar;
        this.f27005g = hVar;
        this.f27006h = hVar;
        ByteBuffer byteBuffer = j.f26960a;
        this.k = byteBuffer;
        this.f27009l = byteBuffer;
        this.f27000b = -1;
        this.f27007i = false;
        this.f27008j = null;
        this.f27010m = 0L;
        this.f27011n = 0L;
        this.f27012o = false;
    }
}
