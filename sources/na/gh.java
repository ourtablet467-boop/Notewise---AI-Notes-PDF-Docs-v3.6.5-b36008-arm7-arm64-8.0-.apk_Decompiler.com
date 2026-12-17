package na;

import com.google.firebase.components.DependencyCycleException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class gh {
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public static void a(ArrayList arrayList) {
        HashMap map = new HashMap(arrayList.size());
        int size = arrayList.size();
        int i11 = 0;
        int i12 = 0;
        while (i12 < size) {
            Object obj = arrayList.get(i12);
            i12++;
            sd.b bVar = (sd.b) obj;
            sd.h hVar = new sd.h(bVar);
            for (sd.q qVar : bVar.f39244b) {
                boolean z5 = bVar.f39247e == 0;
                sd.i iVar = new sd.i(qVar, !z5);
                if (!map.containsKey(iVar)) {
                    map.put(iVar, new HashSet());
                }
                Set set = (Set) map.get(iVar);
                if (!set.isEmpty() && z5) {
                    throw new IllegalArgumentException("Multiple components provide " + qVar + ".");
                }
                set.add(hVar);
            }
        }
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            for (sd.h hVar2 : (Set) it.next()) {
                Iterator it2 = hVar2.f39261a.f39245c.iterator();
                while (true) {
                    while (true) {
                        if (it2.hasNext()) {
                            sd.j jVar = (sd.j) it2.next();
                            if (jVar.f39268c == 0) {
                                Set<sd.h> set2 = (Set) map.get(new sd.i(jVar.f39266a, jVar.f39267b == 2));
                                if (set2 != null) {
                                    for (sd.h hVar3 : set2) {
                                        hVar2.f39262b.add(hVar3);
                                        hVar3.f39263c.add(hVar2);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        HashSet<sd.h> hashSet = new HashSet();
        Iterator it3 = map.values().iterator();
        while (it3.hasNext()) {
            hashSet.addAll((Set) it3.next());
        }
        HashSet hashSet2 = new HashSet();
        Iterator it4 = hashSet.iterator();
        while (true) {
            while (true) {
                if (!it4.hasNext()) {
                    break;
                }
                sd.h hVar4 = (sd.h) it4.next();
                if (hVar4.f39263c.isEmpty()) {
                    hashSet2.add(hVar4);
                }
            }
        }
        while (!hashSet2.isEmpty()) {
            sd.h hVar5 = (sd.h) hashSet2.iterator().next();
            hashSet2.remove(hVar5);
            i11++;
            Iterator it5 = hVar5.f39262b.iterator();
            while (true) {
                while (true) {
                    if (it5.hasNext()) {
                        sd.h hVar6 = (sd.h) it5.next();
                        hVar6.f39263c.remove(hVar5);
                        if (hVar6.f39263c.isEmpty()) {
                            hashSet2.add(hVar6);
                        }
                    }
                }
            }
        }
        if (i11 == arrayList.size()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        while (true) {
            for (sd.h hVar7 : hashSet) {
                if (!hVar7.f39263c.isEmpty() && !hVar7.f39262b.isEmpty()) {
                    arrayList2.add(hVar7.f39261a);
                }
            }
            throw new DependencyCycleException("Dependency cycle detected: " + Arrays.toString(arrayList2.toArray()));
        }
    }
}
