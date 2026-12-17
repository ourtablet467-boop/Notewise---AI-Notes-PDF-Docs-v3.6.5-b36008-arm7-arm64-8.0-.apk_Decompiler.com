package uc;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class s2 implements Iterator {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Iterator f41309b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f41310c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f41311d;

    public s2(Iterator it) {
        it.getClass();
        this.f41309b = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f41310c || this.f41309b.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!this.f41310c) {
            return this.f41309b.next();
        }
        Object obj = this.f41311d;
        this.f41310c = false;
        this.f41311d = null;
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        tc.b.p("Can't remove after you've peeked at next", !this.f41310c);
        this.f41309b.remove();
    }
}
