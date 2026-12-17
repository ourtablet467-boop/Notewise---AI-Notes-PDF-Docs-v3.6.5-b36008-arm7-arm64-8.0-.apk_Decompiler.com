package pa;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class y extends p {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient la.ya f35243d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient Object[] f35244e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final transient int f35245f = 1;

    public y(la.ya yaVar, Object[] objArr) {
        this.f35243d = yaVar;
        this.f35244e = objArr;
    }

    @Override // pa.k
    public final int a(Object[] objArr) {
        o xVar = this.f34892c;
        if (xVar == null) {
            xVar = new x(this);
            this.f34892c = xVar;
        }
        return xVar.a(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.f35243d.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        o xVar = this.f34892c;
        if (xVar == null) {
            xVar = new x(this);
            this.f34892c = xVar;
        }
        return xVar.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f35245f;
    }
}
