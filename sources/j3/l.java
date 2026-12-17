package j3;

import com.huawei.hms.network.embedded.p9;
import java.io.EOFException;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class l implements g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f24635a = new byte[p9.b.k];

    @Override // j3.g0
    public final void a(long j11, int i11, int i12, int i13, f0 f0Var) {
    }

    @Override // j3.g0
    public final void c(k2.t tVar) {
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // j3.g0
    public final int e(k2.k kVar, int i11, boolean z5) throws EOFException {
        byte[] bArr = this.f24635a;
        int i12 = kVar.read(bArr, 0, Math.min(bArr.length, i11));
        if (i12 != -1) {
            return i12;
        }
        if (z5) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // j3.g0
    public final void g(n2.r rVar, int i11, int i12) {
        rVar.N(i11);
    }
}
