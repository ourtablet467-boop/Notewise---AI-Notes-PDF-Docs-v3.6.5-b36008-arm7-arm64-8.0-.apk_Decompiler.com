package uc;

import java.util.Comparator;
import java.util.SortedMap;
import java.util.SortedSet;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public class k extends f implements SortedMap {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public SortedSet f41230g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ k3 f41231h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(k3 k3Var, SortedMap sortedMap) {
        super(k3Var, sortedMap);
        this.f41231h = k3Var;
    }

    @Override // java.util.SortedMap
    public final Comparator comparator() {
        return g().comparator();
    }

    @Override // uc.h3
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public SortedSet b() {
        return new l(this.f41231h, g());
    }

    @Override // uc.f, uc.h3, java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public SortedSet keySet() {
        SortedSet sortedSetB = this.f41230g;
        if (sortedSetB == null) {
            sortedSetB = b();
            this.f41230g = sortedSetB;
        }
        return sortedSetB;
    }

    @Override // java.util.SortedMap
    public final Object firstKey() {
        return g().firstKey();
    }

    public SortedMap g() {
        return (SortedMap) this.f41178e;
    }

    public SortedMap headMap(Object obj) {
        return new k(this.f41231h, g().headMap(obj));
    }

    @Override // java.util.SortedMap
    public final Object lastKey() {
        return g().lastKey();
    }

    public SortedMap subMap(Object obj, Object obj2) {
        return new k(this.f41231h, g().subMap(obj, obj2));
    }

    public SortedMap tailMap(Object obj) {
        return new k(this.f41231h, g().tailMap(obj));
    }
}
