package j20;

import at.y;
import bt.f0;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Supplier;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class f {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final AtomicInteger f24486n = new AtomicInteger();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f24490d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f24491e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f24493g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f24494h;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int[] f24489c = new int[16];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object[] f24492f = new Object[16];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final e0.f f24495i = new e0.f(16);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final e0.f f24496j = new e0.f(8);
    public final m9.m k = new m9.m(new f0(11), new y(16));

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final m9.m f24497l = new m9.m(new f0(19), new y(17));

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Object[] f24498m = new Object[16];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f24487a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f24488b = true;

    public final void a(Object obj) {
        int i11 = this.f24494h;
        Object[] objArr = this.f24492f;
        if (i11 == objArr.length) {
            Object[] objArr2 = new Object[objArr.length * 2];
            System.arraycopy(objArr, 0, objArr2, 0, objArr.length);
            this.f24492f = objArr2;
        }
        Object[] objArr3 = this.f24492f;
        int i12 = this.f24494h;
        this.f24494h = i12 + 1;
        objArr3[i12] = obj;
    }

    public final int b() {
        int i11 = this.f24491e;
        int[] iArr = this.f24489c;
        if (i11 == iArr.length) {
            int[] iArr2 = new int[iArr.length * 2];
            System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
            this.f24489c = iArr2;
        }
        int i12 = this.f24491e;
        this.f24491e = i12 + 1;
        return i12;
    }

    public final Object c(Class cls) {
        Object[] objArr = this.f24492f;
        int i11 = this.f24493g;
        this.f24493g = i11 + 1;
        return cls.cast(objArr[i11]);
    }

    public final Object d(aa.k kVar, Supplier supplier) {
        int i11 = kVar.f266c;
        Object[] objArr = this.f24498m;
        if (i11 >= objArr.length) {
            Object[] objArr2 = new Object[objArr.length * 2];
            System.arraycopy(objArr, 0, objArr2, 0, objArr.length);
            this.f24498m = objArr2;
        }
        Object obj = this.f24498m[i11];
        if (obj != null) {
            return obj;
        }
        Object obj2 = supplier.get();
        this.f24498m[i11] = obj2;
        return obj2;
    }

    public final int e() {
        int[] iArr = this.f24489c;
        int i11 = this.f24490d;
        this.f24490d = i11 + 1;
        return iArr[i11];
    }
}
