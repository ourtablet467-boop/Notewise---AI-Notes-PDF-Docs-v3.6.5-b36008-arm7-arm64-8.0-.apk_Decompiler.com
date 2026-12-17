package na;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class d extends a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient la.ya f30097d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient Object[] f30098e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final transient int f30099f = 1;

    public d(la.ya yaVar, Object[] objArr) {
        this.f30097d = yaVar;
        this.f30098e = objArr;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.f30097d.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override // na.mh
    public final int d(Object[] objArr) {
        ii cVar = this.f29987c;
        if (cVar == null) {
            cVar = new c(this);
            this.f29987c = cVar;
        }
        return cVar.d(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        ii cVar = this.f29987c;
        if (cVar == null) {
            cVar = new c(this);
            this.f29987c = cVar;
        }
        return cVar.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f30099f;
    }
}
