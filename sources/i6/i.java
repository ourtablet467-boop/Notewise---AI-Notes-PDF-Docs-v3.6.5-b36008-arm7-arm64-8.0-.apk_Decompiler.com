package i6;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f23103a;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public i(int i11) {
        switch (i11) {
            case 1:
                this.f23103a = new LinkedHashMap(0, 0.75f, true);
                break;
            default:
                this.f23103a = new LinkedHashMap();
                break;
        }
    }

    public h a(p6.j id2) {
        Intrinsics.checkNotNullParameter(id2, "id");
        return (h) this.f23103a.remove(id2);
    }

    public List b(String workSpecId) {
        Intrinsics.checkNotNullParameter(workSpecId, "workSpecId");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = this.f23103a;
        Iterator it = linkedHashMap2.entrySet().iterator();
        loop0: while (true) {
            while (true) {
                if (!it.hasNext()) {
                    break loop0;
                }
                Map.Entry entry = (Map.Entry) it.next();
                if (Intrinsics.areEqual(((p6.j) entry.getKey()).f34363a, workSpecId)) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
        }
        Iterator it2 = linkedHashMap.keySet().iterator();
        while (it2.hasNext()) {
            linkedHashMap2.remove((p6.j) it2.next());
        }
        return p40.p.S(linkedHashMap.values());
    }

    public h c(p6.j id2) {
        Intrinsics.checkNotNullParameter(id2, "id");
        LinkedHashMap linkedHashMap = this.f23103a;
        Object hVar = linkedHashMap.get(id2);
        if (hVar == null) {
            hVar = new h(id2);
            linkedHashMap.put(id2, hVar);
        }
        return (h) hVar;
    }
}
