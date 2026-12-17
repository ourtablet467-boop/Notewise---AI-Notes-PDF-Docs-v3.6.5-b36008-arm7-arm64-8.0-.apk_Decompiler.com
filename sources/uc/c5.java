package uc;

import java.util.Comparator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.SortedMap;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class c5 extends l4 implements SortedMap {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f41148e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f41149f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public transient SortedMap f41150g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ d5 f41151h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c5(d5 d5Var, Object obj, Object obj2, Object obj3) {
        super(d5Var, obj);
        this.f41151h = d5Var;
        this.f41148e = obj2;
        this.f41149f = obj3;
        tc.b.e(obj2 == null || obj3 == null || d5Var.f41165f.compare(obj2, obj3) <= 0);
    }

    @Override // uc.l4
    public final Map a() {
        g();
        SortedMap sortedMapHeadMap = this.f41150g;
        if (sortedMapHeadMap == null) {
            return null;
        }
        Object obj = this.f41148e;
        if (obj != null) {
            sortedMapHeadMap = sortedMapHeadMap.tailMap(obj);
        }
        Object obj2 = this.f41149f;
        if (obj2 != null) {
            sortedMapHeadMap = sortedMapHeadMap.headMap(obj2);
        }
        return sortedMapHeadMap;
    }

    @Override // java.util.SortedMap
    public final Comparator comparator() {
        return this.f41151h.f41165f;
    }

    @Override // uc.l4, java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        return f(obj) && super.containsKey(obj);
    }

    @Override // uc.l4
    public final void d() {
        g();
        SortedMap sortedMap = this.f41150g;
        if (sortedMap != null && sortedMap.isEmpty()) {
            this.f41151h.f41227c.remove(this.f41245b);
            this.f41150g = null;
            this.f41246c = null;
        }
    }

    public final boolean f(Object obj) {
        if (obj != null) {
            d5 d5Var = this.f41151h;
            Object obj2 = this.f41148e;
            if (obj2 == null || d5Var.f41165f.compare(obj2, obj) <= 0) {
                Object obj3 = this.f41149f;
                if (obj3 != null) {
                    if (d5Var.f41165f.compare(obj3, obj) > 0) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.SortedMap
    public final Object firstKey() {
        e();
        Map map = this.f41246c;
        if (map != null) {
            return ((SortedMap) map).firstKey();
        }
        throw new NoSuchElementException();
    }

    public final void g() {
        SortedMap sortedMap = this.f41151h.f41227c;
        SortedMap sortedMap2 = this.f41150g;
        Object obj = this.f41245b;
        if (sortedMap2 == null || (sortedMap2.isEmpty() && sortedMap.containsKey(obj))) {
            this.f41150g = (SortedMap) sortedMap.get(obj);
        }
    }

    @Override // java.util.SortedMap
    public final SortedMap headMap(Object obj) {
        obj.getClass();
        tc.b.e(f(obj));
        return new c5(this.f41151h, this.f41245b, this.f41148e, obj);
    }

    @Override // java.util.AbstractMap, java.util.Map, java.util.SortedMap
    public final Set keySet() {
        return new g3(this);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.SortedMap
    public final Object lastKey() {
        e();
        Map map = this.f41246c;
        if (map != null) {
            return ((SortedMap) map).lastKey();
        }
        throw new NoSuchElementException();
    }

    @Override // uc.l4, java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        obj.getClass();
        tc.b.e(f(obj));
        return super.put(obj, obj2);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    @Override // java.util.SortedMap
    public final SortedMap subMap(Object obj, Object obj2) {
        boolean z5;
        obj.getClass();
        if (f(obj)) {
            obj2.getClass();
            if (f(obj2)) {
                z5 = true;
            } else {
                z5 = false;
            }
        } else {
            z5 = false;
        }
        tc.b.e(z5);
        return new c5(this.f41151h, this.f41245b, obj, obj2);
    }

    @Override // java.util.SortedMap
    public final SortedMap tailMap(Object obj) {
        obj.getClass();
        tc.b.e(f(obj));
        return new c5(this.f41151h, this.f41245b, obj, this.f41149f);
    }
}
