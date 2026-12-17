package e4;

import j3.n;
import java.io.EOFException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import n2.r;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f17724a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f17725b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f17726c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f17727d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f17728e;

    public e() {
        this.f17727d = new f();
        this.f17728e = new r(0, new byte[65025]);
        this.f17725b = -1;
    }

    public int a(int i11) {
        int i12;
        int i13 = 0;
        this.f17726c = 0;
        do {
            int i14 = this.f17726c;
            int i15 = i11 + i14;
            f fVar = (f) this.f17727d;
            if (i15 >= fVar.f17731c) {
                break;
            }
            int[] iArr = fVar.f17734f;
            this.f17726c = i14 + 1;
            i12 = iArr[i15];
            i13 += i12;
        } while (i12 == 255);
        return i13;
    }

    public boolean b(n nVar) {
        int i11;
        f fVar = (f) this.f17727d;
        r rVar = (r) this.f17728e;
        tc.b.q(nVar != null);
        if (this.f17724a) {
            this.f17724a = false;
            rVar.J(0);
        }
        while (!this.f17724a) {
            if (this.f17725b < 0) {
                if (fVar.b(nVar, -1L)) {
                    if (!fVar.a(nVar, true)) {
                        return false;
                    }
                    int iA = fVar.f17732d;
                    if ((fVar.f17729a & 1) == 1 && rVar.f29712c == 0) {
                        iA += a(0);
                        i11 = this.f17726c;
                    } else {
                        i11 = 0;
                    }
                    try {
                        nVar.t(iA);
                        this.f17725b = i11;
                    } catch (EOFException unused) {
                    }
                }
                return false;
            }
            int iA2 = a(this.f17725b);
            int i12 = this.f17725b + this.f17726c;
            if (iA2 > 0) {
                rVar.c(rVar.f29712c + iA2);
                try {
                    nVar.readFully(rVar.f29710a, rVar.f29712c, iA2);
                    rVar.L(rVar.f29712c + iA2);
                    this.f17724a = fVar.f17734f[i12 + (-1)] != 255;
                } catch (EOFException unused2) {
                    return false;
                }
            }
            if (i12 == fVar.f17731c) {
                i12 = -1;
            }
            this.f17725b = i12;
        }
        return true;
    }

    public e(e eVar) {
        m1.f fVar = (m1.f) eVar.f17727d;
        m1.f fVar2 = new m1.f();
        fVar2.f28232a = fVar.f28232a;
        this.f17727d = fVar2;
        this.f17724a = eVar.f17724a;
        this.f17725b = eVar.f17725b;
        this.f17726c = eVar.f17726c;
        ExecutorService executorService = (ExecutorService) eVar.f17728e;
        this.f17728e = executorService == null ? Executors.newCachedThreadPool() : executorService;
    }

    public e(m1.f fVar) {
        this.f17725b = 2;
        this.f17726c = 2;
        this.f17727d = fVar;
    }
}
