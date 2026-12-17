package ie;

import com.google.android.gms.internal.measurement.u;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import ko.b0;
import up.n;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a extends b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object[] f23342b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object[] f23343c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Comparator f23344d;

    public a() {
        n nVar = we.h.f44205c;
        this.f23342b = new Object[0];
        this.f23343c = new Object[0];
        this.f23344d = nVar;
    }

    @Override // ie.b
    public final boolean a(Object obj) {
        return l(obj) != -1;
    }

    @Override // ie.b
    public final Object b(we.h hVar) {
        int iL = l(hVar);
        if (iL != -1) {
            return this.f23343c[iL];
        }
        return null;
    }

    @Override // ie.b
    public final Comparator c() {
        return this.f23344d;
    }

    @Override // ie.b
    public final Object d() {
        Object[] objArr = this.f23342b;
        if (objArr.length > 0) {
            return objArr[objArr.length - 1];
        }
        return null;
    }

    @Override // ie.b
    public final Object e() {
        Object[] objArr = this.f23342b;
        if (objArr.length > 0) {
            return objArr[0];
        }
        return null;
    }

    @Override // ie.b
    public final int f(we.k kVar) {
        return l(kVar);
    }

    @Override // ie.b
    public final b g(Object obj, Object obj2) {
        int iL = l(obj);
        Comparator comparator = this.f23344d;
        Object[] objArr = this.f23343c;
        Object[] objArr2 = this.f23342b;
        if (iL != -1) {
            if (objArr2[iL] == obj && objArr[iL] == obj2) {
                return this;
            }
            int length = objArr2.length;
            Object[] objArr3 = new Object[length];
            System.arraycopy(objArr2, 0, objArr3, 0, length);
            objArr3[iL] = obj;
            int length2 = objArr.length;
            Object[] objArr4 = new Object[length2];
            System.arraycopy(objArr, 0, objArr4, 0, length2);
            objArr4[iL] = obj2;
            return new a(comparator, objArr3, objArr4);
        }
        if (objArr2.length > 25) {
            HashMap map = new HashMap(objArr2.length + 1);
            for (int i11 = 0; i11 < objArr2.length; i11++) {
                map.put(objArr2[i11], objArr[i11]);
            }
            map.put(obj, obj2);
            return b0.d(new ArrayList(map.keySet()), map, comparator);
        }
        int i12 = 0;
        while (i12 < objArr2.length && comparator.compare(objArr2[i12], obj) < 0) {
            i12++;
        }
        int length3 = objArr2.length + 1;
        Object[] objArr5 = new Object[length3];
        System.arraycopy(objArr2, 0, objArr5, 0, i12);
        objArr5[i12] = obj;
        int i13 = i12 + 1;
        System.arraycopy(objArr2, i12, objArr5, i13, (length3 - i12) - 1);
        int length4 = objArr.length + 1;
        Object[] objArr6 = new Object[length4];
        System.arraycopy(objArr, 0, objArr6, 0, i12);
        objArr6[i12] = obj2;
        System.arraycopy(objArr, i12, objArr6, i13, (length4 - i12) - 1);
        return new a(comparator, objArr5, objArr6);
    }

    @Override // ie.b
    public final Iterator h(Object obj) {
        int i11 = 0;
        while (true) {
            Object[] objArr = this.f23342b;
            if (i11 >= objArr.length || this.f23344d.compare(objArr[i11], obj) >= 0) {
                break;
            }
            i11++;
        }
        return new u(this, i11);
    }

    @Override // ie.b
    public final boolean isEmpty() {
        return this.f23342b.length == 0;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new u(this, 0);
    }

    @Override // ie.b
    public final b k(Object obj) {
        int iL = l(obj);
        if (iL == -1) {
            return this;
        }
        Object[] objArr = this.f23342b;
        int length = objArr.length - 1;
        Object[] objArr2 = new Object[length];
        System.arraycopy(objArr, 0, objArr2, 0, iL);
        int i11 = iL + 1;
        System.arraycopy(objArr, i11, objArr2, iL, length - iL);
        Object[] objArr3 = this.f23343c;
        int length2 = objArr3.length - 1;
        Object[] objArr4 = new Object[length2];
        System.arraycopy(objArr3, 0, objArr4, 0, iL);
        System.arraycopy(objArr3, i11, objArr4, iL, length2 - iL);
        return new a(this.f23344d, objArr2, objArr4);
    }

    public final int l(Object obj) {
        int i11 = 0;
        for (Object obj2 : this.f23342b) {
            if (this.f23344d.compare(obj, obj2) == 0) {
                return i11;
            }
            i11++;
        }
        return -1;
    }

    @Override // ie.b
    public final int size() {
        return this.f23342b.length;
    }

    public a(Comparator comparator, Object[] objArr, Object[] objArr2) {
        this.f23342b = objArr;
        this.f23343c = objArr2;
        this.f23344d = comparator;
    }
}
