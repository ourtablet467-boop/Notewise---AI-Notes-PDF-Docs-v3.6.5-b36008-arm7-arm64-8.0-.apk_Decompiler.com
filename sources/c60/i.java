package c60;

import e60.v;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;
import o40.p;
import o40.r;
import o40.u;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public class i implements Iterator, KMappedMarker {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f4130b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4131c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f4132d;

    public /* synthetic */ i(Object obj, int i11) {
        this.f4130b = i11;
        this.f4132d = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f4130b) {
            case 0:
                return this.f4131c > 0;
            case 1:
                return this.f4131c < ((byte[]) this.f4132d).length;
            case 2:
                return this.f4131c < ((int[]) this.f4132d).length;
            case 3:
                return this.f4131c < ((long[]) this.f4132d).length;
            case 4:
                return this.f4131c < ((short[]) this.f4132d).length;
            case 5:
                return this.f4131c < ((p40.d) this.f4132d).a();
            default:
                return this.f4131c < ((w.l) this.f4132d).f();
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f4130b) {
            case 0:
                v vVar = (v) this.f4132d;
                int i11 = vVar.f17886c;
                int i12 = this.f4131c;
                this.f4131c = i12 - 1;
                return vVar.f17888e[i11 - i12];
            case 1:
                int i13 = this.f4131c;
                byte[] bArr = (byte[]) this.f4132d;
                if (i13 >= bArr.length) {
                    throw new NoSuchElementException(String.valueOf(this.f4131c));
                }
                this.f4131c = i13 + 1;
                return new o40.n(bArr[i13]);
            case 2:
                int i14 = this.f4131c;
                int[] iArr = (int[]) this.f4132d;
                if (i14 >= iArr.length) {
                    throw new NoSuchElementException(String.valueOf(this.f4131c));
                }
                this.f4131c = i14 + 1;
                return new p(iArr[i14]);
            case 3:
                int i15 = this.f4131c;
                long[] jArr = (long[]) this.f4132d;
                if (i15 >= jArr.length) {
                    throw new NoSuchElementException(String.valueOf(this.f4131c));
                }
                this.f4131c = i15 + 1;
                return new r(jArr[i15]);
            case 4:
                int i16 = this.f4131c;
                short[] sArr = (short[]) this.f4132d;
                if (i16 >= sArr.length) {
                    throw new NoSuchElementException(String.valueOf(this.f4131c));
                }
                this.f4131c = i16 + 1;
                return new u(sArr[i16]);
            case 5:
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                p40.d dVar = (p40.d) this.f4132d;
                int i17 = this.f4131c;
                this.f4131c = i17 + 1;
                return dVar.get(i17);
            default:
                w.l lVar = (w.l) this.f4132d;
                int i18 = this.f4131c;
                this.f4131c = i18 + 1;
                return lVar.g(i18);
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f4130b) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 2:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 3:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 4:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 5:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public i(byte[] array) {
        this.f4130b = 1;
        Intrinsics.checkNotNullParameter(array, "array");
        this.f4132d = array;
    }

    public i(int[] array) {
        this.f4130b = 2;
        Intrinsics.checkNotNullParameter(array, "array");
        this.f4132d = array;
    }

    public i(long[] array) {
        this.f4130b = 3;
        Intrinsics.checkNotNullParameter(array, "array");
        this.f4132d = array;
    }

    public i(short[] array) {
        this.f4130b = 4;
        Intrinsics.checkNotNullParameter(array, "array");
        this.f4132d = array;
    }

    public i(v vVar) {
        this.f4130b = 0;
        this.f4132d = vVar;
        this.f4131c = vVar.f17886c;
    }
}
