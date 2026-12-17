package ay;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import uc.e5;
import uc.f1;
import uc.h2;
import uc.w3;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f1899a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashSet f1900b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TreeSet f1901c = new TreeSet();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap f1902d = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LinkedList f1903e = new LinkedList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f1904f = new ArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final HashMap f1905g = new HashMap();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final HashMap f1906h = new HashMap();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final HashMap f1907i = new HashMap();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f1908j = 0;
    public int k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f1909l;

    public y(HashMap map, Set set) {
        this.f1899a = new HashMap(map);
        this.f1900b = new HashSet(set);
        g();
    }

    public static v a(Map map, Set set) {
        t tVarB;
        HashMap mapD = uc.c0.D(set.size());
        HashSet hashSetE = uc.c0.E(set.size());
        ArrayList arrayList = new ArrayList(set.size());
        HashMap mapD2 = uc.c0.D(map.size());
        HashMap mapD3 = uc.c0.D(set.size());
        HashMap mapD4 = uc.c0.D(set.size());
        Iterator it = set.iterator();
        while (it.hasNext()) {
            e eVar = (e) it.next();
            if (eVar != null) {
                arrayList.add(eVar);
                mapD.put(eVar.f1825a, eVar);
                e5 it2 = eVar.f1831g.iterator();
                while (it2.hasNext()) {
                    String str = ((d0) it2.next()).f1823b;
                    if (str != null) {
                        hashSetE.add(str);
                    }
                }
            }
        }
        HashSet hashSetE2 = uc.c0.E(set.size());
        HashSet hashSetE3 = uc.c0.E(map.size());
        TreeSet treeSet = new TreeSet();
        int size = arrayList.size();
        boolean z5 = false;
        int i11 = 0;
        while (i11 < size) {
            int i12 = i11 + 1;
            e eVar2 = (e) arrayList.get(i11);
            if (!hashSetE.contains(eVar2.f1825a) && (tVarB = b(eVar2, map, mapD, hashSetE2, hashSetE3, eVar2.f1825a, mapD2, mapD3)) != null) {
                du.a aVar = tVarB.f1877b;
                treeSet.add(aVar);
                mapD4.put(eVar2.f1825a, aVar);
            }
            i11 = i12;
        }
        for (Map.Entry entry : map.entrySet()) {
            if (!z5 && ((wt.b) entry.getValue()).d() != null) {
                z5 = true;
            }
            if (!hashSetE3.contains(entry.getKey())) {
                treeSet.add(du.a.b((wt.b) entry.getValue()));
            }
        }
        return new v(treeSet, z5, mapD2, mapD3, mapD4);
    }

    public static t b(e eVar, Map map, HashMap map2, HashSet hashSet, HashSet hashSet2, String str, HashMap map3, HashMap map4) {
        e eVar2;
        String str2 = eVar.f1825a;
        hashSet.add(str2);
        h2<d0> h2Var = eVar.f1831g;
        if (!h2Var.isEmpty()) {
            TreeSet treeSet = new TreeSet();
            int i11 = 0;
            for (d0 d0Var : h2Var) {
                String str3 = d0Var.f1824c;
                String str4 = d0Var.f1823b;
                if (str3 != null && !hashSet2.contains(str3)) {
                    String str5 = d0Var.f1824c;
                    wt.b bVar = (wt.b) map.get(str5);
                    if (bVar != null) {
                        hashSet2.add(str5);
                        map3.put(str5, str);
                        treeSet.add(du.a.b(bVar));
                        i11++;
                    }
                } else if (str4 != null && !hashSet.contains(str4) && (eVar2 = (e) map2.get(str4)) != null) {
                    hashSet.add(str4);
                    t tVarB = b(eVar2, map, map2, hashSet, hashSet2, str, map3, map4);
                    if (tVarB != null) {
                        treeSet.add(tVarB.f1877b);
                        i11 += tVarB.f1878c;
                    }
                }
            }
            if (!treeSet.isEmpty()) {
                map4.put(str2, Integer.valueOf(i11));
                return new t(du.a.c(eVar, treeSet), i11);
            }
        }
        return null;
    }

    public final List c(String str) {
        if (str == null) {
            int i11 = f1.f41183c;
            return w3.f41348e;
        }
        int i12 = f1.f41183c;
        return (List) this.f1902d.getOrDefault(str, w3.f41348e);
    }

    public final wt.b d(String str) {
        return (wt.b) this.f1899a.get(str);
    }

    public final void e(Collection collection) {
        boolean z5;
        Iterator it = collection.iterator();
        boolean z11 = false;
        while (true) {
            z5 = z11;
            if (!it.hasNext()) {
                break;
            }
            wt.b bVar = (wt.b) it.next();
            this.f1899a.put(bVar.f44535c, bVar);
            z11 = true;
        }
        if (z5) {
            if (this.f1909l > 0) {
            } else {
                g();
            }
        }
    }

    public final void f(Collection collection) {
        boolean z5;
        Iterator it = collection.iterator();
        boolean z11 = false;
        while (true) {
            z5 = z11;
            if (!it.hasNext()) {
                break;
            }
            e eVar = (e) it.next();
            HashSet hashSet = this.f1900b;
            hashSet.remove(eVar);
            hashSet.add(eVar);
            z11 = true;
        }
        if (z5) {
            if (this.f1909l > 0) {
            } else {
                g();
            }
        }
    }

    public final void g() {
        TreeSet treeSet = this.f1901c;
        treeSet.clear();
        HashMap map = this.f1902d;
        map.clear();
        LinkedList linkedList = this.f1903e;
        linkedList.clear();
        ArrayList arrayList = this.f1904f;
        arrayList.clear();
        HashMap map2 = this.f1905g;
        map2.clear();
        HashMap map3 = this.f1906h;
        map3.clear();
        HashMap map4 = this.f1907i;
        map4.clear();
        HashMap map5 = this.f1899a;
        HashSet hashSet = this.f1900b;
        v vVarA = a(map5, hashSet);
        treeSet.addAll(vVarA.f1882b);
        map2.putAll(vVarA.f1884d);
        map3.putAll(vVarA.f1885e);
        map4.putAll(vVarA.f1886f);
        w wVar = new w(map5.size(), hashSet.size());
        if (vVarA.f1883c) {
            if (((HashMap) wVar.f1895i) == null) {
                wVar.f1895i = uc.c0.D(wVar.f1888b);
                wVar.f1896j = uc.c0.D(wVar.f1889c);
            }
            Iterator it = treeSet.iterator();
            int i11 = 0;
            while (it.hasNext()) {
                i11 = wVar.f((du.a) it.next(), i11).f1897b;
            }
            wVar.e(treeSet);
        } else {
            wVar.c(treeSet);
        }
        map.putAll((HashMap) wVar.f1894h);
        linkedList.addAll((LinkedList) wVar.f1893g);
        arrayList.addAll((ArrayList) wVar.k);
        if (wVar.f1892f) {
            this.f1908j = wVar.f1890d;
            this.k = wVar.f1891e;
        } else {
            this.f1908j = 0;
            this.k = 0;
        }
    }

    public final HashMap h(Collection collection) {
        HashMap mapD = uc.c0.D(collection.size());
        Iterator it = collection.iterator();
        loop0: while (true) {
            while (true) {
                if (!it.hasNext()) {
                    break loop0;
                }
                String str = (String) it.next();
                wt.b bVar = (wt.b) this.f1899a.remove(str);
                if (bVar != null) {
                    mapD.put(str, bVar);
                }
            }
        }
        if (!mapD.isEmpty() && this.f1909l <= 0) {
            g();
        }
        return mapD;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void i(Runnable runnable) {
        this.f1909l++;
        try {
            runnable.run();
            int i11 = this.f1909l - 1;
            this.f1909l = i11;
            if (i11 == 0) {
                g();
            }
        } catch (Throwable th2) {
            this.f1909l--;
            if (this.f1909l == 0) {
                g();
            }
            throw th2;
        }
    }
}
