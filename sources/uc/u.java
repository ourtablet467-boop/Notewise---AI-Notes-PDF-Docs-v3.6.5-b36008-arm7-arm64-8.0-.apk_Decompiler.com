package uc;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.Spliterator;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class u implements i3 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public transient Collection f41321b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public transient Set f41322c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public transient o3 f41323d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public transient Collection f41324e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public transient Map f41325f;

    @Override // uc.i3
    public Map a() {
        Map mapD = this.f41325f;
        if (mapD == null) {
            mapD = d();
            this.f41325f = mapD;
        }
        return mapD;
    }

    public final boolean b(Object obj, Object obj2) {
        Collection collection = (Collection) a().get(obj);
        return collection != null && collection.contains(obj2);
    }

    public boolean c(Object obj) {
        Iterator it = a().values().iterator();
        while (it.hasNext()) {
            if (((Collection) it.next()).contains(obj)) {
                return true;
            }
        }
        return false;
    }

    public abstract Map d();

    public abstract Collection e();

    @Override // uc.i3
    public Collection entries() {
        Collection collectionE = this.f41321b;
        if (collectionE == null) {
            collectionE = e();
            this.f41321b = collectionE;
        }
        return collectionE;
    }

    @Override // uc.i3
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof i3) {
            return a().equals(((i3) obj).a());
        }
        return false;
    }

    public abstract Set f();

    public abstract o3 g();

    public abstract Collection h();

    @Override // uc.i3
    public final int hashCode() {
        return a().hashCode();
    }

    public abstract Iterator i();

    public abstract Spliterator j();

    public Collection k() {
        Collection collectionH = this.f41324e;
        if (collectionH == null) {
            collectionH = h();
            this.f41324e = collectionH;
        }
        return collectionH;
    }

    @Override // uc.i3
    public Set keySet() {
        Set setF = this.f41322c;
        if (setF == null) {
            setF = f();
            this.f41322c = setF;
        }
        return setF;
    }

    @Override // uc.i3
    public boolean remove(Object obj, Object obj2) {
        Collection collection = (Collection) a().get(obj);
        return collection != null && collection.remove(obj2);
    }

    public final String toString() {
        return a().toString();
    }
}
