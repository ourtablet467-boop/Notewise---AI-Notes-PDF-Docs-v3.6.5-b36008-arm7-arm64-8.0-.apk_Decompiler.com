package xe;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import la.y;
import tg.l2;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final we.h f45226a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final m f45227b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f45228c;

    public h(we.h hVar, m mVar) {
        this(hVar, mVar, new ArrayList());
    }

    public static h c(we.k kVar, f fVar) {
        boolean zC = kVar.c();
        we.h hVar = kVar.f44214a;
        if (!zC || (fVar != null && fVar.f45223a.isEmpty())) {
            return null;
        }
        if (fVar == null) {
            return z.d.b(kVar.f44215b, 3) ? new e(hVar, m.f45238c) : new o(hVar, kVar.f44218e, m.f45238c, new ArrayList());
        }
        we.l lVar = kVar.f44218e;
        we.l lVar2 = new we.l();
        HashSet hashSet = new HashSet();
        while (true) {
            for (we.j jVar : fVar.f45223a) {
                if (!hashSet.contains(jVar)) {
                    if (lVar.f(jVar) == null && jVar.f44200b.size() > 1) {
                        jVar = (we.j) jVar.l();
                    }
                    lVar2.g(lVar.f(jVar), jVar);
                    hashSet.add(jVar);
                }
            }
            return new l(hVar, lVar2, new f(hashSet), m.f45238c);
        }
    }

    public abstract f a(we.k kVar, f fVar, dd.m mVar);

    public abstract void b(we.k kVar, j jVar);

    public abstract f d();

    public final boolean e(h hVar) {
        return this.f45226a.equals(hVar.f45226a) && this.f45227b.equals(hVar.f45227b);
    }

    public final int f() {
        return this.f45227b.hashCode() + (this.f45226a.f44207b.hashCode() * 31);
    }

    public final String g() {
        return "key=" + this.f45226a + ", precondition=" + this.f45227b;
    }

    public final HashMap h(dd.m mVar, we.k kVar) {
        List<g> list = this.f45228c;
        HashMap map = new HashMap(list.size());
        for (g gVar : list) {
            p pVar = gVar.f45225b;
            we.j jVar = gVar.f45224a;
            map.put(jVar, pVar.a(kVar.f44218e.f(jVar), mVar));
        }
        return map;
    }

    public final HashMap i(we.k kVar, ArrayList arrayList) {
        List list = this.f45228c;
        HashMap map = new HashMap(list.size());
        y.b(list.size() == arrayList.size(), "server transform count (%d) should match field transform count (%d)", Integer.valueOf(arrayList.size()), Integer.valueOf(list.size()));
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            g gVar = (g) list.get(i11);
            p pVar = gVar.f45225b;
            we.j jVar = gVar.f45224a;
            map.put(jVar, pVar.c(kVar.f44218e.f(jVar), (l2) arrayList.get(i11)));
        }
        return map;
    }

    public final void j(we.k kVar) {
        y.b(kVar.f44214a.equals(this.f45226a), "Can only apply a mutation to a document with the same key", new Object[0]);
    }

    public h(we.h hVar, m mVar, List list) {
        this.f45226a = hVar;
        this.f45227b = mVar;
        this.f45228c = list;
    }
}
