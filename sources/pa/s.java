package pa;

import java.io.Serializable;
import java.util.AbstractSequentialList;
import java.util.List;
import java.util.ListIterator;
import java.util.function.Predicate;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class s extends AbstractSequentialList implements Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f34928b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f34929c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f34930d;

    public s(List list, mg mgVar) {
        list.getClass();
        this.f34929c = list;
        this.f34930d = mgVar;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        switch (this.f34928b) {
            case 0:
                break;
        }
        return this.f34929c.isEmpty();
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.AbstractSequentialList, java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i11) {
        switch (this.f34928b) {
            case 0:
                return new q(this, this.f34929c.listIterator(i11), 1);
            default:
                return new uc.c3(this, this.f34929c.listIterator(i11), 1);
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.Collection
    public boolean removeIf(Predicate predicate) {
        switch (this.f34928b) {
            case 1:
                predicate.getClass();
                return this.f34929c.removeIf(new ay.m(8, this, predicate));
            default:
                return super.removeIf(predicate);
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.AbstractList
    public final void removeRange(int i11, int i12) {
        switch (this.f34928b) {
            case 0:
                this.f34929c.subList(i11, i12).clear();
                break;
            default:
                this.f34929c.subList(i11, i12).clear();
                break;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        switch (this.f34928b) {
            case 0:
                break;
        }
        return this.f34929c.size();
    }

    public s(List list, tc.k kVar) {
        list.getClass();
        this.f34929c = list;
        this.f34930d = kVar;
    }
}
