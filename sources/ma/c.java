package ma;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class c extends AbstractSet {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f28713b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d f28714c;

    public /* synthetic */ c(d dVar, int i11) {
        this.f28713b = i11;
        this.f28714c = dVar;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        switch (this.f28713b) {
            case 0:
                this.f28714c.clear();
                break;
            default:
                this.f28714c.clear();
                break;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        switch (this.f28713b) {
            case 0:
                d dVar = this.f28714c;
                Map mapD = dVar.d();
                if (mapD != null) {
                    return mapD.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int iH = dVar.h(entry.getKey());
                    if (iH != -1 && Objects.equals(dVar.b()[iH], entry.getValue())) {
                        return true;
                    }
                }
                return false;
            default:
                return this.f28714c.containsKey(obj);
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.f28713b) {
            case 0:
                d dVar = this.f28714c;
                Map mapD = dVar.d();
                return mapD != null ? mapD.entrySet().iterator() : new b(dVar, 1);
            default:
                d dVar2 = this.f28714c;
                Map mapD2 = dVar2.d();
                return mapD2 != null ? mapD2.keySet().iterator() : new b(dVar2, 0);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        switch (this.f28713b) {
            case 0:
                d dVar = this.f28714c;
                Map mapD = dVar.d();
                if (mapD != null) {
                    return mapD.entrySet().remove(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    if (!dVar.f()) {
                        int iG = dVar.g();
                        Object key = entry.getKey();
                        Object value = entry.getValue();
                        Object obj2 = dVar.f28719b;
                        Objects.requireNonNull(obj2);
                        int iM = t0.m(key, value, iG, obj2, dVar.k(), dVar.a(), dVar.b());
                        if (iM != -1) {
                            dVar.e(iM, iG);
                            dVar.f28724g--;
                            dVar.f28723f += 32;
                            return true;
                        }
                    }
                }
                return false;
            default:
                d dVar2 = this.f28714c;
                Map mapD2 = dVar2.d();
                if (mapD2 != null) {
                    return mapD2.keySet().remove(obj);
                }
                return dVar2.j(obj) != d.k;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        switch (this.f28713b) {
            case 0:
                break;
        }
        return this.f28714c.size();
    }
}
