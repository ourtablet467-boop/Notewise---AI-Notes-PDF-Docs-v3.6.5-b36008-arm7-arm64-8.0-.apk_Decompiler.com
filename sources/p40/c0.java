package p40;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class c0 implements Iterator, KMappedMarker {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f34254b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f34255c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f34256d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f34257e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d0 f34258f;

    public c0(d0 d0Var) {
        this.f34258f = d0Var;
        this.f34256d = d0Var.f34262e;
        this.f34257e = d0Var.f34261d;
    }

    public final boolean a() {
        this.f34254b = 3;
        int i11 = this.f34256d;
        if (i11 == 0) {
            this.f34254b = 2;
        } else {
            d0 d0Var = this.f34258f;
            Object[] objArr = d0Var.f34259b;
            int i12 = this.f34257e;
            this.f34255c = objArr[i12];
            this.f34254b = 1;
            this.f34257e = (i12 + 1) % d0Var.f34260c;
            this.f34256d = i11 - 1;
        }
        return this.f34254b == 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i11 = this.f34254b;
        if (i11 == 0) {
            return a();
        }
        if (i11 == 1) {
            return true;
        }
        if (i11 == 2) {
            return false;
        }
        throw new IllegalArgumentException("hasNext called when the iterator is in the FAILED state.");
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i11 = this.f34254b;
        if (i11 == 1) {
            this.f34254b = 0;
            return this.f34255c;
        }
        if (i11 == 2 || !a()) {
            throw new NoSuchElementException();
        }
        this.f34254b = 0;
        return this.f34255c;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
