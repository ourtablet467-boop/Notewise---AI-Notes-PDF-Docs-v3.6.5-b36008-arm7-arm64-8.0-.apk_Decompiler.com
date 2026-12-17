package p;

import androidx.appcompat.widget.ActionBarOverlayLayout;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class b implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f33753b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ActionBarOverlayLayout f33754c;

    public /* synthetic */ b(ActionBarOverlayLayout actionBarOverlayLayout, int i11) {
        this.f33753b = i11;
        this.f33754c = actionBarOverlayLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f33753b) {
            case 0:
                ActionBarOverlayLayout actionBarOverlayLayout = this.f33754c;
                actionBarOverlayLayout.h();
                actionBarOverlayLayout.f616x = actionBarOverlayLayout.f598e.animate().translationY(0.0f).setListener(actionBarOverlayLayout.f617y);
                break;
            default:
                ActionBarOverlayLayout actionBarOverlayLayout2 = this.f33754c;
                actionBarOverlayLayout2.h();
                actionBarOverlayLayout2.f616x = actionBarOverlayLayout2.f598e.animate().translationY(-actionBarOverlayLayout2.f598e.getHeight()).setListener(actionBarOverlayLayout2.f617y);
                break;
        }
    }
}
