package j3;

import java.nio.ByteOrder;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f24641a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f24642b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f24643c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f24644d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f24645e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f24646f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f24647g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f24648h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f24649i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f24650j;
    public final gf.h k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final k2.h0 f24651l;

    public s(int i11, byte[] bArr) {
        h4.f fVar = new h4.f(bArr.length, bArr);
        fVar.n(i11 * 8);
        this.f24641a = fVar.g(16);
        this.f24642b = fVar.g(16);
        this.f24643c = fVar.g(24);
        this.f24644d = fVar.g(24);
        int iG = fVar.g(20);
        this.f24645e = iG;
        this.f24646f = d(iG);
        this.f24647g = fVar.g(3) + 1;
        int iG2 = fVar.g(5) + 1;
        this.f24648h = iG2;
        this.f24649i = a(iG2);
        this.f24650j = fVar.i(36);
        this.k = null;
        this.f24651l = null;
    }

    public static int a(int i11) {
        if (i11 == 8) {
            return 1;
        }
        if (i11 == 12) {
            return 2;
        }
        if (i11 == 16) {
            return 4;
        }
        if (i11 == 20) {
            return 5;
        }
        if (i11 != 24) {
            return i11 != 32 ? -1 : 7;
        }
        return 6;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static int d(int i11) {
        switch (i11) {
            case 8000:
                return 4;
            case 16000:
                return 5;
            case 22050:
                return 6;
            case 24000:
                return 7;
            case 32000:
                return 8;
            case 44100:
                return 9;
            case 48000:
                return 10;
            case 88200:
                return 1;
            case 96000:
                return 11;
            case 176400:
                return 2;
            case 192000:
                return 3;
            default:
                return -1;
        }
    }

    public final long b() {
        long j11 = this.f24650j;
        if (j11 == 0) {
            return -9223372036854775807L;
        }
        return (j11 * 1000000) / ((long) this.f24645e);
    }

    public final k2.t c(byte[] bArr, k2.h0 h0Var) {
        bArr[4] = -128;
        int i11 = this.f24644d;
        if (i11 <= 0) {
            i11 = -1;
        }
        k2.h0 h0Var2 = this.f24651l;
        if (h0Var2 != null) {
            h0Var = h0Var2.b(h0Var);
        }
        k2.s sVar = new k2.s();
        sVar.f25591n = k2.i0.o("audio/flac");
        sVar.f25592o = i11;
        sVar.F = this.f24647g;
        sVar.G = this.f24645e;
        String str = n2.d0.f29648a;
        sVar.H = n2.d0.x(this.f24648h, ByteOrder.LITTLE_ENDIAN);
        sVar.f25594q = Collections.singletonList(bArr);
        sVar.k = h0Var;
        return new k2.t(sVar);
    }

    public s(int i11, int i12, int i13, int i14, int i15, int i16, int i17, long j11, gf.h hVar, k2.h0 h0Var) {
        this.f24641a = i11;
        this.f24642b = i12;
        this.f24643c = i13;
        this.f24644d = i14;
        this.f24645e = i15;
        this.f24646f = d(i15);
        this.f24647g = i16;
        this.f24648h = i17;
        this.f24649i = a(i17);
        this.f24650j = j11;
        this.k = hVar;
        this.f24651l = h0Var;
    }
}
