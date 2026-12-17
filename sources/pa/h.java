package pa;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class h extends AbstractSet {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f34722b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ j f34723c;

    public /* synthetic */ h(j jVar, int i11) {
        this.f34722b = i11;
        this.f34723c = jVar;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        switch (this.f34722b) {
            case 0:
                this.f34723c.clear();
                break;
            default:
                this.f34723c.clear();
                break;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        switch (this.f34722b) {
            case 0:
                j jVar = this.f34723c;
                Map mapE = jVar.e();
                if (mapE != null) {
                    return mapE.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int i11 = jVar.i(entry.getKey());
                    if (i11 != -1 && na.ue.a(jVar.d()[i11], entry.getValue())) {
                        return true;
                    }
                }
                return false;
            default:
                return this.f34723c.containsKey(obj);
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.f34722b) {
            case 0:
                j jVar = this.f34723c;
                Map mapE = jVar.e();
                return mapE != null ? mapE.entrySet().iterator() : new g(jVar, 1);
            default:
                j jVar2 = this.f34723c;
                Map mapE2 = jVar2.e();
                return mapE2 != null ? mapE2.keySet().iterator() : new g(jVar2, 0);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        switch (this.f34722b) {
            case 0:
                j jVar = this.f34723c;
                Map mapE = jVar.e();
                if (mapE != null) {
                    return mapE.entrySet().remove(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    if (!jVar.g()) {
                        int iH = jVar.h();
                        Object key = entry.getKey();
                        Object value = entry.getValue();
                        Object obj2 = jVar.f34776b;
                        Objects.requireNonNull(obj2);
                        int iA = na.pe.a(key, value, iH, obj2, jVar.a(), jVar.b(), jVar.d());
                        if (iA != -1) {
                            jVar.f(iA, iH);
                            jVar.f34781g--;
                            jVar.f34780f += 32;
                            return true;
                        }
                    }
                }
                return false;
            default:
                j jVar2 = this.f34723c;
                Map mapE2 = jVar2.e();
                if (mapE2 != null) {
                    return mapE2.keySet().remove(obj);
                }
                return jVar2.k(obj) != j.k;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        switch (this.f34722b) {
            case 0:
                break;
        }
        return this.f34723c.size();
    }
}
