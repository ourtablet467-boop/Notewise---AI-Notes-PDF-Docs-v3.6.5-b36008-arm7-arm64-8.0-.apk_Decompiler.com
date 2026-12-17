package dc;

import android.util.StateSet;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f16727a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public o f16728b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int[][] f16729c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public o[] f16730d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public a0 f16731e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public a0 f16732f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public a0 f16733g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public a0 f16734h;

    public b0(o oVar) {
        b();
        a(StateSet.WILD_CARD, oVar);
    }

    public final void a(int[] iArr, o oVar) {
        int i11 = this.f16727a;
        if (i11 == 0 || iArr.length == 0) {
            this.f16728b = oVar;
        }
        int[][] iArr2 = this.f16729c;
        if (i11 >= iArr2.length) {
            int i12 = i11 + 10;
            int[][] iArr3 = new int[i12][];
            System.arraycopy(iArr2, 0, iArr3, 0, i11);
            this.f16729c = iArr3;
            o[] oVarArr = new o[i12];
            System.arraycopy(this.f16730d, 0, oVarArr, 0, i11);
            this.f16730d = oVarArr;
        }
        int[][] iArr4 = this.f16729c;
        int i13 = this.f16727a;
        iArr4[i13] = iArr;
        this.f16730d[i13] = oVar;
        this.f16727a = i13 + 1;
    }

    public final void b() {
        this.f16728b = new o();
        this.f16729c = new int[10][];
        this.f16730d = new o[10];
    }
}
