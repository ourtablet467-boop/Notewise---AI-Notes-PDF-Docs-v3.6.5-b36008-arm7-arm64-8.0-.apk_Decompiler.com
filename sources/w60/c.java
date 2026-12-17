package w60;

import java.util.AbstractMap;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class c implements Iterator {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f44065b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final v60.i[] f44066c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f44067d = 0;

    public /* synthetic */ c(v60.i[] iVarArr, int i11) {
        this.f44065b = i11;
        this.f44066c = iVarArr;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f44065b) {
            case 0:
                return this.f44067d != this.f44066c.length;
            default:
                return this.f44067d < this.f44066c.length;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f44065b) {
            case 0:
                int i11 = this.f44067d;
                v60.i[] iVarArr = this.f44066c;
                if (i11 >= iVarArr.length) {
                    throw new NoSuchElementException();
                }
                this.f44067d = i11 + 1;
                return iVarArr[i11];
            default:
                int i12 = this.f44067d;
                v60.i[] iVarArr2 = this.f44066c;
                if (i12 >= iVarArr2.length) {
                    throw new NoSuchElementException();
                }
                AbstractMap.SimpleImmutableEntry simpleImmutableEntry = new AbstractMap.SimpleImmutableEntry(iVarArr2[i12], iVarArr2[i12 + 1]);
                this.f44067d += 2;
                return simpleImmutableEntry;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f44065b) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }
}
