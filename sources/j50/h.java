package j50;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class h implements Iterator, KMappedMarker {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f24844b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f24845c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f24846d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i f24847e;

    public h(l lVar) {
        this.f24844b = 1;
        this.f24847e = lVar;
        this.f24846d = lVar.f24852a.iterator();
    }

    public void a() {
        Object objInvoke;
        m mVar = (m) this.f24847e;
        if (this.f24845c == -2) {
            objInvoke = ((Function0) mVar.f24856b).invoke();
        } else {
            d50.a aVar = mVar.f24857c;
            Object obj = this.f24846d;
            Intrinsics.checkNotNull(obj);
            objInvoke = aVar.invoke(obj);
        }
        this.f24846d = objInvoke;
        this.f24845c = objInvoke == null ? 0 : 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f24844b) {
            case 0:
                if (this.f24845c < 0) {
                    a();
                }
                return this.f24845c == 1;
            default:
                l lVar = (l) this.f24847e;
                Iterator it = (Iterator) this.f24846d;
                while (this.f24845c < lVar.f24853b && it.hasNext()) {
                    it.next();
                    this.f24845c++;
                }
                return this.f24845c < lVar.f24854c && it.hasNext();
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f24844b) {
            case 0:
                if (this.f24845c < 0) {
                    a();
                }
                if (this.f24845c == 0) {
                    throw new NoSuchElementException();
                }
                Object obj = this.f24846d;
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type T of kotlin.sequences.GeneratorSequence");
                this.f24845c = -1;
                return obj;
            default:
                l lVar = (l) this.f24847e;
                Iterator it = (Iterator) this.f24846d;
                while (this.f24845c < lVar.f24853b && it.hasNext()) {
                    it.next();
                    this.f24845c++;
                }
                int i11 = this.f24845c;
                if (i11 >= lVar.f24854c) {
                    throw new NoSuchElementException();
                }
                this.f24845c = i11 + 1;
                return it.next();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f24844b) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public h(m mVar) {
        this.f24844b = 0;
        this.f24847e = mVar;
        this.f24845c = -2;
    }
}
