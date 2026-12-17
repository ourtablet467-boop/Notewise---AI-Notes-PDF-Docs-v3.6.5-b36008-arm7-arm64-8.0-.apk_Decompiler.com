package r2;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f37251a;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public b(int i11) {
        switch (i11) {
            case 1:
                this.f37251a = new HashMap();
                break;
            default:
                this.f37251a = new HashMap();
                break;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public void a(te.f fVar) {
        we.k kVar = fVar.f40289b;
        we.h hVar = kVar.f44214a;
        HashMap map = this.f37251a;
        te.f fVar2 = (te.f) map.get(hVar);
        if (fVar2 == null) {
            map.put(hVar, fVar);
            return;
        }
        te.e eVar = fVar2.f40288a;
        te.e eVar2 = fVar.f40288a;
        te.e eVar3 = te.e.f40286e;
        te.e eVar4 = te.e.f40284c;
        if (eVar2 != eVar4 && eVar == eVar3) {
            map.put(hVar, fVar);
            return;
        }
        te.e eVar5 = te.e.f40283b;
        if (eVar2 == eVar3 && eVar != eVar5) {
            map.put(hVar, new te.f(eVar, kVar));
            return;
        }
        te.e eVar6 = te.e.f40285d;
        if (eVar2 == eVar6 && eVar == eVar6) {
            map.put(hVar, new te.f(eVar6, kVar));
            return;
        }
        if (eVar2 == eVar6 && eVar == eVar4) {
            map.put(hVar, new te.f(eVar4, kVar));
            return;
        }
        if (eVar2 == eVar5 && eVar == eVar4) {
            map.remove(hVar);
            return;
        }
        if (eVar2 == eVar5 && eVar == eVar6) {
            map.put(hVar, new te.f(eVar5, fVar2.f40289b));
        } else if (eVar2 == eVar4 && eVar == eVar5) {
            map.put(hVar, new te.f(eVar6, kVar));
        } else {
            la.y.a("Unsupported combination of changes %s after %s", eVar2, eVar);
            throw null;
        }
    }
}
