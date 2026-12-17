package uc;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.Spliterator;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class y1 extends z implements Serializable {
    final transient l1 map;
    final transient int size;

    public y1(l1 l1Var, int i11) {
        this.map = l1Var;
        this.size = i11;
    }

    @Override // uc.u
    public final boolean c(Object obj) {
        return obj != null && super.c(obj);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // uc.i3
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // uc.u
    public final Map d() {
        throw new AssertionError("should never be called");
    }

    @Override // uc.u
    public final Collection e() {
        return new v1(0, this);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // uc.u
    public final Set f() {
        throw new AssertionError("unreachable");
    }

    @Override // uc.u
    public final o3 g() {
        return new w1(this);
    }

    @Override // uc.u
    public final Collection h() {
        return new x1(this);
    }

    @Override // uc.u
    public final Iterator i() {
        return new t1(this);
    }

    @Override // uc.u
    public final Spliterator j() {
        return c0.q(a().entrySet().spliterator(), new tv.j(14), (this instanceof d4 ? 1 : 0) | 64, this.size);
    }

    @Override // uc.u, uc.i3
    public final Set keySet() {
        return this.map.keySet();
    }

    @Override // uc.u, uc.i3
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public l1 a() {
        return this.map;
    }

    @Override // uc.u, uc.i3
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public x0 entries() {
        return (x0) super.entries();
    }

    public abstract x0 n(Object obj);

    public final h2 o() {
        return this.map.keySet();
    }

    public final x0 p() {
        return (x0) super.k();
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // uc.i3
    public final boolean put(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // uc.u, uc.i3
    public final boolean remove(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // uc.i3
    public final int size() {
        return this.size;
    }
}
