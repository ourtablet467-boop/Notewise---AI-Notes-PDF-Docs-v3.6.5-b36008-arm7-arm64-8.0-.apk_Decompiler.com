package te;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;
import tg.l2;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class r {
    public static final p k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final p f40323l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f40324a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List f40325b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public z f40326c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public z f40327d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f40328e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final we.m f40329f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f40330g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f40331h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f40332i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final c f40333j;

    static {
        we.j jVar = we.j.f44210c;
        k = new p(1, jVar);
        f40323l = new p(2, jVar);
    }

    public r(we.m mVar, String str, List list, List list2, long j11, int i11, c cVar) {
        this.f40329f = mVar;
        this.f40330g = str;
        this.f40324a = list2;
        this.f40328e = list;
        this.f40331h = j11;
        this.f40332i = i11;
        this.f40333j = cVar;
    }

    public final r a(j jVar) {
        boolean zF = we.h.f(this.f40329f);
        List list = this.f40328e;
        la.y.b(!(zF && this.f40330g == null && list.isEmpty()), "No filter is allowed for document query", new Object[0]);
        ArrayList arrayList = new ArrayList(list);
        arrayList.add(jVar);
        return new r(this.f40329f, this.f40330g, arrayList, this.f40324a, this.f40331h, this.f40332i, this.f40333j);
    }

    public final TreeSet b() {
        TreeSet treeSet = new TreeSet();
        Iterator it = this.f40328e.iterator();
        while (it.hasNext()) {
            Iterator it2 = ((j) it.next()).c().iterator();
            while (true) {
                while (true) {
                    if (it2.hasNext()) {
                        i iVar = (i) it2.next();
                        if (iVar.f()) {
                            treeSet.add(iVar.f40305c);
                        }
                    }
                }
            }
        }
        return treeSet;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final synchronized List c() {
        int i11;
        try {
            if (this.f40325b == null) {
                ArrayList arrayList = new ArrayList();
                HashSet hashSet = new HashSet();
                for (p pVar : this.f40324a) {
                    arrayList.add(pVar);
                    hashSet.add(pVar.f40317b.c());
                }
                if (this.f40324a.size() > 0) {
                    List list = this.f40324a;
                    i11 = ((p) list.get(list.size() - 1)).f40316a;
                } else {
                    i11 = 1;
                }
                loop1: while (true) {
                    for (we.j jVar : b()) {
                        if (!hashSet.contains(jVar.c()) && !jVar.equals(we.j.f44210c)) {
                            arrayList.add(new p(i11, jVar));
                        }
                    }
                    break loop1;
                }
                if (!hashSet.contains(we.j.f44210c.c())) {
                    arrayList.add(z.d.b(i11, 1) ? k : f40323l);
                }
                this.f40325b = Collections.unmodifiableList(arrayList);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f40325b;
    }

    public final r d(long j11) {
        return new r(this.f40329f, this.f40330g, this.f40328e, this.f40324a, j11, 1, this.f40333j);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0045  */
    /* JADX WARN: Code duplicated, block: B:81:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:85:0x01b4  */
    public final boolean e(we.k kVar) {
        boolean zEquals;
        boolean z5;
        boolean z11;
        boolean z12;
        int iC;
        if (kVar.d()) {
            we.m mVar = kVar.f44214a.f44207b;
            we.m mVar2 = this.f40329f;
            String str = this.f40330g;
            if (str != null) {
                if (mVar.f44200b.size() >= 2 && ((String) a2.b.d(2, mVar.f44200b)).equals(str) && mVar2.h(mVar)) {
                    zEquals = true;
                } else {
                    zEquals = false;
                }
            } else if (we.h.f(mVar2)) {
                zEquals = mVar2.equals(mVar);
            } else if (mVar2.h(mVar) && mVar2.f44200b.size() == mVar.f44200b.size() - 1) {
                zEquals = true;
            } else {
                zEquals = false;
            }
            if (zEquals) {
                Iterator it = c().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z5 = true;
                        break;
                    }
                    p pVar = (p) it.next();
                    if (!pVar.f40317b.equals(we.j.f44210c)) {
                        if (kVar.f44218e.f(pVar.f40317b) == null) {
                            z5 = false;
                            break;
                        }
                    }
                }
                if (z5) {
                    Iterator it2 = this.f40328e.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            z11 = true;
                            break;
                        }
                        if (!((j) it2.next()).d(kVar)) {
                            z11 = false;
                            break;
                        }
                    }
                    if (z11) {
                        c cVar = this.f40333j;
                        if (cVar != null) {
                            List listC = c();
                            List list = cVar.f40270b;
                            la.y.b(list.size() <= listC.size(), "Bound has more components than query's orderBy", new Object[0]);
                            int i11 = 0;
                            for (int i12 = 0; i12 < list.size(); i12++) {
                                p pVar2 = (p) listC.get(i12);
                                l2 l2Var = (l2) list.get(i12);
                                if (pVar2.f40317b.equals(we.j.f44210c)) {
                                    we.r rVar = we.r.f44234a;
                                    la.y.b(l2Var != null && l2Var.R(), "Bound has a non-key value where the key path is being used %s", l2Var);
                                    iC = we.h.c(l2Var.I()).compareTo(kVar.f44214a);
                                } else {
                                    l2 l2VarF = kVar.f44218e.f(pVar2.f40317b);
                                    la.y.b(l2VarF != null, "Field should exist since document matched the orderBy already.", new Object[0]);
                                    iC = we.r.c(l2Var, l2VarF);
                                }
                                if (z.d.b(pVar2.f40316a, 2)) {
                                    iC *= -1;
                                }
                                i11 = iC;
                                if (i11 != 0) {
                                    break;
                                }
                            }
                            if (cVar.f40269a) {
                                if (i11 > 0) {
                                    z12 = false;
                                }
                            } else if (i11 >= 0) {
                                z12 = false;
                            }
                            if (z12) {
                                return true;
                            }
                        }
                        z12 = true;
                        if (z12) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && r.class == obj.getClass()) {
            r rVar = (r) obj;
            if (this.f40332i == rVar.f40332i) {
                return g().equals(rVar.g());
            }
        }
        return false;
    }

    public final boolean f() {
        if (this.f40328e.isEmpty() && this.f40331h == -1 && this.f40333j == null) {
            List list = this.f40324a;
            if (!list.isEmpty()) {
                if (list.size() == 1 && ((p) list.get(0)).f40317b.equals(we.j.f44210c)) {
                }
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final synchronized z g() {
        try {
            if (this.f40326c == null) {
                this.f40326c = h(c());
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f40326c;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final synchronized z h(List list) {
        try {
            if (this.f40332i == 1) {
                return new z(this.f40329f, this.f40330g, this.f40328e, list, this.f40331h, this.f40333j, null);
            }
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                p pVar = (p) it.next();
                int i11 = 2;
                if (pVar.f40316a == 2) {
                    i11 = 1;
                }
                arrayList.add(new p(i11, pVar.f40317b));
            }
            c cVar = this.f40333j;
            return new z(this.f40329f, this.f40330g, this.f40328e, arrayList, this.f40331h, null, cVar != null ? new c(cVar.f40270b, cVar.f40269a) : null);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final int hashCode() {
        return z.d.e(this.f40332i) + (g().hashCode() * 31);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder("Query(target=");
        sb2.append(g().toString());
        sb2.append(";limitType=");
        int i11 = this.f40332i;
        if (i11 == 1) {
            str = "LIMIT_TO_FIRST";
        } else {
            if (i11 != 2) {
                throw null;
            }
            str = "LIMIT_TO_LAST";
        }
        sb2.append(str);
        sb2.append(")");
        return sb2.toString();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public r(we.m mVar, String str) {
        List list = Collections.EMPTY_LIST;
        this(mVar, str, list, list, -1L, 1, null);
    }
}
