package o3;

import j3.g;
import j3.h;
import j3.n;
import j3.q;
import j3.s;
import java.nio.ByteOrder;
import n2.r;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class b implements h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s f31446b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f31447c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final q f31448d = new q();

    public b(s sVar, int i11) {
        this.f31446b = sVar;
        this.f31447c = i11;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    public final long a(n nVar) {
        q qVar;
        s sVar;
        ?? A;
        int iP;
        while (true) {
            long jK = nVar.k();
            long length = nVar.getLength() - 6;
            qVar = this.f31448d;
            sVar = this.f31446b;
            if (jK >= length) {
                break;
            }
            long jK2 = nVar.k();
            r rVar = new r(17);
            int i11 = 0;
            nVar.v(rVar.f29710a, 0, 2);
            char cG = rVar.g(0, ByteOrder.BIG_ENDIAN);
            int i12 = this.f31447c;
            if (cG != i12) {
                nVar.s();
                nVar.l((int) (jK2 - nVar.getPosition()));
            } else {
                byte[] bArr = rVar.f29710a;
                int i13 = i11;
                while (i13 < 15 && (iP = nVar.p(bArr, 2 + i13, 15 - i13)) != -1) {
                    i13 += iP;
                }
                rVar.L(i13 + 2);
                nVar.s();
                nVar.l((int) (jK2 - nVar.getPosition()));
                A = j3.a.a(rVar, sVar, i12, qVar);
            }
            if (A != 0) {
                A = i11;
                break;
            }
            A = i11;
            nVar.l(1);
        }
        if (nVar.k() < nVar.getLength() - 6) {
            return qVar.f24637a;
        }
        nVar.l((int) (nVar.getLength() - nVar.k()));
        return sVar.f24650j;
    }

    @Override // j3.h
    public final g e(n nVar, long j11) {
        long position = nVar.getPosition();
        long jA = a(nVar);
        long jK = nVar.k();
        nVar.l(Math.max(6, this.f31446b.f24643c));
        long jA2 = a(nVar);
        long jK2 = nVar.k();
        if (jA > j11 || jA2 <= j11) {
            return jA2 <= j11 ? new g(jA2, jK2, -2) : new g(jA, position, -1);
        }
        return new g(-9223372036854775807L, jK, 0);
    }
}
