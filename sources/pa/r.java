package pa;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import java.util.function.Predicate;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class r extends AbstractList implements RandomAccess, Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f34914b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f34915c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f34916d;

    public r(List list, mg mgVar) {
        list.getClass();
        this.f34915c = list;
        this.f34916d = mgVar;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i11) {
        switch (this.f34914b) {
            case 0:
                return ((mg) this.f34916d).zza(this.f34915c.get(i11));
            default:
                return ((tc.k) this.f34916d).apply(this.f34915c.get(i11));
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        switch (this.f34914b) {
            case 0:
                break;
        }
        return this.f34915c.isEmpty();
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        switch (this.f34914b) {
            case 0:
                break;
        }
        return listIterator();
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i11) {
        switch (this.f34914b) {
            case 0:
                return new q(this, this.f34915c.listIterator(i11), 0);
            default:
                return new uc.c3(this, this.f34915c.listIterator(i11), 0);
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.AbstractList, java.util.List
    public final Object remove(int i11) {
        switch (this.f34914b) {
            case 0:
                return ((mg) this.f34916d).zza(this.f34915c.remove(i11));
            default:
                return ((tc.k) this.f34916d).apply(this.f34915c.remove(i11));
        }
    }

    @Override // java.util.Collection
    public boolean removeIf(Predicate predicate) {
        switch (this.f34914b) {
            case 1:
                predicate.getClass();
                return this.f34915c.removeIf(new ay.m(7, this, predicate));
            default:
                return super.removeIf(predicate);
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.AbstractList
    public final void removeRange(int i11, int i12) {
        switch (this.f34914b) {
            case 0:
                this.f34915c.subList(i11, i12).clear();
                break;
            default:
                this.f34915c.subList(i11, i12).clear();
                break;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        switch (this.f34914b) {
            case 0:
                break;
        }
        return this.f34915c.size();
    }

    public r(List list, tc.k kVar) {
        list.getClass();
        this.f34915c = list;
        this.f34916d = kVar;
    }
}
