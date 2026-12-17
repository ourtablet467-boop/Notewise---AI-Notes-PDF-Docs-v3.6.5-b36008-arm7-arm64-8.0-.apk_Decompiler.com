package uc;

import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.SortedSet;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class f4 extends e4 implements SortedSet {
    @Override // java.util.SortedSet
    public final Comparator comparator() {
        return ((SortedSet) this.f41176b).comparator();
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.SortedSet
    public final Object first() {
        Iterator it = this.f41176b.iterator();
        it.getClass();
        tc.p pVar = this.f41177c;
        pVar.getClass();
        while (it.hasNext()) {
            Object next = it.next();
            if (pVar.apply(next)) {
                return next;
            }
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.SortedSet
    public final SortedSet headSet(Object obj) {
        return new f4(((SortedSet) this.f41176b).headSet(obj), this.f41177c);
    }

    @Override // java.util.SortedSet
    public final Object last() {
        SortedSet sortedSetHeadSet = (SortedSet) this.f41176b;
        while (true) {
            Object objLast = sortedSetHeadSet.last();
            if (this.f41177c.apply(objLast)) {
                return objLast;
            }
            sortedSetHeadSet = sortedSetHeadSet.headSet(objLast);
        }
    }

    @Override // java.util.SortedSet
    public final SortedSet subSet(Object obj, Object obj2) {
        return new f4(((SortedSet) this.f41176b).subSet(obj, obj2), this.f41177c);
    }

    @Override // java.util.SortedSet
    public final SortedSet tailSet(Object obj) {
        return new f4(((SortedSet) this.f41176b).tailSet(obj), this.f41177c);
    }
}
