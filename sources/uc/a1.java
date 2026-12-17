package uc;

import java.util.Collection;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.Spliterator;
import java.util.function.Consumer;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a1 extends h2 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient EnumSet f41113d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public transient int f41114e;

    public a1(EnumSet enumSet) {
        this.f41113d = enumSet;
    }

    @Override // uc.x0, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f41113d.contains(obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean containsAll(Collection collection) {
        if (collection instanceof a1) {
            collection = ((a1) collection).f41113d;
        }
        return this.f41113d.containsAll(collection);
    }

    @Override // uc.h2, java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof a1) {
            obj = ((a1) obj).f41113d;
        }
        return this.f41113d.equals(obj);
    }

    @Override // uc.x0
    public final boolean f() {
        return false;
    }

    @Override // java.lang.Iterable
    public final void forEach(Consumer consumer) {
        this.f41113d.forEach(consumer);
    }

    @Override // uc.x0
    /* JADX INFO: renamed from: g */
    public final e5 iterator() {
        Iterator it = this.f41113d.iterator();
        it.getClass();
        return it instanceof e5 ? (e5) it : new o2(it, 0);
    }

    @Override // uc.h2, java.util.Collection, java.util.Set
    public final int hashCode() {
        int iHashCode = this.f41114e;
        if (iHashCode == 0) {
            iHashCode = this.f41113d.hashCode();
            this.f41114e = iHashCode;
        }
        return iHashCode;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return this.f41113d.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f41113d.size();
    }

    @Override // uc.x0, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Spliterator spliterator() {
        return this.f41113d.spliterator();
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return this.f41113d.toString();
    }
}
