package uc;

import java.util.Comparator;
import java.util.Map;
import java.util.SortedMap;
import java.util.SortedSet;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public class l extends g implements SortedSet {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ k3 f41236f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(k3 k3Var, SortedMap sortedMap) {
        super(k3Var, sortedMap);
        this.f41236f = k3Var;
    }

    public SortedMap b() {
        return (SortedMap) ((Map) this.f41338d);
    }

    @Override // java.util.SortedSet
    public final Comparator comparator() {
        return b().comparator();
    }

    @Override // java.util.SortedSet
    public final Object first() {
        return b().firstKey();
    }

    public SortedSet headSet(Object obj) {
        return new l(this.f41236f, b().headMap(obj));
    }

    @Override // java.util.SortedSet
    public final Object last() {
        return b().lastKey();
    }

    public SortedSet subSet(Object obj, Object obj2) {
        return new l(this.f41236f, b().subMap(obj, obj2));
    }

    public SortedSet tailSet(Object obj) {
        return new l(this.f41236f, b().tailMap(obj));
    }
}
