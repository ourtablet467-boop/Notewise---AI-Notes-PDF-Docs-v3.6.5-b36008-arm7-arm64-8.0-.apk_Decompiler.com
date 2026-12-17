package e3;

import android.os.SystemClock;
import java.util.Arrays;
import java.util.List;
import k2.t;
import k2.u0;
import n2.d0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class c implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u0 f17612a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f17613b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int[] f17614c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final t[] f17615d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long[] f17616e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f17617f;

    public c(u0 u0Var, int[] iArr) {
        tc.b.q(iArr.length > 0);
        u0Var.getClass();
        t[] tVarArr = u0Var.f25652d;
        this.f17612a = u0Var;
        int length = iArr.length;
        this.f17613b = length;
        this.f17615d = new t[length];
        for (int i11 = 0; i11 < iArr.length; i11++) {
            this.f17615d[i11] = tVarArr[iArr[i11]];
        }
        Arrays.sort(this.f17615d, new bt.p(2));
        this.f17614c = new int[this.f17613b];
        int i12 = 0;
        while (true) {
            int i13 = this.f17613b;
            if (i12 >= i13) {
                this.f17616e = new long[i13];
                return;
            }
            int[] iArr2 = this.f17614c;
            t tVar = this.f17615d[i12];
            int i14 = 0;
            while (true) {
                if (i14 >= tVarArr.length) {
                    i14 = -1;
                    break;
                } else if (tVar == tVarArr[i14]) {
                    break;
                } else {
                    i14++;
                }
            }
            iArr2[i12] = i14;
            i12++;
        }
    }

    @Override // e3.p
    public final boolean b(int i11, long j11) {
        return this.f17616e[i11] > j11;
    }

    @Override // e3.p
    public final u0 c() {
        return this.f17612a;
    }

    @Override // e3.p
    public final void e(boolean z5) {
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            c cVar = (c) obj;
            if (this.f17612a.equals(cVar.f17612a) && Arrays.equals(this.f17614c, cVar.f17614c)) {
                return true;
            }
        }
        return false;
    }

    @Override // e3.p
    public final t f(int i11) {
        return this.f17615d[i11];
    }

    @Override // e3.p
    public void g() {
    }

    @Override // e3.p
    public final int h(int i11) {
        return this.f17614c[i11];
    }

    public final int hashCode() {
        if (this.f17617f == 0) {
            this.f17617f = Arrays.hashCode(this.f17614c) + (System.identityHashCode(this.f17612a) * 31);
        }
        return this.f17617f;
    }

    @Override // e3.p
    public int i(long j11, List list) {
        return list.size();
    }

    @Override // e3.p
    public void j() {
    }

    @Override // e3.p
    public final int l() {
        return this.f17614c[d()];
    }

    @Override // e3.p
    public final int length() {
        return this.f17614c.length;
    }

    @Override // e3.p
    public final int m(t tVar) {
        for (int i11 = 0; i11 < this.f17613b; i11++) {
            if (this.f17615d[i11] == tVar) {
                return i11;
            }
        }
        return -1;
    }

    @Override // e3.p
    public final t n() {
        return this.f17615d[d()];
    }

    @Override // e3.p
    public final boolean p(int i11, long j11) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean zB = b(i11, jElapsedRealtime);
        int i12 = 0;
        while (i12 < this.f17613b && !zB) {
            zB = (i12 == i11 || b(i12, jElapsedRealtime)) ? false : true;
            i12++;
        }
        if (!zB) {
            return false;
        }
        long[] jArr = this.f17616e;
        jArr[i11] = Math.max(jArr[i11], d0.a(jElapsedRealtime, j11));
        return true;
    }

    @Override // e3.p
    public void q(float f10) {
    }

    @Override // e3.p
    public final int u(int i11) {
        for (int i12 = 0; i12 < this.f17613b; i12++) {
            if (this.f17614c[i12] == i11) {
                return i12;
            }
        }
        return -1;
    }
}
