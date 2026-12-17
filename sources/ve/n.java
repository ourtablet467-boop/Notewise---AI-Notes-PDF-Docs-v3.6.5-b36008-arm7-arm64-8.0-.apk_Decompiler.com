package ve;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class n implements a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TreeMap f43202b = new TreeMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f43203c = new HashMap();

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // ve.a
    public final void a(int i11, HashMap map) {
        for (Map.Entry entry : map.entrySet()) {
            xe.h hVar = (xe.h) entry.getValue();
            Object[] objArr = {entry.getKey()};
            if (hVar == null) {
                throw new NullPointerException(String.format(Locale.US, "null value for key: %s", objArr));
            }
            we.h hVar2 = hVar.f45226a;
            TreeMap treeMap = this.f43202b;
            xe.d dVar = (xe.d) treeMap.get(hVar2);
            HashMap map2 = this.f43203c;
            if (dVar != null) {
                ((Set) map2.get(Integer.valueOf(dVar.f45220a))).remove(hVar2);
            }
            treeMap.put(hVar2, new xe.d(i11, hVar));
            if (map2.get(Integer.valueOf(i11)) == null) {
                map2.put(Integer.valueOf(i11), new HashSet());
            }
            ((Set) map2.get(Integer.valueOf(i11))).add(hVar2);
        }
    }

    @Override // ve.a
    public final HashMap b(we.m mVar, int i11) {
        HashMap map = new HashMap();
        int size = mVar.f44200b.size() + 1;
        loop0: while (true) {
            for (xe.d dVar : this.f43202b.tailMap(new we.h((we.m) mVar.a(""))).values()) {
                we.h hVar = dVar.f45221b.f45226a;
                if (!mVar.h(hVar.f44207b)) {
                    break loop0;
                }
                if (hVar.f44207b.f44200b.size() == size) {
                    if (dVar.f45220a > i11) {
                        map.put(dVar.f45221b.f45226a, dVar);
                    }
                }
            }
            break loop0;
        }
        return map;
    }

    @Override // ve.a
    public final HashMap c(int i11, int i12, String str) {
        TreeMap treeMap = new TreeMap();
        Iterator it = this.f43202b.values().iterator();
        loop0: while (true) {
            while (true) {
                if (!it.hasNext()) {
                    break loop0;
                }
                xe.d dVar = (xe.d) it.next();
                xe.h hVar = dVar.f45221b;
                int i13 = dVar.f45220a;
                if (hVar.f45226a.d().equals(str)) {
                    if (i13 > i11) {
                        Map map = (Map) treeMap.get(Integer.valueOf(i13));
                        if (map == null) {
                            map = new HashMap();
                            treeMap.put(Integer.valueOf(i13), map);
                        }
                        map.put(dVar.f45221b.f45226a, dVar);
                    }
                }
            }
        }
        HashMap map2 = new HashMap();
        Iterator it2 = treeMap.values().iterator();
        while (it2.hasNext()) {
            map2.putAll((Map) it2.next());
            if (map2.size() >= i12) {
                break;
            }
        }
        return map2;
    }

    @Override // ve.a
    public final HashMap d(TreeSet treeSet) {
        HashMap map = new HashMap();
        Iterator it = treeSet.iterator();
        while (true) {
            while (it.hasNext()) {
                we.h hVar = (we.h) it.next();
                xe.d dVar = (xe.d) this.f43202b.get(hVar);
                if (dVar != null) {
                    map.put(hVar, dVar);
                }
            }
            return map;
        }
    }

    @Override // ve.a
    public final xe.d f(we.h hVar) {
        return (xe.d) this.f43202b.get(hVar);
    }

    @Override // ve.a
    public final void g(int i11) {
        Integer numValueOf = Integer.valueOf(i11);
        HashMap map = this.f43203c;
        if (map.containsKey(numValueOf)) {
            Set set = (Set) map.get(Integer.valueOf(i11));
            map.remove(Integer.valueOf(i11));
            Iterator it = set.iterator();
            while (it.hasNext()) {
                this.f43202b.remove((we.h) it.next());
            }
        }
    }
}
