package uc;

import com.google.android.gms.internal.mlkit_vision_digital_ink.h5;
import java.util.Iterator;
import java.util.Map;
import java.util.function.Consumer;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public class v extends h5 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f41337c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f41338d;

    public v(Map map) {
        super(3);
        map.getClass();
        this.f41338d = map;
    }

    public Map a() {
        return (Map) this.f41338d;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        switch (this.f41337c) {
            case 0:
                ((n3) this.f41338d).clear();
                break;
            default:
                a().clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        switch (this.f41337c) {
            case 0:
                boolean z5 = false;
                if (obj instanceof q3) {
                    q3 q3Var = (q3) obj;
                    if (q3Var.a() > 0 && ((n3) this.f41338d).z(q3Var.b()) == q3Var.a()) {
                        z5 = true;
                    }
                }
                return z5;
            default:
                return a().containsKey(obj);
        }
    }

    @Override // java.lang.Iterable
    public void forEach(Consumer consumer) {
        switch (this.f41337c) {
            case 1:
                consumer.getClass();
                ((Map) this.f41338d).forEach(new q1(consumer, 2));
                break;
            default:
                super.forEach(consumer);
                break;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean isEmpty() {
        switch (this.f41337c) {
            case 1:
                return a().isEmpty();
            default:
                return super.isEmpty();
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        switch (this.f41337c) {
            case 0:
                return new d3(((n3) this.f41338d).f41266c.a().entrySet().iterator(), 2);
            default:
                return new d3(a().entrySet().iterator(), 0);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        switch (this.f41337c) {
            case 0:
                boolean z5 = false;
                if (obj instanceof q3) {
                    q3 q3Var = (q3) obj;
                    Object objB = q3Var.b();
                    int iA = q3Var.a();
                    if (iA != 0) {
                        n3 n3Var = (n3) this.f41338d;
                        c0.h(iA, "oldCount");
                        c0.h(0, "newCount");
                        if (n3Var.z(objB) == iA) {
                            n3Var.K0(objB);
                            z5 = true;
                        }
                    }
                }
                return z5;
            default:
                if (!contains(obj)) {
                    return false;
                }
                a().remove(obj);
                return true;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        switch (this.f41337c) {
            case 0:
                return ((n3) this.f41338d).f41266c.a().size();
            default:
                return a().size();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(n3 n3Var) {
        super(3);
        this.f41338d = n3Var;
    }
}
