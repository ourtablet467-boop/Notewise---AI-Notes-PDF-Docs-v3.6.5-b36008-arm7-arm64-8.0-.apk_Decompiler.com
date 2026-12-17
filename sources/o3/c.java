package o3;

import j3.e;
import j3.f;
import j3.g;
import j3.h;
import j3.n;
import j3.q;
import org.msgpack.core.MessagePack;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j3.d f31449a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h f31450b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public e f31451c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f31452d;

    public c(f fVar, h hVar, long j11, long j12, long j13, long j14, long j15, int i11) {
        this.f31450b = hVar;
        this.f31452d = i11;
        this.f31449a = new j3.d(fVar, j11, j12, j13, j14, j15);
    }

    public static int a(int i11, byte[] bArr) {
        return (bArr[i11 + 3] & MessagePack.Code.EXT_TIMESTAMP) | ((bArr[i11] & MessagePack.Code.EXT_TIMESTAMP) << 24) | ((bArr[i11 + 1] & MessagePack.Code.EXT_TIMESTAMP) << 16) | ((bArr[i11 + 2] & MessagePack.Code.EXT_TIMESTAMP) << 8);
    }

    public static int c(n nVar, long j11, q qVar) {
        if (j11 == nVar.getPosition()) {
            return 0;
        }
        qVar.f24637a = j11;
        return 1;
    }

    public final int b(n nVar, q qVar) {
        while (true) {
            e eVar = this.f31451c;
            eVar.getClass();
            long j11 = eVar.f24591f;
            long j12 = eVar.f24592g;
            long j13 = eVar.f24593h;
            long j14 = j12 - j11;
            long j15 = this.f31452d;
            h hVar = this.f31450b;
            if (j14 <= j15) {
                this.f31451c = null;
                hVar.d();
                return c(nVar, j11, qVar);
            }
            long position = j13 - nVar.getPosition();
            if (position < 0 || position > 262144) {
                return c(nVar, j13, qVar);
            }
            nVar.t((int) position);
            nVar.s();
            g gVarE = hVar.e(nVar, eVar.f24587b);
            int i11 = gVarE.f24601a;
            long j16 = gVarE.f24602b;
            long j17 = gVarE.f24603c;
            if (i11 == -3) {
                this.f31451c = null;
                hVar.d();
                return c(nVar, j13, qVar);
            }
            if (i11 == -2) {
                eVar.f24589d = j16;
                eVar.f24591f = j17;
                eVar.f24593h = e.a(eVar.f24587b, j16, eVar.f24590e, j17, eVar.f24592g, eVar.f24588c);
            } else {
                if (i11 != -1) {
                    if (i11 != 0) {
                        throw new IllegalStateException("Invalid case");
                    }
                    long position2 = j17 - nVar.getPosition();
                    if (position2 >= 0 && position2 <= 262144) {
                        nVar.t((int) position2);
                    }
                    this.f31451c = null;
                    hVar.d();
                    return c(nVar, j17, qVar);
                }
                eVar.f24590e = j16;
                eVar.f24592g = j17;
                eVar.f24593h = e.a(eVar.f24587b, eVar.f24589d, j16, eVar.f24591f, j17, eVar.f24588c);
            }
        }
    }

    public final void d(long j11) {
        e eVar = this.f31451c;
        if (eVar == null || eVar.f24586a != j11) {
            j3.d dVar = this.f31449a;
            this.f31451c = new e(j11, dVar.f24580a.h(j11), dVar.f24582c, dVar.f24583d, dVar.f24584e, dVar.f24585f);
        }
    }
}
