package p00;

import java.util.HashMap;
import java.util.HashSet;
import la.y;
import we.m;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f34066a;

    public g(int i11) {
        switch (i11) {
            case 1:
                this.f34066a = new HashMap();
                break;
            case 2:
                this.f34066a = new HashMap();
                break;
            default:
                this.f34066a = new HashMap(3);
                break;
        }
    }

    public boolean a(m mVar) {
        y.b(mVar.f44200b.size() % 2 == 1, "Expected a collection path.", new Object[0]);
        String strF = mVar.f();
        m mVar2 = (m) mVar.l();
        HashMap map = this.f34066a;
        HashSet hashSet = (HashSet) map.get(strF);
        if (hashSet == null) {
            hashSet = new HashSet();
            map.put(strF, hashSet);
        }
        return hashSet.add(mVar2);
    }
}
