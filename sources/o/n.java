package o;

import android.view.ActionProvider;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class n implements ActionProvider.VisibilityListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public i0.j f31223a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ActionProvider f31224b;

    public n(r rVar, ActionProvider actionProvider) {
        this.f31224b = actionProvider;
    }

    @Override // android.view.ActionProvider.VisibilityListener
    public final void onActionProviderVisibilityChanged(boolean z5) {
        i0.j jVar = this.f31223a;
        if (jVar != null) {
            k kVar = ((m) jVar.f22690c).f31211o;
            kVar.f31180i = true;
            kVar.p(true);
        }
    }
}
