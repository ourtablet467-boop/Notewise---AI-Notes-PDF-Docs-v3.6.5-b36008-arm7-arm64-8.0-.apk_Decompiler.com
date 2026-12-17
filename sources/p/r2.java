package p;

import androidx.appcompat.widget.Toolbar;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class r2 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f33956b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Toolbar f33957c;

    public /* synthetic */ r2(Toolbar toolbar, int i11) {
        this.f33956b = i11;
        this.f33957c = toolbar;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f33956b) {
            case 0:
                t2 t2Var = this.f33957c.f678o0;
                o.m mVar = t2Var == null ? null : t2Var.f33976c;
                if (mVar != null) {
                    mVar.collapseActionView();
                }
                break;
            default:
                this.f33957c.n();
                break;
        }
    }
}
