package oa;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class ed extends com.google.android.gms.internal.mlkit_vision_digital_ink.h5 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map f31954c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ng f31955d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ed(ng ngVar, Map map) {
        super(1);
        this.f31955d = ngVar;
        map.getClass();
        this.f31954c = map;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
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
    public final boolean contains(Object obj) {
        return this.f31954c.containsKey(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean containsAll(Collection collection) {
        return this.f31954c.keySet().containsAll(collection);
    }

    @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        return this == obj || this.f31954c.keySet().equals(obj);
    }

    @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f31954c.keySet().hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return this.f31954c.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new com.google.android.gms.internal.mlkit_vision_digital_ink.x2(this, this.f31954c.entrySet().iterator(), 5);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        Collection collection = (Collection) this.f31954c.remove(obj);
        if (collection != null) {
            int size = collection.size();
            collection.clear();
            this.f31955d.getClass();
            if (size > 0) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f31954c.size();
    }
}
