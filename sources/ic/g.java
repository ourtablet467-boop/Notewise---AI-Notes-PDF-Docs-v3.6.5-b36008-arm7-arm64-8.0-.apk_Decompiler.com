package ic;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class g implements View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f23317b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h f23318c;

    public g(h hVar, View view) {
        this.f23318c = hVar;
        this.f23317b = view;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
        View view2 = this.f23317b;
        if (view2.getVisibility() == 0) {
            this.f23318c.c(view2);
        }
    }
}
