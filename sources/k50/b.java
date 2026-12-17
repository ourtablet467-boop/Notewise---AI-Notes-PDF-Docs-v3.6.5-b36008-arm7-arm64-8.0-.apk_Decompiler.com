package k50;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;
import la.r9;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class b implements Iterator, KMappedMarker {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f25824b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f25825c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f25826d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public h50.f f25827e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f25828f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ c f25829g;

    public b(c cVar) {
        this.f25829g = cVar;
        int iB = r9.b(0, cVar.f25830a.length());
        this.f25825c = iB;
        this.f25826d = iB;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001a  */
    /* JADX WARN: Code duplicated, block: B:12:0x0022 A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Code duplicated, block: B:18:0x0075  */
    public final void a() {
        o40.h hVar;
        int i11 = this.f25826d;
        if (i11 < 0) {
            this.f25824b = 0;
            this.f25827e = null;
            return;
        }
        c cVar = this.f25829g;
        int i12 = cVar.f25831b;
        if (i12 > 0) {
            int i13 = this.f25828f + 1;
            this.f25828f = i13;
            if (i13 >= i12) {
                this.f25827e = new h50.f(this.f25825c, r.m(cVar.f25830a), 1);
                this.f25826d = -1;
            } else if (i11 > cVar.f25830a.length() && (hVar = (o40.h) cVar.f25832c.invoke(cVar.f25830a, Integer.valueOf(this.f25826d))) != null) {
                int iIntValue = ((Number) hVar.f31491b).intValue();
                int iIntValue2 = ((Number) hVar.f31492c).intValue();
                this.f25827e = r9.f(this.f25825c, iIntValue);
                int i14 = iIntValue + iIntValue2;
                this.f25825c = i14;
                this.f25826d = i14 + (iIntValue2 == 0 ? 1 : 0);
            } else {
                this.f25827e = new h50.f(this.f25825c, r.m(cVar.f25830a), 1);
                this.f25826d = -1;
            }
        } else if (i11 > cVar.f25830a.length()) {
            this.f25827e = new h50.f(this.f25825c, r.m(cVar.f25830a), 1);
            this.f25826d = -1;
        } else {
            int iIntValue3 = ((Number) hVar.f31491b).intValue();
            int iIntValue4 = ((Number) hVar.f31492c).intValue();
            this.f25827e = r9.f(this.f25825c, iIntValue3);
            int i15 = iIntValue3 + iIntValue4;
            this.f25825c = i15;
            this.f25826d = i15 + (iIntValue4 == 0 ? 1 : 0);
        }
        this.f25824b = 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f25824b == -1) {
            a();
        }
        return this.f25824b == 1;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f25824b == -1) {
            a();
        }
        if (this.f25824b == 0) {
            throw new NoSuchElementException();
        }
        h50.f fVar = this.f25827e;
        Intrinsics.checkNotNull(fVar, "null cannot be cast to non-null type kotlin.ranges.IntRange");
        this.f25827e = null;
        this.f25824b = -1;
        return fVar;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
