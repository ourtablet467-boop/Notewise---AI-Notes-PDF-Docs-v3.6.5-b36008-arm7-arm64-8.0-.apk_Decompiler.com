package q40;

import java.util.AbstractList;
import java.util.ConcurrentModificationException;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMutableListIterator;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class a implements ListIterator, KMutableListIterator {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f36465b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f36466c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f36467d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f36468e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p40.e f36469f;

    public a(c list, int i11) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.f36469f = list;
        this.f36466c = i11;
        this.f36467d = -1;
        this.f36468e = ((AbstractList) list).modCount;
    }

    public void a() {
        if (((AbstractList) ((b) this.f36469f).f36474f).modCount != this.f36468e) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        switch (this.f36465b) {
            case 0:
                a();
                b bVar = (b) this.f36469f;
                int i11 = this.f36466c;
                this.f36466c = i11 + 1;
                bVar.add(i11, obj);
                this.f36467d = -1;
                this.f36468e = ((AbstractList) bVar).modCount;
                break;
            default:
                b();
                c cVar = (c) this.f36469f;
                int i12 = this.f36466c;
                this.f36466c = i12 + 1;
                cVar.add(i12, obj);
                this.f36467d = -1;
                this.f36468e = ((AbstractList) cVar).modCount;
                break;
        }
    }

    public void b() {
        if (((AbstractList) ((c) this.f36469f)).modCount != this.f36468e) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        switch (this.f36465b) {
            case 0:
                return this.f36466c < ((b) this.f36469f).f36472d;
            default:
                return this.f36466c < ((c) this.f36469f).f36477c;
        }
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        switch (this.f36465b) {
            case 0:
                return this.f36466c > 0;
            default:
                return this.f36466c > 0;
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        switch (this.f36465b) {
            case 0:
                a();
                int i11 = this.f36466c;
                b bVar = (b) this.f36469f;
                if (i11 >= bVar.f36472d) {
                    throw new NoSuchElementException();
                }
                this.f36466c = i11 + 1;
                this.f36467d = i11;
                return bVar.f36470b[bVar.f36471c + i11];
            default:
                b();
                int i12 = this.f36466c;
                c cVar = (c) this.f36469f;
                if (i12 >= cVar.f36477c) {
                    throw new NoSuchElementException();
                }
                this.f36466c = i12 + 1;
                this.f36467d = i12;
                return cVar.f36476b[i12];
        }
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        switch (this.f36465b) {
            case 0:
                break;
        }
        return this.f36466c;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        switch (this.f36465b) {
            case 0:
                a();
                int i11 = this.f36466c;
                if (i11 <= 0) {
                    throw new NoSuchElementException();
                }
                int i12 = i11 - 1;
                this.f36466c = i12;
                this.f36467d = i12;
                b bVar = (b) this.f36469f;
                return bVar.f36470b[bVar.f36471c + i12];
            default:
                b();
                int i13 = this.f36466c;
                if (i13 <= 0) {
                    throw new NoSuchElementException();
                }
                int i14 = i13 - 1;
                this.f36466c = i14;
                this.f36467d = i14;
                return ((c) this.f36469f).f36476b[i14];
        }
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        int i11;
        switch (this.f36465b) {
            case 0:
                i11 = this.f36466c;
                break;
            default:
                i11 = this.f36466c;
                break;
        }
        return i11 - 1;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        switch (this.f36465b) {
            case 0:
                b bVar = (b) this.f36469f;
                a();
                int i11 = this.f36467d;
                if (i11 == -1) {
                    throw new IllegalStateException("Call next() or previous() before removing element from the iterator.");
                }
                bVar.b(i11);
                this.f36466c = this.f36467d;
                this.f36467d = -1;
                this.f36468e = ((AbstractList) bVar).modCount;
                return;
            default:
                c cVar = (c) this.f36469f;
                b();
                int i12 = this.f36467d;
                if (i12 == -1) {
                    throw new IllegalStateException("Call next() or previous() before removing element from the iterator.");
                }
                cVar.b(i12);
                this.f36466c = this.f36467d;
                this.f36467d = -1;
                this.f36468e = ((AbstractList) cVar).modCount;
                return;
        }
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        switch (this.f36465b) {
            case 0:
                a();
                int i11 = this.f36467d;
                if (i11 == -1) {
                    throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.");
                }
                ((b) this.f36469f).set(i11, obj);
                return;
            default:
                b();
                int i12 = this.f36467d;
                if (i12 == -1) {
                    throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.");
                }
                ((c) this.f36469f).set(i12, obj);
                return;
        }
    }

    public a(b list, int i11) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.f36469f = list;
        this.f36466c = i11;
        this.f36467d = -1;
        this.f36468e = ((AbstractList) list).modCount;
    }
}
