package ay;

import cy.f2;
import cy.o3;
import io.ably.lib.util.AgentHeaderCreator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import uc.h2;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f1838a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f1839b;

    public g(List list, List list2) {
        f fVar = new f("ROOT", c.f1809j.getName());
        this.f1838a = fVar;
        HashMap map = new HashMap();
        this.f1839b = map;
        map.put(fVar.f1832a, fVar);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            f2 f2Var = (f2) it.next();
            this.f1839b.put(f2Var.getId(), new f(f2Var.getId(), f2Var.getName()));
        }
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            o3 o3Var = (o3) it2.next();
            this.f1839b.put(o3Var.getNoteId(), new f(o3Var.getNoteId(), o3Var.z(), o3Var));
        }
        Iterator it3 = list.iterator();
        loop2: while (true) {
            while (true) {
                if (!it3.hasNext()) {
                    break loop2;
                }
                f2 f2Var2 = (f2) it3.next();
                f fVar2 = (f) this.f1839b.get(f2Var2.getId());
                if (fVar2 != null) {
                    f fVar3 = (f) this.f1839b.getOrDefault(f2Var2.w().isEmpty() ? "ROOT" : f2Var2.w(), this.f1838a);
                    if (fVar3 != null) {
                        fVar3.f1836e.add(fVar2);
                        fVar2.f1837f = fVar3;
                    }
                }
            }
        }
        Iterator it4 = list2.iterator();
        while (true) {
            while (it4.hasNext()) {
                o3 o3Var2 = (o3) it4.next();
                f fVar4 = (f) this.f1839b.get(o3Var2.getNoteId());
                if (fVar4 != null) {
                    f fVar5 = (f) this.f1839b.getOrDefault(o3Var2.B().isEmpty() ? "ROOT" : o3Var2.B(), this.f1838a);
                    if (fVar5 != null) {
                        fVar5.f1836e.add(fVar4);
                        fVar4.f1837f = fVar5;
                    }
                }
            }
            return;
        }
    }

    public final f a(String str) {
        return (f) this.f1839b.get(str);
    }

    public final String b(String str) {
        f fVarA = a(str);
        if (fVarA != null) {
            ArrayList arrayList = new ArrayList();
            HashSet hashSet = new HashSet();
            if (fVarA.f1834c == 2) {
                fVarA = fVarA.f1837f;
            }
            while (fVarA != null && fVarA.f1837f != null) {
                if (hashSet.add(fVarA)) {
                    String str2 = fVarA.f1833b;
                    h2 h2Var = oz.u.f33742a;
                    arrayList.add(str2.replaceAll(AgentHeaderCreator.AGENT_DIVIDER, com.huawei.hms.network.ai.a0.f11194n));
                    fVarA = fVarA.f1837f;
                }
            }
            Collections.reverse(arrayList);
            if (arrayList.isEmpty()) {
                return "";
            }
            return String.join(AgentHeaderCreator.AGENT_DIVIDER, arrayList) + AgentHeaderCreator.AGENT_DIVIDER;
        }
        return null;
    }
}
