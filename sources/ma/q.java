package ma;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class q extends l {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient t f29031e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final transient Object[] f29032f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final transient int f29033g;

    public q(t tVar, Object[] objArr, int i11) {
        this.f29031e = tVar;
        this.f29032f = objArr;
        this.f29033g = i11;
    }

    @Override // ma.f
    public final int a(Object[] objArr) {
        i iVarM = this.f28795c;
        if (iVarM == null) {
            iVarM = m();
            this.f28795c = iVarM;
        }
        return iVarM.a(objArr);
    }

    @Override // ma.f, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.f29031e.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override // ma.f
    public final boolean d() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        i iVarM = this.f28795c;
        if (iVarM == null) {
            iVarM = m();
            this.f28795c = iVarM;
        }
        return iVarM.listIterator(0);
    }

    public final i m() {
        return new p(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f29033g;
    }
}
