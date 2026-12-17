package w;

import androidx.datastore.preferences.protobuf.d1;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public class e extends k implements Map {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public d1 f43685e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public b f43686f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public d f43687g;

    public e() {
        super(0);
    }

    @Override // java.util.Map
    public final Set entrySet() {
        d1 d1Var = this.f43685e;
        if (d1Var == null) {
            d1Var = new d1(this, 7);
            this.f43685e = d1Var;
        }
        return d1Var;
    }

    @Override // java.util.Map
    public final Set keySet() {
        b bVar = this.f43686f;
        if (bVar == null) {
            bVar = new b(this);
            this.f43686f = bVar;
        }
        return bVar;
    }

    public final boolean l(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!super.containsKey(it.next())) {
                return false;
            }
        }
        return true;
    }

    public final boolean m(Collection collection) {
        int i11 = this.f43706d;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            super.remove(it.next());
        }
        return i11 != this.f43706d;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        b(map.size() + this.f43706d);
        for (Map.Entry entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map
    public final Collection values() {
        d dVar = this.f43687g;
        if (dVar == null) {
            dVar = new d(this);
            this.f43687g = dVar;
        }
        return dVar;
    }

    public e(e eVar) {
        super(0);
        h(eVar);
    }
}
