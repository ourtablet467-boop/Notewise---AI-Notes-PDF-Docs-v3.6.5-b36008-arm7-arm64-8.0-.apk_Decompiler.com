package p;

import android.database.DataSetObserver;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class x1 extends DataSetObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ z1 f34008a;

    public x1(z1 z1Var) {
        this.f34008a = z1Var;
    }

    @Override // android.database.DataSetObserver
    public final void onChanged() {
        z1 z1Var = this.f34008a;
        if (z1Var.A.isShowing()) {
            z1Var.g();
        }
    }

    @Override // android.database.DataSetObserver
    public final void onInvalidated() {
        this.f34008a.dismiss();
    }
}
