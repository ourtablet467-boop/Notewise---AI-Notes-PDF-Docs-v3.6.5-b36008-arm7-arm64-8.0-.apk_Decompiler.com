package uc;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public class f extends h3 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient Map f41178e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ q f41179f;

    public f(q qVar, Map map) {
        this.f41179f = qVar;
        this.f41178e = map;
    }

    @Override // uc.h3
    public final Set a() {
        return new e(this, 0);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        q qVar = this.f41179f;
        if (this.f41178e == qVar.f41291g) {
            qVar.clear();
            return;
        }
        com.google.android.gms.internal.mlkit_vision_digital_ink.x2 x2Var = new com.google.android.gms.internal.mlkit_vision_digital_ink.x2(this);
        while (x2Var.hasNext()) {
            x2Var.next();
            x2Var.remove();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Map map = this.f41178e;
        map.getClass();
        try {
            return map.containsKey(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    public final y0 d(Map.Entry entry) {
        Object key = entry.getKey();
        return new y0(key, this.f41179f.m(key, (Collection) entry.getValue()));
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        return this == obj || this.f41178e.equals(obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Collection collection = (Collection) c0.I(this.f41178e, obj);
        if (collection == null) {
            return null;
        }
        return this.f41179f.m(obj, collection);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        return this.f41178e.hashCode();
    }

    @Override // uc.h3, java.util.AbstractMap, java.util.Map
    public Set keySet() {
        return this.f41179f.keySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        Collection collection = (Collection) this.f41178e.remove(obj);
        if (collection == null) {
            return null;
        }
        q qVar = this.f41179f;
        Collection collectionL = qVar.l();
        collectionL.addAll(collection);
        qVar.f41292h -= collection.size();
        collection.clear();
        return collectionL;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f41178e.size();
    }

    @Override // java.util.AbstractMap
    public final String toString() {
        return this.f41178e.toString();
    }
}
