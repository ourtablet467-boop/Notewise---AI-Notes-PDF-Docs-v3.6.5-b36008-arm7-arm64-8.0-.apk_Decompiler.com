package z;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class e implements Comparable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f47317b;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f47321f;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f47327m;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f47318c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f47319d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f47320e = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f47322g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float[] f47323h = new float[9];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float[] f47324i = new float[9];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public a[] f47325j = new a[16];
    public int k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f47326l = 0;

    public e(int i11) {
        this.f47327m = i11;
    }

    public final void a(a aVar) {
        int i11 = 0;
        while (true) {
            int i12 = this.k;
            if (i11 >= i12) {
                a[] aVarArr = this.f47325j;
                if (i12 >= aVarArr.length) {
                    this.f47325j = (a[]) Arrays.copyOf(aVarArr, aVarArr.length * 2);
                }
                a[] aVarArr2 = this.f47325j;
                int i13 = this.k;
                aVarArr2[i13] = aVar;
                this.k = i13 + 1;
                return;
            }
            if (this.f47325j[i11] == aVar) {
                return;
            } else {
                i11++;
            }
        }
    }

    public final void b(a aVar) {
        int i11 = this.k;
        int i12 = 0;
        while (i12 < i11) {
            if (this.f47325j[i12] == aVar) {
                while (i12 < i11 - 1) {
                    a[] aVarArr = this.f47325j;
                    int i13 = i12 + 1;
                    aVarArr[i12] = aVarArr[i13];
                    i12 = i13;
                }
                this.k--;
                return;
            }
            i12++;
        }
    }

    public final void c() {
        this.f47327m = 5;
        this.f47320e = 0;
        this.f47318c = -1;
        this.f47319d = -1;
        this.f47321f = 0.0f;
        this.f47322g = false;
        int i11 = this.k;
        for (int i12 = 0; i12 < i11; i12++) {
            this.f47325j[i12] = null;
        }
        this.k = 0;
        this.f47326l = 0;
        this.f47317b = false;
        Arrays.fill(this.f47324i, 0.0f);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.f47318c - ((e) obj).f47318c;
    }

    public final void d(b bVar, float f10) {
        this.f47321f = f10;
        this.f47322g = true;
        int i11 = this.k;
        this.f47319d = -1;
        for (int i12 = 0; i12 < i11; i12++) {
            this.f47325j[i12].h(bVar, this, false);
        }
        this.k = 0;
    }

    public final void e(b bVar, a aVar) {
        int i11 = this.k;
        for (int i12 = 0; i12 < i11; i12++) {
            this.f47325j[i12].i(bVar, aVar, false);
        }
        this.k = 0;
    }

    public final String toString() {
        return "" + this.f47318c;
    }
}
