package u00;

import java.util.HashMap;
import p00.h;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class g implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f40643a = new HashMap();

    @Override // p00.h
    public final Object a(p00.b bVar, p00.g gVar) {
        HashMap map = gVar.f34066a;
        Integer num = (Integer) map.get(q00.d.f36041d);
        p00.f fVar = f.f40640a;
        String str = ((String) map.get(fVar)) + "_" + num + "_cached_span";
        HashMap map2 = this.f40643a;
        Object obj = map2.get(str);
        if (obj != null) {
            return obj;
        }
        q00.e eVar = bVar.f34054a;
        String str2 = (String) fVar.a(gVar);
        f fVar2 = bVar.f34055b;
        t00.b bVar2 = bVar.f34059f;
        if (map.get(f.f40642c) != null) {
            throw new ClassCastException();
        }
        b bVar3 = new b(str2, fVar2, bVar2);
        Object obj2 = Boolean.FALSE;
        Object obj3 = map.get(f.f40641b);
        if (obj3 != null) {
            obj2 = obj3;
        }
        e eVar2 = new e(eVar, bVar3, 0, ((Boolean) obj2).booleanValue());
        map2.put(str, eVar2);
        return eVar2;
    }
}
