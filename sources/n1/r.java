package n1;

import android.util.SparseArray;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SparseArray f29609a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public u f29610b;

    public r(int i11) {
        this.f29609a = new SparseArray(i11);
    }

    public final void a(u uVar, int i11, int i12) {
        int iA = uVar.a(i11);
        SparseArray sparseArray = this.f29609a;
        r rVar = sparseArray == null ? null : (r) sparseArray.get(iA);
        if (rVar == null) {
            rVar = new r(1);
            sparseArray.put(uVar.a(i11), rVar);
        }
        if (i12 > i11) {
            rVar.a(uVar, i11 + 1, i12);
        } else {
            rVar.f29610b = uVar;
        }
    }
}
