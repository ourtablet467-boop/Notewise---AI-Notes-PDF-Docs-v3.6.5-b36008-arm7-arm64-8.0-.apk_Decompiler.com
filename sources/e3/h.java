package e3;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import k2.v0;
import k2.x0;
import k2.y0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class h extends x0 {
    public final boolean A;
    public final boolean B;
    public final boolean C;
    public final boolean D;
    public final SparseArray E;
    public final SparseBooleanArray F;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final boolean f17644x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final boolean f17645y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final boolean f17646z;

    public h(i iVar) {
        c(iVar);
        this.f17644x = iVar.f17647x;
        this.f17645y = iVar.f17648y;
        this.f17646z = iVar.f17649z;
        this.A = iVar.A;
        this.B = iVar.B;
        this.C = iVar.C;
        this.D = iVar.D;
        SparseArray sparseArray = iVar.E;
        SparseArray sparseArray2 = new SparseArray();
        for (int i11 = 0; i11 < sparseArray.size(); i11++) {
            sparseArray2.put(sparseArray.keyAt(i11), new HashMap((Map) sparseArray.valueAt(i11)));
        }
        this.E = sparseArray2;
        this.F = iVar.F.clone();
    }

    @Override // k2.x0
    public final y0 a() {
        return new i(this);
    }

    @Override // k2.x0
    public final x0 b(int i11) {
        super.b(i11);
        return this;
    }

    @Override // k2.x0
    public final x0 d() {
        this.f25682u = -3;
        return this;
    }

    @Override // k2.x0
    public final x0 e(v0 v0Var) {
        super.e(v0Var);
        return this;
    }

    @Override // k2.x0
    public final x0 f() {
        super.f();
        return this;
    }

    @Override // k2.x0
    public final x0 g(String[] strArr) {
        super.g(strArr);
        return this;
    }

    @Override // k2.x0
    public final x0 h() {
        this.f25680s = false;
        return this;
    }

    @Override // k2.x0
    public final x0 i(int i11, boolean z5) {
        super.i(i11, z5);
        return this;
    }

    public final void j(Set set) {
        this.f25684w.clear();
        this.f25684w.addAll(set);
    }

    public h() {
        this.E = new SparseArray();
        this.F = new SparseBooleanArray();
        this.f17644x = true;
        this.f17645y = true;
        this.f17646z = true;
        this.A = true;
        this.B = true;
        this.C = true;
        this.D = true;
    }
}
