package uc;

import java.util.Collection;
import java.util.Iterator;
import java.util.Spliterator;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.stream.Stream;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public class s4 extends v4 implements Collection {
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.Collection
    public final boolean add(Object obj) {
        boolean zAdd;
        synchronized (this.f41344c) {
            zAdd = b().add(obj);
        }
        return zAdd;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.Collection
    public final boolean addAll(Collection collection) {
        boolean zAddAll;
        synchronized (this.f41344c) {
            zAddAll = b().addAll(collection);
        }
        return zAddAll;
    }

    public Collection b() {
        return (Collection) this.f41343b;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.Collection
    public final void clear() {
        synchronized (this.f41344c) {
            b().clear();
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public boolean contains(Object obj) {
        boolean zContains;
        synchronized (this.f41344c) {
            zContains = b().contains(obj);
        }
        return zContains;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public boolean containsAll(Collection collection) {
        boolean zContainsAll;
        synchronized (this.f41344c) {
            zContainsAll = b().containsAll(collection);
        }
        return zContainsAll;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.lang.Iterable
    public final void forEach(Consumer consumer) {
        synchronized (this.f41344c) {
            b().forEach(consumer);
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.Collection
    public final boolean isEmpty() {
        boolean zIsEmpty;
        synchronized (this.f41344c) {
            zIsEmpty = b().isEmpty();
        }
        return zIsEmpty;
    }

    public Iterator iterator() {
        return b().iterator();
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.Collection
    public final Stream parallelStream() {
        Stream streamParallelStream;
        synchronized (this.f41344c) {
            streamParallelStream = b().parallelStream();
        }
        return streamParallelStream;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public boolean remove(Object obj) {
        boolean zRemove;
        synchronized (this.f41344c) {
            zRemove = b().remove(obj);
        }
        return zRemove;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public boolean removeAll(Collection collection) {
        boolean zRemoveAll;
        synchronized (this.f41344c) {
            zRemoveAll = b().removeAll(collection);
        }
        return zRemoveAll;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.Collection
    public final boolean removeIf(Predicate predicate) {
        boolean zRemoveIf;
        synchronized (this.f41344c) {
            zRemoveIf = b().removeIf(predicate);
        }
        return zRemoveIf;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public boolean retainAll(Collection collection) {
        boolean zRetainAll;
        synchronized (this.f41344c) {
            zRetainAll = b().retainAll(collection);
        }
        return zRetainAll;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.Collection
    public final int size() {
        int size;
        synchronized (this.f41344c) {
            size = b().size();
        }
        return size;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.Collection, java.lang.Iterable
    public final Spliterator spliterator() {
        Spliterator spliterator;
        synchronized (this.f41344c) {
            spliterator = b().spliterator();
        }
        return spliterator;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.Collection
    public final Stream stream() {
        Stream stream;
        synchronized (this.f41344c) {
            stream = b().stream();
        }
        return stream;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public Object[] toArray() {
        Object[] array;
        synchronized (this.f41344c) {
            array = b().toArray();
        }
        return array;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public Object[] toArray(Object[] objArr) {
        Object[] array;
        synchronized (this.f41344c) {
            array = b().toArray(objArr);
        }
        return array;
    }
}
