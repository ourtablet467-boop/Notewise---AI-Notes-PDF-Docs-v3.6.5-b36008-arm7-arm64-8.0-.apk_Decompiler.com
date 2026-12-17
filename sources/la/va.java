package la;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class va extends sa {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient ya f27589d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient Object[] f27590e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final transient int f27591f = 1;

    public va(ya yaVar, Object[] objArr) {
        this.f27589d = yaVar;
        this.f27590e = objArr;
    }

    @Override // la.k9
    public final int a(Object[] objArr) {
        ra uaVar = this.f27561c;
        if (uaVar == null) {
            uaVar = new ua(this);
            this.f27561c = uaVar;
        }
        return uaVar.a(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.f27589d.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        ra uaVar = this.f27561c;
        if (uaVar == null) {
            uaVar = new ua(this);
            this.f27561c = uaVar;
        }
        return uaVar.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f27591f;
    }
}
