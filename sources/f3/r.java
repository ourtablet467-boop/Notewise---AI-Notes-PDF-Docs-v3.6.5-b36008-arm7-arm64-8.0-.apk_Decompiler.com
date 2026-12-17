package f3;

import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final bt.p f18979g = new bt.p(15);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final bt.p f18980h = new bt.p(16);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f18984d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f18985e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f18986f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final q[] f18982b = new q[5];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f18981a = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f18983c = -1;

    public final void a(int i11, float f10) {
        q qVar;
        int i12 = this.f18983c;
        ArrayList arrayList = this.f18981a;
        if (i12 != 1) {
            Collections.sort(arrayList, f18979g);
            this.f18983c = 1;
        }
        int i13 = this.f18986f;
        q[] qVarArr = this.f18982b;
        if (i13 > 0) {
            int i14 = i13 - 1;
            this.f18986f = i14;
            qVar = qVarArr[i14];
        } else {
            qVar = new q();
        }
        int i15 = this.f18984d;
        this.f18984d = i15 + 1;
        qVar.f18976a = i15;
        qVar.f18977b = i11;
        qVar.f18978c = f10;
        arrayList.add(qVar);
        this.f18985e += i11;
        while (true) {
            while (true) {
                int i16 = this.f18985e;
                if (i16 <= 2000) {
                    return;
                }
                int i17 = i16 - 2000;
                q qVar2 = (q) arrayList.get(0);
                int i18 = qVar2.f18977b;
                if (i18 <= i17) {
                    this.f18985e -= i18;
                    arrayList.remove(0);
                    int i19 = this.f18986f;
                    if (i19 < 5) {
                        this.f18986f = i19 + 1;
                        qVarArr[i19] = qVar2;
                    }
                } else {
                    qVar2.f18977b = i18 - i17;
                    this.f18985e -= i17;
                }
            }
        }
    }

    public final float b() {
        int i11 = this.f18983c;
        ArrayList arrayList = this.f18981a;
        if (i11 != 0) {
            Collections.sort(arrayList, f18980h);
            this.f18983c = 0;
        }
        float f10 = 0.5f * this.f18985e;
        int i12 = 0;
        for (int i13 = 0; i13 < arrayList.size(); i13++) {
            q qVar = (q) arrayList.get(i13);
            i12 += qVar.f18977b;
            if (i12 >= f10) {
                return qVar.f18978c;
            }
        }
        if (arrayList.isEmpty()) {
            return Float.NaN;
        }
        return ((q) n2.q.f(1, arrayList)).f18978c;
    }
}
