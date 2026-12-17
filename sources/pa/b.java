package pa;

import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public class b implements Iterator {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f34627b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Iterator f34628c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Collection f34629d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f34630e;

    public b(com.google.android.gms.internal.mlkit_vision_digital_ink.c3 c3Var, ListIterator listIterator) {
        this.f34630e = c3Var;
        this.f34629d = c3Var.f7020d;
        this.f34628c = listIterator;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public void a() {
        com.google.android.gms.internal.mlkit_vision_digital_ink.c3 c3Var = (com.google.android.gms.internal.mlkit_vision_digital_ink.c3) this.f34630e;
        c3Var.zzb();
        if (c3Var.f7020d != this.f34629d) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f34627b) {
            case 0:
                break;
            default:
                a();
                break;
        }
        return this.f34628c.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f34627b) {
            case 0:
                Map.Entry entry = (Map.Entry) this.f34628c.next();
                this.f34629d = (Collection) entry.getValue();
                Object key = entry.getKey();
                Collection collection = (Collection) entry.getValue();
                f fVar = (f) ((com.google.android.gms.internal.mlkit_vision_digital_ink.y2) this.f34630e).f8300f;
                fVar.getClass();
                List list = (List) collection;
                return new l(key, list instanceof RandomAccess ? new c(fVar, key, list, null) : new com.google.android.gms.internal.mlkit_vision_digital_ink.c3(fVar, key, list, (com.google.android.gms.internal.mlkit_vision_digital_ink.c3) null));
            default:
                a();
                return this.f34628c.next();
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 2 */
    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f34627b) {
            case 0:
                if (!(this.f34629d != null)) {
                    throw new IllegalStateException("no calls to next() since the last call to remove()");
                }
                this.f34628c.remove();
                ((f) ((com.google.android.gms.internal.mlkit_vision_digital_ink.y2) this.f34630e).f8300f).getClass();
                this.f34629d.size();
                this.f34629d.clear();
                this.f34629d = null;
                return;
            default:
                this.f34628c.remove();
                ((com.google.android.gms.internal.mlkit_vision_digital_ink.c3) this.f34630e).b();
                return;
        }
    }

    public b(com.google.android.gms.internal.mlkit_vision_digital_ink.y2 y2Var) {
        this.f34630e = y2Var;
        this.f34628c = y2Var.f8297c.entrySet().iterator();
    }

    public b(com.google.android.gms.internal.mlkit_vision_digital_ink.c3 c3Var) {
        this.f34630e = c3Var;
        Collection collection = c3Var.f7020d;
        this.f34629d = collection;
        this.f34628c = collection instanceof List ? ((List) collection).listIterator() : collection.iterator();
    }
}
