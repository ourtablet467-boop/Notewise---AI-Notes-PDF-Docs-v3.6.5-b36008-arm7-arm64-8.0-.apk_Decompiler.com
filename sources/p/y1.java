package p;

import android.widget.AbsListView;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class y1 implements AbsListView.OnScrollListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ z1 f34011a;

    public y1(z1 z1Var) {
        this.f34011a = z1Var;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScroll(AbsListView absListView, int i11, int i12, int i13) {
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScrollStateChanged(AbsListView absListView, int i11) {
        z1 z1Var = this.f34011a;
        w1 w1Var = z1Var.f34046s;
        y yVar = z1Var.A;
        if (i11 == 1) {
            if (yVar.getInputMethodMode() == 2) {
                return;
            }
            if (yVar.getContentView() != null) {
                z1Var.f34050w.removeCallbacks(w1Var);
                w1Var.run();
            }
        }
    }
}
