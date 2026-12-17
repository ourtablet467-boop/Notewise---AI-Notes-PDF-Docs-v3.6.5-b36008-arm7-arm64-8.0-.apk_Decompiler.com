package ka;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class i extends f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient l f26203d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient Object[] f26204e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final transient int f26205f;

    public i(l lVar, Object[] objArr, int i11) {
        this.f26203d = lVar;
        this.f26204e = objArr;
        this.f26205f = i11;
    }

    @Override // ka.a
    public final int a(Object[] objArr) {
        d hVar = this.f26198c;
        if (hVar == null) {
            hVar = new h(this);
            this.f26198c = hVar;
        }
        return hVar.a(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.f26203d.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        d hVar = this.f26198c;
        if (hVar == null) {
            hVar = new h(this);
            this.f26198c = hVar;
        }
        return hVar.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f26205f;
    }
}
