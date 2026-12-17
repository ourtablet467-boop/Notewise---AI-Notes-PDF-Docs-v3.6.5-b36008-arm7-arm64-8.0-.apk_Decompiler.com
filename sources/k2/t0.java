package k2;

import android.util.Pair;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final q0 f25646a = new q0();

    static {
        n2.d0.F(0);
        n2.d0.F(1);
        n2.d0.F(2);
    }

    public int a(boolean z5) {
        return p() ? -1 : 0;
    }

    public abstract int b(Object obj);

    public int c(boolean z5) {
        if (p()) {
            return -1;
        }
        return o() - 1;
    }

    public final int d(int i11, r0 r0Var, s0 s0Var, int i12, boolean z5) {
        int i13 = f(i11, r0Var, false).f25574c;
        if (m(i13, s0Var, 0L).f25619o != i11) {
            return i11 + 1;
        }
        int iE = e(i13, i12, z5);
        if (iE == -1) {
            return -1;
        }
        return m(iE, s0Var, 0L).f25618n;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public int e(int i11, int i12, boolean z5) {
        if (i12 == 0) {
            if (i11 == c(z5)) {
                return -1;
            }
            return i11 + 1;
        }
        if (i12 == 1) {
            return i11;
        }
        if (i12 == 2) {
            return i11 == c(z5) ? a(z5) : i11 + 1;
        }
        throw new IllegalStateException();
    }

    public boolean equals(Object obj) {
        int iC;
        if (this != obj) {
            if (obj instanceof t0) {
                t0 t0Var = (t0) obj;
                if (t0Var.o() == o() && t0Var.h() == h()) {
                    s0 s0Var = new s0();
                    r0 r0Var = new r0();
                    s0 s0Var2 = new s0();
                    r0 r0Var2 = new r0();
                    int i11 = 0;
                    while (true) {
                        if (i11 >= o()) {
                            int i12 = 0;
                            while (true) {
                                if (i12 >= h()) {
                                    int iA = a(true);
                                    if (iA != t0Var.a(true) || (iC = c(true)) != t0Var.c(true)) {
                                        break;
                                    }
                                    while (iA != iC) {
                                        int iE = e(iA, 0, true);
                                        if (iE != t0Var.e(iA, 0, true)) {
                                            break;
                                        }
                                        iA = iE;
                                    }
                                    break;
                                }
                                if (!f(i12, r0Var, true).equals(t0Var.f(i12, r0Var2, true))) {
                                    break;
                                }
                                i12++;
                            }
                        } else {
                            if (!m(i11, s0Var, 0L).equals(t0Var.m(i11, s0Var2, 0L))) {
                                break;
                            }
                            i11++;
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public abstract r0 f(int i11, r0 r0Var, boolean z5);

    public r0 g(Object obj, r0 r0Var) {
        return f(b(obj), r0Var, true);
    }

    public abstract int h();

    public int hashCode() {
        s0 s0Var = new s0();
        r0 r0Var = new r0();
        int iO = o() + 217;
        for (int i11 = 0; i11 < o(); i11++) {
            iO = (iO * 31) + m(i11, s0Var, 0L).hashCode();
        }
        int iH = h() + (iO * 31);
        for (int i12 = 0; i12 < h(); i12++) {
            iH = (iH * 31) + f(i12, r0Var, true).hashCode();
        }
        int iA = a(true);
        while (true) {
            int i13 = iA;
            if (i13 == -1) {
                return iH;
            }
            iH = (iH * 31) + i13;
            iA = e(i13, 0, true);
        }
    }

    public final Pair i(s0 s0Var, r0 r0Var, int i11, long j11) {
        Pair pairJ = j(s0Var, r0Var, i11, j11, 0L);
        pairJ.getClass();
        return pairJ;
    }

    public final Pair j(s0 s0Var, r0 r0Var, int i11, long j11, long j12) {
        tc.b.h(i11, o());
        m(i11, s0Var, j12);
        if (j11 == -9223372036854775807L) {
            j11 = s0Var.f25616l;
            if (j11 == -9223372036854775807L) {
                return null;
            }
        }
        int i12 = s0Var.f25618n;
        f(i12, r0Var, false);
        while (i12 < s0Var.f25619o && r0Var.f25576e != j11) {
            int i13 = i12 + 1;
            if (f(i13, r0Var, false).f25576e > j11) {
                break;
            }
            i12 = i13;
        }
        f(i12, r0Var, true);
        long jMin = j11 - r0Var.f25576e;
        long j13 = r0Var.f25575d;
        if (j13 != -9223372036854775807L) {
            jMin = Math.min(jMin, j13 - 1);
        }
        long jMax = Math.max(0L, jMin);
        Object obj = r0Var.f25573b;
        obj.getClass();
        return Pair.create(obj, Long.valueOf(jMax));
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public int k(int i11, int i12, boolean z5) {
        if (i12 == 0) {
            if (i11 == a(z5)) {
                return -1;
            }
            return i11 - 1;
        }
        if (i12 == 1) {
            return i11;
        }
        if (i12 == 2) {
            return i11 == a(z5) ? c(z5) : i11 - 1;
        }
        throw new IllegalStateException();
    }

    public abstract Object l(int i11);

    public abstract s0 m(int i11, s0 s0Var, long j11);

    public final void n(int i11, s0 s0Var) {
        m(i11, s0Var, 0L);
    }

    public abstract int o();

    public final boolean p() {
        return o() == 0;
    }
}
