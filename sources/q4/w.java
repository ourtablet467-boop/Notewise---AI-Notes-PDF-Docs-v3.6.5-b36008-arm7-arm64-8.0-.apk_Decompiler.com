package q4;

import org.msgpack.core.MessagePack;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36439a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n2.b0 f36440b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final n2.r f36441c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f36442d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f36443e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f36444f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f36445g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f36446h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f36447i;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public w(int i11) {
        this.f36439a = i11;
        switch (i11) {
            case 1:
                this.f36440b = new n2.b0(0L);
                this.f36445g = -9223372036854775807L;
                this.f36446h = -9223372036854775807L;
                this.f36447i = -9223372036854775807L;
                this.f36441c = new n2.r();
                break;
            default:
                this.f36440b = new n2.b0(0L);
                this.f36445g = -9223372036854775807L;
                this.f36446h = -9223372036854775807L;
                this.f36447i = -9223372036854775807L;
                this.f36441c = new n2.r();
                break;
        }
    }

    public static int b(int i11, byte[] bArr) {
        return (bArr[i11 + 3] & MessagePack.Code.EXT_TIMESTAMP) | ((bArr[i11] & MessagePack.Code.EXT_TIMESTAMP) << 24) | ((bArr[i11 + 1] & MessagePack.Code.EXT_TIMESTAMP) << 16) | ((bArr[i11 + 2] & MessagePack.Code.EXT_TIMESTAMP) << 8);
    }

    public static long c(n2.r rVar) {
        int i11 = rVar.f29711b;
        if (rVar.a() < 9) {
            return -9223372036854775807L;
        }
        byte[] bArr = new byte[9];
        rVar.k(bArr, 0, 9);
        rVar.M(i11);
        byte b11 = bArr[0];
        if ((b11 & MessagePack.Code.BIN8) == 68) {
            byte b12 = bArr[2];
            if ((b12 & 4) == 4) {
                byte b13 = bArr[4];
                if ((b13 & 4) == 4 && (bArr[5] & 1) == 1 && (bArr[8] & 3) == 3) {
                    long j11 = b11;
                    long j12 = b12;
                    return ((j12 & 3) << 13) | ((j11 & 3) << 28) | (((56 & j11) >> 3) << 30) | ((((long) bArr[1]) & 255) << 20) | (((j12 & 248) >> 3) << 15) | ((((long) bArr[3]) & 255) << 5) | ((((long) b13) & 248) >> 3);
                }
            }
        }
        return -9223372036854775807L;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void a(j3.n nVar) {
        switch (this.f36439a) {
            case 0:
                byte[] bArr = n2.d0.f29649b;
                n2.r rVar = this.f36441c;
                rVar.getClass();
                rVar.K(bArr.length, bArr);
                this.f36442d = true;
                nVar.s();
                break;
            default:
                byte[] bArr2 = n2.d0.f29649b;
                n2.r rVar2 = this.f36441c;
                rVar2.getClass();
                rVar2.K(bArr2.length, bArr2);
                this.f36442d = true;
                nVar.s();
                break;
        }
    }
}
