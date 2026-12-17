package uc;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Spliterator;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public class g extends v {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q f41186e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(q qVar, Map map) {
        super(map);
        this.f41186e = qVar;
    }

    @Override // uc.v, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        Iterator it = iterator();
        while (true) {
            com.google.android.gms.internal.mlkit_vision_digital_ink.x2 x2Var = (com.google.android.gms.internal.mlkit_vision_digital_ink.x2) it;
            if (!x2Var.hasNext()) {
                return;
            }
            x2Var.next();
            x2Var.remove();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean containsAll(Collection collection) {
        return ((Map) this.f41338d).keySet().containsAll(collection);
    }

    @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        return this == obj || ((Map) this.f41338d).keySet().equals(obj);
    }

    @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
    public final int hashCode() {
        return ((Map) this.f41338d).keySet().hashCode();
    }

    @Override // uc.v, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new com.google.android.gms.internal.mlkit_vision_digital_ink.x2(this, ((Map) this.f41338d).entrySet().iterator(), 8);
    }

    @Override // uc.v, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        int size;
        Collection collection = (Collection) ((Map) this.f41338d).remove(obj);
        if (collection != null) {
            size = collection.size();
            collection.clear();
            this.f41186e.f41292h -= size;
        } else {
            size = 0;
        }
        return size > 0;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Spliterator spliterator() {
        return ((Map) this.f41338d).keySet().spliterator();
    }
}
