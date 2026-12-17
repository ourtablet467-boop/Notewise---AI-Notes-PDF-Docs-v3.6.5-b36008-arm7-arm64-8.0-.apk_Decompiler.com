package s2;

import b3.b0;
import h3.p;
import java.util.HashMap;
import java.util.Random;
import k2.r0;
import k2.s0;
import k2.t0;
import kotlin.jvm.internal.LongCompanionObject;
import n2.d0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final p f38875h = new p(2);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Random f38876i = new Random();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public i f38880d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f38882f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s0 f38877a = new s0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final r0 f38878b = new r0();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f38879c = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public t0 f38881e = t0.f25646a;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f38883g = -1;

    public final void a(g gVar) {
        long j11 = gVar.f38870c;
        if (j11 != -1 && gVar.f38872e) {
            this.f38883g = j11;
        }
        this.f38882f = null;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x004c  */
    /* JADX WARN: Code duplicated, block: B:41:0x008f  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a1 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    public final g b(int i11, b0 b0Var) {
        long j11;
        long j12;
        long j13;
        HashMap map = this.f38879c;
        g gVar = null;
        long j14 = LongCompanionObject.MAX_VALUE;
        for (g gVar2 : map.values()) {
            long j15 = gVar2.f38870c;
            b0 b0Var2 = gVar2.f38871d;
            if (j15 == -1 && i11 == gVar2.f38869b && b0Var != null) {
                long j16 = b0Var.f2106d;
                h hVar = gVar2.f38874g;
                j11 = -1;
                g gVar3 = (g) hVar.f38879c.get(hVar.f38882f);
                if (gVar3 != null) {
                    j13 = gVar3.f38870c;
                    if (j13 == -1) {
                        j13 = hVar.f38883g + 1;
                    }
                } else {
                    j13 = hVar.f38883g + 1;
                }
                if (j16 >= j13) {
                    gVar2.f38870c = j16;
                }
            } else {
                j11 = -1;
            }
            if (b0Var != null) {
                long j17 = b0Var.f2106d;
                if (j17 != j11) {
                    if (b0Var2 == null) {
                        if (!b0Var.b() && j17 == gVar2.f38870c) {
                            j12 = gVar2.f38870c;
                            if (j12 != j11 || j12 < j14) {
                                gVar = gVar2;
                                j14 = j12;
                            } else if (j12 == j14) {
                                String str = d0.f29648a;
                                if (gVar.f38871d != null && b0Var2 != null) {
                                    gVar = gVar2;
                                }
                            }
                        }
                    } else if (j17 == b0Var2.f2106d && b0Var.f2104b == b0Var2.f2104b && b0Var.f2105c == b0Var2.f2105c) {
                        j12 = gVar2.f38870c;
                        if (j12 != j11) {
                        }
                        gVar = gVar2;
                        j14 = j12;
                    }
                }
            }
            if (i11 == gVar2.f38869b) {
                j12 = gVar2.f38870c;
                if (j12 != j11) {
                }
                gVar = gVar2;
                j14 = j12;
            }
        }
        if (gVar != null) {
            return gVar;
        }
        String str2 = (String) f38875h.get();
        g gVar4 = new g(this, str2, i11, b0Var);
        map.put(str2, gVar4);
        return gVar4;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final synchronized String c(t0 t0Var, b0 b0Var) {
        try {
        } catch (Throwable th2) {
            throw th2;
        }
        return b(t0Var.g(b0Var.f2103a, this.f38878b).f25574c, b0Var).f38868a;
    }

    public final void d(a aVar) {
        b0 b0Var;
        t0 t0Var = aVar.f38846b;
        int i11 = aVar.f38847c;
        b0 b0Var2 = aVar.f38848d;
        boolean zP = t0Var.p();
        HashMap map = this.f38879c;
        if (zP) {
            String str = this.f38882f;
            if (str != null) {
                g gVar = (g) map.get(str);
                gVar.getClass();
                a(gVar);
            }
        } else {
            g gVar2 = (g) map.get(this.f38882f);
            this.f38882f = b(i11, b0Var2).f38868a;
            e(aVar);
            if (b0Var2 != null) {
                long j11 = b0Var2.f2106d;
                if (b0Var2.b() && (gVar2 == null || gVar2.f38870c != j11 || (b0Var = gVar2.f38871d) == null || b0Var.f2104b != b0Var2.f2104b || b0Var.f2105c != b0Var2.f2105c)) {
                    b(i11, new b0(j11, b0Var2.f2103a));
                    this.f38880d.getClass();
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0046 A[Catch: all -> 0x007e, TRY_LEAVE, TryCatch #0 {all -> 0x007e, blocks: (B:4:0x0002, B:11:0x0018, B:13:0x001e, B:15:0x002a, B:17:0x003b, B:20:0x0046, B:29:0x0058, B:31:0x0069, B:33:0x0072, B:42:0x0082, B:44:0x0093, B:45:0x009a, B:47:0x00a2, B:49:0x00aa, B:51:0x00cb, B:52:0x0106, B:54:0x010c, B:55:0x0116, B:57:0x0124, B:59:0x012a), top: B:68:0x0002 }] */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final synchronized void e(a aVar) {
        long j11;
        try {
            this.f38880d.getClass();
            if (aVar.f38846b.p()) {
                return;
            }
            b0 b0Var = aVar.f38848d;
            if (b0Var != null) {
                long j12 = b0Var.f2106d;
                if (j12 != -1) {
                    g gVar = (g) this.f38879c.get(this.f38882f);
                    if (gVar != null) {
                        j11 = gVar.f38870c;
                        if (j11 == -1) {
                            j11 = this.f38883g + 1;
                        }
                    } else {
                        j11 = this.f38883g + 1;
                    }
                    if (j12 < j11) {
                        return;
                    }
                }
                g gVar2 = (g) this.f38879c.get(this.f38882f);
                if (gVar2 != null && gVar2.f38870c == -1 && gVar2.f38869b != aVar.f38847c) {
                    return;
                }
            }
            g gVarB = b(aVar.f38847c, aVar.f38848d);
            if (this.f38882f == null) {
                this.f38882f = gVarB.f38868a;
            }
            b0 b0Var2 = aVar.f38848d;
            if (b0Var2 != null && b0Var2.b()) {
                b0 b0Var3 = aVar.f38848d;
                g gVarB2 = b(aVar.f38847c, new b0(b0Var3.f2103a, b0Var3.f2106d, b0Var3.f2104b));
                if (!gVarB2.f38872e) {
                    gVarB2.f38872e = true;
                    aVar.f38846b.g(aVar.f38848d.f2103a, this.f38878b);
                    this.f38878b.d(aVar.f38848d.f2104b);
                    Math.max(0L, d0.W(0L) + d0.W(this.f38878b.f25576e));
                    this.f38880d.getClass();
                }
            }
            if (!gVarB.f38872e) {
                gVarB.f38872e = true;
                this.f38880d.getClass();
            }
            if (gVarB.f38868a.equals(this.f38882f) && !gVarB.f38873f) {
                gVarB.f38873f = true;
                this.f38880d.l(aVar, gVarB.f38868a);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
