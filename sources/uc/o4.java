package uc;

import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class o4 extends v4 implements Map {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public transient x4 f41275d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public transient q4 f41276e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public transient r4 f41277f;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final Object b(Object obj) {
        Object obj2;
        synchronized (this.f41344c) {
            obj2 = ((Map) this.f41343b).get(obj);
        }
        return obj2;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.Map
    public final void clear() {
        synchronized (this.f41344c) {
            ((Map) this.f41343b).clear();
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.Map
    public final Object compute(Object obj, BiFunction biFunction) {
        Object objCompute;
        synchronized (this.f41344c) {
            objCompute = ((Map) this.f41343b).compute(obj, biFunction);
        }
        return objCompute;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.Map
    public final Object computeIfAbsent(Object obj, Function function) {
        Object objComputeIfAbsent;
        synchronized (this.f41344c) {
            objComputeIfAbsent = ((Map) this.f41343b).computeIfAbsent(obj, function);
        }
        return objComputeIfAbsent;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.Map
    public final Object computeIfPresent(Object obj, BiFunction biFunction) {
        Object objComputeIfPresent;
        synchronized (this.f41344c) {
            objComputeIfPresent = ((Map) this.f41343b).computeIfPresent(obj, biFunction);
        }
        return objComputeIfPresent;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        boolean zContainsKey;
        synchronized (this.f41344c) {
            zContainsKey = ((Map) this.f41343b).containsKey(obj);
        }
        return zContainsKey;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return ((s4) values()).contains(obj);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.Map
    public final Set entrySet() {
        q4 q4Var;
        synchronized (this.f41344c) {
            try {
                if (this.f41276e == null) {
                    this.f41276e = new q4(((Map) this.f41343b).entrySet(), this.f41344c);
                }
                q4Var = this.f41276e;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return q4Var;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.Map
    public final boolean equals(Object obj) {
        boolean zEquals;
        if (obj == this) {
            return true;
        }
        synchronized (this.f41344c) {
            zEquals = ((Map) this.f41343b).equals(obj);
        }
        return zEquals;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.Map
    public final void forEach(BiConsumer biConsumer) {
        synchronized (this.f41344c) {
            ((Map) this.f41343b).forEach(biConsumer);
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.Map
    public final Object get(Object obj) {
        s4 s4VarA;
        synchronized (this.f41344c) {
            Collection collection = (Collection) b(obj);
            s4VarA = collection == null ? null : c0.a(this.f41344c, collection);
        }
        return s4VarA;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.Map
    public final Object getOrDefault(Object obj, Object obj2) {
        Object orDefault;
        synchronized (this.f41344c) {
            orDefault = ((Map) this.f41343b).getOrDefault(obj, obj2);
        }
        return orDefault;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.Map
    public final int hashCode() {
        int iHashCode;
        synchronized (this.f41344c) {
            iHashCode = ((Map) this.f41343b).hashCode();
        }
        return iHashCode;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.Map
    public final boolean isEmpty() {
        boolean zIsEmpty;
        synchronized (this.f41344c) {
            zIsEmpty = ((Map) this.f41343b).isEmpty();
        }
        return zIsEmpty;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.Map
    public final Set keySet() {
        x4 x4Var;
        synchronized (this.f41344c) {
            try {
                if (this.f41275d == null) {
                    this.f41275d = new x4(((Map) this.f41343b).keySet(), this.f41344c);
                }
                x4Var = this.f41275d;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return x4Var;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.Map
    public final Object merge(Object obj, Object obj2, BiFunction biFunction) {
        Object objMerge;
        synchronized (this.f41344c) {
            objMerge = ((Map) this.f41343b).merge(obj, obj2, biFunction);
        }
        return objMerge;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        Object objPut;
        synchronized (this.f41344c) {
            objPut = ((Map) this.f41343b).put(obj, obj2);
        }
        return objPut;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.Map
    public final void putAll(Map map) {
        synchronized (this.f41344c) {
            ((Map) this.f41343b).putAll(map);
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.Map
    public final Object putIfAbsent(Object obj, Object obj2) {
        Object objPutIfAbsent;
        synchronized (this.f41344c) {
            objPutIfAbsent = ((Map) this.f41343b).putIfAbsent(obj, obj2);
        }
        return objPutIfAbsent;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.Map
    public final Object remove(Object obj) {
        Object objRemove;
        synchronized (this.f41344c) {
            objRemove = ((Map) this.f41343b).remove(obj);
        }
        return objRemove;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.Map
    public final boolean replace(Object obj, Object obj2, Object obj3) {
        boolean zReplace;
        synchronized (this.f41344c) {
            zReplace = ((Map) this.f41343b).replace(obj, obj2, obj3);
        }
        return zReplace;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.Map
    public final void replaceAll(BiFunction biFunction) {
        synchronized (this.f41344c) {
            ((Map) this.f41343b).replaceAll(biFunction);
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.Map
    public final int size() {
        int size;
        synchronized (this.f41344c) {
            size = ((Map) this.f41343b).size();
        }
        return size;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.Map
    public final Collection values() {
        r4 r4Var;
        synchronized (this.f41344c) {
            try {
                if (this.f41277f == null) {
                    this.f41277f = new r4(((Map) this.f41343b).values(), this.f41344c);
                }
                r4Var = this.f41277f;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return r4Var;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.Map
    public final boolean remove(Object obj, Object obj2) {
        boolean zRemove;
        synchronized (this.f41344c) {
            zRemove = ((Map) this.f41343b).remove(obj, obj2);
        }
        return zRemove;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.Map
    public final Object replace(Object obj, Object obj2) {
        Object objReplace;
        synchronized (this.f41344c) {
            objReplace = ((Map) this.f41343b).replace(obj, obj2);
        }
        return objReplace;
    }
}
