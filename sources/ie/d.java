package ie;

import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import ko.b0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class d implements Iterable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f23347b;

    public d(Comparator comparator, List list) {
        b bVarD;
        Map map = Collections.EMPTY_MAP;
        if (list.size() < 25) {
            Collections.sort(list, comparator);
            int size = list.size();
            Object[] objArr = new Object[size];
            Object[] objArr2 = new Object[size];
            int i11 = 0;
            for (Object obj : list) {
                objArr[i11] = obj;
                objArr2[i11] = map.get(obj);
                i11++;
            }
            bVarD = new a(comparator, objArr, objArr2);
        } else {
            bVarD = b0.d(list, map, comparator);
        }
        this.f23347b = bVarD;
    }

    public final d a(Object obj) {
        return new d(this.f23347b.g(obj, null));
    }

    public final c b(ve.b bVar) {
        return new c(this.f23347b.h(bVar), 0);
    }

    public final d c(Object obj) {
        b bVar = this.f23347b;
        b bVarK = bVar.k(obj);
        return bVarK == bVar ? this : new d(bVarK);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof d) {
            return this.f23347b.equals(((d) obj).f23347b);
        }
        return false;
    }

    public final int hashCode() {
        return this.f23347b.hashCode();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new c(this.f23347b.iterator(), 0);
    }

    public d(b bVar) {
        this.f23347b = bVar;
    }
}
