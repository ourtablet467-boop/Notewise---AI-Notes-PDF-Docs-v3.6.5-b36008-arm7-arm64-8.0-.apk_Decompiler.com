package uc;

import java.util.Collection;
import java.util.Comparator;
import java.util.Set;
import java.util.SortedSet;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class y4 extends x4 implements SortedSet {
    @Override // uc.x4, uc.s4
    public final Collection b() {
        return (SortedSet) super.b();
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.SortedSet
    public final Comparator comparator() {
        Comparator comparator;
        synchronized (this.f41344c) {
            comparator = ((SortedSet) super.b()).comparator();
        }
        return comparator;
    }

    @Override // uc.x4
    /* JADX INFO: renamed from: d */
    public final Set b() {
        return (SortedSet) super.b();
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.SortedSet
    public final Object first() {
        Object objFirst;
        synchronized (this.f41344c) {
            objFirst = ((SortedSet) super.b()).first();
        }
        return objFirst;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.SortedSet
    public final SortedSet headSet(Object obj) {
        y4 y4Var;
        synchronized (this.f41344c) {
            y4Var = new y4(((SortedSet) super.b()).headSet(obj), this.f41344c);
        }
        return y4Var;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.SortedSet
    public final Object last() {
        Object objLast;
        synchronized (this.f41344c) {
            objLast = ((SortedSet) super.b()).last();
        }
        return objLast;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.SortedSet
    public final SortedSet subSet(Object obj, Object obj2) {
        y4 y4Var;
        synchronized (this.f41344c) {
            y4Var = new y4(((SortedSet) super.b()).subSet(obj, obj2), this.f41344c);
        }
        return y4Var;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.SortedSet
    public final SortedSet tailSet(Object obj) {
        y4 y4Var;
        synchronized (this.f41344c) {
            y4Var = new y4(((SortedSet) super.b()).tailSet(obj), this.f41344c);
        }
        return y4Var;
    }
}
