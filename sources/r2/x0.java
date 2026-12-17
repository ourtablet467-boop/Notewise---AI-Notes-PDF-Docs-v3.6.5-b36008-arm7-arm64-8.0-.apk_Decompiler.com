package r2;

import android.os.SystemClock;
import androidx.media3.exoplayer.ExoPlaybackException;
import b3.m1;
import java.util.List;
import uc.w3;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class x0 {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final b3.b0 f37524u = new b3.b0(new Object());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k2.t0 f37525a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b3.b0 f37526b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f37527c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f37528d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f37529e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ExoPlaybackException f37530f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f37531g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final m1 f37532h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final e3.s f37533i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final List f37534j;
    public final b3.b0 k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f37535l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f37536m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f37537n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final k2.j0 f37538o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f37539p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public volatile long f37540q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public volatile long f37541r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public volatile long f37542s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public volatile long f37543t;

    public x0(k2.t0 t0Var, b3.b0 b0Var, long j11, long j12, int i11, ExoPlaybackException exoPlaybackException, boolean z5, m1 m1Var, e3.s sVar, List list, b3.b0 b0Var2, boolean z11, int i12, int i13, k2.j0 j0Var, long j13, long j14, long j15, long j16, boolean z12) {
        this.f37525a = t0Var;
        this.f37526b = b0Var;
        this.f37527c = j11;
        this.f37528d = j12;
        this.f37529e = i11;
        this.f37530f = exoPlaybackException;
        this.f37531g = z5;
        this.f37532h = m1Var;
        this.f37533i = sVar;
        this.f37534j = list;
        this.k = b0Var2;
        this.f37535l = z11;
        this.f37536m = i12;
        this.f37537n = i13;
        this.f37538o = j0Var;
        this.f37540q = j13;
        this.f37541r = j14;
        this.f37542s = j15;
        this.f37543t = j16;
        this.f37539p = z12;
    }

    public static x0 k(e3.s sVar) {
        k2.q0 q0Var = k2.t0.f25646a;
        m1 m1Var = m1.f2236d;
        w3 w3Var = w3.f41348e;
        k2.j0 j0Var = k2.j0.f25539d;
        b3.b0 b0Var = f37524u;
        return new x0(q0Var, b0Var, -9223372036854775807L, 0L, 1, null, false, m1Var, sVar, w3Var, b0Var, false, 1, 0, j0Var, 0L, 0L, 0L, 0L, false);
    }

    public final x0 a() {
        return new x0(this.f37525a, this.f37526b, this.f37527c, this.f37528d, this.f37529e, this.f37530f, this.f37531g, this.f37532h, this.f37533i, this.f37534j, this.k, this.f37535l, this.f37536m, this.f37537n, this.f37538o, this.f37540q, this.f37541r, l(), SystemClock.elapsedRealtime(), this.f37539p);
    }

    public final x0 b(boolean z5) {
        return new x0(this.f37525a, this.f37526b, this.f37527c, this.f37528d, this.f37529e, this.f37530f, z5, this.f37532h, this.f37533i, this.f37534j, this.k, this.f37535l, this.f37536m, this.f37537n, this.f37538o, this.f37540q, this.f37541r, this.f37542s, this.f37543t, this.f37539p);
    }

    public final x0 c(b3.b0 b0Var) {
        return new x0(this.f37525a, this.f37526b, this.f37527c, this.f37528d, this.f37529e, this.f37530f, this.f37531g, this.f37532h, this.f37533i, this.f37534j, b0Var, this.f37535l, this.f37536m, this.f37537n, this.f37538o, this.f37540q, this.f37541r, this.f37542s, this.f37543t, this.f37539p);
    }

    public final x0 d(b3.b0 b0Var, long j11, long j12, long j13, long j14, m1 m1Var, e3.s sVar, List list) {
        return new x0(this.f37525a, b0Var, j12, j13, this.f37529e, this.f37530f, this.f37531g, m1Var, sVar, list, this.k, this.f37535l, this.f37536m, this.f37537n, this.f37538o, this.f37540q, j14, j11, SystemClock.elapsedRealtime(), this.f37539p);
    }

    public final x0 e(int i11, int i12, boolean z5) {
        return new x0(this.f37525a, this.f37526b, this.f37527c, this.f37528d, this.f37529e, this.f37530f, this.f37531g, this.f37532h, this.f37533i, this.f37534j, this.k, z5, i11, i12, this.f37538o, this.f37540q, this.f37541r, this.f37542s, this.f37543t, this.f37539p);
    }

    public final x0 f(ExoPlaybackException exoPlaybackException) {
        return new x0(this.f37525a, this.f37526b, this.f37527c, this.f37528d, this.f37529e, exoPlaybackException, this.f37531g, this.f37532h, this.f37533i, this.f37534j, this.k, this.f37535l, this.f37536m, this.f37537n, this.f37538o, this.f37540q, this.f37541r, this.f37542s, this.f37543t, this.f37539p);
    }

    public final x0 g(k2.j0 j0Var) {
        return new x0(this.f37525a, this.f37526b, this.f37527c, this.f37528d, this.f37529e, this.f37530f, this.f37531g, this.f37532h, this.f37533i, this.f37534j, this.k, this.f37535l, this.f37536m, this.f37537n, j0Var, this.f37540q, this.f37541r, this.f37542s, this.f37543t, this.f37539p);
    }

    public final x0 h(int i11) {
        return new x0(this.f37525a, this.f37526b, this.f37527c, this.f37528d, i11, this.f37530f, this.f37531g, this.f37532h, this.f37533i, this.f37534j, this.k, this.f37535l, this.f37536m, this.f37537n, this.f37538o, this.f37540q, this.f37541r, this.f37542s, this.f37543t, this.f37539p);
    }

    public final x0 i(boolean z5) {
        return new x0(this.f37525a, this.f37526b, this.f37527c, this.f37528d, this.f37529e, this.f37530f, this.f37531g, this.f37532h, this.f37533i, this.f37534j, this.k, this.f37535l, this.f37536m, this.f37537n, this.f37538o, this.f37540q, this.f37541r, this.f37542s, this.f37543t, z5);
    }

    public final x0 j(k2.t0 t0Var) {
        return new x0(t0Var, this.f37526b, this.f37527c, this.f37528d, this.f37529e, this.f37530f, this.f37531g, this.f37532h, this.f37533i, this.f37534j, this.k, this.f37535l, this.f37536m, this.f37537n, this.f37538o, this.f37540q, this.f37541r, this.f37542s, this.f37543t, this.f37539p);
    }

    public final long l() {
        long j11;
        long j12;
        if (!m()) {
            return this.f37542s;
        }
        do {
            j11 = this.f37543t;
            j12 = this.f37542s;
        } while (j11 != this.f37543t);
        return n2.d0.K(n2.d0.W(j12) + ((long) ((SystemClock.elapsedRealtime() - j11) * this.f37538o.f25540a)));
    }

    public final boolean m() {
        return this.f37529e == 3 && this.f37535l && this.f37537n == 0;
    }
}
