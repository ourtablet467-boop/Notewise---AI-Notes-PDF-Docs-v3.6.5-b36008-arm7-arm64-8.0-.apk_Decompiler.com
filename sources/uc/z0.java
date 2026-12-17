package uc;

import java.util.Collection;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.Set;
import java.util.Spliterator;
import java.util.function.BiConsumer;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class z0 extends l1 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final transient EnumMap f41359f;

    public z0(EnumMap enumMap) {
        this.f41359f = enumMap;
        tc.b.e(!enumMap.isEmpty());
    }

    @Override // uc.l1, java.util.Map
    public final boolean containsKey(Object obj) {
        return this.f41359f.containsKey(obj);
    }

    @Override // uc.l1, java.util.Map
    public final /* bridge */ /* synthetic */ Set entrySet() {
        return entrySet();
    }

    @Override // uc.l1, java.util.Map
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof z0) {
            obj = ((z0) obj).f41359f;
        }
        return this.f41359f.equals(obj);
    }

    @Override // uc.l1
    public final h2 f() {
        return new k1(this);
    }

    @Override // java.util.Map
    public final void forEach(BiConsumer biConsumer) {
        this.f41359f.forEach(biConsumer);
    }

    @Override // uc.l1
    public final h2 g() {
        return new r1(this, 0);
    }

    @Override // uc.l1, java.util.Map
    public final Object get(Object obj) {
        return this.f41359f.get(obj);
    }

    @Override // uc.l1
    public final x0 h() {
        return new v1(1, this);
    }

    @Override // uc.l1
    public final e5 j() {
        Iterator it = this.f41359f.keySet().iterator();
        it.getClass();
        return it instanceof e5 ? (e5) it : new o2(it, 0);
    }

    @Override // uc.l1, java.util.Map
    public final /* bridge */ /* synthetic */ Set keySet() {
        return keySet();
    }

    @Override // uc.l1
    public final Spliterator l() {
        return this.f41359f.keySet().spliterator();
    }

    @Override // java.util.Map
    public final int size() {
        return this.f41359f.size();
    }

    @Override // uc.l1, java.util.Map
    public final /* bridge */ /* synthetic */ Collection values() {
        return values();
    }
}
