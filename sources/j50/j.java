package j50;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;
import na.sc;
import o40.w;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class j implements Iterator, t40.c, KMappedMarker {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f24848b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f24849c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Iterator f24850d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public t40.c f24851e;

    public final RuntimeException b() {
        int i11 = this.f24848b;
        if (i11 == 4) {
            return new NoSuchElementException();
        }
        if (i11 == 5) {
            return new IllegalStateException("Iterator has failed.");
        }
        return new IllegalStateException("Unexpected state of the iterator: " + this.f24848b);
    }

    public final void e(Object obj, v40.h frame) {
        this.f24849c = obj;
        this.f24848b = 3;
        this.f24851e = frame;
        u40.a aVar = u40.a.f40975b;
        Intrinsics.checkNotNullParameter(frame, "frame");
    }

    @Override // t40.c
    public final t40.i getContext() {
        return t40.j.f39952b;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        while (true) {
            int i11 = this.f24848b;
            if (i11 != 0) {
                if (i11 != 1) {
                    if (i11 == 2 || i11 == 3) {
                        return true;
                    }
                    if (i11 == 4) {
                        return false;
                    }
                    throw b();
                }
                Iterator it = this.f24850d;
                Intrinsics.checkNotNull(it);
                if (it.hasNext()) {
                    this.f24848b = 2;
                    return true;
                }
                this.f24850d = null;
            }
            this.f24848b = 5;
            t40.c cVar = this.f24851e;
            Intrinsics.checkNotNull(cVar);
            this.f24851e = null;
            cVar.resumeWith(w.f31517a);
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i11 = this.f24848b;
        if (i11 == 0 || i11 == 1) {
            if (hasNext()) {
                return next();
            }
            throw new NoSuchElementException();
        }
        if (i11 == 2) {
            this.f24848b = 1;
            Iterator it = this.f24850d;
            Intrinsics.checkNotNull(it);
            return it.next();
        }
        if (i11 != 3) {
            throw b();
        }
        this.f24848b = 0;
        Object obj = this.f24849c;
        this.f24849c = null;
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // t40.c
    public final void resumeWith(Object obj) {
        sc.b(obj);
        this.f24848b = 4;
    }
}
