package pa;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class b0 implements Iterator {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f34631b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Iterator f34632c;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public b0(Iterator it, int i11) {
        this.f34631b = i11;
        switch (i11) {
            case 1:
                it.getClass();
                this.f34632c = it;
                break;
            default:
                it.getClass();
                this.f34632c = it;
                break;
        }
    }

    public abstract Object a(Object obj);

    public abstract Object b(Object obj);

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f34631b) {
            case 0:
                break;
        }
        return this.f34632c.hasNext();
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f34631b) {
            case 0:
                return b(this.f34632c.next());
            default:
                return a(this.f34632c.next());
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f34631b) {
            case 0:
                this.f34632c.remove();
                break;
            default:
                this.f34632c.remove();
                break;
        }
    }
}
