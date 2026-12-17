package p40;

import java.util.Arrays;
import java.util.Iterator;
import java.util.RandomAccess;
import kotlin.jvm.internal.Intrinsics;
import na.fe;
import na.ge;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class d0 extends d implements RandomAccess {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object[] f34259b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f34260c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f34261d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f34262e;

    public d0(Object[] buffer, int i11) {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        this.f34259b = buffer;
        if (i11 < 0) {
            throw new IllegalArgumentException(n2.q.g(i11, "ring buffer filled size should not be negative but it is ").toString());
        }
        if (i11 <= buffer.length) {
            this.f34260c = buffer.length;
            this.f34262e = i11;
        } else {
            StringBuilder sbM = a2.b.m(i11, "ring buffer filled size: ", " cannot be larger than the buffer size: ");
            sbM.append(buffer.length);
            throw new IllegalArgumentException(sbM.toString().toString());
        }
    }

    @Override // p40.a
    public final int a() {
        return this.f34262e;
    }

    public final void b() {
        if (20 > this.f34262e) {
            throw new IllegalArgumentException(("n shouldn't be greater than the buffer size: n = 20, size = " + this.f34262e).toString());
        }
        int i11 = this.f34261d;
        int i12 = this.f34260c;
        int i13 = (i11 + 20) % i12;
        Object[] objArr = this.f34259b;
        if (i11 > i13) {
            fe.j(objArr, null, i11, i12);
            Intrinsics.checkNotNullParameter(objArr, "<this>");
            Arrays.fill(objArr, 0, i13, (Object) null);
        } else {
            fe.j(objArr, null, i11, i13);
        }
        this.f34261d = i13;
        this.f34262e -= 20;
    }

    @Override // java.util.List
    public final Object get(int i11) {
        int iA = a();
        if (i11 < 0 || i11 >= iA) {
            throw new IndexOutOfBoundsException(a2.b.e(i11, "index: ", iA, ", size: "));
        }
        return this.f34259b[(this.f34261d + i11) % this.f34260c];
    }

    @Override // p40.d, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return new c0(this);
    }

    @Override // p40.a, java.util.Collection, java.util.List
    public final Object[] toArray() {
        return toArray(new Object[a()]);
    }

    @Override // p40.a, java.util.Collection
    public final Object[] toArray(Object[] array) {
        Object[] objArr;
        Intrinsics.checkNotNullParameter(array, "array");
        int length = array.length;
        int i11 = this.f34262e;
        if (length < i11) {
            array = Arrays.copyOf(array, i11);
            Intrinsics.checkNotNullExpressionValue(array, "copyOf(...)");
        }
        int i12 = this.f34262e;
        int i13 = this.f34261d;
        int i14 = 0;
        int i15 = 0;
        while (true) {
            objArr = this.f34259b;
            if (i15 >= i12 || i13 >= this.f34260c) {
                break;
            }
            array[i15] = objArr[i13];
            i15++;
            i13++;
        }
        while (i15 < i12) {
            array[i15] = objArr[i14];
            i15++;
            i14++;
        }
        ge.d(array, i12);
        return array;
    }
}
