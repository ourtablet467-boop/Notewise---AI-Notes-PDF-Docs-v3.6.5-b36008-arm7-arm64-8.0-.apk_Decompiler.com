package b4;

import j3.n;
import org.msgpack.core.MessagePack;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final long[] f2459d = {128, 64, 32, 16, 8, 4, 2, 1};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f2460a = new byte[8];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2461b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2462c;

    public static long a(int i11, byte[] bArr, boolean z5) {
        long j11 = ((long) bArr[0]) & 255;
        if (z5) {
            j11 &= ~f2459d[i11 - 1];
        }
        for (int i12 = 1; i12 < i11; i12++) {
            j11 = (j11 << 8) | (((long) bArr[i12]) & 255);
        }
        return j11;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final long b(n nVar, boolean z5, boolean z11, int i11) {
        int i12;
        int i13 = this.f2461b;
        byte[] bArr = this.f2460a;
        if (i13 == 0) {
            if (!nVar.c(bArr, 0, 1, z5)) {
                return -1L;
            }
            int i14 = bArr[0] & MessagePack.Code.EXT_TIMESTAMP;
            int i15 = 0;
            while (true) {
                if (i15 >= 8) {
                    i12 = -1;
                    break;
                }
                if ((f2459d[i15] & ((long) i14)) != 0) {
                    i12 = i15 + 1;
                    break;
                }
                i15++;
            }
            this.f2462c = i12;
            if (i12 == -1) {
                throw new IllegalStateException("No valid varint length mask found");
            }
            this.f2461b = 1;
        }
        int i16 = this.f2462c;
        if (i16 > i11) {
            this.f2461b = 0;
            return -2L;
        }
        if (i16 != 1) {
            nVar.readFully(bArr, 1, i16 - 1);
        }
        this.f2461b = 0;
        return a(this.f2462c, bArr, z11);
    }
}
