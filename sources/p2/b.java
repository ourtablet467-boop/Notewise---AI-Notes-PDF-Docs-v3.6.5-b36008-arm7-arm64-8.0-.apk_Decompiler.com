package p2;

import android.os.SystemClock;
import java.util.ArrayList;
import n2.d0;
import uc.f1;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class b implements f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f34097b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f34098c = new ArrayList(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f34099d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public h f34100e;

    public b(boolean z5) {
        this.f34097b = z5;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void a(int i11) {
        h hVar = this.f34100e;
        String str = d0.f29648a;
        for (int i12 = 0; i12 < this.f34099d; i12++) {
            p pVar = (p) this.f34098c.get(i12);
            boolean z5 = this.f34097b;
            f3.g gVar = (f3.g) pVar;
            synchronized (gVar) {
                try {
                    f1 f1Var = f3.g.f18933p;
                    if (z5 && (hVar.f34123h & 8) != 8) {
                        gVar.f18948i += (long) i11;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void b() {
        h hVar = this.f34100e;
        String str = d0.f29648a;
        for (int i11 = 0; i11 < this.f34099d; i11++) {
            p pVar = (p) this.f34098c.get(i11);
            boolean z5 = this.f34097b;
            f3.g gVar = (f3.g) pVar;
            synchronized (gVar) {
                try {
                    f1 f1Var = f3.g.f18933p;
                    if (z5 && (hVar.f34123h & 8) != 8) {
                        tc.b.q(gVar.f18946g > 0);
                        gVar.f18943d.getClass();
                        long jElapsedRealtime = SystemClock.elapsedRealtime();
                        int i12 = (int) (jElapsedRealtime - gVar.f18947h);
                        gVar.f18949j += (long) i12;
                        long j11 = gVar.k;
                        long j12 = gVar.f18948i;
                        gVar.k = j11 + j12;
                        if (i12 > 0) {
                            gVar.f18945f.a((int) Math.sqrt(j12), (j12 * 8000.0f) / i12);
                            if (gVar.f18949j >= 2000 || gVar.k >= 524288) {
                                gVar.f18950l = (long) gVar.f18945f.b();
                            }
                            gVar.b(gVar.f18948i, gVar.f18950l, i12);
                            gVar.f18947h = jElapsedRealtime;
                            gVar.f18948i = 0L;
                        }
                        gVar.f18946g--;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        this.f34100e = null;
    }

    @Override // p2.f
    public final void d(p pVar) {
        pVar.getClass();
        ArrayList arrayList = this.f34098c;
        if (!arrayList.contains(pVar)) {
            arrayList.add(pVar);
            this.f34099d++;
        }
    }

    public final void f() {
        for (int i11 = 0; i11 < this.f34099d; i11++) {
            ((p) this.f34098c.get(i11)).getClass();
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void g(h hVar) {
        this.f34100e = hVar;
        for (int i11 = 0; i11 < this.f34099d; i11++) {
            p pVar = (p) this.f34098c.get(i11);
            boolean z5 = this.f34097b;
            f3.g gVar = (f3.g) pVar;
            synchronized (gVar) {
                try {
                    f1 f1Var = f3.g.f18933p;
                    if (z5 && (hVar.f34123h & 8) != 8) {
                        if (gVar.f18946g == 0) {
                            gVar.f18943d.getClass();
                            gVar.f18947h = SystemClock.elapsedRealtime();
                        }
                        gVar.f18946g++;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }
}
