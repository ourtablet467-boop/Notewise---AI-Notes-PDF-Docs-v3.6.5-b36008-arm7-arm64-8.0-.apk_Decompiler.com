package e4;

import androidx.media3.common.ParserException;
import j3.n;
import java.io.EOFException;
import n2.r;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f17729a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f17730b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f17731c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f17732d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f17733e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int[] f17734f = new int[255];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final r f17735g = new r(255);

    /* JADX WARN: Unreachable blocks removed: 3, instructions: 3 */
    public final boolean a(n nVar, boolean z5) throws ParserException, EOFException {
        boolean zH;
        boolean zH2;
        this.f17729a = 0;
        this.f17730b = 0L;
        this.f17731c = 0;
        this.f17732d = 0;
        this.f17733e = 0;
        r rVar = this.f17735g;
        rVar.J(27);
        try {
            zH = nVar.h(rVar.f29710a, 0, 27, z5);
        } catch (EOFException e10) {
            if (!z5) {
                throw e10;
            }
            zH = false;
        }
        if (zH && rVar.B() == 1332176723) {
            if (rVar.z() == 0) {
                this.f17729a = rVar.z();
                this.f17730b = rVar.p();
                rVar.q();
                rVar.q();
                rVar.q();
                int iZ = rVar.z();
                this.f17731c = iZ;
                this.f17732d = iZ + 27;
                rVar.J(iZ);
                try {
                    zH2 = nVar.h(rVar.f29710a, 0, this.f17731c, z5);
                } catch (EOFException e11) {
                    if (!z5) {
                        throw e11;
                    }
                    zH2 = false;
                }
                if (zH2) {
                    for (int i11 = 0; i11 < this.f17731c; i11++) {
                        int iZ2 = rVar.z();
                        this.f17734f[i11] = iZ2;
                        this.f17733e += iZ2;
                    }
                    return true;
                }
            } else if (!z5) {
                throw ParserException.c("unsupported bit stream revision");
            }
        }
        return false;
    }

    public final boolean b(n nVar, long j11) {
        boolean zH;
        tc.b.e(nVar.getPosition() == nVar.k());
        r rVar = this.f17735g;
        rVar.J(4);
        while (true) {
            if (j11 != -1 && nVar.getPosition() + 4 >= j11) {
                break;
            }
            try {
                zH = nVar.h(rVar.f29710a, 0, 4, true);
            } catch (EOFException unused) {
                zH = false;
            }
            if (!zH) {
                break;
            }
            rVar.M(0);
            if (rVar.B() == 1332176723) {
                nVar.s();
                return true;
            }
            nVar.t(1);
        }
        do {
            if (j11 != -1 && nVar.getPosition() >= j11) {
                break;
            }
        } while (nVar.n(1) != -1);
        return false;
    }
}
