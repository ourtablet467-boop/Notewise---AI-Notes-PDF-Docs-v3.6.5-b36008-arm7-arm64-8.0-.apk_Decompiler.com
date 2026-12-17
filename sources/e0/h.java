package e0;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f17444a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f17445b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f17446c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[] f17447d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float[] f17448e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f17449f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int[] f17450g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String[] f17451h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f17452i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int[] f17453j;
    public boolean[] k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f17454l;

    public final void a(int i11, float f10) {
        int i12 = this.f17449f;
        int[] iArr = this.f17447d;
        if (i12 >= iArr.length) {
            this.f17447d = Arrays.copyOf(iArr, iArr.length * 2);
            float[] fArr = this.f17448e;
            this.f17448e = Arrays.copyOf(fArr, fArr.length * 2);
        }
        int[] iArr2 = this.f17447d;
        int i13 = this.f17449f;
        iArr2[i13] = i11;
        float[] fArr2 = this.f17448e;
        this.f17449f = i13 + 1;
        fArr2[i13] = f10;
    }

    public final void b(int i11, int i12) {
        int i13 = this.f17446c;
        int[] iArr = this.f17444a;
        if (i13 >= iArr.length) {
            this.f17444a = Arrays.copyOf(iArr, iArr.length * 2);
            int[] iArr2 = this.f17445b;
            this.f17445b = Arrays.copyOf(iArr2, iArr2.length * 2);
        }
        int[] iArr3 = this.f17444a;
        int i14 = this.f17446c;
        iArr3[i14] = i11;
        int[] iArr4 = this.f17445b;
        this.f17446c = i14 + 1;
        iArr4[i14] = i12;
    }

    public final void c(int i11, String str) {
        int i12 = this.f17452i;
        int[] iArr = this.f17450g;
        if (i12 >= iArr.length) {
            this.f17450g = Arrays.copyOf(iArr, iArr.length * 2);
            String[] strArr = this.f17451h;
            this.f17451h = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
        }
        int[] iArr2 = this.f17450g;
        int i13 = this.f17452i;
        iArr2[i13] = i11;
        String[] strArr2 = this.f17451h;
        this.f17452i = i13 + 1;
        strArr2[i13] = str;
    }

    public final void d(int i11, boolean z5) {
        int i12 = this.f17454l;
        int[] iArr = this.f17453j;
        if (i12 >= iArr.length) {
            this.f17453j = Arrays.copyOf(iArr, iArr.length * 2);
            boolean[] zArr = this.k;
            this.k = Arrays.copyOf(zArr, zArr.length * 2);
        }
        int[] iArr2 = this.f17453j;
        int i13 = this.f17454l;
        iArr2[i13] = i11;
        boolean[] zArr2 = this.k;
        this.f17454l = i13 + 1;
        zArr2[i13] = z5;
    }
}
