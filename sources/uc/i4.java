package uc;

import java.util.Comparator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class i4 extends h3 implements SortedMap {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j4 f41215e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ j4 f41216f;

    public i4(j4 j4Var) {
        this.f41216f = j4Var;
        this.f41215e = j4Var;
    }

    @Override // uc.h3
    public final Set a() {
        return new n4(this);
    }

    @Override // uc.h3
    public final Set b() {
        return new g3(this);
    }

    @Override // java.util.SortedMap
    public final Comparator comparator() {
        return this.f41216f.f41227c.comparator();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        boolean zContainsKey;
        boolean z5 = false;
        if (obj != null) {
            SortedMap sortedMap = this.f41215e.f41227c;
            sortedMap.getClass();
            try {
                zContainsKey = sortedMap.containsKey(obj);
            } catch (ClassCastException | NullPointerException unused) {
                zContainsKey = false;
            }
            if (zContainsKey) {
                z5 = true;
            }
        }
        return z5;
    }

    @Override // java.util.SortedMap
    public final Object firstKey() {
        return this.f41216f.f41227c.firstKey();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        boolean zContainsKey;
        j4 j4Var = this.f41215e;
        boolean z5 = false;
        if (obj != null) {
            SortedMap sortedMap = j4Var.f41227c;
            sortedMap.getClass();
            try {
                zContainsKey = sortedMap.containsKey(obj);
            } catch (ClassCastException | NullPointerException unused) {
                zContainsKey = false;
            }
            if (zContainsKey) {
                z5 = true;
            }
        }
        if (!z5) {
            return null;
        }
        Objects.requireNonNull(obj);
        return j4Var.c(obj);
    }

    @Override // java.util.SortedMap
    public final SortedMap headMap(Object obj) {
        obj.getClass();
        j4 j4Var = this.f41216f;
        return new j4(j4Var.f41227c.headMap(obj), j4Var.f41228d).a();
    }

    @Override // uc.h3, java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        return (SortedSet) super.keySet();
    }

    @Override // java.util.SortedMap
    public final Object lastKey() {
        return this.f41216f.f41227c.lastKey();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        if (obj == null) {
            return null;
        }
        return (Map) this.f41215e.f41227c.remove(obj);
    }

    @Override // java.util.SortedMap
    public final SortedMap subMap(Object obj, Object obj2) {
        obj.getClass();
        obj2.getClass();
        j4 j4Var = this.f41216f;
        return new j4(j4Var.f41227c.subMap(obj, obj2), j4Var.f41228d).a();
    }

    @Override // java.util.SortedMap
    public final SortedMap tailMap(Object obj) {
        obj.getClass();
        j4 j4Var = this.f41216f;
        return new j4(j4Var.f41227c.tailMap(obj), j4Var.f41228d).a();
    }
}
