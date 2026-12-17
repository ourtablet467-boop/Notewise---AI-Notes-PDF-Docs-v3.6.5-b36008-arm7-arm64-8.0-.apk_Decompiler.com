package uc;

import java.util.Comparator;
import java.util.Map;
import java.util.SortedMap;
import java.util.SortedSet;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class g3 extends v implements SortedSet {
    @Override // uc.v
    public final Map a() {
        return (SortedMap) ((Map) this.f41338d);
    }

    @Override // java.util.SortedSet
    public final Comparator comparator() {
        return ((SortedMap) ((Map) this.f41338d)).comparator();
    }

    @Override // java.util.SortedSet
    public final Object first() {
        return ((SortedMap) ((Map) this.f41338d)).firstKey();
    }

    @Override // java.util.SortedSet
    public final SortedSet headSet(Object obj) {
        return new g3(((SortedMap) ((Map) this.f41338d)).headMap(obj));
    }

    @Override // java.util.SortedSet
    public final Object last() {
        return ((SortedMap) ((Map) this.f41338d)).lastKey();
    }

    @Override // java.util.SortedSet
    public final SortedSet subSet(Object obj, Object obj2) {
        return new g3(((SortedMap) ((Map) this.f41338d)).subMap(obj, obj2));
    }

    @Override // java.util.SortedSet
    public final SortedSet tailSet(Object obj) {
        return new g3(((SortedMap) ((Map) this.f41338d)).tailMap(obj));
    }
}
