package j50;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class f implements Iterator, KMappedMarker {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Iterator f24837c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f24839e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i f24840f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f24836b = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f24838d = -1;

    public f(g gVar) {
        this.f24840f = gVar;
        this.f24837c = gVar.f24841a.iterator();
    }

    public void a() {
        Object next;
        g gVar = (g) this.f24840f;
        do {
            Iterator it = this.f24837c;
            if (!it.hasNext()) {
                this.f24838d = 0;
                return;
            }
            next = it.next();
        } while (((Boolean) gVar.f24843c.invoke(next)).booleanValue() != gVar.f24842b);
        this.f24839e = next;
        this.f24838d = 1;
    }

    public void b() {
        Iterator it = this.f24837c;
        if (it.hasNext()) {
            Object next = it.next();
            if (((Boolean) ((m) this.f24840f).f24857c.invoke(next)).booleanValue()) {
                this.f24838d = 1;
                this.f24839e = next;
                return;
            }
        }
        this.f24838d = 0;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f24836b) {
            case 0:
                if (this.f24838d == -1) {
                    a();
                }
                return this.f24838d == 1;
            default:
                if (this.f24838d == -1) {
                    b();
                }
                return this.f24838d == 1;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f24836b) {
            case 0:
                if (this.f24838d == -1) {
                    a();
                }
                if (this.f24838d == 0) {
                    throw new NoSuchElementException();
                }
                Object obj = this.f24839e;
                this.f24839e = null;
                this.f24838d = -1;
                return obj;
            default:
                if (this.f24838d == -1) {
                    b();
                }
                if (this.f24838d == 0) {
                    throw new NoSuchElementException();
                }
                Object obj2 = this.f24839e;
                this.f24839e = null;
                this.f24838d = -1;
                return obj2;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f24836b) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public f(m mVar) {
        this.f24840f = mVar;
        this.f24837c = ((i) mVar.f24856b).iterator();
    }
}
