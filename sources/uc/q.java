package uc;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.Spliterator;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class q extends u implements Serializable {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final transient Map f41291g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public transient int f41292h;

    public q(Map map) {
        tc.b.e(map.isEmpty());
        this.f41291g = map;
    }

    @Override // uc.i3
    public final void clear() {
        Map map = this.f41291g;
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            ((Collection) it.next()).clear();
        }
        map.clear();
        this.f41292h = 0;
    }

    @Override // uc.u
    public Map d() {
        return new f(this, this.f41291g);
    }

    @Override // uc.u
    public final Collection e() {
        return this instanceof d4 ? new t(this) : new s(this);
    }

    @Override // uc.u
    public Set f() {
        return new g(this, this.f41291g);
    }

    @Override // uc.u
    public final o3 g() {
        return new n3(this);
    }

    @Override // uc.i3
    /* JADX INFO: renamed from: get */
    public Collection n(Object obj) {
        Collection collectionL = (Collection) this.f41291g.get(obj);
        if (collectionL == null) {
            collectionL = l();
        }
        return m(obj, collectionL);
    }

    @Override // uc.u
    public final Collection h() {
        return new com.google.android.gms.internal.mlkit_vision_digital_ink.s3(7, this);
    }

    @Override // uc.u
    public final Iterator i() {
        return new d(this, 1);
    }

    @Override // uc.u
    public final Spliterator j() {
        return c0.q(this.f41291g.entrySet().spliterator(), new tv.j(7), 64, this.f41292h);
    }

    public abstract Collection l();

    public abstract Collection m(Object obj, Collection collection);

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // uc.i3
    public boolean put(Object obj, Object obj2) {
        Map map = this.f41291g;
        Collection collection = (Collection) map.get(obj);
        if (collection != null) {
            if (!collection.add(obj2)) {
                return false;
            }
            this.f41292h++;
            return true;
        }
        Collection collectionL = l();
        if (!collectionL.add(obj2)) {
            throw new AssertionError("New Collection violated the Collection spec");
        }
        this.f41292h++;
        map.put(obj, collectionL);
        return true;
    }

    @Override // uc.i3
    public final int size() {
        return this.f41292h;
    }
}
