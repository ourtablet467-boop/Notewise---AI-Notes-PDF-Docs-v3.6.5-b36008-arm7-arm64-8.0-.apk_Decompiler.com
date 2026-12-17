package q40;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class g extends p40.f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f36496b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f f36497c;

    public g(f backing, int i11) {
        this.f36496b = i11;
        switch (i11) {
            case 1:
                Intrinsics.checkNotNullParameter(backing, "backing");
                this.f36497c = backing;
                break;
            default:
                Intrinsics.checkNotNullParameter(backing, "backing");
                this.f36497c = backing;
                break;
        }
    }

    @Override // p40.f
    public final int a() {
        switch (this.f36496b) {
            case 0:
                break;
        }
        return this.f36497c.f36492j;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        switch (this.f36496b) {
            case 0:
                Map.Entry element = (Map.Entry) obj;
                Intrinsics.checkNotNullParameter(element, "element");
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean addAll(Collection elements) {
        switch (this.f36496b) {
            case 0:
                Intrinsics.checkNotNullParameter(elements, "elements");
                throw new UnsupportedOperationException();
            default:
                Intrinsics.checkNotNullParameter(elements, "elements");
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        switch (this.f36496b) {
            case 0:
                this.f36497c.clear();
                break;
            default:
                this.f36497c.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        switch (this.f36496b) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry element = (Map.Entry) obj;
                Intrinsics.checkNotNullParameter(element, "element");
                Intrinsics.checkNotNullParameter(element, "element");
                return this.f36497c.g(element);
            default:
                return this.f36497c.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean containsAll(Collection elements) {
        switch (this.f36496b) {
            case 0:
                Intrinsics.checkNotNullParameter(elements, "elements");
                return this.f36497c.f(elements);
            default:
                return super.containsAll(elements);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        switch (this.f36496b) {
            case 0:
                break;
        }
        return this.f36497c.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.f36496b) {
            case 0:
                f map = this.f36497c;
                map.getClass();
                Intrinsics.checkNotNullParameter(map, "map");
                return new d(map, 0);
            default:
                f map2 = this.f36497c;
                map2.getClass();
                Intrinsics.checkNotNullParameter(map2, "map");
                return new d(map2, 1);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        switch (this.f36496b) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                Intrinsics.checkNotNullParameter(entry, "element");
                f fVar = this.f36497c;
                fVar.getClass();
                Intrinsics.checkNotNullParameter(entry, "entry");
                fVar.d();
                int i11 = fVar.i(entry.getKey());
                if (i11 < 0) {
                    return false;
                }
                Object[] objArr = fVar.f36485c;
                Intrinsics.checkNotNull(objArr);
                if (!Intrinsics.areEqual(objArr[i11], entry.getValue())) {
                    return false;
                }
                fVar.m(i11);
                return true;
            default:
                f fVar2 = this.f36497c;
                fVar2.d();
                int i12 = fVar2.i(obj);
                if (i12 < 0) {
                    return false;
                }
                fVar2.m(i12);
                return true;
        }
    }

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean removeAll(Collection elements) {
        switch (this.f36496b) {
            case 0:
                Intrinsics.checkNotNullParameter(elements, "elements");
                this.f36497c.d();
                break;
            default:
                Intrinsics.checkNotNullParameter(elements, "elements");
                this.f36497c.d();
                break;
        }
        return super.removeAll(elements);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean retainAll(Collection elements) {
        switch (this.f36496b) {
            case 0:
                Intrinsics.checkNotNullParameter(elements, "elements");
                this.f36497c.d();
                break;
            default:
                Intrinsics.checkNotNullParameter(elements, "elements");
                this.f36497c.d();
                break;
        }
        return super.retainAll(elements);
    }
}
