package uc;

import java.util.Arrays;
import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class c1 extends w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object[] f41140a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f41141b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f41142c;

    public c1(int i11) {
        this.f41140a = new Object[i11];
    }

    @Override // uc.w0
    public final /* bridge */ /* synthetic */ w0 a(Object obj) {
        d(obj);
        return this;
    }

    public final void d(Object obj) {
        obj.getClass();
        h(1);
        Object[] objArr = this.f41140a;
        int i11 = this.f41141b;
        this.f41141b = i11 + 1;
        objArr[i11] = obj;
    }

    public final void e(Object[] objArr, int i11) {
        h(i11);
        System.arraycopy(objArr, 0, this.f41140a, this.f41141b, i11);
        this.f41141b += i11;
    }

    public final void f(Iterable iterable) {
        iterable.getClass();
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            h(collection.size());
            if (collection instanceof x0) {
                this.f41141b = ((x0) collection).b(this.f41140a, this.f41141b);
                return;
            }
        }
        b(iterable);
    }

    public final f1 g() {
        this.f41142c = true;
        return f1.h(this.f41140a, this.f41141b);
    }

    public final void h(int i11) {
        Object[] objArr = this.f41140a;
        int iC = w0.c(objArr.length, this.f41141b + i11);
        if (objArr.length < iC || this.f41142c) {
            this.f41140a = Arrays.copyOf(objArr, iC);
            this.f41142c = false;
        }
    }
}
