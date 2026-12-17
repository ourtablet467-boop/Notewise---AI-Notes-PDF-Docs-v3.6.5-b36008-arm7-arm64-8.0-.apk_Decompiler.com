package l3;

import j3.a0;
import j3.g0;
import j3.y;
import java.math.RoundingMode;
import n2.d0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f27075a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g0 f27076b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f27077c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f27078d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f27079e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f27080f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f27081g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f27082h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f27083i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f27084j;
    public int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f27085l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long[] f27086m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int[] f27087n;

    public e(int i11, d dVar, g0 g0Var) {
        int i12 = dVar.f27072d;
        this.f27075a = dVar;
        int iA = dVar.a();
        boolean z5 = true;
        if (iA != 1 && iA != 2) {
            z5 = false;
        }
        tc.b.e(z5);
        int i13 = (((i11 % 10) + 48) << 8) | ((i11 / 10) + 48);
        this.f27077c = (iA == 2 ? 1667497984 : 1651965952) | i13;
        long j11 = ((long) dVar.f27070b) * 1000000;
        long j12 = dVar.f27071c;
        String str = d0.f29648a;
        this.f27079e = d0.R(i12, j11, j12, RoundingMode.DOWN);
        this.f27076b = g0Var;
        this.f27078d = iA == 2 ? i13 | 1650720768 : -1;
        this.f27085l = -1L;
        this.f27086m = new long[512];
        this.f27087n = new int[512];
        this.f27080f = i12;
    }

    public final a0 a(int i11) {
        return new a0(((this.f27079e * ((long) 1)) / ((long) this.f27080f)) * ((long) this.f27087n[i11]), this.f27086m[i11]);
    }

    public final y b(long j11) {
        if (this.k == 0) {
            a0 a0Var = new a0(0L, this.f27085l);
            return new y(a0Var, a0Var);
        }
        int i11 = (int) (j11 / ((this.f27079e * ((long) 1)) / ((long) this.f27080f)));
        int iD = d0.d(this.f27087n, i11, true, true);
        if (this.f27087n[iD] == i11) {
            a0 a0VarA = a(iD);
            return new y(a0VarA, a0VarA);
        }
        a0 a0VarA2 = a(iD);
        int i12 = iD + 1;
        return i12 < this.f27086m.length ? new y(a0VarA2, a(i12)) : new y(a0VarA2, a0VarA2);
    }
}
