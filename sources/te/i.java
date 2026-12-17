package te;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import tg.l2;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public class i extends j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f40303a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l2 f40304b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final we.j f40305c;

    public i(we.j jVar, h hVar, l2 l2Var) {
        this.f40305c = jVar;
        this.f40303a = hVar;
        this.f40304b = l2Var;
    }

    public static i e(we.j jVar, h hVar, l2 l2Var) {
        boolean zEquals = jVar.equals(we.j.f44210c);
        h hVar2 = h.ARRAY_CONTAINS_ANY;
        h hVar3 = h.ARRAY_CONTAINS;
        h hVar4 = h.NOT_IN;
        h hVar5 = h.IN;
        if (zEquals) {
            if (hVar == hVar5) {
                return new m(jVar, l2Var, 0);
            }
            if (hVar == hVar4) {
                return new m(jVar, l2Var, 1);
            }
            la.y.b((hVar == hVar3 || hVar == hVar2) ? false : true, hVar.f40302b.concat("queries don't make sense on document keys"), new Object[0]);
            return new m(jVar, hVar, l2Var);
        }
        if (hVar == hVar3) {
            return new a(jVar, hVar3, l2Var, 1);
        }
        if (hVar == hVar5) {
            l lVar = new l(jVar, hVar5, l2Var);
            la.y.b(we.r.q(l2Var), "InFilter expects an ArrayValue", new Object[0]);
            return lVar;
        }
        if (hVar == hVar2) {
            a aVar = new a(jVar, hVar2, l2Var, 0);
            la.y.b(we.r.q(l2Var), "ArrayContainsAnyFilter expects an ArrayValue", new Object[0]);
            return aVar;
        }
        if (hVar != hVar4) {
            return new i(jVar, hVar, l2Var);
        }
        a aVar2 = new a(jVar, hVar4, l2Var, 2);
        la.y.b(we.r.q(l2Var), "NotInFilter expects an ArrayValue", new Object[0]);
        return aVar2;
    }

    @Override // te.j
    public final String a() {
        return this.f40305c.c() + this.f40303a.f40302b + we.r.a(this.f40304b);
    }

    @Override // te.j
    public final List b() {
        return Collections.singletonList(this);
    }

    @Override // te.j
    public final List c() {
        return Collections.singletonList(this);
    }

    @Override // te.j
    public boolean d(we.k kVar) {
        l2 l2VarF = kVar.f44218e.f(this.f40305c);
        h hVar = this.f40303a;
        h hVar2 = h.NOT_EQUAL;
        l2 l2Var = this.f40304b;
        if (hVar == hVar2) {
            return (l2VarF == null || l2VarF.Q() || !g(we.r.c(l2VarF, l2Var))) ? false : true;
        }
        return l2VarF != null && we.r.w(l2VarF) == we.r.w(l2Var) && g(we.r.c(l2VarF, l2Var));
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof i)) {
            i iVar = (i) obj;
            if (this.f40303a == iVar.f40303a && this.f40305c.equals(iVar.f40305c) && this.f40304b.equals(iVar.f40304b)) {
                return true;
            }
        }
        return false;
    }

    public final boolean f() {
        return Arrays.asList(h.LESS_THAN, h.LESS_THAN_OR_EQUAL, h.GREATER_THAN, h.GREATER_THAN_OR_EQUAL, h.NOT_EQUAL, h.NOT_IN).contains(this.f40303a);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final boolean g(int i11) {
        h hVar = this.f40303a;
        int iOrdinal = hVar.ordinal();
        if (iOrdinal == 0) {
            if (i11 < 0) {
                return true;
            }
            return false;
        }
        if (iOrdinal == 1) {
            if (i11 <= 0) {
                return true;
            }
            return false;
        }
        if (iOrdinal == 2) {
            if (i11 == 0) {
                return true;
            }
            return false;
        }
        if (iOrdinal == 3) {
            if (i11 != 0) {
                return true;
            }
            return false;
        }
        if (iOrdinal == 4) {
            if (i11 > 0) {
                return true;
            }
            return false;
        }
        if (iOrdinal != 5) {
            la.y.a("Unknown FieldFilter operator: %s", hVar);
            throw null;
        }
        if (i11 >= 0) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f40304b.hashCode() + ((this.f40305c.hashCode() + ((this.f40303a.hashCode() + 1147) * 31)) * 31);
    }

    public final String toString() {
        return a();
    }
}
