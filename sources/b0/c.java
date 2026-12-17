package b0;

import c0.n;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1958b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f1959c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d f1960d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f1961e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public c f1962f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public z.e f1965i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public HashSet f1957a = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f1963g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f1964h = IntCompanionObject.MIN_VALUE;

    public c(d dVar, int i11) {
        this.f1960d = dVar;
        this.f1961e = i11;
    }

    public final void a(c cVar, int i11) {
        b(cVar, i11, IntCompanionObject.MIN_VALUE, false);
    }

    public final boolean b(c cVar, int i11, int i12, boolean z5) {
        if (cVar == null) {
            j();
            return true;
        }
        if (!z5 && !i(cVar)) {
            return false;
        }
        this.f1962f = cVar;
        if (cVar.f1957a == null) {
            cVar.f1957a = new HashSet();
        }
        HashSet hashSet = this.f1962f.f1957a;
        if (hashSet != null) {
            hashSet.add(this);
        }
        this.f1963g = i11;
        this.f1964h = i12;
        return true;
    }

    public final void c(int i11, n nVar, ArrayList arrayList) {
        HashSet hashSet = this.f1957a;
        if (hashSet != null) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                c0.h.b(((c) it.next()).f1960d, i11, arrayList, nVar);
            }
        }
    }

    public final int d() {
        if (this.f1959c) {
            return this.f1958b;
        }
        return 0;
    }

    public final int e() {
        c cVar;
        if (this.f1960d.f1979g0 == 8) {
            return 0;
        }
        int i11 = this.f1964h;
        return (i11 == Integer.MIN_VALUE || (cVar = this.f1962f) == null || cVar.f1960d.f1979g0 != 8) ? this.f1963g : i11;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public final c f() {
        int i11 = this.f1961e;
        int iE = z.d.e(i11);
        d dVar = this.f1960d;
        switch (iE) {
            case 0:
            case 5:
            case 6:
            case 7:
            case 8:
                return null;
            case 1:
                return dVar.K;
            case 2:
                return dVar.L;
            case 3:
                return dVar.I;
            case 4:
                return dVar.J;
            default:
                throw new AssertionError(a2.b.t(i11));
        }
    }

    public final boolean g() {
        HashSet hashSet = this.f1957a;
        if (hashSet == null) {
            return false;
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            if (((c) it.next()).f().h()) {
                return true;
            }
        }
        return false;
    }

    public final boolean h() {
        return this.f1962f != null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final boolean i(c cVar) {
        if (cVar != null) {
            d dVar = cVar.f1960d;
            int i11 = cVar.f1961e;
            int i12 = this.f1961e;
            if (i11 == i12) {
                if (i12 == 6 && (!dVar.E || !this.f1960d.E)) {
                }
                return true;
            }
            switch (z.d.e(i12)) {
                case 0:
                case 7:
                case 8:
                    break;
                case 1:
                case 3:
                    boolean z5 = i11 == 2 || i11 == 4;
                    if (!(dVar instanceof h)) {
                        return z5;
                    }
                    if (!z5) {
                        if (i11 == 8) {
                        }
                        break;
                    }
                    return true;
                case 2:
                case 4:
                    boolean z11 = i11 == 3 || i11 == 5;
                    if (!(dVar instanceof h)) {
                        return z11;
                    }
                    if (z11 || i11 == 9) {
                        return true;
                    }
                    break;
                    break;
                case 5:
                    if (i11 == 2 || i11 == 4) {
                        break;
                    }
                    return true;
                case 6:
                    if (i11 != 6 && i11 != 8 && i11 != 9) {
                        return true;
                    }
                    break;
                default:
                    throw new AssertionError(a2.b.t(i12));
            }
        }
        return false;
    }

    public final void j() {
        HashSet hashSet;
        c cVar = this.f1962f;
        if (cVar != null && (hashSet = cVar.f1957a) != null) {
            hashSet.remove(this);
            if (this.f1962f.f1957a.size() == 0) {
                this.f1962f.f1957a = null;
            }
        }
        this.f1957a = null;
        this.f1962f = null;
        this.f1963g = 0;
        this.f1964h = IntCompanionObject.MIN_VALUE;
        this.f1959c = false;
        this.f1958b = 0;
    }

    public final void k() {
        z.e eVar = this.f1965i;
        if (eVar == null) {
            this.f1965i = new z.e(1);
        } else {
            eVar.c();
        }
    }

    public final void l(int i11) {
        this.f1958b = i11;
        this.f1959c = true;
    }

    public final String toString() {
        return this.f1960d.f1981h0 + ":" + a2.b.t(this.f1961e);
    }
}
