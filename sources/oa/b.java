package oa;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class b extends AbstractSet {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f31810b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d f31811c;

    public /* synthetic */ b(d dVar, int i11) {
        this.f31810b = i11;
        this.f31811c = dVar;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        switch (this.f31810b) {
            case 0:
                this.f31811c.clear();
                break;
            default:
                this.f31811c.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        switch (this.f31810b) {
            case 0:
                d dVar = this.f31811c;
                Map mapA = dVar.a();
                if (mapA != null) {
                    return mapA.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int iF = dVar.f(entry.getKey());
                    if (iF != -1) {
                        Object[] objArr = dVar.f31852e;
                        objArr.getClass();
                        if (na.yc.a(objArr[iF], entry.getValue())) {
                            return true;
                        }
                    }
                }
                return false;
            default:
                return this.f31811c.containsKey(obj);
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.f31810b) {
            case 0:
                d dVar = this.f31811c;
                Map mapA = dVar.a();
                return mapA != null ? mapA.entrySet().iterator() : new a(dVar, 1);
            default:
                d dVar2 = this.f31811c;
                Map mapA2 = dVar2.a();
                return mapA2 != null ? mapA2.keySet().iterator() : new a(dVar2, 0);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        switch (this.f31810b) {
            case 0:
                d dVar = this.f31811c;
                Map mapA = dVar.a();
                if (mapA != null) {
                    return mapA.entrySet().remove(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    if (!dVar.d()) {
                        int iE = dVar.e();
                        Object key = entry.getKey();
                        Object value = entry.getValue();
                        Object obj2 = dVar.f31849b;
                        obj2.getClass();
                        int[] iArr = dVar.f31850c;
                        iArr.getClass();
                        Object[] objArr = dVar.f31851d;
                        objArr.getClass();
                        Object[] objArr2 = dVar.f31852e;
                        objArr2.getClass();
                        int iA = na.uc.a(key, value, iE, obj2, iArr, objArr, objArr2);
                        if (iA != -1) {
                            dVar.b(iA, iE);
                            dVar.f31854g--;
                            dVar.f31853f += 32;
                            return true;
                        }
                    }
                }
                return false;
            default:
                d dVar2 = this.f31811c;
                Map mapA2 = dVar2.a();
                if (mapA2 != null) {
                    return mapA2.keySet().remove(obj);
                }
                return dVar2.h(obj) != d.k;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        switch (this.f31810b) {
            case 0:
                break;
        }
        return this.f31811c.size();
    }
}
