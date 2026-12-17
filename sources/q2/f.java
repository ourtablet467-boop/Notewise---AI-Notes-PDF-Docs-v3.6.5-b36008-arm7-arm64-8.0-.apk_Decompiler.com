package q2;

import androidx.media3.decoder.DecoderException;
import java.util.ArrayDeque;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class f implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g9.c f36114a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d[] f36118e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final e[] f36119f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f36120g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f36121h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public d f36122i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public DecoderException f36123j;
    public boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f36124l;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f36115b = new Object();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f36125m = -9223372036854775807L;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayDeque f36116c = new ArrayDeque();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayDeque f36117d = new ArrayDeque();

    public f(d[] dVarArr, e[] eVarArr) {
        this.f36118e = dVarArr;
        this.f36120g = dVarArr.length;
        for (int i11 = 0; i11 < this.f36120g; i11++) {
            this.f36118e[i11] = f();
        }
        this.f36119f = eVarArr;
        this.f36121h = eVarArr.length;
        for (int i12 = 0; i12 < this.f36121h; i12++) {
            this.f36119f[i12] = g();
        }
        g9.c cVar = new g9.c(this);
        this.f36114a = cVar;
        cVar.start();
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // q2.c
    public final void a(long j11) {
        synchronized (this.f36115b) {
            try {
                tc.b.q(this.f36120g == this.f36118e.length || this.k);
                this.f36125m = j11;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // q2.c
    public final Object d() {
        d dVar;
        synchronized (this.f36115b) {
            try {
                DecoderException decoderException = this.f36123j;
                if (decoderException != null) {
                    throw decoderException;
                }
                tc.b.q(this.f36122i == null);
                int i11 = this.f36120g;
                if (i11 == 0) {
                    dVar = null;
                } else {
                    d[] dVarArr = this.f36118e;
                    int i12 = i11 - 1;
                    this.f36120g = i12;
                    dVar = dVarArr[i12];
                }
                this.f36122i = dVar;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return dVar;
    }

    public abstract d f();

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // q2.c
    public final void flush() {
        synchronized (this.f36115b) {
            try {
                this.k = true;
                d dVar = this.f36122i;
                if (dVar != null) {
                    dVar.s();
                    d[] dVarArr = this.f36118e;
                    int i11 = this.f36120g;
                    this.f36120g = i11 + 1;
                    dVarArr[i11] = dVar;
                    this.f36122i = null;
                }
                while (!this.f36116c.isEmpty()) {
                    d dVar2 = (d) this.f36116c.removeFirst();
                    dVar2.s();
                    d[] dVarArr2 = this.f36118e;
                    int i12 = this.f36120g;
                    this.f36120g = i12 + 1;
                    dVarArr2[i12] = dVar2;
                }
                while (!this.f36117d.isEmpty()) {
                    ((e) this.f36117d.removeFirst()).t();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public abstract e g();

    public abstract DecoderException h(Throwable th2);

    public abstract DecoderException i(d dVar, e eVar, boolean z5);

    /* JADX WARN: Unreachable blocks removed: 4, instructions: 4 */
    public final boolean j() {
        boolean z5;
        DecoderException decoderExceptionH;
        synchronized (this.f36115b) {
            while (!this.f36124l) {
                try {
                    if (!this.f36116c.isEmpty() && this.f36121h > 0) {
                        break;
                    }
                    this.f36115b.wait();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (this.f36124l) {
                return false;
            }
            d dVar = (d) this.f36116c.removeFirst();
            e[] eVarArr = this.f36119f;
            int i11 = this.f36121h - 1;
            this.f36121h = i11;
            e eVar = eVarArr[i11];
            boolean z11 = this.k;
            this.k = false;
            if (dVar.f(4)) {
                eVar.b(4);
            } else {
                eVar.f36112d = dVar.f36109h;
                if (dVar.f(134217728)) {
                    eVar.b(134217728);
                }
                long j11 = dVar.f36109h;
                synchronized (this.f36115b) {
                    try {
                        long j12 = this.f36125m;
                        z5 = j12 == -9223372036854775807L || j11 >= j12;
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
                if (!z5) {
                    eVar.f36113e = true;
                }
                try {
                    decoderExceptionH = i(dVar, eVar, z11);
                } catch (OutOfMemoryError e10) {
                    decoderExceptionH = h(e10);
                } catch (RuntimeException e11) {
                    decoderExceptionH = h(e11);
                }
                if (decoderExceptionH != null) {
                    synchronized (this.f36115b) {
                        this.f36123j = decoderExceptionH;
                    }
                    return false;
                }
            }
            synchronized (this.f36115b) {
                try {
                    if (this.k || eVar.f36113e) {
                        eVar.t();
                    } else {
                        this.f36117d.addLast(eVar);
                    }
                    dVar.s();
                    d[] dVarArr = this.f36118e;
                    int i12 = this.f36120g;
                    this.f36120g = i12 + 1;
                    dVarArr[i12] = dVar;
                } catch (Throwable th4) {
                    throw th4;
                }
            }
            return true;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // q2.c
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public final e c() {
        synchronized (this.f36115b) {
            try {
                DecoderException decoderException = this.f36123j;
                if (decoderException != null) {
                    throw decoderException;
                }
                if (this.f36117d.isEmpty()) {
                    return null;
                }
                return (e) this.f36117d.removeFirst();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // q2.c
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public final void e(d dVar) {
        synchronized (this.f36115b) {
            try {
                DecoderException decoderException = this.f36123j;
                if (decoderException != null) {
                    throw decoderException;
                }
                tc.b.e(dVar == this.f36122i);
                this.f36116c.addLast(dVar);
                if (!this.f36116c.isEmpty() && this.f36121h > 0) {
                    this.f36115b.notify();
                }
                this.f36122i = null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void m(e eVar) {
        synchronized (this.f36115b) {
            eVar.s();
            e[] eVarArr = this.f36119f;
            int i11 = this.f36121h;
            this.f36121h = i11 + 1;
            eVarArr[i11] = eVar;
            if (!this.f36116c.isEmpty() && this.f36121h > 0) {
                this.f36115b.notify();
            }
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // q2.c
    public final void release() {
        synchronized (this.f36115b) {
            try {
                this.f36124l = true;
                this.f36115b.notify();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        try {
            this.f36114a.join();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
    }
}
